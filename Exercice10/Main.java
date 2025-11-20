package Exercice10;

public class Main {
    public static void main(String[] args) {

        System.out.println(MathUtil.clamp(5, 2, 10));  
        System.out.println(MathUtil.clamp(-3, 0, 10)); 
        System.out.println(MathUtil.clamp(25, 0, 8)); 
    }
}
