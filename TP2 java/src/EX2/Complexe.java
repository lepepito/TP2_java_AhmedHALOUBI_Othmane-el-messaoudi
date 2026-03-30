package EX2;

public class Complexe {
    private double pReel;
    private double pImag;

    public Complexe(){
        this.pReel=0;
        this.pImag=0;
    }
    public Complexe(double pReel, double pImag){
        this.pReel=pReel;
        this.pImag=pImag;
    }

    public double getpReel(){
        return pReel;
    }
    public double getpImag(){
        return pImag;
    }

    public void setpReel(double pReel){
        this.pReel=pReel;
    }
    public void setpImag(double pImag){
        this.pImag = pImag;
    }
    public Complexe Plus(Complexe nbr){
        double a = this.pReel+nbr.pReel;
        double b = this.pImag+nbr.pImag;
        return new Complexe(a,b);
    }

    public Complexe Moins(Complexe nbr){
        double a = this.pReel-nbr.pReel;
        double b = this.pImag-nbr.pImag;
        return new Complexe(a,b);
    }

    public void Afficher(){
        System.out.println(this.pReel + " + " + this.pImag + "i");
    }


}
