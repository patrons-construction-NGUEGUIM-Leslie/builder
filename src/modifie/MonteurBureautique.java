package modifie;

public class MonteurBureautique extends MonteurOrdinateur {
    public void monterProcesseur() {
        ordinateur.setProcesseur("Intel Core i3");
    }

    public void monterMemoire() {
        ordinateur.setMemoire("8 Go");
    }

    public void monterStockage() {
        ordinateur.setStockage("SSD 256 Go");
    }
}