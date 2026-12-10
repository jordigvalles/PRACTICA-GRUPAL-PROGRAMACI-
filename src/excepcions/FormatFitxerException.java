package excepcions;

/**
 * Excepció pròpia que es llança quan una línia d'un fitxer de text de pacients
 * no respecta el format esperat o conté valors incoherents.
 */
public class FormatFitxerException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor amb missatge descriptiu de l'error de format.
     *
     * @param missatge Descripció de l'error detectat al fitxer.
     */
    public FormatFitxerException(String missatge) {
        super(missatge);
    }
}
