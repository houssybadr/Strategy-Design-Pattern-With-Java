public class Main {
    public static void main(String[] args) {
        Canard colvert = new Colvert();
        colvert.Afficher();
        colvert.effectuerVol();
        colvert.effectuerCanan();
        colvert.Nager();

        System.out.println("--------------------");

        Canard canardPlastique = new CanardPlastique();
        canardPlastique.Afficher();
        canardPlastique.effectuerVol();
        canardPlastique.effectuerCanan();
        canardPlastique.Nager();

        System.out.println("--------------------");

        Canard leurre = new Leurre();
        leurre.Afficher();
        leurre.effectuerVol();
        leurre.effectuerCanan();
        leurre.Nager();
    }
}
