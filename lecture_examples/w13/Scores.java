import java.util.HashMap;

public class Scores {
  public static void main(String[] args) {
    HashMap<String, Integer> scores = new HashMap<>();

    scores.put("A", 10);
    scores.put("B", 20);
    scores.put("A", 15);
    scores.remove("B");
    scores.put("C", 30);

    for (String s : scores.keySet()) {
      int score = scores.get(s);
      System.out.println(s + ": " + score);
    }
  }
}
