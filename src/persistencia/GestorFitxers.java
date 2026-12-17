package persistencia;

import excepcions.FormatFitxerException;
import excepcions.PacientDuplicatException;
import excepcions.SalaPlenaException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import paquets.LlistaPacients;
import paquets.Pacient;
import paquets.PacientAltres;
import paquets.PacientCardiologia;
import paquets.PacientGinecologia;
import paquets.PacientTraumatologia;

/**
 * Classe encarregada de la persistència de dades en fitxers de text i fitxers serialitzats.
 * Permet desar els pacients derivats a tractament, carregar pacients de prova des d'un fitxer
 * de text i guardar/recuperar l'estat complet de la sala d'espera mitjançant serialització.
 */
public class GestorFitxers {

    private static final String SEPARADOR = ";";

    /**
     * Afegeix les dades d'un pacient derivat a tractament al final d'un fitxer de text (Funcionalitat 4).
     *
     * @param pacient Pacient que surt de la sala d'espera per rebre tractament.
     * @param nomFitxer Ruta o nom del fitxer de text on s'escriuen les dades.
     * @throws IOException Si es produeix un error d'escriptura al fitxer.
     */
    public static void guardarPacientAtesFitxerText(Pacient pacient, String nomFitxer) throws IOException {
        if (pacient == null) {
            return;
        }
        try (PrintWriter sortida = new PrintWriter(new BufferedWriter(new FileWriter(nomFitxer, true)))) {
            sortida.println(pacient.toString()); // ELIMUNAR PRINT WRITER
        }
    }

    /**
     * Guarda la llista completa de pacients de la sala d'espera en un fitxer binari serialitzat (Funcionalitat 5).
     *
     * @param salaEspera Instància de {@code LlistaPacients} a serialitzar.
     * @param nomFitxer Ruta o nom del fitxer serialitzat de destinació.
     * @throws IOException Si es produeix un error d'entrada/sortida en escriure el fitxer.
     */
    public static void guardarSerialitzat(LlistaPacients salaEspera, String nomFitxer) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFitxer))) {
            oos.writeObject(salaEspera);
        }
    }

    /**
     * Carrega i retorna la llista de pacients de la sala d'espera des d'un fitxer serialitzat (Funcionalitat 5).
     *
     * @param nomFitxer Ruta o nom del fitxer serialitzat d'origen.
     * @return Objecte {@code LlistaPacients} recuperat del fitxer.
     * @throws IOException Si es produeix un error en llegir el fitxer.
     * @throws ClassNotFoundException Si la classe serialitzada no coincideix amb el model actual.
     */
    public static LlistaPacients carregarSerialitzat(String nomFitxer)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFitxer))) {
            return (LlistaPacients) ois.readObject();
        }
    }

    /**
     * Llegeix pacients des d'un fitxer de text pla i els afegeix a la sala d'espera (Funcionalitat 6).
     * Format esperat per línia (separat per {@code ;}):
     * <ul>
     *   <li>{@code CARDIOLOGIA;codi;nom;edat;teAlergia;minutsSimptomes}</li>
     *   <li>{@code TRAUMATOLOGIA;codi;nom;edat;teAlergia;zonaLesio}</li>
     *   <li>{@code GINECOLOGIA;codi;nom;edat;teAlergia;primerFill;diabetisGestacional}</li>
     *   <li>{@code ALTRES;codi;nom;edat;teAlergia;explicacio}</li>
     * </ul>
     * Les línies buides o que comencen per {@code #} s'ignoren com a comentaris.
     *
     * @param salaEspera Llista on s'afegiran els pacients carregats.
     * @param nomFitxer Ruta o nom del fitxer de text a llegir.
     * @return Nombre de pacients carregats correctament a la sala d'espera.
     * @throws IOException Si no es pot obrir o llegir el fitxer de text.
     * @throws SalaPlenaException Si la sala d'espera s'omple durant la càrrega.
     * @throws PacientDuplicatException Si el fitxer conté un codi de pacient que ja existeix a la sala.
     * @throws FormatFitxerException Si alguna línia del fitxer té un format incorrecte.
     */
    public static int carregarDesDeFitxerText(LlistaPacients salaEspera, String nomFitxer)
            throws IOException, SalaPlenaException, PacientDuplicatException, FormatFitxerException {
        int carregats = 0;
        int numLinia = 0;

        try (BufferedReader lector = new BufferedReader(new FileReader(nomFitxer))) {
            String linia;
            while ((linia = lector.readLine()) != null) {
                numLinia++;
                linia = linia.trim();
                if (linia.isEmpty() || linia.startsWith("#")) {
                    continue;
                }
                Pacient pacient = parsejarLiniaPacient(linia, numLinia);
                salaEspera.afegirPacient(pacient);
                carregats++;
            }
        }
        return carregats;
    }

    /**
     * Converteix una línia de text en la subclasse adequada de {@code Pacient}.
     *
     * @param linia Línia de text amb els camps separats per {@code ;}.
     * @param numLinia Número de línia dins del fitxer per facilitar missatges d'error clars.
     * @return Instància de {@code Pacient} creada a partir de la línia.
     * @throws FormatFitxerException Si falten camps, el tipus és desconegut o hi ha errors de conversió numèrica.
     */
    private static Pacient parsejarLiniaPacient(String linia, int numLinia) throws FormatFitxerException {
        String[] camps = linia.split(SEPARADOR);
        if (camps.length < 6) {
            throw new FormatFitxerException("Línia " + numLinia + ": nombre insuficient de camps (" + linia + ").");
        }

        String tipus = camps[0].trim().toUpperCase();
        String codi = camps[1].trim();
        String nom = camps[2].trim();

        int edat;
        try {
            edat = Integer.parseInt(camps[3].trim());
        } catch (NumberFormatException e) {
            throw new FormatFitxerException("Línia " + numLinia + ": l'edat '" + camps[3] + "' no és un enter vàlid.");
        }

        boolean teAlergia = parsejarBoolea(camps[4].trim(), numLinia);

        switch (tipus) {
            case "CARDIOLOGIA":
                try {
                    int minuts = Integer.parseInt(camps[5].trim());
                    return new PacientCardiologia(codi, nom, edat, teAlergia, minuts);
                } catch (NumberFormatException e) {
                    throw new FormatFitxerException("Línia " + numLinia + ": minuts de símptomes no vàlids.");
                }

            case "TRAUMATOLOGIA":
                String zonaLesio = camps[5].trim();
                return new PacientTraumatologia(codi, nom, edat, teAlergia, zonaLesio);

            case "GINECOLOGIA":
                if (camps.length < 7) {
                    throw new FormatFitxerException("Línia " + numLinia + ": falten camps per a Ginecologia.");
                }
                boolean primerFill = parsejarBoolea(camps[5].trim(), numLinia);
                boolean diabetis = parsejarBoolea(camps[6].trim(), numLinia);
                return new PacientGinecologia(codi, nom, edat, teAlergia, primerFill, diabetis);

            case "ALTRES":
                String explicacio = camps[5].trim();
                return new PacientAltres(codi, nom, edat, teAlergia, explicacio);

            default:
                throw new FormatFitxerException("Línia " + numLinia + ": especialitat desconeguda '" + camps[0] + "'.");
        }
    }

    /**
     * Converteix una cadena de text ({@code true/false}, {@code si/no}, {@code s/n}) en un valor booleà.
     *
     * @param valor Cadena de text a interpretar.
     * @param numLinia Número de línia dins del fitxer.
     * @return Valor booleà corresponent.
     * @throws FormatFitxerException Si el text no representa un valor booleà reconegut.
     */
    private static boolean parsejarBoolea(String valor, int numLinia) throws FormatFitxerException {
        String v = valor.toLowerCase();
        if (v.equals("true") || v.equals("si") || v.equals("sí") || v.equals("s") || v.equals("1")) {
            return true;
        }
        if (v.equals("false") || v.equals("no") || v.equals("n") || v.equals("0")) {
            return false;
        }
        throw new FormatFitxerException("Línia " + numLinia + ": valor booleà no vàlid " + valor + "'.");
    }
}
