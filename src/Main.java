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

        // Version 4: Media de los numeros
        double media = (double) suma / numeros.length;
        System.out.println("Media de los numeros : " + media);

        // Version 5: Numeros por encima de la media
        System.out.println("Numeros por encima de la media :");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] > media) {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
    }
}