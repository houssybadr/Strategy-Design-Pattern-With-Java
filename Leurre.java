public class Leurre extends Canard {
    public Leurre() {
        setComportementVol(new NePasVoler());
        setComportementCancan(new CanardMuet());
    }

    @Override
    public void Afficher() {
        System.out.println("Je suis un Leurre");
    }

    @Override
    public String getType() {
        return "Leurre";
    }
}
