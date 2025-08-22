package app.gui;

import javax.swing.*;
import java.awt.*;

public class AnnouncementsPanel extends JPanel {

    private final JPanel announcementsList;

    public AnnouncementsPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JButton addAnnouncementButton = new JButton("+ Dodaj ogłoszenie");
        addAnnouncementButton.addActionListener(e -> addAnnouncement());
        add(addAnnouncementButton);

        announcementsList = new JPanel();
        announcementsList.setLayout(new BoxLayout(announcementsList, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(announcementsList);
        scrollPane.setPreferredSize(new Dimension(900, 150));
        add(scrollPane);
    }

    private void addAnnouncement() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextArea textArea = new JTextArea(3, 60);
        JScrollPane scroll = new JScrollPane(textArea);
        JButton removeButton = new JButton("X");

        removeButton.addActionListener(e -> {
            announcementsList.remove(panel);
            announcementsList.revalidate();
            announcementsList.repaint();
        });

        panel.add(scroll);
        panel.add(removeButton);
        announcementsList.add(panel);
        announcementsList.revalidate();
        announcementsList.repaint();
    }

    public java.util.List<JTextArea> getAnnouncementAreas() {
        java.util.List<JTextArea> list = new java.util.ArrayList<>();
        for (Component c : announcementsList.getComponents()) {
            if (c instanceof JPanel panel) {
                for (Component inner : panel.getComponents()) {
                    if (inner instanceof JScrollPane scroll) {
                        JTextArea area = (JTextArea) ((JScrollPane) scroll).getViewport().getView();
                        list.add(area);
                    }
                }
            }
        }
        return list;
    }

}
