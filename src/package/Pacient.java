package model;

import java.util.Locale;

/*
 Classe abstracta que representa un pacient general de la sala d'espera d'urgències.
 Conté les dades comunes a tots els pacients i defineix l'estructura base per al càlcul del grau d'urgència en el moment del cribratge.*/
public abstract class Pacient {

    /* Valor sentinella que indica que el pacient encara no ha passat pel cribratge. */
    public static final double GRAU_NO_ASSIGNAT = -1.0;

    /* Valor mínim permès per al grau d'urgència. */
    public static final double GRAU_MINIM = 0.0;

    /* Valor màxim permès per al grau d'urgència. */
    public static final double GRAU_MAXIM = 5.0;

    private String codi;
    private String nom;
    private int edat;
    private boolean teAlergia;
    private double grauUrgencia;

    /**
     Constructor principal d'un pacient quan arriba al mostrador d'urgències.
     El grau d'urgència s'inicialitza com a no assignat fins al cribratge.*/
    public Pacient(String codi, String nom, int edat, boolean teAlergia) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.teAlergia = teAlergia;
        this.grauUrgencia = GRAU_NO_ASSIGNAT;
    }

    /*Obté el codi identificador del pacient.*/
    public String getCodi() {
        return codi;
    }

    /*Modifica el codi identificador del pacient.*/
    public void setCodi(String codi) {
        this.codi = codi;
    }

    /*Obté el nom del pacient.*/
    public String getNom() {
        return nom;
    }

    /*Modifica el nom del pacient. */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /*Obté l'edat del pacient.*/
    public int getEdat() {
        return edat;
    }

    /*Modifica l'edat del pacient.*/
    public void setEdat(int edat) {
        this.edat = edat;
    }

    /*Indica si el pacient presenta alergia a algun medicament.*/
    public boolean isTeAlergia() {
        return teAlergia;
    }

    /*Modifica l'estat d'alergia a medicaments del pacient.*/
    public void setTeAlergia(boolean teAlergia) {
        this.teAlergia = teAlergia;
    }

    /*Obté el grau d'urgència actual del pacient. */
    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    /*Estableix directament un grau d'urgència acotat al rang 0-5 FORAAA*/
    public void setGrauUrgencia(double grauUrgencia) {
        if (grauUrgencia < GRAU_MINIM) {
            this.grauUrgencia = GRAU_MINIM;
        } else if (grauUrgencia > GRAU_MAXIM) {
            this.grauUrgencia = GRAU_MAXIM;
        } else {
            this.grauUrgencia = grauUrgencia;
        }
    }

    /*Comprova si el pacient ja té un grau d'urgència assignat pel personal de cribratge.*/
    public boolean teGrauAssignat() {
        return this.grauUrgencia >= GRAU_MINIM;
    }

    /* FORAAA Calcula el grau d'urgència base comú a tots els pacients en funció de l'edat (edat / 20.0).*/
    protected double calcularGrauBase() {
        return this.edat / 20.0;
    }

    /*Calcula el grau d'urgència específic segons la tipologia del pacient. Cada subclasse implementa els seus propis increments sobre el grau base. */
   // public abstract double calcularGrauUrgencia();

    /* FORAAA Calcula i assigna definitivament el grau d'urgència del pacient en el moment del cribratge.*/
    public double assignarGrauUrgencia() {
        double grauCalculat = calcularGrauUrgencia();
        setGrauUrgencia(grauCalculat);
        return this.grauUrgencia;
    }

     public double calcularGrauUrgencia() {
        grauUrgencia = this.edat / 20.0;
        return Math.min(GRAU_MAXIM, Math.max(GRAU_MINIM, grau));
    }

    /*Incrementa el grau d'urgència actual del pacient en una quantitat determinada, sense superar el màxim permès de 5.0 (per a la funcionalitat 3).*/
    public void incrementarGrauUrgencia(double increment) {
        if (teGrauAssignat() && increment > 0) {
            setGrauUrgencia(this.grauUrgencia + increment);
        }
    }

    /*Retorna una representació textual amb les dades bàsiques del pacient.*/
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