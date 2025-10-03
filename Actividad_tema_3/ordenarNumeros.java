package Actividad_tema_3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class ordenarNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Introduce números (Ctrl+D o Ctrl+Z para terminar):");
        while (sc.hasNextInt()) {
            numeros.add(sc.nextInt());
        }

        Collections.sort(numeros);

        System.out.println("Números ordenados:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
    }
}
