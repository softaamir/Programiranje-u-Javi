package Vjezbe_7;

import javax.swing.*;

public class KonverzijaValuta {
    private JPanel glavniPanel;
    private JTextField poljeIznosa;
    private JComboBox<String> pocetnaValuta;
    private JComboBox<String> ciljnaValuta;
    private JButton dugmePretvori;
    private JLabel rezultat;

    public KonverzijaValuta() {
        String[] valute = {"BAM", "EUR", "USD", "GBP"};
        pocetnaValuta.removeAllItems();
        ciljnaValuta.removeAllItems();
        for (String valuta : valute) {
            pocetnaValuta.addItem(valuta);
            ciljnaValuta.addItem(valuta);
        }
        pocetnaValuta.setSelectedItem("BAM");
        ciljnaValuta.setSelectedItem("EUR");
        dugmePretvori.addActionListener(e -> pretvoriIznos());
    }

    private void pretvoriIznos() {
        String unos = poljeIznosa.getText().trim().replace(',', '.');
        try {
            double iznos = Double.parseDouble(unos);
            if (!Double.isFinite(iznos) || iznos < 0) {
                rezultat.setText("Unesite nenegativan broj!");
                return;
            }
            String iz = (String) pocetnaValuta.getSelectedItem();
            String u = (String) ciljnaValuta.getSelectedItem();
            double pretvoreniIznos = iznos * kurs(iz) / kurs(u);
            rezultat.setText(String.format("%.2f %s", pretvoreniIznos, u));
        } catch (NumberFormatException e) {
            rezultat.setText("Unesite ispravan iznos!");
        }
    }

    // Fiksni kursevi iz zadatka, ne stvarni dnevni kursevi.
    private double kurs(String valuta) {
        switch (valuta) {
            case "EUR": return 1.95;
            case "USD": return 1.79;
            case "GBP": return 1.55;
            default: return 1;
        }
    }

    public static void main(String[] args) {
        JFrame prozor = new JFrame("Pretvaranje valuta");
        prozor.setContentPane(new KonverzijaValuta().glavniPanel);
        prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        prozor.pack();
        prozor.setLocationRelativeTo(null);
        prozor.setResizable(false);
        prozor.setVisible(true);
    }
}
