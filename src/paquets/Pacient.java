package paquets;

import java.util.Locale;
import java.io.Serializable;

public abstract class Pacient implements Serializable {

    private static final long serialVersionUID = 1L; 

    // ... el resto de atributos y métodos de Pacient se quedan exactamente igual
    /**
     * Classe abstracta que representa un pacient general de la sala d'espera d'urgències.
    * Conté les dades comunes a tots els pacients i defineix l'estructura base per al
    * càlcul del grau d'urgència en el moment del cribratge.
    */

    /** Valor sentinella que indica que el pacient encara no ha passat pel cribratge. */
    public static final double GRAU_NO_ASSIGNAT = -1.0;

    /** Valor mínim permès per al grau d'urgència. */
    public static final double GRAU_MINIM = 0.0;

    /** Valor màxim permès per al grau d'urgència. */
    public static final double GRAU_MAXIM = 5.0;

    private String codi;
    private String nom;
    private int edat;
    private boolean teAlergia;
    protected double grauUrgencia;

    /**
     * Constructor principal d'un pacient quan arriba al mostrador d'urgències.
     * El grau d'urgència s'inicialitza com a no assignat fins al cribratge.
     *
     * @param codi Codi identificador únic del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient en anys.
     * @param teAlergia Indica si el pacient té al·lèrgia a algun medicament.
     */
    public Pacient(String codi, String nom, int edat, boolean teAlergia) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.teAlergia = teAlergia;
        this.grauUrgencia = GRAU_NO_ASSIGNAT;
    }

    /**
     * Obté el codi identificador del pacient.
     *
     * @return Codi identificador del pacient.
     */
    public String getCodi() {
        return codi;
    }

    /**
     * Modifica el codi identificador del pacient.
     *
     * @param codi Nou codi identificador.
     */
    public void setCodi(String codi) {
        this.codi = codi;
    }

    /**
     * Obté el nom del pacient.
     *
     * @return Nom del pacient.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Modifica el nom del pacient.
     *
     * @param nom Nou nom del pacient.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté l'edat del pacient.
     *
     * @return Edat del pacient en anys.
     */
    public int getEdat() {
        return edat;
    }

    /**
     * Modifica l'edat del pacient.
     *
     * @param edat Nova edat del pacient en anys.
     */
    public void setEdat(int edat) {
        this.edat = edat;
    }

    /**
     * Indica si el pacient presenta al·lèrgia a algun medicament.
     *
     * @return {@code true} si té al·lèrgia, {@code false} en cas contrari.
     */
    public boolean isTeAlergia() {
        return teAlergia;
    }

    /**
     * Modifica l'estat d'al·lèrgia a medicaments del pacient.
     *
     * @param teAlergia Nou estat d'al·lèrgia del pacient.
     */
    public void setTeAlergia(boolean teAlergia) {
        this.teAlergia = teAlergia;
    }

    /**
     * Obté el grau d'urgència actual del pacient.
     *
     * @return Grau d'urgència actual, o {@link #GRAU_NO_ASSIGNAT} si encara no s'ha cribrat.
     */
    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    /**
     * Comprova si el pacient ja té un grau d'urgència assignat pel personal de cribratge.
     *
     * @return {@code true} si el pacient ja ha estat cribrat, {@code false} en cas contrari.
     */
    public boolean teGrauAssignat() {
        return this.grauUrgencia >= GRAU_MINIM;
    }

    /**
     * Calcula i assigna el grau d'urgència base del pacient en funció de l'edat
     * ({@code edat / 20.0}), acotat al rang {@code [0.0 .. 5.0]}.
     * Les subclasses amb condicions específiques sobreescriuen aquest mètode per afegir-hi punts extra.
     *
     * @return Grau d'urgència calculat i assignat al pacient.
     */
    public double calcularGrauUrgencia() {
        grauUrgencia = Math.min(GRAU_MAXIM, Math.max(GRAU_MINIM, this.edat / 20.0));
        return grauUrgencia;
    }

    /**
     * Incrementa el grau d'urgència actual del pacient en una quantitat determinada,
     * sense superar el màxim permès de {@code 5.0}.
     *
     * @param increment Punts d'urgència a sumar al pacient.
     */
    public void incrementarGrauUrgencia(double increment) {
        if (teGrauAssignat() && increment > 0) {
            this.grauUrgencia = Math.min(GRAU_MAXIM, this.grauUrgencia + increment);
        }
    }

    /**
     * Crea i retorna una còpia exacta del pacient actual per preservar l'encapsulament
     * dins de les estructures de dades.
     *
     * @return Nova instància de {@code Pacient} amb les mateixes dades.
     */
    public abstract Pacient copia();

    /**
     * Retorna una representació textual amb les dades bàsiques del pacient.
     *
     * @return Cadena de text amb les dades comunes del pacient.
     */
    @Override
    public String toString() {
        String textGrau = teGrauAssignat()
                ? String.format(Locale.US, "%.2f", grauUrgencia)
                : "Pendent de cribratge";
        String textAlergia = teAlergia ? "Sí" : "No";

        return "Codi: " + codi
                + " | Nom: " + nom
                + " | Edat: " + edat
                + " | Al·lèrgia: " + textAlergia
                + " | Grau urgència: " + textGrau;
    }
}