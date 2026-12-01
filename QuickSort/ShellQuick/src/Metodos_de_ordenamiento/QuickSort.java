package Metodos_de_ordenamiento;

/**
 * Clase que implementa el algoritmo de ordenamiento QuickSort
 * utilizando la estrategia de divide y vencerás.
 */
public class QuickSort {

    /**
     * Método principal para ordenar un arreglo de enteros de forma ascendente.
     */
    public static void ordenar(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int bajo, int alto) {
        if (bajo < alto) {
            int indicePivote = particionar(arr, bajo, alto);

            // Ordenar recursivamente la sublista izquierda y derecha del pivote
            quickSort(arr, bajo, indicePivote - 1);
            quickSort(arr, indicePivote + 1, alto);
        }
    }

    private static int particionar(int[] arr, int bajo, int alto) {
        int pivote = arr[alto]; // Se toma el último elemento como pivote
        int i = bajo - 1;       // Índice del elemento más pequeño

        for (int j = bajo; j < alto; j++) {
            if (arr[j] <= pivote) {
                i++;
                intercambiar(arr, i, j);
            }
        }

        // Colocar el pivote en su posición final correcta
        intercambiar(arr, i + 1, alto);
        return i + 1;
    }

    private static void intercambiar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void imprimirArreglo(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}