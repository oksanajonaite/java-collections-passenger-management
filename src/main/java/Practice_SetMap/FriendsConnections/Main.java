package Practice_SetMap.FriendsConnections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static java.awt.AWTEventMulticaster.add;

public class Main {
    public static void main(String[] args) {
        //Friend Connections
        //You receive the following friendship pairs:
        //("Alice", "Bob")
        //("Alice", "Charlie")
        //("Bob", "David")
        //("Charlie", "Eve")
        //("Bob", "Eve")
        //("Eve", "Frank")
        //Tasks:
        //Build a map: Person → Set of friends.
        //Determine mutual friends of:
        //Alice and Bob
        //Bob and Eve
        //List all “friends of friends” for Alice (excluding direct friends).

        //Build a map: Person → Set of friends.
        //key zmogaus vardas String, value draugu rinkinys Set<String>
        Map<String, Set<String>> friends = new HashMap<>();

        // funkcija draugystei prideti. Kvieciame metoda add ir registruojame kad alice turi drauga Bob, o Bob turi Alice
        add(friends, "Alice", "Bob");
        add(friends, "Alice", "Charlie");
        add(friends, "Bob", "David");
        add(friends, "Charlie", "Eve");
        add(friends, "Bob", "Eve");
        add(friends, "Eve", "Frank");

        //spausdina visa draugystes struktura
        System.out.println("Map:");
        System.out.println(friends);

        // iskviecia metoda mutual tarp alice ir bob
        System.out.println("\nMutual Alice & Bob:");
        System.out.println(mutual(friends, "Alice", "Bob"));

        System.out.println("\nMutual Bob & Eve:");
        System.out.println(mutual(friends, "Bob", "Eve"));

        //isveda visus draugu draugus, isskirtus tiesioginis draugus ir save
        System.out.println("\nFriends of friends for Alice:");
        System.out.println(friendsOfFriends(friends, "Alice"));
    }

    //jei zmogaus a nera mape - sukuria jam tuscia Set, jei yra, nieko nedaro, ta pati daro ir b zmogui
    static void add(Map<String, Set<String>> map, String a, String b) {
        map.putIfAbsent(a, new HashSet<>());
        map.putIfAbsent(b, new HashSet<>());
        //paima a draugu set ir prideda b
        map.get(a).add(b);
        //cia atvirksciai
        map.get(b).add(a);
    }

    //sukuriama a draugu saraso kopija, parodome a draugus.
    static Set<String> mutual(Map<String, Set<String>> map, String a, String b) {
        Set<String> result = new HashSet<>(map.get(a));
        //pasilieka tik tuos, kurie yra a ir b draugu sarasuose.
        result.retainAll(map.get(b));
        return result;
    }

    //apskaiciuoja zmogaus draugu draugus
    static Set<String> friendsOfFriends(Map<String, Set<String>> map, String person) {

        //paima tiesioginis to zmogaus draugus
        Set<String> direct = map.get(person);
        //cia kaupsime draugu draugus
        Set<String> result = new HashSet<>();
        //pereina per visus pvz. Alice draugus ir prideda draugus i result
        for (String friend : direct) {
            result.addAll(map.get(friend));
        }

        result.remove(person);       // pasaliname pati zmogu
        result.removeAll(direct);    // pasaliname tiesioginius draugus

        return result;
    }

}


