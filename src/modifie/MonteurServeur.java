package modifie;

public class MonteurServeur extends MonteurOrdinateur {
    public void monterProcesseur() {
        ordinateur.setProcesseur("Intel Xeon");
    }

    public void monterMemoire() {
        ordinateur.setMemoire("64 Go");
    }

    public void monterStockage() {
        ordinateur.setStockage("SSD 2 To RAID");
    }
}