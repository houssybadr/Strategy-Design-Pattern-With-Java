public class CanardPlastique extends Canard {
    public CanardPlastique() {
        setComportementVol(new NePasVoler());
        setComportementCancan(new Coincoin());
    }

    @Override
    public void Afficher() {
        System.out.println("Je suis un Canard en Plastique");
    }

    @Override
    public String getType() {
        return "CanardPlastique";
    }
}
