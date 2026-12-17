package paquets;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class LlistaPacients implements Serializable {

    private static final long serialVersionUID = 1L;


    /** Capacitat màxima per defecte de la sala d'espera d'urgències. */
    public static final int CAPACITAT_MAXIMA = 30;

    private Pacient[] pacients;
    private int numPacients;
    

    /**
     * Constructor per defecte que crea una llista amb capacitat per a 30 pacients.
     */
    public LlistaPacients() {
        this(CAPACITAT_MAXIMA);
    }

    /**
     * Constructor que crea una llista amb una capacitat màxima determinada.
     *
     * @param capacitat Nombre màxim de pacients que caben a la sala d'espera.
     */
    public LlistaPacients(int capacitat) {
        this.pacients = new Pacient[capacitat];
        this.numPacients = 0;
    }

    /**
     * Retorna el nombre actual de pacients a la sala d'espera.
     *
     * @return Nombre de pacients actualment a la llista.
     */
    public int getNumPacients() {
        return numPacients;
    }

    /**
     * Retorna la capacitat total de la sala d'espera.
     *
     * @return Capacitat màxima de la llista.
     */
    public int getCapacitat() {
        return pacients.length;
    }

    /**
     * Indica si la sala d'espera ha arribat a la seva capacitat màxima.
     *
     * @return {@code true} si la llista és plena, {@code false} en cas contrari.
     */
    public boolean esPlena() {
        return numPacients >= pacients.length;
    }

    /**
     * Indica si la sala d'espera és buida.
     *
     * @return {@code true} si no hi ha cap pacient a la llista, {@code false} en cas contrari.
     */
    public boolean esBuida() {
        return numPacients == 0;
    }

    /**
     * Retorna una còpia del pacient situat a una posició concreta de la llista.
     *
     * @param posicio Índex del pacient dins la llista (entre {@code 0} i {@code numPacients - 1}).
     * @return Còpia del {@code Pacient} a la posició indicada, o {@code null} si la posició no és vàlida.
     */
    public Pacient getPacient(int posicio) {
        if (posicio >= 0 && posicio < numPacients) {
            return pacients[posicio].copia();
        }
        return null;
    }

    /**
     * Cerca un pacient a la sala d'espera a partir del seu codi identificador.
     *
     * @param codi Codi identificador del pacient a cercar.
     * @return El {@code Pacient} trobat, o {@code null} si no existeix cap pacient amb aquest codi.
     */
    public Pacient cercarPacient(String codi) {
        if (codi == null) {
            return null;
        }
        int i = 0;
        boolean trobat = false;
        Pacient resultat = null;

        while (i < numPacients && !trobat) {
            if (pacients[i].getCodi().equalsIgnoreCase(codi)) {
                trobat = true;
                resultat = pacients[i];
            } else {
                i++;
            }
        }
        return resultat;
    }

    /**
     * Comprova si ja existeix un pacient registrat amb el codi indicat.
     *
     * @param codi Codi identificador a comprovar.
     * @return {@code true} si ja existeix un pacient amb aquest codi, {@code false} en cas contrari.
     */
    public boolean existeixPacient(String codi) {
        return cercarPacient(codi) != null;
    }

    /**
     * Funcionalitat 1: Afegeix una còpia d'un nou pacient al final de la llista si hi ha espai
     * disponible i el codi no està duplicat.
     *
     * @param pacient Pacient que arriba a la sala d'espera.
     * @return {@code true} si el pacient s'ha afegit correctament, {@code false} si és nul, la sala és plena o el codi ja existeix.
     */
    public boolean afegirPacient(Pacient pacient) {
        if (pacient == null || esPlena() || existeixPacient(pacient.getCodi())) {
            return false;
        }
        pacients[numPacients] = pacient.copia();
        numPacients++;
        return true;
    }

    /**
     * Funcionalitat 2: Calcula i assigna el grau d'urgència al pacient identificat pel seu codi
     * en el moment del cribratge.
     *
     * @param codi Codi identificador del pacient a cribrar.
     * @return Grau d'urgència assignat, o {@link Pacient#GRAU_NO_ASSIGNAT} si no es troba el pacient.
     */
    public double assignarGrauUrgencia(String codi) {
        Pacient pacient = cercarPacient(codi);
        if (pacient == null) {
            return Pacient.GRAU_NO_ASSIGNAT;
        }
        return pacient.calcularGrauUrgencia();
    }

    /**
     * Funcionalitat 4: Cerca el pacient cribrat amb el grau d'urgència més alt,
     * l'elimina de la sala d'espera desplaçant la resta i el retorna.
     *
     * @return El {@code Pacient} més urgent atès, o {@code null} si no hi ha cap pacient cribrat.
     */
    public Pacient treurePacientMesUrgent() {
        int indexMesUrgent = -1;
        double maxGrau = -1.0;

        for (int i = 0; i < numPacients; i++) {
            if (pacients[i].teGrauAssignat() && pacients[i].getGrauUrgencia() > maxGrau) {
                maxGrau = pacients[i].getGrauUrgencia();
                indexMesUrgent = i;
            }
        }

        if (indexMesUrgent == -1) {
            return null;
        }

        Pacient mesUrgent = pacients[indexMesUrgent];

        for (int i = indexMesUrgent; i < numPacients - 1; i++) {
            pacients[i] = pacients[i + 1];
        }
        pacients[numPacients - 1] = null;
        numPacients--;

        return mesUrgent;
    }

    /**
     * Funcionalitat 5a: Guarda l'estat actual de la sala d'espera en un fitxer serialitzat.
     *
     * @param nomFitxer Ruta o nom del fitxer de destinació.
     * @throws IOException Si es produeix un error d'escriptura.
     */
    public void guardarFitxerSerialitzat(String nomFitxer) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFitxer))) {
            oos.writeObject(this);
        }
    }

    /**
     * Funcionalitat 5b: Carrega una sala d'espera des d'un fitxer serialitzat
     * i substitueix els pacients actuals pels carregats.
     *
     * @param nomFitxer Ruta o nom del fitxer serialitzat.
     * @throws IOException Si es produeix un error de lectura.
     * @throws ClassNotFoundException Si no es troba alguna classe durant la deserialització.
     */
    public void carregarFitxerSerialitzat(String nomFitxer) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFitxer))) {
            LlistaPacients llistaCarregada = (LlistaPacients) ois.readObject();
            this.pacients = llistaCarregada.pacients;
            this.numPacients = llistaCarregada.numPacients;
        }
    }

    /**
     * Funcionalitat 6: Carrega pacients des d'un fitxer de text amb camps separats per ';'.
     * Format esperat per línia:
     * TIPUS;codi;nom;edat;teAlergia;dadaEspecifica1[;dadaEspecifica2][;grauUrgencia]
     *
     * @param nomFitxer Ruta o nom del fitxer de text.
     * @return Nombre de pacients afegits correctament.
     * @throws IOException Si es produeix un error en obrir o llegir el fitxer.
     */
    public int carregarDesDeFitxerText(String nomFitxer) throws IOException {
        int afegits = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(nomFitxer))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                linia = linia.trim();
                if (linia.isEmpty() || linia.startsWith("#")) {
                    continue;
                }

                String[] camps = linia.split(";");
                if (camps.length < 6) {
                    continue;
                }

                String tipus = camps[0].trim().toLowerCase();
                String codi = camps[1].trim();
                String nom = camps[2].trim();
                int edat = Integer.parseInt(camps[3].trim());
                boolean teAlergia = parsejarBoolea(camps[4].trim());

                Pacient nouPacient = null;
                int indexGrauOptional = 6;

                switch (tipus) {
                    case "cardiologia":
                    case "c":
                        int minuts = Integer.parseInt(camps[5].trim());
                        nouPacient = new PacientCardiologia(codi, nom, edat, teAlergia, minuts);
                        break;
                    case "traumatologia":
                    case "t":
                        String zona = camps[5].trim();
                        nouPacient = new PacientTraumatologia(codi, nom, edat, teAlergia, zona);
                        break;
                    case "ginecologia":
                    case "g":
                        if (camps.length >= 7) {
                            boolean primerFill = parsejarBoolea(camps[5].trim());
                            boolean diabetis = parsejarBoolea(camps[6].trim());
                            nouPacient = new PacientGinecologia(codi, nom, edat, teAlergia, primerFill, diabetis);
                            indexGrauOptional = 7;
                        }
                        break;
                    case "altres":
                    case "a":
                        String explicacio = camps[5].trim();
                        nouPacient = new PacientAltres(codi, nom, edat, teAlergia, explicacio);
                        break;
                }

                if (nouPacient != null) {
                    // Si el fitxer inclou una columna final amb el grau d'urgència assignat
                    if (camps.length > indexGrauOptional) {
                        double grau = Double.parseDouble(camps[indexGrauOptional].trim().replace(',', '.'));
                        if (grau >= Pacient.GRAU_MINIM && grau <= Pacient.GRAU_MAXIM) {
                            nouPacient.grauUrgencia = grau;
                        }
                    }
                    if (afegirPacient(nouPacient)) {
                        afegits++;
                    }
                }
            }
        }
        return afegits;
    }

    private boolean parsejarBoolea(String valor) {
        String v = valor.toLowerCase();
        return v.equals("true") || v.equals("s") || v.equals("si") || v.equals("sí") || v.equals("1");
    }
    
    /**
     * Incrementa el grau d'urgència de tots els pacients que ja han estat cribrats.
     *
     * @param punts Punts d'urgència a incrementar a cada pacient.
     */
    public void incrementarGrauUrgenciaTots(double punts) {
        for (int i = 0; i < numPacients; i++) {
            pacients[i].incrementarGrauUrgencia(punts);
        }
    }

    /**
     * Compta quants pacients hi ha a la sala amb al·lèrgia a algun medicament.
     *
     * @return Nombre total de pacients amb al·lèrgies a la sala d'espera.
     */
    public int comptarPacientsAmbAlergies() {
        int comptador = 0;
        for (int i = 0; i < numPacients; i++) {
            if (pacients[i].isTeAlergia()) {
                comptador++;
            }
        }
        return comptador;
    }

    /**
     * Compta quantes pacients de ginecologia tenen diabetis gestacional.
     *
     * @return Nombre de pacients de ginecologia amb diabetis gestacional.
     */
    public int comptarDonesDiabetisGestacional() {
        int comptador = 0;
        for (int i = 0; i < numPacients; i++) {
            if (pacients[i] instanceof PacientGinecologia) {
                PacientGinecologia pg = (PacientGinecologia) pacients[i];
                if (pg.isDiabetisGestacional()) {
                    comptador++;
                }
            }
        }
        return comptador;
    }
}