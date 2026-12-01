package Metodos_de_ordenamiento;

public class PruebaShellSort {
    public static void main(String[] args) {
        int[] datos = {34, 7, 23, 32, 5, 62, 18, 1, 45, 12};

        System.out.println("=== PRUEBA SHELLSORT ===");
        System.out.print("Arreglo original: ");
        ShellSort.imprimirArreglo(datos);

        ShellSort.ordenar(datos);

        System.out.print("Arreglo ordenado: ");
        ShellSort.imprimirArreglo(datos);
    }
}
