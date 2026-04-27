package org.example;

public class TestCutie implements Cutie {

    @Override
    public String description() {
        return "Just for testing";
    }

    @Override
    public Integer cutenessRating() {
        return 1; //Cuter than stink bug
    }
    
}
