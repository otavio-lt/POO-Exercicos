package model;

public class Passaro extends Animal{

    private double Z;

    public Passaro() {
    }

    public Passaro(double x,double y) {
        super(x,y);
    }

    public Passaro(double x, double y, double z) {
        super(x, y);
        this.Z = z;
    }


    public void mover3D(double x, double y, double z){
        super.mover(x,y);
        this.Z = z;
    }

    @Override
    public void desenha() {
        System.out.print("\nPASSARO");
    }

    @Override
    public String toString() {
        return "\nPassaro{" +
                "Z=" + Z +
                ", X=" + X +
                ", Y=" + Y +
                '}';
    }
}
