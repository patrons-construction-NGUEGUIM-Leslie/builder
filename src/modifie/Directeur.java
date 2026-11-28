package modifie;

public class Directeur {
    public Ordinateur construireBureautique() {
        MonteurOrdinateur monteur = new MonteurBureautique();
        return monteur.getOrdinateur();
    }

    public Ordinateur construireGaming() {
        MonteurOrdinateur monteur = new MonteurGaming();
        return monteur.getOrdinateur();
    }

    public Ordinateur construireServeur() {
        MonteurOrdinateur monteur = new MonteurServeur();
        return monteur.getOrdinateur();
    }
}