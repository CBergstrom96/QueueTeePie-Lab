package org.example;

public class Kitty implements Cutie {

    @Override
    public String description() {
        return "A kitty. Can be very cute but also have sharp claws and fangs";
    }

    @Override
    public Integer cutenessRating() {
        return 7; //Notably less cute than puppies
    }
    
}
