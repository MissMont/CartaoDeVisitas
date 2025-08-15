package Cartao_Visitas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CartaoDeVisitas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CartaoDeVisitas frame = new CartaoDeVisitas();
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
	public CartaoDeVisitas() {
		setTitle("tarjeta de presentación de pitufo");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 826, 456);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(104, 169, 234));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(CartaoDeVisitas.class.getResource("/Cartao_Visitas/pitufinoVisita.png")));
		lblNewLabel.setBounds(489, 0, 297, 388);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setIcon(new ImageIcon(CartaoDeVisitas.class.getResource("/Cartao_Visitas/QrCode.png")));
		lblNewLabel_1.setBounds(23, 273, 122, 122);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Javier Pitufo ");
		lblNewLabel_2.setFont(new Font("Comic Sans MS", Font.PLAIN, 34));
		lblNewLabel_2.setBounds(50, 38, 229, 61);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Pedreiro");
		lblNewLabel_3.setFont(new Font("Nirmala UI Semilight", Font.PLAIN, 16));
		lblNewLabel_3.setBounds(50, 88, 112, 36);
		contentPane.add(lblNewLabel_3);
		
		JButton btnNewButton = new JButton("Verso do Cartão");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				VersoCartao verso = new VersoCartao();
				verso.setVisible(true);		
				verso.setLocationRelativeTo(null);
				verso.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				
				
			}
		});
		btnNewButton.setBounds(658, 383, 128, 23);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("(91) 1233-7854");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Telefone telefone = new Telefone();
				telefone.setVisible(true);				
				
				Timer timer = new Timer(15000, new ActionListener() {
		            @Override
		            public void actionPerformed(ActionEvent evt) {
		                JavierLigando jl = new JavierLigando();
		                jl.setVisible(true);
		            }
		        });
		        timer.setRepeats(false);
		        timer.start();
				
			}
		});
		btnNewButton_1.setBounds(50, 147, 297, 23);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Endereço Javier");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				EnderecoJavier endereco = new EnderecoJavier();
				endereco.setVisible(true);
				
			}
		});
		btnNewButton_1_1.setBounds(50, 181, 297, 23);
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("ConversarComJavier@P-email.com.br");
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Chat chat = new Chat();
				chat.setVisible(true);
				setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				
			}
		});
		btnNewButton_1_2.setBounds(50, 217, 297, 23);
		contentPane.add(btnNewButton_1_2);

	}
}
