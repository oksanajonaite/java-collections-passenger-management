package Practice_SetMap.UniqueUsernames;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //Task 2 — Unique Usernames
        //You receive the following list of usernames:
        //["maria", "john", "alex", "john", "maria", "sara", "alex", "mark"]
        //Tasks:
        //Produce the set of unique usernames.
        //Show which usernames appeared more than once.
        //Output how many unique usernames exist.
        List<String> users = List.of("maria", "john", "alex", "john", "maria", "sara", "alex", "mark");

        //Produce the set of unique usernames.
        Set<String> unique = new HashSet<>(users);
        System.out.println("Unique usernames: " + unique);

        //Output how many unique usernames exist.
        System.out.println("Unique count:" + unique.size());

        Map<String, Integer> count = new HashMap<>();
        for (String user : users) {
            count.put(user, count.getOrDefault(user, 0) + 1);
        }

        System.out.println("\nUsernames thet apperead more than once:");
        for (Map.Entry<String, Integer> entry : count.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " - " + entry.getValue() + " times");
            }
        }

    }

}
