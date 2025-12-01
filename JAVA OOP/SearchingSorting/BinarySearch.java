package SearchingSorting;

public class BinarySearch {
    public static int binarySearch(int[] arr, int key) {
        int start = 0, end = arr.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == key)
                return mid;

            if (key < arr[mid])
                end = mid - 1;
            else
                start = mid + 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 4, 6, 8, 10, 12 };
        int key = 10;

        int result = binarySearch(arr, key);
        if (result != -1)
            System.out.println("Found at index: " + result);
        else
            System.out.println("Not Found");
    }
}
