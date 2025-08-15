package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Principal {

	private JFrame FRN_LosPitufos;
	private JTextField txt_juros;
	private JLabel Lb_idade;
	private JTextField txt_anos;
	private JLabel lb_idade;
	private JTextField txt_deposito;
	private JLabel lb_idade_1;
	private JLabel lb_resultado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal window = new Principal();
					window.FRN_LosPitufos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Principal() {
		initialize();
		this.FRN_LosPitufos.setTitle("Novo nome");

	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		FRN_LosPitufos = new JFrame();
		FRN_LosPitufos.setTitle("Los Pitufos");
		FRN_LosPitufos.getContentPane().setBackground(new Color(98, 151, 193));
		FRN_LosPitufos.setBounds(100, 100, 450, 300);
		FRN_LosPitufos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		FRN_LosPitufos.getContentPane().setLayout(null);
		
		txt_juros = new JTextField();
		txt_juros.setBounds(213, 41, 167, 29);
		FRN_LosPitufos.getContentPane().add(txt_juros);
		txt_juros.setColumns(10);
		
		JButton btn_calcular = new JButton("Calcular");
		btn_calcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
						 String jurosText = txt_juros.getText().trim();
		                 String anosText = txt_anos.getText().trim();
		                 String depositoText = txt_deposito.getText().trim();
		                 
		                 if (jurosText.isEmpty() || anosText.isEmpty() || depositoText.isEmpty()) {
		                     JOptionPane.showMessageDialog(null, "Por favor, preencha todos os campos!", "Erro", JOptionPane.ERROR_MESSAGE);
		                     return;
		                 }
		                 
		                 double Juros = Double.parseDouble(jurosText) / 100.0;
		                 int Anos = Integer.parseInt(anosText);
		                 double Deposito = Double.parseDouble(depositoText);
		                 
		                 if (Juros < 0 || Anos < 0 || Deposito < 0) {
		                     JOptionPane.showMessageDialog(null, "Por favor, insira valores positivos!", "Erro", JOptionPane.ERROR_MESSAGE);
		                     return;
		                 }
		                 
		                 int meses = Anos * 12;
		                 double resultado = 0.0;
		
		                 for (int i = 0; i < meses; i++) {
		                     resultado += Deposito;
		                     resultado += resultado * Juros;
		                 }
		
		                 lb_resultado.setText(String.format("R$ %.2f", resultado));
		                 
					}	catch (NumberFormatException ex) {
	                    JOptionPane.showMessageDialog(null, "Por favor, insira valores válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
	                }
				
			}
		});
		
		btn_calcular.setBounds(302, 214, 89, 23);
		FRN_LosPitufos.getContentPane().add(btn_calcular);
		
		JLabel Lb_juros = new JLabel("Juros ao mês%:");
		Lb_juros.setForeground(new Color(255, 255, 255));
		Lb_juros.setBackground(new Color(128, 0, 255));
		Lb_juros.setBounds(48, 48, 120, 14);
		FRN_LosPitufos.getContentPane().add(Lb_juros);
		
		Lb_idade = new JLabel("Num. de anos:");
		Lb_idade.setForeground(Color.WHITE);
		Lb_idade.setBackground(new Color(128, 0, 255));
		Lb_idade.setBounds(48, 88, 120, 14);
		FRN_LosPitufos.getContentPane().add(Lb_idade);
		
		txt_anos = new JTextField();
		txt_anos.setColumns(10);
		txt_anos.setBounds(213, 81, 167, 29);
		FRN_LosPitufos.getContentPane().add(txt_anos);
		
		lb_idade = new JLabel("Depósito mensal R$:");
		lb_idade.setForeground(Color.WHITE);
		lb_idade.setBackground(new Color(128, 0, 255));
		lb_idade.setBounds(48, 128, 120, 14);
		FRN_LosPitufos.getContentPane().add(lb_idade);
		
		txt_deposito = new JTextField();
		txt_deposito.setColumns(10);
		txt_deposito.setBounds(213, 121, 167, 29);
		FRN_LosPitufos.getContentPane().add(txt_deposito);
		
		lb_idade_1 = new JLabel("Total poupado: ");
		lb_idade_1.setForeground(Color.WHITE);
		lb_idade_1.setBackground(new Color(128, 0, 255));
		lb_idade_1.setBounds(48, 171, 89, 14);
		FRN_LosPitufos.getContentPane().add(lb_idade_1);
		
		lb_resultado = new JLabel("");
		lb_resultado.setForeground(Color.WHITE);
		lb_resultado.setBackground(new Color(128, 0, 255));
		lb_resultado.setBounds(213, 161, 178, 30);
		FRN_LosPitufos.getContentPane().add(lb_resultado);
	}
}
