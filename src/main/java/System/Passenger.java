package System;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Passenger {

    private int id;
    private String name;
    private int age;
    private Ticket ticket;
    private Luggage luggage;
    private SpecialServices specialServices;


}
