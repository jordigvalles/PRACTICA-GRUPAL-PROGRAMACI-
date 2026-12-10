package model;

/*
 * Representa un pacient de la categoria Altres (no inclòs a cardiologia, traumatologia ni ginecologia).
 * Guarda una breu explicació del motiu de consulta proporcionada pel pacient.
 */
public class PacientAltres extends Pacient {

    private String explicacio;

    /*Constructor d'un pacient de la categoria Altres.*/
    public PacientAltres(String codi, String nom, int edat, boolean teAlergia, String explicacio) {
        super(codi, nom, edat, teAlergia);
        this.explicacio = explicacio;
    }

    /*Obté l'explicació del motiu de consulta.*/
    public String getExplicacio() {
        return explicacio;
    }

    /*Modifica l'explicació del motiu de consulta.*/
    public void setExplicacio(String explicacio) {
        this.explicacio = explicacio;
    }

    /**
     Calcula el grau d'urgència d'un pacient de la categoria Altres (sense punts extra sobre el grau base),
     acotat al rang [0..5].
     */
    @Override


    /*Retorna una representació textual completa del pacient d'altres especialitats.*/
    @Override
    public String toString() {
        return "[Altres] " + super.toString()
                + " | Explicació: " + explicacio;
    }
}