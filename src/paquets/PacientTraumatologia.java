package paquets;

/**
 * Representa un pacient de l'especialitat de Traumatologia.
 * Emmagatzema la zona del cos on presenta la lesió. No afegeix punts extra al grau base.
 */
public class PacientTraumatologia extends Pacient {

    private String zonaLesio;

    /**
     * Constructor d'un pacient de traumatologia.
     *
     * @param codi Codi identificador únic del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient en anys.
     * @param teAlergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param zonaLesio Zona del cos on presenta la lesió.
     */
    public PacientTraumatologia(String codi, String nom, int edat, boolean teAlergia, String zonaLesio) {
        super(codi, nom, edat, teAlergia);
        this.zonaLesio = zonaLesio;
    }

    /**
     * Obté la zona del cos lesionada.
     *
     * @return Zona del cos on té la lesió.
     */
    public String getZonaLesio() {
        return zonaLesio;
    }

    /**
     * Modifica la zona del cos lesionada.
     *
     * @param zonaLesio Nova zona del cos lesionada.
     */
    public void setZonaLesio(String zonaLesio) {
        this.zonaLesio = zonaLesio;
    }

    /**
     * Crea i retorna una còpia del pacient de traumatologia.
     *
     * @return Nova instància de {@code PacientTraumatologia} amb les mateixes dades.
     */
    @Override
    public Pacient copia() {
        PacientTraumatologia copia = new PacientTraumatologia(
                getCodi(), getNom(), getEdat(), isTeAlergia(), zonaLesio);
        copia.grauUrgencia = this.grauUrgencia;
        return copia;
    }

    /**
     * Retorna una representació textual completa del pacient de traumatologia.
     *
     * @return Cadena de text amb totes les dades del pacient de traumatologia.
     */
    @Override
    public String toString() {
        return "[Traumatologia] " + super.toString()
                + " | Zona lesió: " + zonaLesio;
    }
}