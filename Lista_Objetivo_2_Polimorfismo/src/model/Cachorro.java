package model;

public class Cachorro extends Animal{


    public Cachorro() {
    }

    public Cachorro(double x, double y) {
        super(x, y);
    }

    @Override
    public void desenha() {
        System.out.print("\nCACHORRO");
    }

    @Override
    public String toString() {
        return "\nCachorro{" +
                "X=" + X +
                ", Y=" + Y +
                '}';
    }

}
