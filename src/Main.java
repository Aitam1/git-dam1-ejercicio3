public class Main {
    public static void main(String[] args) {

        int[] numeros = new int[10];

        // Mostrar únicamente los números pares del array ordenado previamente.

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

        // Mostrar después
        System.out.println("Array ordenado :");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Mostrar SOLO los números PARES del Array ordenado
        System.out.println("Solo números pares :");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
            }
        }
    }
}
