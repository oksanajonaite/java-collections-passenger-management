package Practice_SetMap.ShoppingCartMerge;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //You receive the following shopping carts:
        //
        //Cart 1: ["Milk", "Bread", "Eggs", "Coffee"]
        //Cart 2: ["Bread", "Butter", "Coffee"]
        //Cart 3: ["Bread", "Milk", "Apple", "Coffee"]
        //Tasks:
        //Count how many times each product appears across all carts.
        //Create a set of all products that appear in every cart.

        //kuriame listu stringa su skirtinais krepseliais

        List<String> cart1 = List.of("Milk", "Bread", "Eggs", "Coffee");
        List<String> cart2 = List.of("Bread", "Butter", "Coffee");
        List<String> cart3 = List.of("Bread", "Milk", "Apple", "Coffee");

        //Count how many times each product appears across all carts.
        //kuriame map kur raktas produkto pavadinimas, value kiek kartu jis pasirode krepseliuose
        Map<String, Integer> productCount = new HashMap<>();

        addProducts(productCount, cart1);
        addProducts(productCount, cart2);
        addProducts(productCount, cart3);

        System.out.println("Product counts:");
        System.out.println(productCount);

        //Create a set of all products that appear in every cart.
        Set<String> common = new HashSet<>(cart1);
        common.retainAll(cart2);
        common.retainAll(cart3);

        System.out.println("\nProducts in ALL carts:");
        System.out.println(common);
    }

    //skaiciuojame kiek produktas pasikartoje krepseliuose
    private static void addProducts(Map<String, Integer> map, List<String> cart) {
        for (String item : cart) {
            //jei produkto dar nera, razina 0, jei yra skaiciuoja +1
            map.put(item, map.getOrDefault(item, 0) + 1);
        }


    }
}
