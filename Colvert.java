public class Colvert extends Canard {
    public Colvert() {
        setComportementVol(new VolerAvecDesAiles());
        setComportementCancan(new Cancan());
    }

    @Override
    public void Afficher() {
        System.out.println("Je suis un Colvert");
    }

    @Override
    public String getType() {
        return "Colvert";
    }
}
