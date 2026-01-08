package main;

import java.time.LocalDate;

public class WorkEvent extends Event {
    public WorkEvent(String name, String description, LocalDate date) {
        super(name, description, date);
    }

    @Override
    public String getCategory() {
        return "სამუშაო 🏢";
    }
}