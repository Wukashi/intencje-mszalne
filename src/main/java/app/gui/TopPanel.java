package app.gui;

import app.model.FormData;
import app.util.PdfGenerator;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class TopPanel extends JPanel {
    private final JTextField startDateField;
    private final JSpinner weeksSpinner;
    private final MainFrame frame;

    public TopPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new FlowLayout(FlowLayout.LEFT));

        add(new JLabel("Data początkowa (YYYY-MM-DD):"));
        startDateField = new JTextField(10);
        add(startDateField);

        add(new JLabel("Ilość tygodni:"));
        weeksSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 52, 1));
        add(weeksSpinner);

        JButton generateButton = new JButton("Generuj");
        generateButton.addActionListener(e -> generateDays());
        add(generateButton);

        JButton pdfButton = new JButton("Eksportuj PDF");
        pdfButton.addActionListener(e -> exportPdf());
        add(pdfButton);
    }

    private void generateDays() {
        try {
            LocalDate startDate = LocalDate.parse(startDateField.getText());
            int weeks = (int) weeksSpinner.getValue();
            frame.getDaysPanel().generateDays(startDate, weeks);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Niepoprawny format daty.");
        }
    }

    private void exportPdf() {
        FormData data = frame.getCollector().collectFormData();
        if (data.days.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Brak danych do wygenerowania PDF.");
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Wybierz miejsce zapisu PDF");
        fileChooser.setSelectedFile(new java.io.File("plan.pdf"));
        int option = fileChooser.showSaveDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            String path = fileChooser.getSelectedFile().getAbsolutePath();
            if (!path.toLowerCase().endsWith(".pdf")) {
                path += ".pdf";
            }

            try {
                PdfGenerator.generatePdf(data, path);
                JOptionPane.showMessageDialog(this, "PDF wygenerowany: " + path);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Błąd przy generowaniu PDF: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    public JTextField getStartDateField() {
        return startDateField;
    }

    public JSpinner getWeeksSpinner() {
        return weeksSpinner;
    }
}
