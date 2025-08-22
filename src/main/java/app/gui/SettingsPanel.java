package app.gui;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {

    private final JSpinner daySpacingSpinner;
    private final JSpinner weekSpacingSpinner;
    private final JTextField accountField;
    private final JTextField phoneField;

    public SettingsPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT));

        add(new JLabel("Odstęp między dniami (px):"));
        daySpacingSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        add(daySpacingSpinner);

        add(new JLabel("Odstęp między tygodniami (px):"));
        weekSpacingSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 200, 1));
        add(weekSpacingSpinner);

        add(new JLabel("Konto parafialne:"));
        accountField = new JTextField(15);
        add(accountField);

        add(new JLabel("Numer telefonu:"));
        phoneField = new JTextField(10);
        add(phoneField);
    }

    public JSpinner getDaySpacingSpinner() {
        return daySpacingSpinner;
    }

    public JSpinner getWeekSpacingSpinner() {
        return weekSpacingSpinner;
    }

    public JTextField getAccountField() {
        return accountField;
    }

    public JTextField getPhoneField() {
        return phoneField;
    }
}
