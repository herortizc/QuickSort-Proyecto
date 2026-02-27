import java.util.Random;

public class QuickSort {

    public static void quickSort(int[] arr, int inicio, int fin) {

        if (inicio < fin) {

            int pivoteIndex = particion(arr, inicio, fin);

            quickSort(arr, inicio, pivoteIndex - 1);
            quickSort(arr, pivoteIndex + 1, fin);
        }
    }

    public static int particion(int[] arr, int inicio, int fin) {

        int pivote = arr[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (arr[j] <= pivote) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;

        return i + 1;
    }

    public static int[] generarArreglo(int size) {

        Random r = new Random();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = r.nextInt(100000);
        }

        return arr;
    }

    public static void main(String[] args) {

        int[] tamanios = {100, 1000, 5000, 10000, 20000};

        for (int size : tamanios) {

            int[] arreglo = generarArreglo(size);

            long inicio = System.nanoTime();

            quickSort(arreglo, 0, arreglo.length - 1);

            long fin = System.nanoTime();

            long tiempo = fin - inicio;

            System.out.println("Tamaño: " + size +
                    " | Tiempo: " + tiempo + " ns");
        }
    }
}