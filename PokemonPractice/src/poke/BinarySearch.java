package poke;

import java.util.Scanner;

public class BinarySearch {

    public int binarySearch(int arr[], int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        // Binary Search requires a sorted array (ascending)
        int[] speeds = {30, 43, 45, 65, 80, 90, 110, 130};

        int target1 = 90;

        BinarySearch bs = new BinarySearch();

        int index1 = bs.binarySearch(speeds, target1);

        System.out.println("Search " + target1 +
                " -> Index: " + index1);

        int target2 = 75;

        int index2 = bs.binarySearch(speeds, target2);

        System.out.println("Search " + target2 +
                " -> Index: " + index2);
    }
}

