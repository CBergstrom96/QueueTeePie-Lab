package org.example;

public class StinkBug implements Cutie {

    @Override
    public String description() {
        return "A stinkbug. The opposite of cute. Smells terrible.";
    }

    @Override
    public Integer cutenessRating() {
        return 0;
    }
    
}
