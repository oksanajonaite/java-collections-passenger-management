package Practice_SetMap.ProductCategory2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //You receive the following product–category pairs:
        //
        //("Laptop", "Electronics")
        //("Phone", "Electronics")
        //("Shampoo", "Cosmetics")
        //("Phone", "Gadgets")
        //("Headphones", "Electronics")
        //("Shampoo", "Hygiene")
        //("Laptop", "Computers")
        //Tasks:
        //Build a Map: Category → Set of products.
        //List all products in the category "Electronics".
        //For each product, count how many categories it belongs to.

        //
        List<String[]> data = List.of(
                new String[]{"Laptop", "Electronics"},
                new String[]{"Phone", "Electronics"},
                new String[]{"Shampoo", "Cosmetics"},
                new String[]{"Phone", "Gadgets"},
                new String[]{"Headphones", "Electronics"},
                new String[]{"Shampoo", "Hygiene"},
                new String[]{"Laptop", "Computers"}
        );

        Map<String, Set<String>> categories = new HashMap<>();

        for (String[] entry : data) {
            String product = entry[0];
            String category = entry[1];

            categories.putIfAbsent(category, new HashSet<>());
            categories.get(category).add(product);
        }
        System.out.println("Electronics: " + categories.get("Electronics"));

        Map<String, Integer> count = new HashMap<>();

        for (String[] entry : data) {
            String product = entry[0];
            count.put(product, count.getOrDefault(product, 0) + 1);
        }
        System.out.println("Category → Products: " + categories);
        System.out.println("Product category counts: " + count);

    }
}
