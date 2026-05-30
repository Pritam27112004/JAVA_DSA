public class HeapSort {

    public static int[] arr = {3, 2, 1, 4, 5};

    // Heapify for MAX HEAP
    public static void heapify(int i, int n) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(largest, n);
        }
    }

    public static void main(String[] args) {

        int n = arr.length;

        // 1️⃣ Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(i, n);
        }

        // 2️⃣ Heap Sort
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(0, i); // reduced heap
        }

        // 3️⃣ Print sorted array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
