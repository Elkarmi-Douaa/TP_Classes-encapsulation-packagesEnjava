package Exercice4;

public class point {
    private int x, y;

    public point() {
        this(0,0); 
    }

    public point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
  
