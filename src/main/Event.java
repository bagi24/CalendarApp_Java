package main;

import java.time.LocalDate;

public abstract class Event implements Comparable<Event> {
    private String name;
    private String description;
    private LocalDate date;
    private boolean isDone;

    public Event(String name, String description, LocalDate date) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.isDone = false;
    }

    public abstract String getCategory();

    public String getName() { return name; }
    public LocalDate getDate() { return date; }
    public boolean isDone() { return isDone; }
    public void setDone(boolean done) { isDone = done; }

    @Override
    public int compareTo(Event other) {
        return this.date.compareTo(other.date);
    }

    @Override
    public String toString() {
        String statusLabel;
        if (isDone) {
            statusLabel = "✔️";
        } else {
            statusLabel = "⏰";
        }

        return "[" + statusLabel + "] " + getCategory() + " | " + name + ": " + description + " | 📅 " + date;
    }
}