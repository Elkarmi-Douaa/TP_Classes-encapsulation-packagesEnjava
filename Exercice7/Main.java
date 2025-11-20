package Exercice7;

public class Main {
    public static void main(String[] args) {

        Email email = new Email("douaa@gmail.com");

        System.out.println("Votre email est : " + email.getValue());
        System.out.println("Affichage via toString() : " + email);

    }
}
