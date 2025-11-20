package Exercice1;

public class Main {
    public static void main(String[] args) {
        Rectangle recA = new Rectangle();
        Rectangle recB = new Rectangle();

        recA.width = 5;
        recA.height = 5;

        recB.width = 10;
        recB.height = 2;

        System.out.println("l'Aire de recA est : " + recA.width * recA.height);
        System.out.println("l'Aire de recB est : " + recB.width * recB.height);
    }
}
