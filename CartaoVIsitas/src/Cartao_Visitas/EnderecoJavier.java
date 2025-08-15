package Cartao_Visitas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;

public class EnderecoJavier extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EnderecoJavier frame = new EnderecoJavier();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public EnderecoJavier() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 885, 532);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JCheckBox localatual = new JCheckBox("Mostrar Localização Atual");
		localatual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(localatual.isSelected()) {
					LocalizacaoAtual local = new LocalizacaoAtual();
					local.setVisible(true); 
				}else {
					LocalizacaoAtual local = new LocalizacaoAtual();
					local.setVisible(false); 
				}
					
			}
		});
		localatual.setBounds(31, 445, 195, 23);
		contentPane.add(localatual);
		
		JLabel icone = new JLabel("");
		icone.setIcon(new ImageIcon(EnderecoJavier.class.getResource("/Cartao_Visitas/icone.png")));
		icone.setBounds(435, 78, 64, 89);
		icone.setVisible(false);
		contentPane.add(icone);
		
		JCheckBox casaJavier = new JCheckBox("Mostrar endereço do Javier");
		casaJavier.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(casaJavier.isSelected()) {
					icone.setVisible(true);
				}else {
					icone.setVisible(false);
				}
				
				
			}
		});
		casaJavier.setBounds(31, 411, 195, 23);
		contentPane.add(casaJavier);
		setLocationRelativeTo(null);
		
		JButton btnNewButton = new JButton("Sair");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnNewButton.setBounds(770, 11, 89, 23);
		contentPane.add(btnNewButton);		
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(EnderecoJavier.class.getResource("/Cartao_Visitas/mapa.png")));
		lblNewLabel.setBounds(0, 0, 869, 493);
		contentPane.add(lblNewLabel);
		
		
		
		
		


	}
}
