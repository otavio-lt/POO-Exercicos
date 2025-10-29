package model;

public abstract class Animal {

    protected double X;
    protected double Y;

    public Animal() {
    }

    public Animal(double x, double y) {
        this.X = x;
        this.Y = y;
    }

    public void mover(double X, double Y){
        this.X = X;
        this.Y = Y;
    }

    public abstract void desenha();

}
