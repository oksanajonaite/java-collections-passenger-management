package Practice_SetMap.WordFrequencyCounter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    //Task 1 — Word Frequency Counter
    //You are given the following paragraph:
    //"Java is a popular programming language. Java is used for building web applications, mobile apps, and games. Learning Java helps you understand object-oriented programming."
    //Tasks:
    //Count how many times each word appears.
    //Ignore uppercase/lowercase differences.
    //List the top 5 most frequent words.

    public static void main(String[] args) {

        String text = "Java is a popular programming language. Java is used for building web applications, mobile apps, and games. Learning Java helps you understand object-oriented programming.";

        text = text.toLowerCase().replace(".", "").replace(",", "");
        ;

        System.out.println(text);

        List<String> words = new ArrayList<>(List.of(text.split(" ")));
        System.out.println(words);

        Map<String, Integer> wordCount = new HashMap<>();
        for (String w : words) {
            wordCount.put(w, wordCount.getOrDefault(w, 0) + 1);
        }
        System.out.println(wordCount);

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCount.entrySet());

        entries.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("TOP 5 most frequent word:");
        for (int i = 0; i < 5 && i < entries.size(); i++) {
            System.out.println(entries.get(i).getKey() + " = " + entries.get(i).getValue());
        }
    }
}

