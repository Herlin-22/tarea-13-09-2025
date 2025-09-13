
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Herlin
 */
public class ejercicio21309 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] a = new int[4];
        int[] b = new int[4];
        int[] c = new int[4];
        int[] d = new int[4];
        int[] e = new int[4];
        int i;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese valores de vector a");
        for (i = 0; i < 4; i++) {
            a[i] = lector.nextInt();

        }
        System.out.println("Ingrese valores de vector b");
        for (i = 0; i < 4; i++) {
            b[i] = lector.nextInt();
        }
        for (i = 0; i < 4; i++) {
            c[i] = 2 * a[i];
            System.out.println("!" + c[i] + "!");
        }
        for (i = 0; i < 4; i++) {
            d[i] = 3 * b[i];
            System.out.println("!" + d[i] + "!");
        }
        for (i = 0; i < 4; i++) {
            e[i] = c[i] - d[i];
            System.out.println("!" + e[i] + "!");
        }

    }
}
