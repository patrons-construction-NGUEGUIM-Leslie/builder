package modifie;

public abstract class MonteurOrdinateur {
    protected Ordinateur ordinateur = new Ordinateur();

    public Ordinateur getOrdinateur() {
        monterProcesseur();
        monterMemoire();
        monterStockage();
        return ordinateur;
    }

    public abstract void monterProcesseur();

    public abstract void monterMemoire();

    public abstract void monterStockage();
}