package Metodos_de_ordenamiento;

public class PruebaQuickSort {
    public static void main(String[] args) {
        int[] datos = {34, 7, 23, 32, 5, 62, 18, 1, 45, 12};

        System.out.println("=== PRUEBA QUICKSORT ===");
        System.out.print("Arreglo original: ");
        QuickSort.imprimirArreglo(datos);

        QuickSort.ordenar(datos);

        System.out.print("Arreglo ordenado: ");
        QuickSort.imprimirArreglo(datos);
    }
}
