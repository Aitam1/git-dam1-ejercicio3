import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        int suma = 0;

        for (int i = 0; i < 10; i++) {
            numeros[i] = (int) (Math.random() * 100) + 1;
        }

        // Ordenar de MAYOR a MENOR
        for (int i = 0; i < 10; i++) {
            for (int j = i + 1; j < 10; j++) {
                if (numeros[i] < numeros[j]) {
                    int aux = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = aux;
                }
            }
        }

        // Mostrar array ordenado
        System.out.println("Array ordenado :");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
            suma += numeros[i];
        }
        System.out.println();

        // Mostrar solo pares
        System.out.println("Solo numeros pares :");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();

        // Version 4: Dos arrays, pares e impares
        int contPares = 0, contImpares = 0;
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0)
                contPares++;
            else
                contImpares++;
        }

        int[] pares = new int[contPares];
        int[] impares = new int[contImpares];
        int iPares = 0, iImpares = 0;

        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0)
                pares[iPares++] = numeros[i];
            else
                impares[iImpares++] = numeros[i];
        }

        System.out.print("Array de pares : ");
        for (int p : pares) System.out.print(p + " ");
        System.out.println();

        System.out.print("Array de impares : ");
        for (int im : impares) System.out.print(im + " ");
        System.out.println();

        // Version 5: Buscar numero indicado por el usuario
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un numero a buscar : ");
        int buscar = sc.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < 10; i++) {
            if (numeros[i] == buscar) {
                System.out.println("Numero encontrado en la posicion : " + i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("El numero no existe en el array.");
        }
    }
}