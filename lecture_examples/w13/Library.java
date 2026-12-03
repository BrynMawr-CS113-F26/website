import java.util.HashMap;

public class Library {

  public static void main(String[] args) {

    String[] names = { "Maya", "Jordan", "Sam" };
    Integer[] borrowed = { 3, 1, 5 };

    HashMap<String, Integer> books = new HashMap<>();

    books.put("Maya", 3);
    books.put("Jordan", 1);
    books.put("Sam", 5);

    System.out.println(books.get("Maya"));

    books.put("Maya", 4);
    System.out.println(books.get("Maya"));

    System.out.println(books.containsKey("Maya"));
    System.out.println(books.containsKey("Kelly"));

    System.out.println(books.get("Kelly"));

    books.remove("Sam");

    System.out.println(books.get("Sam"));
    System.out.println(books.containsKey("Sam"));

    for (String name : books.keySet()) {
      int count = books.get(name);
      System.out.println(name + ": " + count);
    }

  }

}
