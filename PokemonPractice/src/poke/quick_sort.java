

package poke;

import java.util.Arrays;

public class quick_sort {

    // ① 交換処理
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        
        System.out.println(Arrays.toString(arr));
    }

    // ② Partition：配列を分割する
    static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] > pivot) {
                swap(arr, ++i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }

    // ③ Quick Sort：再帰的に並び替える
    public void quickSort(int[] arr, int low, int high) {

        if (arr == null || arr.length <= 1) {
            return;
        }

        if (low < high) {

            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);

            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // ④ Main
    public static void main(String[] args) {

        quick_sort qs = new quick_sort();

        int[] data = {45, 90, 43, 30, 65};

        System.out.println("排序前："
                + Arrays.toString(data));

        qs.quickSort(data, 0, data.length - 1);

        System.out.println("排序後："
                + Arrays.toString(data));
    }
}


