public abstract class Canard {
    private ComportementCancan comportementCancan;
    private ComportementVol comportementVol;

    public Canard(){}

    public abstract void Afficher();

    public abstract String getType();

    public void Nager(){
        System.out.println(this.getType()+": Ce canard nage");
    }

    public void effectuerVol(){
       comportementVol.Voler(this.getType());
    }

    public void effectuerCanan(){
        comportementCancan.Cancaner(this.getType());
    }

    public void setComportementCancan(ComportementCancan comportementCancan){
        this.comportementCancan=comportementCancan;
    }

    public void setComportementVol(ComportementVol comportementVol){
        this.comportementVol=comportementVol;
    }
}
