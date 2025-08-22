package app.gui;

import app.model.Announcement;
import app.util.FormDataCollector;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private final DaysPanel daysPanel;
    private final SettingsPanel settingsPanel;
    private final AnnouncementsPanel announcementsPanel;
    private final TopPanel topPanel;
    private FormDataCollector collector;

    public MainFrame() {
        setTitle("Intencje Mszalne");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLayout(new BorderLayout());

        topPanel = new TopPanel(this);
        add(topPanel, BorderLayout.NORTH);

        daysPanel = new DaysPanel();
        JScrollPane daysScroll = new JScrollPane(daysPanel);
        add(daysScroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));

        announcementsPanel = new AnnouncementsPanel();
        bottomPanel.add(announcementsPanel);

        settingsPanel = new SettingsPanel();
        bottomPanel.add(settingsPanel);

        add(bottomPanel, BorderLayout.SOUTH);


        initCollector();
    }

    private void initCollector() {
        java.util.List<Announcement> announcementList = new ArrayList<>();

        for (JTextArea ta : announcementsPanel.getAnnouncementAreas()) {
            String text = ta.getText().trim();
            if (!text.isEmpty()) {
                announcementList.add(new Announcement(text));
            }
        }

        collector = new FormDataCollector(
                topPanel.getStartDateField(),
                topPanel.getWeeksSpinner(),
                settingsPanel.getDaySpacingSpinner(),
                settingsPanel.getWeekSpacingSpinner(),
                settingsPanel.getAccountField(),
                settingsPanel.getPhoneField(),
                daysPanel.getDayPanels(),
                announcementList
        );
    }

    public FormDataCollector getCollector() {
        return collector;
    }

    public DaysPanel getDaysPanel() {
        return daysPanel;
    }
}
