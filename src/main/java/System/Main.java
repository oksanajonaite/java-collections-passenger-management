package System;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        PassengerProcessingService service = new PassengerProcessingService();

        List<Passenger> passengers = service.getPassengersFromFile();

        service.printPassengers(passengers);

        //1.Count the total number of passengers on the disrupted flight.
        int totalPassengers = service.countPassengerAmount(passengers);
        System.out.println("\nTotal passengers amount on the disrupted flight: " + totalPassengers);

        //2.Return all passengers older than a given age
        List<Passenger> olderPassenger = service.returnPassengerOlderThan(passengers, 60);
        olderPassenger.forEach(System.out::println);

        //3.Find the passenger with a specific ticket number.
        Passenger ticketPassenger = service.returnPassengerByTicketNumber(passengers, "SK1016");
        System.out.println(ticketPassenger);

        //4.Count how many passengers are in each travel class (ECONOMY, BUSINESS, FIRST — though this dataset has only two).
        Map<String, Integer> classCount = service.countByClass(passengers);
        System.out.println("\nPassengers by class: " + classCount);

        //5.Calculate the total luggage weight for the entire manifest.
        double totalWeight = service.returnTotalManifestWeight(passengers);
        System.out.println("\nTotal luggage weight: " + totalWeight + "Kg.");

        //6.Return all seat numbers as a list.
        List<String> seatNumbers = service.returnSeatNumbers(passengers);
        System.out.println(seatNumbers);

        //7.Return passengers who have more than a specified number of luggage bags.
        Passenger moreLuggagePassenger = service.returnPassengerWithMoreLuggage(passengers, 1);
        System.out.println(moreLuggagePassenger);

        //8.Find the oldest passenger, often prioritized during disruptions.
        Passenger oldestPassenger = service.findTheOldestPassenger(passengers);
        System.out.println("\nThe oldest passenger is " + oldestPassenger);

        //9.Check if all passengers’ luggage is under a given weight limit.
//        boolean underLimitLuggage = service.checkTheLuggageUnderLimit(passengers, 20);
//        if (underLimitLuggage) {
//            System.out.println("YES! All passengers luggage is under limit.");
//        } else {
//            System.out.println("NO! Not all passengers luggage is under limit.");
//        }
        //kitas budas ternary operatorius(? :)
        System.out.println(
                service.checkTheLuggageUnderLimit(passengers, 20) //cia yra boolean, todel atskirai nereikia kurti kintamojo
                        ? "YES! All passengers luggage is under limit." //spausdina jei true
                        : "NO! Not all passengers luggage is under limit." //spausdina jei false
        );

        //10.Group passengers by special services, such as: INFANT / WHEELCHAIR / NONE
        //sukurimas ob, kuris grupuoja keleivius pagal spec paslaugas ir laikys viska kintamajame groups
        Map<SpecialServices, List<Passenger>> groups = service.groupByServices(passengers);
        System.out.println("\nPassengers grouped by special services: ");
        //eina per visus Map irasus, entry yra 1 Map irasas
        for (Map.Entry<SpecialServices, List<Passenger>> entry : groups.entrySet()) {
            //paimame rakto reiksme, paimame sarasa keleiviu ir suskaiciuojame size
            System.out.println(entry.getKey() + ": " + entry.getValue().size() + " passengers");
        }

    }
}

