import java.util.HashMap;
import java.util.Map;

public class WeekFourteen {
  public static void main(String[] args) {
    String[] words = { "cat", "dog", "cat", "bird", "dog", "cat", "fish", "bird" };

    HashMap<String, Integer> frequencies = new HashMap<>();

    for (String word : words) {
      if (frequencies.containsKey(word)) {
        int count = frequencies.get(word);
        frequencies.put(word, count + 1);
      } else {
        frequencies.put(word, 1);
      }
    }

    // System.out.println(frequencies.size());
    // System.out.println(frequencies.containsKey("cat"));
    // System.out.println(frequencies.containsKey("horse"));
    // System.out.println(frequencies.get("cat"));

    // for (String word : frequencies.keySet()) {
    // System.out.println(word + ": " + frequencies.get(word));
    // }

    int totalCount = 0;

    for (int count : frequencies.values()) {
      totalCount += count;
    }

    // for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
    // System.out.println(entry.getKey() + ": " + entry.getValue());
    // }

    // System.out.println(totalCount);

    String mostFrequent = "";
    int maxCount = 0;

    for (String word : frequencies.keySet()) {
      int count = frequencies.get(word);
      if (count > maxCount) {
        maxCount = count;
        mostFrequent = word;
      }
    }

    // System.out.println(mostFrequent);
    // System.out.println(maxCount);

    // for (String word : words) {
    // int count = frequencies.getOrDefault(word, 0);
    // frequencies.put(word, count + 1);
    // }

    frequencies.remove("cat");
    System.out.println(frequencies.containsKey("cat"));
    System.out.println(frequencies.size());

  }
}
