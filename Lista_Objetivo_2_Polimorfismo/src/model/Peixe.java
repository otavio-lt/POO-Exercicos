package model;

public class Peixe extends Animal{

    private double Z;

    public Peixe() {
        super();
    }

    public Peixe(double x, double y) {
        super(x, y);
    }

    public Peixe(double x, double y, double z) {
        super(x, y);
        Z = z;
    }

    public void mover3D(double X,double Y, double Z){
        super.mover(X,Y);
        this.Z = Z;
    }


    @Override
    public void desenha() {
        System.out.print("\nPEIXE");
    }


    @Override
    public String toString() {
        return "\nPeixe{" +
                "Z=" + Z +
                ", X=" + X +
                ", Y=" + Y +
                '}';
    }

}
