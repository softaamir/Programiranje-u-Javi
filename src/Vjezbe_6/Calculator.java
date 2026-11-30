package Vjezbe_6;

import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionListener;

public class Calculator {
    private JPanel glavniPanel;
    private JTextField ekran;
    private JButton btn0, btn1, btn2, btn3, btn4;
    private JButton btn5, btn6, btn7, btn8, btn9;
    private JButton btnPlus, btnMinus, btnPuta, btnPodijeli;
    private JButton btnOstatak, btnPostotak, btnAbs;
    private JButton btnReset, btnTacka, btnRezultat;

    private double spremljeniBroj = 0;
    private String racunskaOperacija = "";
    private boolean noviUnos = true;

    public Calculator() {
        ActionListener unos = e -> unesiBroj(((JButton) e.getSource()).getText());
        btn0.addActionListener(unos);
        btn1.addActionListener(unos);
        btn2.addActionListener(unos);
        btn3.addActionListener(unos);
        btn4.addActionListener(unos);
        btn5.addActionListener(unos);
        btn6.addActionListener(unos);
        btn7.addActionListener(unos);
        btn8.addActionListener(unos);
        btn9.addActionListener(unos);

        btnPlus.addActionListener(e -> odaberiOperaciju("+"));
        btnMinus.addActionListener(e -> odaberiOperaciju("-"));
        btnPuta.addActionListener(e -> odaberiOperaciju("*"));
        btnPodijeli.addActionListener(e -> odaberiOperaciju("/"));
        btnOstatak.addActionListener(e -> odaberiOperaciju("%"));

        btnTacka.addActionListener(e -> unesiTacku());
        btnRezultat.addActionListener(e -> izracunaj());
        btnReset.addActionListener(e -> ponisti());
        btnAbs.addActionListener(e -> promijeniVrijednost(true));
        btnPostotak.addActionListener(e -> promijeniVrijednost(false));

        ekran.setEditable(false);
        ekran.setHorizontalAlignment(JTextField.RIGHT);
        ekran.setFont(new Font("SansSerif", Font.BOLD, 26));
        ponisti();
    }

    private void unesiBroj(String broj) {
        if (noviUnos || ekran.getText().equals("0")) {
            ekran.setText(broj);
            noviUnos = false;
        } else {
            ekran.setText(ekran.getText() + broj);
        }
    }

    private void unesiTacku() {
        if (noviUnos) {
            ekran.setText("0.");
            noviUnos = false;
        } else if (!ekran.getText().contains(".")) {
            ekran.setText(ekran.getText() + ".");
        }
    }

    private void ponisti() {
        ekran.setText("0");
        spremljeniBroj = 0;
        racunskaOperacija = "";
        noviUnos = true;
    }

    private void odaberiOperaciju(String znak) {
        if (ekran.getText().equals("Greska")) {
            return;
        }
        if (!racunskaOperacija.isEmpty() && !noviUnos) {
            izracunaj();
        }
        if (ekran.getText().equals("Greska")) {
            return;
        }
        spremljeniBroj = Double.parseDouble(ekran.getText());
        racunskaOperacija = znak;
        noviUnos = true;
    }

    private void izracunaj() {
        if (racunskaOperacija.isEmpty() || noviUnos) {
            return;
        }

        double uneseniBroj = Double.parseDouble(ekran.getText());
        double rezultat = 0;

        switch (racunskaOperacija) {
            case "+":
                rezultat = spremljeniBroj + uneseniBroj;
                break;
            case "-":
                rezultat = spremljeniBroj - uneseniBroj;
                break;
            case "*":
                rezultat = spremljeniBroj * uneseniBroj;
                break;
            case "/":
                if (uneseniBroj == 0) {
                    prikaziGresku();
                    return;
                }
                rezultat = spremljeniBroj / uneseniBroj;
                break;
            case "%":
                if (uneseniBroj == 0) {
                    prikaziGresku();
                    return;
                }
                rezultat = spremljeniBroj % uneseniBroj;
                break;
        }

        ekran.setText(String.valueOf(rezultat));
        spremljeniBroj = rezultat;
        racunskaOperacija = "";
        noviUnos = true;
    }

    private void prikaziGresku() {
        ponisti();
        ekran.setText("Greska");
    }

    private void promijeniVrijednost(boolean apsolutna) {
        if (ekran.getText().equals("Greska")) {
            return;
        }
        double vrijednost = Double.parseDouble(ekran.getText());
        if (apsolutna) {
            vrijednost = Math.abs(vrijednost);
        } else {
            vrijednost = vrijednost / 100;
        }
        ekran.setText(String.valueOf(vrijednost));
        noviUnos = racunskaOperacija.isEmpty();
    }

    public static void main(String[] args) {
        JFrame prozor = new JFrame("Moj kalkulator");
        prozor.setContentPane(new Calculator().glavniPanel);
        prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        prozor.setSize(500, 460);
        prozor.setLocationRelativeTo(null);
        prozor.setResizable(true);
        prozor.setVisible(true);
    }
}
