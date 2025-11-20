package Exercice8;

public class Main {
    public static void main(String[] args) {

        Playlist p = new Playlist("Vibes");

        p.addTrack("ultraviolence");
        p.addTrack("dark paradise");
        p.addTrack("cherry");

        System.out.println("Nombre de morceaux est : " + p.size());
        System.out.println("Playlist : " + p.getTracks());
        
    }
}

    

