public class BinarySearch {
  public static void main(String[] args) {
    int[] numbers = { 2, 5, 8, 12, 16, 23, 38, 56 };

    System.out.println(binarySearch(numbers, 23));
    System.out.println(binarySearch(numbers, 2));
    System.out.println(binarySearch(numbers, 15));

  }

  // Takes in an array of ints
  // Takes in the target int
  // Returns the index of our target
  public static int binarySearch(int[] arr, int target) {
    int low = 0;
    int high = arr.length - 1;

    while (low <= high) {
      int mid = low + (high - low) / 2;

      if (arr[mid] == target) {
        return mid;
      } else if (arr[mid] < target) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }

    return -1;
  }
}
