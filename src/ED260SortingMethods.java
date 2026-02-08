public class ED260SortingMethods {

    public static void main(String[] args) {
        // Datos de prueba (desordenados y con rangos variados)
        int[] datosOriginales = {170, 45, 75, 90, 802, 24, 2, 66};

        System.out.println("=== PRUEBAS DE ALGORITMOS AVANZADOS ===");

        // --- QuickSort ---
        int[] arrQuick = datosOriginales.clone();
        System.out.println("\n[QuickSort]");
        mostrar(arrQuick);
        quickSort(arrQuick, 0, arrQuick.length - 1);
        mostrar(arrQuick);

        // --- HeapSort ---
        int[] arrHeap = datosOriginales.clone();
        System.out.println("\n[HeapSort]");
        mostrar(arrHeap);
        heapSort(arrHeap);
        mostrar(arrHeap);

        // --- CountingSort ---
        int[] arrCounting = datosOriginales.clone();
        System.out.println("\n[CountingSort]");
        mostrar(arrCounting);
        countingSort(arrCounting);
        mostrar(arrCounting);

        // --- RadixSort ---
        int[] arrRadix = datosOriginales.clone();
        System.out.println("\n[RadixSort]");
        mostrar(arrRadix);
        radixSort(arrRadix);
        mostrar(arrRadix);
    }

    // ==========================================
    // 1. QUICK SORT (Divide y Vencerás)
    // ==========================================
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // ==========================================
    // 2. HEAP SORT (Basado en Montículos)
    // ==========================================
    public static void heapSort(int[] arr) {
        int n = arr.length;

        // Construir el Max-Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extraer elementos uno a uno
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    // ==========================================
    // 3. COUNTING SORT (No comparativo)
    // ==========================================
    public static void countingSort(int[] arr) {
        if (arr.length == 0) return;

        // Encontrar el valor máximo para definir el rango
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }

        int[] count = new int[max + 1];
        
        // Contar frecuencias
        for (int x : arr) count[x]++;

        // Reconstruir el arreglo original
        int index = 0;
        for (int i = 0; i <= max; i++) {
            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }
    }

    // ==========================================
    // 4. RADIX SORT (Por dígitos)
    // ==========================================
    public static void radixSort(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }

        // Aplicar counting sort para cada dígito (unidades, decenas, etc.)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSortForRadix(arr, exp);
        }
    }

    private static void countSortForRadix(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    // Método auxiliar para imprimir
    public static void mostrar(int[] arr) {
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}