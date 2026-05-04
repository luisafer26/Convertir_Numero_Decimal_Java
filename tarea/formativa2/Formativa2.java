/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package formativa2;

import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author SANTIAGO MOLINA, LUISA PEÑA, FERNEY POLO
 */
public class Formativa2 {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Ingrese un numero decimal: ");
        n = sc.nextInt();

        // Caso especial
        if (n == 0) {
            System.out.println("Numero en binario: 0");
        } else {

            Stack<Integer> pila = new Stack<>();

            // Guardar residuos en la pila
            while (n > 0) {
                int residuo = n % 2;
                pila.push(residuo);
                n = n / 2;
            }

            // Mostrar resultado
            System.out.print("Numero en binario: ");

            while (!pila.isEmpty()) {
                System.out.print(pila.pop());
            }

            System.out.println();
        }

        sc.close();
    }
}
    
