public class Searching {
  public static void main(String[] args) {
    int[] numbers = { 12, 7, 19, 3, 25, 8, 14 };

    System.out.println(linearSearch(numbers, 25));
    System.out.println(linearSearch(numbers, 12));
    System.out.println(linearSearch(numbers, 14));
    System.out.println(linearSearch(numbers, 100));
  }

  // Returning the index of the target number
  public static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == target) {
        return i;
      }
    }

    return -1;
  }
}
