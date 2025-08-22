package app.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FormData {
    public LocalDate startDate;
    public int weeks;
    public int daySpacing;
    public int weekSpacing;
    public String account;
    public String phone;
    public List<Day> days = new ArrayList<>();
    public List<Announcement> announcements = new ArrayList<>();
}
