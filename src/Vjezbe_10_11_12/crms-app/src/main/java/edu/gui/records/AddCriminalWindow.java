package edu.gui.records;

import edu.model.CriminalRecord;

import javax.swing.*;

public class AddCriminalWindow extends RecordForm {
    public AddCriminalWindow() {
        super("Add Criminal Record");
        addButton("Add Record", this::addRecord);
        addButton("Clear", this::clearForm);
        addButton("Exit", this::dispose);
        pack();
        setLocationRelativeTo(null);
    }

    private void addRecord() {
        CriminalRecord record = readRecord();
        if (record != null) {
            CriminalRecord addedRecord = service.addRecord(record);
            JOptionPane.showMessageDialog(this, "Record ID: " + addedRecord.getRecordId());
            clearForm();
        }
    }
}
