package modifie;

public class Ordinateur {
    private String processeur = "";
    private String memoire = "";
    private String stockage = "";

    public void setProcesseur(String processeur) {
        this.processeur = processeur;
    }

    public void setMemoire(String memoire) {
        this.memoire = memoire;
    }

    public void setStockage(String stockage) {
        this.stockage = stockage;
    }

    public void print() {
        System.out.println("Processeur = " + this.processeur);
        System.out.println("Memoire    = " + this.memoire);
        System.out.println("Stockage   = " + this.stockage);
    }
}