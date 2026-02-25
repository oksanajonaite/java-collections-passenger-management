package System;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PassengerProcessingServiceTest {

    @Test
    void countPassengerAmount() {
        //Given:
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        //When:
        int passengerCount = service.countPassengerAmount(testPassengers);

        //Then:
        assertEquals(2, passengerCount);

    }

    @Test
    void returnPassengerOlderThan() {
        // Given:
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        passenger1.setAge(25);

        Passenger passenger2 = new Passenger();
        passenger2.setAge(40);

        Passenger passenger3 = new Passenger();
        passenger3.setAge(50);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);
        testPassengers.add(passenger3);

        // When:
        List<Passenger> result = service.returnPassengerOlderThan(testPassengers, 30);

        //Then:
        assertEquals(2, result.size());
        assertEquals(40, result.get(0).getAge());
    }

    @Test
    void returnPassengerByTicketNumber() {
        // Given:
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        t1.setTicketNumber("SK1001");
        t2.setTicketNumber("DO5201");

        passenger1.setTicket(t1);
        passenger2.setTicket(t2);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        // When:
       Passenger result = service.returnPassengerByTicketNumber(testPassengers, "SK1001");

        //Then:
        assertEquals(passenger1, result);

    }

    @Test
    void countPassengersByClass() {
        // Given:
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        t1.setClassType("ECONOMY");
        t2.setClassType("BUSINESS");

        passenger1.setTicket(t1);
        passenger2.setTicket(t2);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        // When:
        int result = service.countPassengersByClass(testPassengers, "ECONOMY");

        //Then:
        assertEquals(1, result);

    }

    @Test
    void returnTotalManifestWeight() {
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Luggage l1 = new Luggage();
        Luggage l2 = new Luggage();
        l1.setWeightKg(14.5);
        l2.setWeightKg(5.5);

        passenger1.setLuggage(l1);
        passenger2.setLuggage(l2);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        // When:
        double result = service.returnTotalManifestWeight(testPassengers);

        //Then:
        assertEquals(20, result);
    }

    @Test
    void returnSeatNumbers() {
        // Given:
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        t1.setSeat("7C");
        t2.setSeat("6D");

        passenger1.setTicket(t1);
        passenger2.setTicket(t2);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        // When:
        List<String> result = service.returnSeatNumbers(testPassengers);

        //Then:
        assertEquals(2, result.size());
        assertEquals("7C", result.get(0));
    }

    @Test
    void returnPassengerWithMoreLuggage() {
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Luggage l1 = new Luggage();
        Luggage l2 = new Luggage();
        l1.setBagCount(1);
        l2.setBagCount(2);

        passenger1.setLuggage(l1);
        passenger2.setLuggage(l2);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        // When:
        Passenger result = service.returnPassengerWithMoreLuggage(testPassengers, 1);

        //Then:
        assertEquals(passenger2, result);

    }

    @Test
    void findTheOldestPassenger() {
        // Given:
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        passenger1.setAge(60);

        Passenger passenger2 = new Passenger();
        passenger2.setAge(40);

        Passenger passenger3 = new Passenger();
        passenger3.setAge(77);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);
        testPassengers.add(passenger3);

        // When:
        Passenger oldest = service.findTheOldestPassenger (testPassengers);

        //Then:
        assertEquals(77, oldest.getAge());
        assertSame(passenger3, oldest); //patikrina papildomai ar tikrai grazina ta pati keleivi
    }

    @Test
    void checkTheLuggageUnderLimit() {
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Luggage l1 = new Luggage();
        Luggage l2 = new Luggage();
        l1.setWeightKg(22);
        l2.setWeightKg(15);

        passenger1.setLuggage(l1);
        passenger2.setLuggage(l2);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);

        // When:
        boolean result = service.checkTheLuggageUnderLimit(testPassengers, 20);

        //Then:
        assertEquals(false, result);
    }

    @Test
    void groupByServices() {
        PassengerProcessingService service = new PassengerProcessingService();
        Passenger passenger1 = new Passenger();
        Passenger passenger2 = new Passenger();
        Passenger passenger3 = new Passenger();
        passenger1.setSpecialServices(SpecialServices.WHEELCHAIR);
        passenger2.setSpecialServices(SpecialServices.INFANT);
        passenger3.setSpecialServices(SpecialServices.INFANT);

        List<Passenger> testPassengers = new ArrayList<>();
        testPassengers.add(passenger1);
        testPassengers.add(passenger2);
        testPassengers.add(passenger3);

        //When
        Map<SpecialServices, List<Passenger>> groups = service.groupByServices(testPassengers);

        //Then:
        assertEquals(2, groups.get(SpecialServices.INFANT).size());
        assertTrue(groups.get(SpecialServices.WHEELCHAIR).contains(passenger1)); //patikrina ar teisingi keleiviai
    }
}