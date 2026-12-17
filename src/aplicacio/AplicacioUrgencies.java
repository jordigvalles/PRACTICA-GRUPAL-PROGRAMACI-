package aplicacio;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
import paquets.Pacient;
import paquets.PacientAltres;
import paquets.PacientCardiologia;
import paquets.PacientGinecologia;
import paquets.PacientTraumatologia;
import paquets.LlistaPacients;

/**
 * Classe principal de l'aplicació de gestió de la sala d'espera d'urgències.
 * S'encarrega exclusivament de la interacció amb l'usuari (entrada per teclat i sortida per pantalla)
 * i delega tota la lògica de dades a {@link LlistaPacients} i a la jerarquia de {@link Pacient}.
 */
public class AplicacioUrgencies {

    /**
     * Punt d'entrada de l'aplicació. Mostra el menú principal i gestiona les opcions escollides.
     *
     * @param args Arguments de la línia de comandes (no utilitzats).
     */
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        LlistaPacients salaEspera = new LlistaPacients();
        int opcio;

        do {
            mostrarMenu();
            System.out.print("Escull una opció: ");
            opcio = llegirEnter(teclat);

            switch (opcio) {
                case 1:
                    afegirNouPacient(teclat, salaEspera);
                    break;
                case 2:
                    assignarGrauUrgencia(teclat, salaEspera);
                    break;
                case 3:
                    incrementarGrauUrgenciaTots(teclat, salaEspera);
                    break;
                case 4:
                    treurePacientMesUrgent(salaEspera);
                    break;
                case 5:
                    gestionarFitxerSerialitzat(teclat, salaEspera);
                    break;
                case 6:
                    carregarFitxerText(teclat, salaEspera);
                    break;
                case 7:
                    mostrarTotsElsPacients(salaEspera);
                    break;
                case 8:
                    menuConsultes(teclat, salaEspera);
                    break;
                case 0:
                    System.out.println("Sortint de l'aplicació de gestió d'urgències...");
                    break;
                default:
                    System.out.println("Opció no vàlida. Torna-ho a intentar.");
                    break;
            }
            System.out.println();
        } while (opcio != 0);

        teclat.close();
    }

    /**
     * Mostra per pantalla el menú d'opcions de l'aplicació d'urgències.
     */
    private static void mostrarMenu() {
        System.out.println("======================================================");
        System.out.println("       GESTIÓ DE LA SALA D'ESPERA D'URGÈNCIES");
        System.out.println("======================================================");
        System.out.println("1. Afegir un nou pacient a la sala d'espera");
        System.out.println("2. Assignar grau d'urgència a un pacient (cribratge)");
        System.out.println("3. Incrementar el grau d'urgència a tots els pacients");
        System.out.println("4. Treure el pacient més urgent de la llista d'espera");
        System.out.println("5. Guardar / carregar pacients (fitxer serialitzat)");
        System.out.println("6. Carregar pacients des d'un fitxer de text");
        System.out.println("7. Mostrar totes les dades de tots els pacients");
        System.out.println("8. Consultes");
        System.out.println("0. Sortir del programa");
        System.out.println("======================================================");
    }

    /**
     * Funcionalitat 1: Recull per teclat les dades d'un nou pacient que arriba al mostrador
     * i l'afegeix a la sala d'espera si hi ha capacitat disponible.
     *
     * @param teclat Objecte {@code Scanner} per llegir l'entrada de l'usuari.
     * @param salaEspera Llista de pacients que representa la sala d'espera d'urgències.
     */
    private static void afegirNouPacient(Scanner teclat, LlistaPacients salaEspera) {
        System.out.println("\n--- ALTA DE NOU PACIENT ---");

        if (salaEspera.esPlena()) {
            System.out.println("Error: La sala d'espera és plena (màxim " + salaEspera.getCapacitat() + " pacients).");
            return;
        }

        System.out.print("Codi identificador del pacient: ");
        String codi = teclat.nextLine().trim();

        if (salaEspera.existeixPacient(codi)) {
            System.out.println("Error: Ja existeix un pacient a la sala amb el codi '" + codi + "'.");
            return;
        }

        System.out.print("Nom del pacient: ");
        String nom = teclat.nextLine().trim();

        System.out.print("Edat del pacient: ");
        int edat = llegirEnter(teclat);

        boolean teAlergia = llegirBoolea(teclat, "Té al·lèrgia a algun medicament? (s/n): ");

        System.out.println("Selecciona la categoria del pacient:");
        System.out.println("  1. Cardiologia");
        System.out.println("  2. Traumatologia");
        System.out.println("  3. Ginecologia");
        System.out.println("  4. Altres");
        System.out.print("Categoria (1-4): ");
        int tipus = llegirEnter(teclat);

        Pacient nouPacient = null;

        switch (tipus) {
            case 1:
                System.out.print("Minuts des de l'inici dels símptomes: ");
                int minuts = llegirEnter(teclat);
                nouPacient = new PacientCardiologia(codi, nom, edat, teAlergia, minuts);
                break;
            case 2:
                System.out.print("Zona del cos on té la lesió: ");
                String zonaLesio = teclat.nextLine().trim();
                nouPacient = new PacientTraumatologia(codi, nom, edat, teAlergia, zonaLesio);
                break;
            case 3:
                boolean primerFill = llegirBoolea(teclat, "És el primer fill? (s/n): ");
                boolean diabetis = llegirBoolea(teclat, "Té diabetis gestacional? (s/n): ");
                nouPacient = new PacientGinecologia(codi, nom, edat, teAlergia, primerFill, diabetis);
                break;
            case 4:
                System.out.print("Breu explicació del motiu de consulta: ");
                String explicacio = teclat.nextLine().trim();
                nouPacient = new PacientAltres(codi, nom, edat, teAlergia, explicacio);
                break;
            default:
                System.out.println("Categoria no vàlida. No s'ha pogut registrar el pacient.");
                return;
        }

        boolean afegit = salaEspera.afegirPacient(nouPacient);
        if (afegit) {
            System.out.println("Pacient registrat correctament a la sala d'espera ("
                    + salaEspera.getNumPacients() + "/" + salaEspera.getCapacitat() + ").");
        } else {
            System.out.println("No s'ha pogut afegir el pacient a la sala d'espera.");
        }
    }

    /**
     * Funcionalitat 2: Demana el codi identificador d'un pacient present a la sala d'espera,
     * calcula el seu grau d'urgència segons la seva edat i especialitat, i li assigna.
     *
     * @param teclat Objecte {@code Scanner} per llegir l'entrada de l'usuari.
     * @param salaEspera Llista de pacients que representa la sala d'espera d'urgències.
     */
    private static void assignarGrauUrgencia(Scanner teclat, LlistaPacients salaEspera) {
        System.out.println("\n--- ASSIGNAR GRAU D'URGÈNCIA (CRIBRATGE) ---");

        if (salaEspera.esBuida()) {
            System.out.println("La sala d'espera és buida. No hi ha pacients per cribrar.");
            return;
        }

        System.out.print("Introdueix el codi identificador del pacient: ");
        String codi = teclat.nextLine().trim();

        double grauAssignat = salaEspera.assignarGrauUrgencia(codi);

        if (grauAssignat == Pacient.GRAU_NO_ASSIGNAT) {
            System.out.println("No s'ha trobat cap pacient a la sala amb el codi '" + codi + "'.");
        } else {
            Pacient p = salaEspera.cercarPacient(codi);
            System.out.printf(Locale.US, "Grau d'urgència assignat correctament al pacient %s (%s): %.2f%n",
                    p.getNom(), p.getCodi(), grauAssignat);
        }
    }

    // 3. AÑADIR ESTOS MÉTODOS EN AplicacioUrgencies.java:

    /**
     * Funcionalitat 3: Demana un increment de punts i l'aplica a tots els pacients cribrats.
     */
    private static void incrementarGrauUrgenciaTots(Scanner teclat, LlistaPacients salaEspera) {
        System.out.println("\n--- INCREMENTAR GRAU D'URGÈNCIA A TOTS ELS PACIENTS ---");

        if (salaEspera.esBuida()) {
            System.out.println("La sala d'espera és buida.");
            return;
        }

        System.out.print("Introdueix els punts d'urgència a incrementar: ");
        double punts = llegirReal(teclat);

        if (punts <= 0) {
            System.out.println("Error: L'increment ha de ser un valor positiu.");
            return;
        }

        salaEspera.incrementarGrauUrgenciaTots(punts);
        System.out.printf(Locale.US,
                "S'ha incrementat en %.2f punts el grau d'urgència dels pacients cribrats.%n", punts);
    }

    /**
     * Funcionalitat 4: Extreu i mostra el pacient cribrat amb més urgència de la sala d'espera.
     */
    private static void treurePacientMesUrgent(LlistaPacients salaEspera) {
        System.out.println("\n--- ATENDRE PACIENT MÉS URGENT ---");

        if (salaEspera.esBuida()) {
            System.out.println("La sala d'espera és buida.");
            return;
        }

        Pacient ates = salaEspera.treurePacientMesUrgent();

        if (ates == null) {
            System.out.println("No hi ha cap pacient amb grau d'urgència assignat (pendent de cribratge).");
        } else {
            System.out.println("Pacient cridat a consulta:");
            System.out.println("  " + ates.toString());
        }
    }

    /**
     * Funcionalitat 5: Submenú per guardar o carregar la llista de pacients en format serialitzat.
     */
    private static void gestionarFitxerSerialitzat(Scanner teclat, LlistaPacients salaEspera) {
        System.out.println("\n--- FITXER SERIALITZAT ---");
        System.out.println("1. Guardar pacients al fitxer");
        System.out.println("2. Carregar pacients des del fitxer");
        System.out.print("Escull una opció (1-2): ");
        int subOpcio = llegirEnter(teclat);

        System.out.print("Nom del fitxer (ex. urgencies.dat): ");
        String nomFitxer = teclat.nextLine().trim();

        try {
            if (subOpcio == 1) {
                salaEspera.guardarFitxerSerialitzat(nomFitxer);
                System.out.println("Pacients guardats correctament a '" + nomFitxer + "'.");
            } else if (subOpcio == 2) {
                salaEspera.carregarFitxerSerialitzat(nomFitxer);
                System.out.println("Pacients carregats correctament des de '" + nomFitxer
                        + "' (" + salaEspera.getNumPacients() + " pacients).");
            } else {
                System.out.println("Opció no vàlida.");
            }
        } catch (IOException e) {
            System.out.println("Error d'entrada/sortida amb el fitxer: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error: Format de dades incompatible al fitxer.");
        }
    }

    /**
     * Funcionalitat 6: Carrega nous pacients a la sala d'espera des d'un fitxer de text.
     */
    private static void carregarFitxerText(Scanner teclat, LlistaPacients salaEspera) {
        System.out.println("\n--- CARREGAR PACIENTS DES DE FITXER DE TEXT ---");
        System.out.print("Nom del fitxer de text (ex. pacients.txt): ");
        String nomFitxer = teclat.nextLine().trim();

        try {
            int afegits = salaEspera.carregarDesDeFitxerText(nomFitxer);
            System.out.println("S'han carregat " + afegits + " pacients nous a la sala d'espera.");
        } catch (IOException e) {
            System.out.println("Error en llegir el fitxer de text: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de format numèric dins del fitxer de text: " + e.getMessage());
        }
    }

    /**
     * Funcionalitat 8: Mostra el submenú de consultes estadístiques sobre la sala d'espera.
     */
    private static void menuConsultes(Scanner teclat, LlistaPacients salaEspera) {
        System.out.println("\n--- CONSULTES DE LA SALA D'ESPERA ---");
        System.out.println("1. Nombre de pacients amb al·lèrgia a algun medicament");
        System.out.println("2. Nombre de pacients de ginecologia amb diabetis gestacional");
        System.out.print("Escull una consulta (1-2): ");
        int opcioConsulta = llegirEnter(teclat);

        switch (opcioConsulta) {
            case 1:
                int ambAlergies = salaEspera.comptarPacientsAmbAlergies();
                System.out.println("Total de pacients amb al·lèrgies: " + ambAlergies);
                break;
            case 2:
                int ambDiabetis = salaEspera.comptarDonesDiabetisGestacional();
                System.out.println("Total de pacients de ginecologia amb diabetis gestacional: " + ambDiabetis);
                break;
            default:
                System.out.println("Opció de consulta no vàlida.");
                break;
        }
    }

    /**
     * Llegeix un nombre real des del teclat acceptant tant punt com coma decimal.
     */
    private static double llegirReal(Scanner teclat) {
        String linia = teclat.nextLine().trim().replace(',', '.');
        return Double.parseDouble(linia);
    }

    /**
     
        FUNCIONALITAT 7
        * Mostra per pantalla la informació de tots els pacients que hi ha actualment a la sala d'espera.
     *
     * @param salaEspera Llista de pacients que representa la sala d'espera d'urgències.
     */
    private static void mostrarTotsElsPacients(LlistaPacients salaEspera) {
        System.out.println("\n--- PACIENTS A LA SALA D'ESPERA ("
                + salaEspera.getNumPacients() + "/" + salaEspera.getCapacitat() + ") ---");

        if (salaEspera.esBuida()) {
            System.out.println("Actualment no hi ha cap pacient a la sala d'espera.");
            return;
        }

        for (int i = 0; i < salaEspera.getNumPacients(); i++) {
            Pacient p = salaEspera.getPacient(i);
            System.out.println((i + 1) + ". " + p.toString());
        }
    }

    /**
     * Llegeix un nombre enter des del teclat consumint el salt de línia complet.
     *
     * @param teclat Objecte {@code Scanner} d'on es llegeix el valor.
     * @return Nombre enter introduït per l'usuari.
     */
    private static int llegirEnter(Scanner teclat) {
        String linia = teclat.nextLine().trim();
        return Integer.parseInt(linia);
    }

    /**
     * Llegeix una resposta afirmativa ('s' / 'si' / 'sí') o negativa ('n' / 'no') per teclat.
     *
     * @param teclat Objecte {@code Scanner} d'on es llegeix la resposta.
     * @param missatge Text informatiu que es mostra a l'usuari abans de llegir.
     * @return {@code true} si la resposta comença per 's', {@code false} en cas contrari.
     */
    private static boolean llegirBoolea(Scanner teclat, String missatge) {
        System.out.print(missatge);
        String resposta = teclat.nextLine().trim().toLowerCase();
        return resposta.startsWith("s");
    }
}