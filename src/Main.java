import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Main {

    static CardLayout cardLayout;
    static JPanel Panelasli;

    public static void main(String[] args) {

        JFrame frame = new JFrame("BMI Calculator");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        Panelasli = new JPanel(cardLayout);

        JPanel safheKhoshamad = new JPanel();
        safheKhoshamad.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel nameLabel = new JLabel("Hamed Mohammadian", SwingConstants.CENTER);
        JLabel labelKhoshamad = new JLabel("Welcome to BMI Calculator", SwingConstants.CENTER);
        JLabel labelRahnama = new JLabel("Press Start to continue", SwingConstants.CENTER);

        JButton dokmeStart = new JButton("Start");

        safheKhoshamad.add(nameLabel);
        safheKhoshamad.add(labelKhoshamad);
        safheKhoshamad.add(labelRahnama);
        safheKhoshamad.add(dokmeStart);

        JPanel safheBMI = new JPanel();
        safheBMI.setLayout(new GridLayout(5, 2, 5, 5));

        JLabel labelGhad = new JLabel("Height (cm):");
        JTextField fieldGhad = new JTextField();

        JLabel labelVazn = new JLabel("Weight (kg):");
        JTextField fieldVazn = new JTextField();

        JLabel labelBMI = new JLabel("BMI:");
        JLabel valueBMI = new JLabel("");

        JLabel labelVaziyat = new JLabel("Status:");
        JLabel valueVaziyat = new JLabel("");

        JButton dokmeMohasebe = new JButton("Calculate");

        dokmeMohasebe.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {

                try {
                    double ghad =
                            Double.parseDouble(fieldGhad.getText()) / 100;
                    double vazn =
                            Double.parseDouble(fieldVazn.getText());

                    double bmi = vazn / (ghad * ghad);

                    valueBMI.setText(String.format("%.2f", bmi));

                    if (bmi < 18.5)
                        valueVaziyat.setText("Underweight");
                    else if (bmi < 25)
                        valueVaziyat.setText("Normal");
                    else if (bmi < 30)
                        valueVaziyat.setText("Overweight");
                    else
                        valueVaziyat.setText("Obese");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "faghat adad baradar!");
                }
            }
        });

        dokmeStart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(Panelasli, "BMI");
            }
        });

        safheBMI.add(labelGhad);
        safheBMI.add(fieldGhad);

        safheBMI.add(labelVazn);
        safheBMI.add(fieldVazn);

        safheBMI.add(dokmeMohasebe);
        safheBMI.add(new JLabel(""));

        safheBMI.add(labelBMI);
        safheBMI.add(valueBMI);

        safheBMI.add(labelVaziyat);
        safheBMI.add(valueVaziyat);

        Panelasli.add(safheKhoshamad, "WELCOME");
        Panelasli.add(safheBMI, "BMI");

        frame.add(Panelasli);
        frame.setVisible(true);
    }
}
