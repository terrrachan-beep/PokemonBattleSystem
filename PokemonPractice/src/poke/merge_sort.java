
package poke;

import java.util.Arrays;

public class merge_sort {

    /**
     * 對外公開的排序入口函式
     */
    public void mergeSort(int[] arr) {

        if (arr == null || arr.length <= 1) {
            return;
        }

        // 預先配置一個與原陣列等長的暫存陣列，
        // 避免遞迴過程中反覆建立記憶體空間
        int[] temp = new int[arr.length];

        mergeSort(arr, temp, 0, arr.length - 1);
    }


    /**
     * 遞迴分割函式 (Divide)
     */
    private void mergeSort(
            int[] arr, int[] temp,
            int left, int right) {

        if (left < right) {

            // 使用 left + (right - left) / 2
            // 避免整數溢位
            int mid = left + (right - left) / 2;

            // 遞迴分割左半部與右半部
            mergeSort(arr, temp, left, mid);

            mergeSort(arr, temp, mid + 1, right);

            // 合併兩個已排序的子陣列
            merge(arr, temp, left, mid, right);
        }
    }


    /**
     * 合併函式 (Conquer / Merge)
     */
    private void merge(
            int[] arr, int[] temp,
            int left, int mid, int right) {

        // 將待合併的區間複製到暫存陣列中
        for (int i = left; i <= right; i++) {
            temp[i] = arr[i];
        }

        int i = left;       // 左子陣列起始指標
        int j = mid + 1;    // 右子陣列起始指標
        int k = left;       // 原陣列寫入指標

        // 比較左右兩側元素，依序放回原陣列
        while (i <= mid && j <= right) {

            // 使用 <= 確保相同數值時左側優先，
            // 維持演算法的「穩定性」
            if (temp[i] <= temp[j]) {
                arr[k++] = temp[i++];
            } else {
                arr[k++] = temp[j++];
            }
            System.out.println(Arrays.toString(arr));
        }

        // 若左半部還有剩餘元素，全部補回原陣列
        // （右半部若剩餘則原本就在正確位置上）
        while (i <= mid) {
            arr[k++] = temp[i++];
            
            System.out.println(Arrays.toString(arr));
        }
    }


    /**
     * 主程式
     */
    public static void main(String[] args) {

        merge_sort ms = new merge_sort();

        int[] data = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("排序前："
                + Arrays.toString(data));

        ms.mergeSort(data);

        System.out.println("排序後："
                + Arrays.toString(data));
    }

}

