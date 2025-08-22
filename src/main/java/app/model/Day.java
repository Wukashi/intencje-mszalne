package app.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Day {
    public LocalDate date;
    public String dayName;
    public String holiday;
    public List<Event> events = new ArrayList<>();

    public Day(LocalDate date, String dayName, String holiday) {
        this.date = date;
        this.dayName = dayName;
        this.holiday = holiday;
    }
}
