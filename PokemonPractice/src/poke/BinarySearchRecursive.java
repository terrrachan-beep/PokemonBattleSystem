package poke;

public class BinarySearchRecursive {

    public int binarySearch(int arr[], int target, int left, int right) {

        // Stop condition 1: Not found
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        // Stop condition 2: Found
        if (arr[mid] == target) {
            return mid;
        }

        // Search right half
        else if (arr[mid] < target) {
            return binarySearch(arr, target, mid + 1, right);
        }

        // Search left half
        else {
            return binarySearch(arr, target, left, mid - 1);
        }
    }

    public static void main(String[] args) {

        int arr[] = {30, 43, 45, 65, 80, 90, 110, 130};

        BinarySearchRecursive bs = new BinarySearchRecursive();

        int target1 = 90;

        int index1 = bs.binarySearch(arr, target1, 0, arr.length - 1);

        System.out.println("Search " + target1 +
                " -> Index: " + index1);

        int target2 = 75;

        int index2 = bs.binarySearch(arr, target2, 0, arr.length - 1);

        System.out.println("Search " + target2 +
                " -> Index: " + index2);
    }
}

