package paquets;

/**
 * Representa un pacient de la categoria Altres (no inclòs a cardiologia, traumatologia ni ginecologia).
 * Guarda una breu explicació del motiu de consulta proporcionada pel pacient. No afegeix punts extra al grau base.
 */
public class PacientAltres extends Pacient {

    private String explicacio;

    /**
     * Constructor d'un pacient de la categoria Altres.
     *
     * @param codi Codi identificador únic del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient en anys.
     * @param teAlergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param explicacio Breu explicació del motiu de consulta.
     */
    public PacientAltres(String codi, String nom, int edat, boolean teAlergia, String explicacio) {
        super(codi, nom, edat, teAlergia);
        this.explicacio = explicacio;
    }

    /**
     * Obté l'explicació del motiu de consulta.
     *
     * @return Explicació proporcionada pel pacient.
     */
    public String getExplicacio() {
        return explicacio;
    }

    /**
     * Modifica l'explicació del motiu de consulta.
     *
     * @param explicacio Nova explicació del motiu de consulta.
     */
    public void setExplicacio(String explicacio) {
        this.explicacio = explicacio;
    }

    /**
     * Crea i retorna una còpia del pacient d'altres especialitats.
     *
     * @return Nova instància de {@code PacientAltres} amb les mateixes dades.
     */
    @Override
    public Pacient copia() {
        PacientAltres copia = new PacientAltres(
                getCodi(), getNom(), getEdat(), isTeAlergia(), explicacio);
        copia.grauUrgencia = this.grauUrgencia;
        return copia;
    }

    /**
     * Retorna una representació textual completa del pacient d'altres especialitats.
     *
     * @return Cadena de text amb totes les dades del pacient.
     */
    @Override
    public String toString() {
        return "[Altres] " + super.toString()
                + " | Explicació: " + explicacio;
    }
}