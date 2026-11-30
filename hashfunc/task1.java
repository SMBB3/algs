import java.util.*;

public class task1 {
    public static class WordsInFirstOnly {

        public static List<String> findWordsOnlyInFirst(String s1, String s2) {
            String[] words1 = s1.split("\\s+");
            String[] words2 = s2.split("\\s+");

            Set<String> words2Set = new HashSet<>(Arrays.asList(words2));

            List<String> result = new ArrayList<>();

            for (String word : words1) {
                if (!words2Set.contains(word)) {
                    result.add(word);
                }
            }

            return result;
        }

        public static void main(String[] args) {
            String s1 = "cat dog bird fish";
            String s2 = "dog fish whale";

            List<String> result = findWordsOnlyInFirst(s1, s2);
            System.out.println(result);
        }
    }
}
