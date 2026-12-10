package excepcions;

/**
 * Excepció pròpia que es llança quan s'intenta afegir un nou pacient a la sala
 * d'espera d'urgències i aquesta ja ha assolit la seva capacitat màxima.
 */
public class SalaPlenaException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor per defecte amb un missatge descriptiu estàndard.
     */
    public SalaPlenaException() {
        super("La sala d'espera d'urgències és plena. No es poden admetre més pacients.");
    }

    /**
     * Constructor que permet especificar un missatge d'error personalitzat.
     *
     * @param missatge Descripció detallada de l'error.
     */
    public SalaPlenaException(String missatge) {
        super(missatge);
    }
}
