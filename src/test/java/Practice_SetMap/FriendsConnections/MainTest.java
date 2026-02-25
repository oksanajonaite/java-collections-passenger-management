package Practice_SetMap.FriendsConnections;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test
    void addTest() {
        Map<String, Set<String>> map = new HashMap<>();

        add(map, "Alice", "Bob");

        assertTrue(map.containsKey("Alice"));
        assertTrue(map.containsKey("Bob"));
        assertTrue(map.get("Alice").contains("Bob"));
        assertTrue(map.get("Bob").contains("Alice"));
    }

    static void add(Map<String, Set<String>> map, String a, String b) {
        map.putIfAbsent(a, new HashSet<>());
        map.putIfAbsent(b, new HashSet<>());
        map.get(a).add(b);
        map.get(b).add(a);
    }

}