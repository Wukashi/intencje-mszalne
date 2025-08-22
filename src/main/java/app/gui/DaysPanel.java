package app.gui;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DaysPanel extends JPanel {

    private final List<DayPanel> dayPanels;

    public DaysPanel() {
        this.dayPanels = new ArrayList<>();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public void generateDays(LocalDate startDate, int weeks) {
        removeAll();
        dayPanels.clear();

        for (int i = 0; i < weeks * 7; i++) {
            DayPanel dayPanel = new DayPanel(startDate.plusDays(i));
            dayPanels.add(dayPanel);
            add(dayPanel);
        }

        revalidate();
        repaint();
    }

    public List<DayPanel> getDayPanels() {
        return dayPanels;
    }
}
