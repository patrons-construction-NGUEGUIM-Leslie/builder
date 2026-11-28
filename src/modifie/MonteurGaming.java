package modifie;

public class MonteurGaming extends MonteurOrdinateur {
    public void monterProcesseur() {
        ordinateur.setProcesseur("Intel Core i7");
    }

    public void monterMemoire() {
        ordinateur.setMemoire("32 Go");
    }

    public void monterStockage() {
        ordinateur.setStockage("SSD 1 To");
    }
}