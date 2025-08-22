package app.gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DayPanel extends JPanel {

    private final JPanel eventsListPanel;
    private final JTextField holidayNameField;
    private final LocalDate date;

    public DayPanel(LocalDate date) {
        this.date = date;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createTitledBorder(""));

        JPanel datePanel = new JPanel();
        datePanel.setLayout(new BoxLayout(datePanel, BoxLayout.Y_AXIS));
        datePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        String dayName = date.getDayOfWeek()
                .getDisplayName(TextStyle.FULL, new Locale("pl", "PL"));
        JLabel dayLabel = new JLabel(dayName);
        dayLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        datePanel.add(dayLabel);

        JLabel dateLabel = new JLabel(date.toString());
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        datePanel.add(dateLabel);

        JPanel holidayPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        holidayPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        holidayPanel.add(new JLabel("Nazwa święta:"));
        holidayNameField = new JTextField(20);
        holidayPanel.add(holidayNameField);

        add(datePanel);
        add(holidayPanel);

        eventsListPanel = new JPanel();
        eventsListPanel.setLayout(new BoxLayout(eventsListPanel, BoxLayout.Y_AXIS));
        eventsListPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton addEventButton = new JButton("+ Dodaj wydarzenie");
        addEventButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        addEventButton.addActionListener(e -> addEvent());

        add(addEventButton);
        add(eventsListPanel);
    }

    private void addEvent() {
        EventPanel eventPanel = new EventPanel(eventsListPanel);
        eventsListPanel.add(eventPanel);
        eventsListPanel.revalidate();
        eventsListPanel.repaint();
    }

    public LocalDate getDate() {
        return date;
    }

    public String getHolidayName() {
        return holidayNameField.getText().trim();
    }

    public List<String> getEventHours() {
        List<String> hours = new ArrayList<>();
        for (Component c : eventsListPanel.getComponents()) {
            if (c instanceof EventPanel ep) {
                hours.add(ep.getHourField().getText().trim());
            }
        }
        return hours;
    }

    public List<String> getEventIntentions() {
        List<String> intentions = new ArrayList<>();
        for (Component c : eventsListPanel.getComponents()) {
            if (c instanceof EventPanel ep) {
                intentions.add(ep.getIntentionField().getText().trim());
            }
        }
        return intentions;
    }
}
