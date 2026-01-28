import java.util.*;

public class WordFrequencyCounter {

    public static void main(String[] arg) {
        String article = "java is easy and java is powerful and easy to learn";
        List<String> wordList = new ArrayList<>();
        String[] words = article.split(" ");
        for (String word : words) {
            wordList.add(word);
        }
        HashMap<String, Integer> wordCount = new HashMap<>();
        for (String w : wordList) {
            wordCount.put(w, wordCount.getOrDefault(w, 0) + 1);
        }
        String mostFrequentWord = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentWord = entry.getKey();
            }
        }
        System.out.println("Most frequent word: " + mostFrequentWord +
                " (Count: " + maxCount + ")");

        System.out.println("\nwords appearing more than once:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + "->" + entry.getValue());
            }
        }
    }
}
