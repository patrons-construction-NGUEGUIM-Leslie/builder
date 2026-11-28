package modifie;

public class ClientOrdinateur {
    public static void main(String[] args) {
        Directeur directeur = new Directeur();

        System.out.println("........ Ordinateur Bureautique ........");
        directeur.construireBureautique().print();

        System.out.println("........ Ordinateur Gaming ........");
        directeur.construireGaming().print();

        System.out.println("........ Ordinateur Serveur ........");
        directeur.construireServeur().print();
    }
}