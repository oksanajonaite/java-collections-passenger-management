package System;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Type;

import java.util.*;

public class PassengerProcessingService {


    public List<Passenger> getPassengersFromFile() throws FileNotFoundException {
        Gson gson = new Gson();
        FileReader reader = new FileReader("src/main/resources/Passengers.json");
        Type passengerListType = new TypeToken<List<Passenger>>() {
        }.getType();

        return gson.fromJson(reader, passengerListType); //inline variable pasiulymas i java
    }

    public void printPassengers(List<Passenger> passengers) {
        System.out.println("All passengers: ");
        passengers.forEach(System.out::println);
    }

    //1.Count the total number of passengers on the disrupted flight.
    public int countPassengerAmount(List<Passenger> passengers) {
        return passengers.size();
    }

    //2.Return all passengers older than a given age
    public List<Passenger> returnPassengerOlderThan(List<Passenger> passengers, int age) {
        System.out.println("\nPassengers older than " + age + ":");
        List<Passenger> passengersOlderThan = new ArrayList<>();
        for (Passenger passenger : passengers) {
            if (passenger != null && passenger.getAge() >= age) {
                passengersOlderThan.add(passenger);
            }
        }
        return passengersOlderThan;
    }

    //3.Find the passenger with a specific ticket number.
    public Passenger returnPassengerByTicketNumber(List<Passenger> passengers, String ticketNumber) {
        System.out.println("\nPassenger with ticket number: " + ticketNumber + ":");
        for (Passenger passenger : passengers) {
            if (passenger != null && passenger.getTicket().getTicketNumber().equalsIgnoreCase(ticketNumber)) {
                return passenger;
            }
        }
        return null;
    }

    //4.Count how many passengers are in each travel class (ECONOMY, BUSINESS, FIRST — though this dataset has only two).
    public int countPassengersByClass(List<Passenger> passengers, String classType) {
        int passengerCount = 0;
        for (Passenger passenger : passengers) {
            if (passenger != null && passenger.getTicket().getClassType().equalsIgnoreCase(classType)) {
                passengerCount++;
            }
        }
        return passengerCount;
    }

    //4.Count how many passengers are in each travel class (ECONOMY, BUSINESS, FIRST — though this dataset has only two).
    public Map<String, Integer> countPassengersInAllClasses(List<Passenger> passengers) {
        Map<String, Integer> result = new HashMap<>();
        // Mums reikia surinkti visas klases, kurios egzistuoja
        for (Passenger passenger : passengers) {
            if (passenger != null) {
                String classType = passenger.getTicket().getClassType();
                // Naudojame jau turima metoda
                int count = countPassengersByClass(passengers, classType);

                result.put(classType, count);
            }
        }
        return result;
    }

    //4.Count how many passengers are in each travel class (ECONOMY, BUSINESS, FIRST — though this dataset has only two).
    public Map<String, Integer> countByClass(List<Passenger> passengers) {
        //priima keleiviu sarasa, grazina Map, kur key yra String, o reiksme int
        //sukuriamas MAP objektas, kuris laikys rezultata key tai class ir value tai int keleiviu skaicius
        Map<String, Integer> classCount = new HashMap<>();
        for (Passenger passenger : passengers) {
            //einame per sarasa ir ziurime bilieto klases - kurios bus saugomos naujame kintamajame cls
            String cls = passenger.getTicket().getClassType();

            //tikriname ar classCount jau turi cls su key ir jei dar nera, sukuriame nauja irasa su pradine reiksme 0
            //svarbu, kad veliau galetumem prideti 1 prie skaiciaus
            if (!classCount.containsKey(cls)) {
                classCount.put(cls, 0);
            }
            //paimam skaiciu classCount.get(cls) ir pridedame 1, reiskia, kad dar vienas keleivis priklauso tai klasei
            //put(cls, naujas skaicius) priskiriame atgal i MAP
            classCount.put(cls, classCount.get(cls) + 1);

            //galima rasyti viena eilute - paima dabartini keleicviu skaiciu siai klasei cls,
            // jei tokio iraso neturi, iraso ir priskiria 0 vietoje null, o toliau jei randa, prideda +1 ir deda atgal i MAp
            //classCount.put(cls, classCount.getOrDefault(cls, 0) + 1);
        }
        return classCount;
    }

    //5.Calculate the total luggage weight for the entire manifest.
    public double returnTotalManifestWeight(List<Passenger> passengers) {
        double totalWeight = 0;
        for (Passenger passenger : passengers) {
            if (passenger != null) {
                totalWeight += passenger.getLuggage().getWeightKg();

            }
        }
        return totalWeight;
    }

    //6.Return all seat numbers as a list.
    public List<String> returnSeatNumbers(List<Passenger> passengers) {
        List<String> seatNumbers = new ArrayList<>();
        for (Passenger passenger : passengers) {
            if (passenger != null) {
                seatNumbers.add(passenger.getTicket().getSeat());
            }
        }
        return seatNumbers;
    }

    //7.Return passengers who have more than a specified number of luggage bags.
    public Passenger returnPassengerWithMoreLuggage(List<Passenger> passengers, int minBags) {
        System.out.println("\nPassengers with more luggage than " + minBags + ":");
        for (Passenger passenger : passengers) {
            if (passenger != null && passenger.getLuggage().getBagCount() > minBags) {
                return passenger;
            }
        }
        return null;
    }

    //8.Find the oldest passenger, often prioritized during disruptions.
    public Passenger findTheOldestPassenger(List<Passenger> passengers) {
        Passenger oldest = passengers.get(0);
        for (Passenger passenger : passengers) {
            if (passenger != null && passenger.getAge() > oldest.getAge()) {
                oldest = passenger;
            }
        }
        return oldest;
    }

    //9.Check if all passengers’ luggage is under a given weight limit.
    public boolean checkTheLuggageUnderLimit(List<Passenger> passengers, double weightLimit) {
        System.out.println("\nIs all passengers luggage under limit " + weightLimit + "Kg?");
        for (Passenger passenger : passengers) {
            if (passenger != null && passenger.getLuggage().getWeightKg() > weightLimit) {
                return false; //bent vienas virsija limita
            }
        }
        return true; //po limitu
    }

    //10.Group passengers by special services, such as: INFANT / WHEELCHAIR / NONE
    //metodas grazina MAP, kriame keySpecialServices ir valueKeleiviuSarasas
    public Map<SpecialServices, List<Passenger>> groupByServices(List<Passenger> passengers) {
        //sukuriame tuscia MAP dezute groups, desime keleivius pagal specialias paslaugas
        Map<SpecialServices, List<Passenger>> groups = new HashMap<>();
        for (Passenger passenger : passengers) {
            //Enum klases tipas, key kintamasis kuriame laikome rezultata
            //sukame visus keleivius ir paimame spec.paslaugu kategorija
            SpecialServices key = passenger.getSpecialServices();

            //jei map dar nera SpecialService key, sukuria nauja tuscia sarasa, jei jau yra, tai nieko nedaro
            groups.putIfAbsent(key, new ArrayList<>());
            //paima tik ta keileiviu sarasa, kuriam priklauso key kategorija
            groups.get(key).add(passenger); //i sarasa pridedamas keleivis
        }
        return groups; //grazina paruosta MAP
    }

}
