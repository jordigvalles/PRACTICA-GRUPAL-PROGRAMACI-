package model;

/**
 * Implementació pròpia d'una llista de pacients per gestionar la sala d'espera d'urgències
 * Té una capacitat màxima per defecte de 30 pacients.
 */
public class LlistaPacients {

    /* Capacitat màxima per defecte de la sala d'espera d'urgències. */
    public static final int CAPACITAT_MAXIMA = 30;

    private Pacient[] pacients;
    private int numPacients;

    /*Constructor per defecte que crea una llista amb capacitat per a 30 pacients.*/
    public LlistaPacients() {
        this(CAPACITAT_MAXIMA);
    }

    /*Constructor que crea una llista amb una capacitat màxima determinada.*/
    public LlistaPacients(int capacitat) {
        this.pacients = new Pacient[capacitat];
        this.numPacients = 0;
    }

    /*Retorna el nombre actual de pacients a la sala d'espera.*/
    public int getNumPacients() {
        return numPacients;
    }

    /*Retorna la capacitat total de la sala d'espera. */
    public int getCapacitat() {
        return pacients.length;
    }

    /*Indica si la sala d'espera ha arribat a la seva capacitat màxima.*/
    public boolean esPlena() {
        return numPacients >= pacients.length;
    }

    /*Indica si la sala d'espera és buida.*/
    public boolean esBuida() {
        return numPacients == 0;
    }

    /*Retorna el pacient situat a una posició concreta de la llista.*/
    public Pacient getPacient(int posicio) {
        if (posicio >= 0 && posicio < numPacients) {
            return pacients[posicio];
        }
        return null;
    }

    /*Cerca un pacient a la sala d'espera a partir del seu codi identificador.*/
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

    /*Comprova si ja existeix un pacient registrat amb el codi indicat.*/
    public boolean existeixPacient(String codi) {
        return cercarPacient(codi) != null;
    }

    /*
     * Funcionalitat 1: Afegeix un nou pacient al final de la llista si hi ha espai disponible i el codi no està duplicat.
     * Nota: En una fase posterior aquest mètode llançarà una excepció pròpia quan la sala sigui plena.*/
    public boolean afegirPacient(Pacient pacient) {
        if (pacient == null || esPlena() || existeixPacient(pacient.getCodi())) {
            return false;
        }
        pacients[numPacients] = pacient;
        numPacients++;
        return true;
    }

    /*Afegir copia!!!!!! */

    /* Funcionalitat 2: Calcula i assigna el grau d'urgència al pacient identificat pel seu codi en el moment del cribratge.*/
    public double assignarGrauUrgencia(String codi) {
        Pacient pacient = cercarPacient(codi);
        if (pacient == null) {
            return Pacient.GRAU_NO_ASSIGNAT;
        }
        return pacient.assignarGrauUrgencia();
    }

    /* Incrementa el grau d'urgència de tots els pacients que ja han estat cribrats (capçalera preparada per a la funcionalitat 3).*/
    public void incrementarGrauUrgenciaTots(double punts) {
        for (int i = 0; i < numPacients; i++) {
            pacients[i].incrementarGrauUrgencia(punts);
        }
    }

    /* Compta quants pacients hi ha a la sala amb al·lèrgia a algun medicament (capçalera preparada per a les consultes de la funcionalitat 8).*/
    public int comptarPacientsAmbAlergies() {
        int comptador = 0;
        for (int i = 0; i < numPacients; i++) {
            if (pacients[i].isTeAlergia()) {
                comptador++;
            }
        }
        return comptador;
    }
    /*Compta quantes pacients de ginecologia tenen diabetis gestacional (capçalera preparada per a les consultes de la funcionalitat 8).*/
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