
public class Main {
    public static void main(String[] args) {

        // Crear un array de 10 enteros generados aleatoriamente entre 1 y 100 y mostrar los
        //elementos por pantalla.
        
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            numeros[i] = (int) (Math.random() * 100) + 1;
        }

        for (int i = 0; i < 10; i++) {
            System.out.println("Posición " + i + " → " + numeros[i]);
        }
    }
}
