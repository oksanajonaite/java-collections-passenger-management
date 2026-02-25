package Practice_SetMap.ProductCategories;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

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

        //Build a Map: Category → Set of products.
        //Category > Set of products (unique)

        //Map<String, Set<String>> productByCategory
        //saugo kategoriją → produktų rinkinį
        Map<String, Set<String>> productByCategory = new HashMap<>();
        productByCategory.put("Electronics", Set.of("Laptop", "Phone", "Headphones"));
        productByCategory.put("Cosmetics", Set.of("Shampoo"));
        productByCategory.put("Gadgets", Set.of("Phone"));
        productByCategory.put("Hygiene", Set.of("Shampoo"));
        productByCategory.put("Computers", Set.of("Laptop"));

        System.out.println(productByCategory);
        System.out.println();

        //surenkame info kiek kategoriju turi kiekvienas produktas
        Map<String, Integer> productCategoryCount = new HashMap<>();
        //key - electronics, value - set of products - tai yra entrySet / leidžia eiti per visas Map eilutes
        for (Map.Entry<String, Set<String>> entry : productByCategory.entrySet()) {
            Set<String> products = entry.getValue();
        //einame per kiekviena produkta ir skaiciuojame kiek kartu jis pasirodo kategorijose
            for (String product : products) {
                productCategoryCount.put(product, productCategoryCount.getOrDefault(product, 0) + 1);

            }

        }
        //jei produkto dar nera map, grazina 0, jei yra grazina jo esama skaiciu
        for (Map.Entry<String, Integer> entry : productCategoryCount.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        for (Map.Entry<String, Set<String>> entry : productByCategory.entrySet()) {
            if (entry.getKey().equalsIgnoreCase("Electronics")) {
                System.out.println("Electronics" + entry.getValue());
            }
        }
    }
}

