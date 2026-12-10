package excepcions;

/**
 * Excepció pròpia que es llança quan s'intenta registrar un pacient amb un codi
 * identificador que ja existeix actualment a la sala d'espera d'urgències.
 */
public class PacientDuplicatException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor que indica el codi duplicat que ha provocat l'error.
     *
     * @param codi Codi identificador duplicat.
     */
    public PacientDuplicatException(String codi) {
        super("Ja existeix un pacient registrat a la sala d'espera amb el codi: " + codi);
    }
}
