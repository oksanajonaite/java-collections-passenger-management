package Collections.example_1;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapsMain {
    public static void main(String[] args) {
        /**
         * *Map yra raktu reiksmiu rinkinys
         * Key =rakras, value - reiksme, entry<Key/Value> - visas irasas
         * Raktai visada unikalus,
         * reiksmes gali kartotis
         * null gali buti kaip rakto reiksme
         *
         * Implementacijos:
         * HashMap (greitas, be eiles travarkos)
         * LinkedHashMap (islaiko iterpimo tvarka)
         * TreeMap (isrusiuoja pagal raktus irasus)
         */

        Map<String, Integer> users = new HashMap<>();
        users.put("Dragon", 12324);
        users.put("Star", 4569);
        users.put("Pilot", 4789);
        users.put("Agony", 6123);
        users.put("Star", 4712);

        System.out.println(users.get("Pilot")); // pagal rakta istraukia reiksme
        users.put("Pilot", 1010101);
        System.out.println(users.get("Pilot")); //perrasys egzistuojancio rakto reiksme

        System.out.println(users.keySet()); //isspausdina visus raktus
        System.out.println(users.values()); // isspausdina visas reiksmes
        System.out.println(users.entrySet()); // ispausdina visus irasus (raktas +reiksme)

        List<Robot> vilniausRobotai = new ArrayList<>();
        vilniausRobotai.add(new Robot("Gedas", 100));
        vilniausRobotai.add(new Robot("Petras", 200));

        List<Robot> kaunoRobotai = new ArrayList<>();
        kaunoRobotai.add(new Robot("Ona", 100));
        kaunoRobotai.add(new Robot("Olga", 200));

        List<Robot> klaipedosRobotai = new ArrayList<>();
        klaipedosRobotai.add(new Robot("Ugnius", 100));
        klaipedosRobotai.add(new Robot("Vincas", 200));

        Map<String, List<Robot>> robotMap = new HashMap<>();

        robotMap.put("Vilnius", vilniausRobotai);
        robotMap.put("Kaunas", kaunoRobotai);
        robotMap.put("Klaipeda", klaipedosRobotai);

        System.out.println(robotMap);

        System.out.println(robotMap.get("Klaipeda"));

    }

}

@Data
@AllArgsConstructor
class Robot {
    private String name;
    private int price;

}
