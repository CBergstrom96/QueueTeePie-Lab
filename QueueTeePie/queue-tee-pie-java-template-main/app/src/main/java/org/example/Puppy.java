package org.example;

public class Puppy implements Cutie {

    @Override
    public String description() {
        return "A puppy. Small, soft, ears way too big for their head. Just wants cuddles!";
    }

    @Override
    public Integer cutenessRating() {
        return 10; //Maximum cuteness
    }

}
