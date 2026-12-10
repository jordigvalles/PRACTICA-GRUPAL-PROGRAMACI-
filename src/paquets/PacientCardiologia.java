package paquets;

/**
 * Representa un pacient de l'especialitat de Cardiologia.
 * Emmagatzema els minuts transcorreguts des de l'inici dels símptomes.
 */
public class PacientCardiologia extends Pacient {

    private static final int INTERVAL_MINUTS = 5;
    private static final double BONUS_PER_INTERVAL = 0.1;

    private int minutsSimptomes;

    /**
     * Constructor d'un pacient de cardiologia.
     *
     * @param codi Codi identificador únic del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient en anys.
     * @param teAlergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param minutsSimptomes Minuts transcorreguts des de l'inici dels símptomes.
     */
    public PacientCardiologia(String codi, String nom, int edat, boolean teAlergia, int minutsSimptomes) {
        super(codi, nom, edat, teAlergia);
        this.minutsSimptomes = minutsSimptomes;
    }

    /**
     * Obté els minuts transcorreguts des de l'inici dels símptomes.
     *
     * @return Minuts des de l'inici dels símptomes.
     */
    public int getMinutsSimptomes() {
        return minutsSimptomes;
    }

    /**
     * Modifica els minuts transcorreguts des de l'inici dels símptomes.
     *
     * @param minutsSimptomes Nou valor en minuts.
     */
    public void setMinutsSimptomes(int minutsSimptomes) {
        this.minutsSimptomes = minutsSimptomes;
    }

    /**
     * Calcula i assigna el grau d'urgència sumant al grau base {@code 0.1} punts per cada
     * bloc complet de 5 minuts des de l'inici dels símptomes, acotat al rang {@code [0.0 .. 5.0]}.
     *
     * @return Grau d'urgència calculat i assignat al pacient de cardiologia.
     */
    @Override
    public double calcularGrauUrgencia() {
        super.calcularGrauUrgencia();
        int blocsDeCincMinuts = Math.max(0, minutsSimptomes) / INTERVAL_MINUTS;
        grauUrgencia = grauUrgencia + (blocsDeCincMinuts * BONUS_PER_INTERVAL);
        grauUrgencia = Math.min(GRAU_MAXIM, Math.max(GRAU_MINIM, grauUrgencia));
        return grauUrgencia;
    }

    /**
     * Crea i retorna una còpia del pacient de cardiologia.
     *
     * @return Nova instància de {@code PacientCardiologia} amb les mateixes dades.
     */
    @Override
    public Pacient copia() {
        PacientCardiologia copia = new PacientCardiologia(
                getCodi(), getNom(), getEdat(), isTeAlergia(), minutsSimptomes);
        copia.grauUrgencia = this.grauUrgencia;
        return copia;
    }

    /**
     * Retorna una representació textual completa del pacient de cardiologia.
     *
     * @return Cadena de text amb totes les dades del pacient de cardiologia.
     */
    @Override
    public String toString() {
        return "[Cardiologia] " + super.toString()
                + " | Minuts símptomes: " + minutsSimptomes;
    }
}