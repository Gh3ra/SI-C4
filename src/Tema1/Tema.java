package Tema1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Tema extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Tema frame = new Tema();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Tema() {
        setTitle("Calculator de buzunar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 300, 400);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new BorderLayout(10, 10));
        setContentPane(contentPane);

       
        textField = new JTextField();
        textField.setEditable(false);
        textField.setHorizontalAlignment(SwingConstants.RIGHT);
        textField.setFont(new Font("Arial", Font.BOLD, 24));
        contentPane.add(textField, BorderLayout.NORTH);

        
        JPanel panelButoane = new JPanel();
        panelButoane.setLayout(new GridLayout(4, 4, 10, 10));
        contentPane.add(panelButoane, BorderLayout.CENTER);

    
        String[] butoane = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String text : butoane) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(new ActiuneButon());
            panelButoane.add(btn);
        }
    }

 
    private class ActiuneButon implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();

            if (cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
                
                textField.setText(textField.getText() + cmd);
            } else if (cmd == "C") {
                
                textField.setText("");
                num1 = num2 = result = 0;
            } else if (cmd == "=") {
                try {
                    num2 = Double.parseDouble(textField.getText());

                    switch (operator) {
                        case '+': result = num1 + num2; break;
                        case '-': result = num1 - num2; break;
                        case '*': result = num1 * num2; break;
                        case '/':
                            if (num2 == 0) result = 0; 
                            else result = num1 / num2;
                            break;
                    }

                    textField.setText(String.valueOf(result));

                } catch (Exception ex) {
                    textField.setText("Eroare");
                }
            } else {
                // Operator (+ - * /)
                try {
                    num1 = Double.parseDouble(textField.getText());
                    operator = cmd.charAt(0);
                    textField.setText("");
                } catch (Exception ex) {
                    textField.setText("Eroare");
                }
            }
        }
    }
}
