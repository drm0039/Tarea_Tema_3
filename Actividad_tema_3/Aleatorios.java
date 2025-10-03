package Actividad_tema_3;

import java.util.Random;


public class Aleatorios {
    public static void main(String[] args) {
        Random rand = new Random();

        for (int i = 0; i < 40; i++) {
            int numero = rand.nextInt(101); // 0 a 100
            System.out.print(numero + " ");
        }
        System.out.println();
    }
}
