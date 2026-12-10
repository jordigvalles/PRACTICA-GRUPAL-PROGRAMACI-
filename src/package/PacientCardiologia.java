package model;

/**
 * Representa un pacient de l'especialitat de Cardiologia.
 * Emmagatzema els minuts transcorreguts des de l'inici dels símptomes.
 *
 * @author Alumne Programació
 * @version 1.0
 */
public class PacientCardiologia extends Pacient {

    private static final int INTERVAL_MINUTS = 5;
    private static final double BONUS_PER_INTERVAL = 0.1;

    private int minutsSimptomes;

    /* Constructor d'un pacient de cardiologia.*/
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

    /*Calcula el grau d'urgència sumant al grau base 0.1 punts per cada bloc complet de 5 minuts des de l'inici dels símptomes, acotat al rang [0..5]. */
    @Override
    public void calcularGrauUrgencia() {
        super.calcularGrauUrgencia();
        int blocsDeCincMinuts = Math.max(0, minutsSimptomes) / INTERVAL_MINUTS;
        grauUrgencia = grauUrgencia + (blocsDeCincMinuts * BONUS_PER_INTERVAL);
        grauUrgencia = Math.min(GRAU_MAXIM, Math.max(GRAU_MINIM, grauUrgencia));
    }

    /*Retorna una representació textual completa del pacient de cardiologia. */
    @Override
    public String toString() {
        return "[Cardiologia] " + super.toString()
                + " | Minuts símptomes: " + minutsSimptomes;
    }
}