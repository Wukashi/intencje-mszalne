package app.util;

import app.gui.AnnouncementsPanel;
import app.gui.DayPanel;
import app.model.Announcement;
import app.model.Day;
import app.model.Event;
import app.model.FormData;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FormDataCollector {

    private final JTextField startDateField;
    private final JSpinner weeksSpinner;
    private final JSpinner daySpacingSpinner;
    private final JSpinner weekSpacingSpinner;
    private final JTextField accountField;
    private final JTextField phoneField;
    private final List<DayPanel> dayPanels;
    private final AnnouncementsPanel announcementsPanel;

    public FormDataCollector(JTextField startDateField,
                             JSpinner weeksSpinner,
                             JSpinner daySpacingSpinner,
                             JSpinner weekSpacingSpinner,
                             JTextField accountField,
                             JTextField phoneField,
                             List<DayPanel> dayPanels,
                             AnnouncementsPanel announcementsPanel) {
        this.startDateField = startDateField;
        this.weeksSpinner = weeksSpinner;
        this.daySpacingSpinner = daySpacingSpinner;
        this.weekSpacingSpinner = weekSpacingSpinner;
        this.accountField = accountField;
        this.phoneField = phoneField;
        this.dayPanels = dayPanels;
        this.announcementsPanel = announcementsPanel;
    }

    public FormData collectFormData() {
        FormData data = new FormData();

        data.startDate = LocalDate.parse(startDateField.getText());
        data.weeks = (int) weeksSpinner.getValue();
        data.daySpacing = (int) daySpacingSpinner.getValue();
        data.weekSpacing = (int) weekSpacingSpinner.getValue();
        data.account = accountField.getText();
        data.phone = phoneField.getText();

        data.announcements = new ArrayList<>();
        for (JTextArea ta : announcementsPanel.getAnnouncementAreas()) {
            String text = ta.getText().trim();
            if (!text.isEmpty()) {
                data.announcements.add(new Announcement(text));
            }
        }

        for (DayPanel dp : dayPanels) {
            LocalDate date = dp.getDate();
            String dayName = date.getDayOfWeek()
                    .getDisplayName(java.time.format.TextStyle.FULL, new Locale("pl", "PL"));
            String holiday = dp.getHolidayName();
            Day day = new Day(date, dayName, holiday);

            List<String> hours = dp.getEventHours();
            List<String> intentions = dp.getEventIntentions();

            for (int i = 0; i < hours.size(); i++) {
                String hour = hours.get(i);
                String intention = intentions.get(i);
                if (!hour.isEmpty() || !intention.isEmpty()) {
                    day.events.add(new Event(hour, intention));
                }
            }

            data.days.add(day);
        }

        return data;
    }
}
