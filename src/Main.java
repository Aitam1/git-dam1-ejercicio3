public class Main {
    public static void main(String[] args) {

        int[] numeros = new int[10];

        // Ordenar el array de mayor a menor y mostrarlo por pantalla.

        for (int i = 0; i < 10; i++) {
            numeros[i] = (int) (Math.random() * 100) + 1;
        }

        // Mostrar antes
        System.out.println("Antes:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println("\n");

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
        System.out.println("Después (ordenado):");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }
    }
}
