package Calculo;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;
import java.awt.Color;

public class Calculadora extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel Calculadora;
    private JTextField txt_num1;
    private JTextField txt_num2;
    private JLabel Operacao;
    private JTextField Resultado;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Calculadora frame = new Calculadora();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Calculadora() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        Calculadora = new JPanel();
        Calculadora.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(Calculadora);
        Calculadora.setLayout(null);

        txt_num1 = new JTextField();
        txt_num1.setBounds(106, 31, 99, 20);
        Calculadora.add(txt_num1);
        txt_num1.setColumns(10);

        txt_num2 = new JTextField();
        txt_num2.setColumns(10);
        txt_num2.setBounds(106, 65, 99, 20);
        Calculadora.add(txt_num2);

        JLabel lblNum1 = new JLabel("Num 1:");
        lblNum1.setBounds(46, 34, 67, 14);
        Calculadora.add(lblNum1);

        JLabel lblNum2 = new JLabel("Num 2:");
        lblNum2.setBounds(46, 68, 67, 14);
        Calculadora.add(lblNum2);

        Operacao = new JLabel("");
        Operacao.setBounds(113, 166, 89, 14); 
        Calculadora.add(Operacao);


        JButton btnSoma = new JButton("Soma");
        btnSoma.addActionListener(e -> {
            try {
                double numero1 = Double.parseDouble(txt_num1.getText().trim());
                double numero2 = Double.parseDouble(txt_num2.getText().trim());
                double soma = numero1 + numero2;
                
                Operacao.setText("Soma:");
                
                Resultado.setText(String.valueOf(soma));
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Preencha os campos corretamente!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnSoma.setBounds(305, 30, 89, 23);
        Calculadora.add(btnSoma);


        JButton btnSubtrai = new JButton("Subtrai");
        btnSubtrai.addActionListener(e -> {
            try {
                double numero1 = Double.parseDouble(txt_num1.getText().trim());
                double numero2 = Double.parseDouble(txt_num2.getText().trim());
                
                double sub = numero1 - numero2;
                
                Operacao.setText("Subtração:");                
               
                Resultado.setText(String.valueOf(sub));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Preencha os campos corretamente!!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnSubtrai.setBounds(305, 64, 89, 23);
        Calculadora.add(btnSubtrai);

        JButton btnMultiplica = new JButton("Multiplica");
        btnMultiplica.addActionListener(e -> {
            try {
                double numero1 = Double.parseDouble(txt_num1.getText().trim());
                double numero2 = Double.parseDouble(txt_num2.getText().trim());
                
                double mult = numero1 * numero2;
                
                Operacao.setText("Multiplicação:");
                Resultado.setText(String.valueOf(mult));

                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Preencha os campos corretamente!!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnMultiplica.setBounds(305, 98, 89, 23);
        Calculadora.add(btnMultiplica);

        JButton btnDivide = new JButton("Divide");
        btnDivide.addActionListener(e -> {
            try {
                double numero1 = Double.parseDouble(txt_num1.getText().trim());
                double numero2 = Double.parseDouble(txt_num2.getText().trim());
                
                if (numero2 == 0) {
                    JOptionPane.showMessageDialog(null, "Divisão por zero não é permitida!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                double div = numero1 / numero2;
                
                Operacao.setText("Divisão:");
                Resultado.setText(String.valueOf(div));


            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Preencha os campos corretamente!!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnDivide.setBounds(305, 132, 89, 23);
        Calculadora.add(btnDivide);

        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.addActionListener(e -> {
            txt_num1.setText("");
            txt_num2.setText("");
            Operacao.setText("");
        });
        btnLimpar.setBounds(305, 166, 89, 23);
        Calculadora.add(btnLimpar);

        JButton btnSair = new JButton("Sair");
        btnSair.setBackground(new Color(159, 36, 39));
        btnSair.setForeground(new Color(0, 0, 0));
        btnSair.addActionListener(e -> System.exit(0));
        btnSair.setBounds(305, 208, 89, 23);
        Calculadora.add(btnSair);

        JLabel lblResultado = new JLabel("Resultado da");
        lblResultado.setBounds(34, 166, 79, 14);
        Calculadora.add(lblResultado);
        
        Resultado = new JTextField();
        Resultado.setEditable(false);
        Resultado.setText("");
        Resultado.setColumns(10);
        Resultado.setBounds(34, 191, 99, 20);
        Calculadora.add(Resultado);
    }
}
