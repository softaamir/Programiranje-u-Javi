package Vjezbe_7;

import javax.swing.*;

public class Ocjena {
    private JPanel glavniPanel;
    private JTextField imeStudenta;
    private JTextField bodoviPrvi;
    private JTextField bodoviDrugi;
    private JTextField bodoviTest;
    private JTextField zbirBodova;
    private JTextField konacnaOcjena;
    private JTextField statusIspita;
    private JButton dugmeIzracunaj;

    public Ocjena() {
        zbirBodova.setEditable(false);
        konacnaOcjena.setEditable(false);
        statusIspita.setEditable(false);
        dugmeIzracunaj.addActionListener(e -> obradiBodove());
    }

    private void obradiBodove() {
        try {
            int prvi = Integer.parseInt(bodoviPrvi.getText().trim());
            int drugi = Integer.parseInt(bodoviDrugi.getText().trim());
            int test = Integer.parseInt(bodoviTest.getText().trim());
            if (prvi < 0 || drugi < 0 || test < 0 || prvi > 100 || drugi > 100 || test > 100) {
                prikaziGresku("Neispravni bodovi!");
                return;
            }
            int ukupno = prvi + drugi + test;
            if (ukupno > 100) {
                prikaziGresku("Najvise 100 bodova!");
                return;
            }
            int ocjena = odrediOcjenu(ukupno);
            zbirBodova.setText(String.valueOf(ukupno));
            konacnaOcjena.setText(String.valueOf(ocjena));
            statusIspita.setText(ocjena >= 6 ? "Polozio" : "Nije polozio");
        } catch (NumberFormatException e) {
            prikaziGresku("Unesite cijele brojeve!");
        }
    }

    private int odrediOcjenu(int bodovi) {
        if (bodovi >= 95) return 10;
        if (bodovi >= 85) return 9;
        if (bodovi >= 75) return 8;
        if (bodovi >= 65) return 7;
        if (bodovi >= 55) return 6;
        return 5;
    }

    private void prikaziGresku(String poruka) {
        zbirBodova.setText("");
        konacnaOcjena.setText("");
        statusIspita.setText(poruka);
    }

    public static void main(String[] args) {
        JFrame prozor = new JFrame("Obracun ocjene");
        prozor.setContentPane(new Ocjena().glavniPanel);
        prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        prozor.pack();
        prozor.setLocationRelativeTo(null);
        prozor.setResizable(false);
        prozor.setVisible(true);
    }
}
