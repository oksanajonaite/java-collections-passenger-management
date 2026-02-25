package Collections.example_1;

import java.util.*;

public class CollectionsMain {
    public static void main(String[] args) {

        /**
         * List (sarasas) naudojamas tada, kai:
         * *-elementu isejimo tvarka yra svarbi.
         * - norime pasiekti ju elementus pagal indexa (eg. list.get(4))
         * - norime tureti reismiu dublikatu.(vienodu reiksmiu)
         *
         * Konkrecios Listo impementacijos: ArrayList, LinkedList
         *
         * pvz.Prekiu sarasas, mokiniu sarasas,, darbu sarasas.
         */

        List<String> prekiuSarasas = new ArrayList<>();
        prekiuSarasas.add("Batonas"); //0
        prekiuSarasas.add("Sviestas"); //1
        prekiuSarasas.add("Pienas"); //2
        System.out.println(prekiuSarasas);
        System.out.println(prekiuSarasas.get(2));

        /**
         * Set (rinkinys) yra kolekcija UNIKALIU elementu/objektu
         * *-Neleidzia tureti dublikatu, vienodu reiksmiu
         * - Tam tikros seto implementacijos neturi eiles tvarkos, bet kai kurios - turi
         * - Implementacijos: HashSet, TreeSet
         * -Setas yra greitesnis lei List
         *
         * pvz.el.pasto adresas, username, asmens kodai
         */

//        Set<String> username = new HashSet<>();
//        username.add("Zelda");
//        username.add("Cobra");
//        username.add("Barbaras555");
//        username.add("Anakonda");
//        username.add("Driezas");
//        System.out.println(username);

        Set<String> username = new TreeSet<>();
        username.add("Zelda");
        username.add("Cobra");
        username.add("Barbaras555");
        username.add("Anakonda");
        username.add("Driezas");
        username.add("Driezas"); // neprides dublikatu
        System.out.println(username);

        List<Integer> integersList = new ArrayList<>();
        Set<Integer> integersSet = new HashSet<>();

        for (int i = 0; i < 1000_000; i++) {
            integersList.add(i);
            integersSet.add(i);
        }
        long startList = System.nanoTime();
        integersList.contains(999_999);
        long endList = System.nanoTime();

        long startSet = System.nanoTime();
        integersSet.contains(999_999);
        long endSet = System.nanoTime();

        System.out.println("List contains() time: " + (endList - startList) / 10000000.0);
        System.out.println("Set contains() time: " + (endSet - startSet)/ 10000000.0);

    }

}
