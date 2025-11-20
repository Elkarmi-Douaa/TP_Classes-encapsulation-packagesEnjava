package Exercice3;

public class Main {
    public static void main(String[] args) {
        User U1 = new User("Douaa_07", "douaa2007@gmail.com");
        User U2 = new User("douaaaa007", "elkarmidou@gmail.com");

        System.out.println(U1);
        System.out.println(U2);

        U2 = U1;

        System.out.println(U1 == U2);  //les deux références pointent le même objet donc l'execution donnera true 
    }
    }

