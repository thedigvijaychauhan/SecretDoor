public class SecretDoor {

    static int binarySearch(int[] arr, int key, int left, int right) {
        if (left > right) {
            return -1;
        } else {
            int mid = left + (right - left) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                return binarySearch(arr, key, mid + 1, right);
            } else {
                return binarySearch(arr, key, left, mid - 1);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        int key = 7;
        int result = binarySearch(arr, key, 0, arr.length - 1);
        System.out.println(result);
    }
}

