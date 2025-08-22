package app.gui;

import javax.swing.*;
import java.awt.*;

public class EventPanel extends JPanel {

    private final JTextField hourField;
    private final JTextField intentionField;
    private final JPanel parentPanel;

    public EventPanel(JPanel parentPanel) {
        this.parentPanel = parentPanel;
        setLayout(new FlowLayout(FlowLayout.LEFT));

        hourField = new JTextField(5);
        intentionField = new JTextField(15);

        add(new JLabel("Godzina:"));
        add(hourField);

        add(new JLabel("Intencja:"));
        add(intentionField);

        JButton removeButton = new JButton("Usuń");
        removeButton.addActionListener(e -> removeFromParent());
        add(removeButton);
    }

    private void removeFromParent() {
        parentPanel.remove(this);
        parentPanel.revalidate();
        parentPanel.repaint();
    }

    public JTextField getHourField() {
        return hourField;
    }

    public JTextField getIntentionField() {
        return intentionField;
    }
}
