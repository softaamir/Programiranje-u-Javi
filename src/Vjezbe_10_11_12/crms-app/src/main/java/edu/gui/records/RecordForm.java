package edu.gui.records;

import edu.model.CriminalRecord;
import edu.service.CriminalRecordService;

import javax.swing.*;
import java.awt.*;

abstract class RecordForm extends JFrame {
    protected final CriminalRecordService service = new CriminalRecordService();
    protected final JPanel buttons = new JPanel();
    private final JTextField name = new JTextField(20);
    private final JTextField crime = new JTextField();
    private final JTextField sentence = new JTextField();
    private final JComboBox<String> gender = new JComboBox<>(
            new String[]{"Male", "Female", "Other", "Unknown"});
    private final JTextField nationality = new JTextField();
    private final JTextField bail = new JTextField();
    private final JTextField jail = new JTextField();

    protected RecordForm(String title) {
        super(title);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel fields = new JPanel(new GridLayout(0, 2, 8, 8));
        fields.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        fields.add(new JLabel("Name"));
        fields.add(name);
        fields.add(new JLabel("Crime"));
        fields.add(crime);
        fields.add(new JLabel("Sentence (Years)"));
        fields.add(sentence);
        fields.add(new JLabel("Gender"));
        fields.add(gender);
        fields.add(new JLabel("Nationality"));
        fields.add(nationality);
        fields.add(new JLabel("Bail Status"));
        fields.add(bail);
        fields.add(new JLabel("Jail Term"));
        fields.add(jail);
        add(fields, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    protected CriminalRecord readRecord() {
        if (name.getText().isBlank() || crime.getText().isBlank()
                || sentence.getText().isBlank() || nationality.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Name, Crime, Sentence and Nationality are required.");
            return null;
        }
        try {
            int years = Integer.parseInt(sentence.getText().trim());
            if (years < 0) {
                JOptionPane.showMessageDialog(this, "Sentence cannot be negative.");
                return null;
            }
            return new CriminalRecord(null, name.getText().trim(), crime.getText().trim(),
                    years, (String) gender.getSelectedItem(), nationality.getText().trim(),
                    bail.getText().trim(), jail.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Sentence (Years) must be a valid number.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    protected void fillForm(CriminalRecord record) {
        name.setText(record.getName());
        crime.setText(record.getCrime());
        sentence.setText(Integer.toString(record.getSentenceYears()));
        gender.setSelectedItem(record.getGender());
        nationality.setText(record.getNationality());
        bail.setText(record.getBailStatus());
        jail.setText(record.getJailTerm());
    }

    protected void clearForm() {
        fillForm(new CriminalRecord());
        sentence.setText("");
        gender.setSelectedIndex(0);
    }

    protected void addButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> {
            try {
                action.run();
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttons.add(button);
    }
}
