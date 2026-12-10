package paquets;

/**
 * Representa una pacient de l'especialitat de Ginecologia (dones que estan de part).
 * Emmagatzema si és el primer fill i si presenta diabetis gestacional.
 */
public class PacientGinecologia extends Pacient {

    private static final double BONUS_PRIMER_FILL = 0.3;
    private static final double BONUS_DIABETIS_GESTACIONAL = 0.5;

    private boolean primerFill;
    private boolean diabetisGestacional;

    /**
     * Constructor d'una pacient de ginecologia.
     *
     * @param codi Codi identificador únic de la pacient.
     * @param nom Nom de la pacient.
     * @param edat Edat de la pacient en anys.
     * @param teAlergia Indica si la pacient té al·lèrgia a algun medicament.
     * @param primerFill Indica si el part correspon al primer fill.
     * @param diabetisGestacional Indica si la pacient té diabetis gestacional.
     */
    public PacientGinecologia(String codi, String nom, int edat, boolean teAlergia,
                               boolean primerFill, boolean diabetisGestacional) {
        super(codi, nom, edat, teAlergia);
        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }

    /**
     * Indica si és el primer fill de la pacient.
     *
     * @return {@code true} si és el primer fill, {@code false} en cas contrari.
     */
    public boolean isPrimerFill() {
        return primerFill;
    }

    /**
     * Modifica si és el primer fill de la pacient.
     *
     * @param primerFill Nou valor per a l'indicador de primer fill.
     */
    public void setPrimerFill(boolean primerFill) {
        this.primerFill = primerFill;
    }

    /**
     * Indica si la pacient té diabetis gestacional.
     *
     * @return {@code true} si té diabetis gestacional, {@code false} en cas contrari.
     */
    public boolean isDiabetisGestacional() {
        return diabetisGestacional;
    }

    /**
     * Modifica si la pacient té diabetis gestacional.
     *
     * @param diabetisGestacional Nou valor per a l'indicador de diabetis gestacional.
     */
    public void setDiabetisGestacional(boolean diabetisGestacional) {
        this.diabetisGestacional = diabetisGestacional;
    }

    /**
     * Calcula i assigna el grau d'urgència sumant al grau base {@code 0.3} punts si és el primer fill
     * i {@code 0.5} punts si té diabetis gestacional, acotat al rang {@code [0.0 .. 5.0]}.
     *
     * @return Grau d'urgència calculat i assignat a la pacient de ginecologia.
     */
    @Override
    public double calcularGrauUrgencia() {
        super.calcularGrauUrgencia();
        if (primerFill) {
            grauUrgencia += BONUS_PRIMER_FILL;
        }
        if (diabetisGestacional) {
            grauUrgencia += BONUS_DIABETIS_GESTACIONAL;
        }
        grauUrgencia = Math.min(GRAU_MAXIM, Math.max(GRAU_MINIM, grauUrgencia));
        return grauUrgencia;
    }

    /**
     * Crea i retorna una còpia de la pacient de ginecologia.
     *
     * @return Nova instància de {@code PacientGinecologia} amb les mateixes dades.
     */
    @Override
    public Pacient copia() {
        PacientGinecologia copia = new PacientGinecologia(
                getCodi(), getNom(), getEdat(), isTeAlergia(), primerFill, diabetisGestacional);
        copia.grauUrgencia = this.grauUrgencia;
        return copia;
    }

    /**
     * Retorna una representació textual completa de la pacient de ginecologia.
     *
     * @return Cadena de text amb totes les dades de la pacient de ginecologia.
     */
    @Override
    public String toString() {
        String textPrimerFill = primerFill ? "Sí" : "No";
        String textDiabetis = diabetisGestacional ? "Sí" : "No";
        return "[Ginecologia] " + super.toString()
                + " | Primer fill: " + textPrimerFill
                + " | Diabetis gestacional: " + textDiabetis;
    }
}