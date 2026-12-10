package model;

/* Representa un pacient de l'especialitat de Traumatologia. Emmagatzema la zona del cos on presenta la lesió.*/
public class PacientTraumatologia extends Pacient {

    private String zonaLesio;

    /*Constructor d'un pacient de traumatologia.*/
    public PacientTraumatologia(String codi, String nom, int edat, boolean teAlergia, String zonaLesio) {
        super(codi, nom, edat, teAlergia);
        this.zonaLesio = zonaLesio;
    }

    /* Obte la zona del cos lesionada.*/
    public String getZonaLesio() {
        return zonaLesio;
    }

    /* Modifica la zona del cos lesionada.*/
    public void setZonaLesio(String zonaLesio) {
        this.zonaLesio = zonaLesio;
    }

    /* Calcula el grau d'urgència d'un pacient de traumatologia 0-5 */
    @Override
   

    /* Retorna una representació textual completa del pacient de traumatologia. */
    @Override
    public String toString() {
        return "[Traumatologia] " + super.toString()
                + " | Zona lesió: " + zonaLesio;
    }
}