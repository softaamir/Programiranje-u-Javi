package edu.gui.records;

import edu.model.CriminalRecord;

import javax.swing.*;
import java.awt.*;

public class EditRecordsWindow extends RecordForm {
    private final JTextField recordId = new JTextField(26);
    private CriminalRecord loadedRecord;

    public EditRecordsWindow() {
        super("Edit Criminal Records");
        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Record ID"));
        searchPanel.add(recordId);
        JButton search = new JButton("Search");
        search.addActionListener(e -> searchRecord());
        searchPanel.add(search);
        add(searchPanel, BorderLayout.NORTH);
        addButton("Update Record", this::updateRecord);
        addButton("Delete Record", this::deleteRecord);
        addButton("Clear Form", this::clearForm);
        addButton("Exit", this::dispose);
        pack();
        setLocationRelativeTo(null);
    }

    private void searchRecord() {
        String id = recordId.getText().trim();
        loadedRecord = null;
        super.clearForm();
        try {
            loadedRecord = service.findRecordByAppId(id).orElse(null);
            if (loadedRecord == null) {
                JOptionPane.showMessageDialog(this, "Record not found.");
            } else {
                fillForm(loadedRecord);
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Search Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean hasLoadedRecord() {
        if (loadedRecord == null || !loadedRecord.getRecordId().equals(recordId.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Search for the record first.");
            return false;
        }
        return true;
    }

    private void updateRecord() {
        if (!hasLoadedRecord()) {
            return;
        }
        CriminalRecord record = readRecord();
        if (record != null) {
            record.setRecordId(loadedRecord.getRecordId());
            boolean updated = service.updateRecord(loadedRecord.getId(), record);
            JOptionPane.showMessageDialog(this, updated ? "Record updated." : "Record not found.");
            clearForm();
        }
    }

    private void deleteRecord() {
        if (!hasLoadedRecord()) {
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete record " + loadedRecord.getRecordId() + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            boolean deleted = service.deleteRecord(loadedRecord.getId());
            JOptionPane.showMessageDialog(this, deleted ? "Record deleted." : "Record not found.");
            clearForm();
        }
    }

    @Override
    protected void clearForm() {
        super.clearForm();
        recordId.setText("");
        loadedRecord = null;
    }
}
