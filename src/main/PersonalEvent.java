package main;

import java.time.LocalDate;

public class PersonalEvent extends Event {

    public PersonalEvent(String name, String description, LocalDate date) {
        super(name, description, date);
    }

    @Override
    public String getCategory() {
        return "პირადი 🥸";
    }
}