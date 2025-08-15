package Cartao_Visitas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;

public class Telefone extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Clip clip;  

	private void tocarSom(String caminhoSom) {
	    try {
	        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(caminhoSom));
	        clip = AudioSystem.getClip();
	        clip.open(audioInputStream);
	        clip.loop(Clip.LOOP_CONTINUOUSLY); 
	        clip.start();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private void pararSom() {
	    if (clip != null && clip.isRunning()) {
	        clip.stop();
	        clip.close();
	    }
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Telefone frame = new Telefone();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Telefone() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 329, 394);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(134, 203, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		tocarSom("/Cartao_Visitas/ligando.wav");

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				
			}
		});

		JLabel lblNewLabel = new JLabel("Javier Pitufo");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		setLocationRelativeTo(null);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(70, 20, 189, 64);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_2 = new JLabel("ligando...");
		lblNewLabel_2.setForeground(Color.BLACK);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel_2.setBounds(111, 188, 148, 64);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_1 = new JLabel("(91) 1233-7854");
		lblNewLabel_1.setBounds(107, 67, 96, 14);
		contentPane.add(lblNewLabel_1);
		
		JButton desligar = new JButton("");
        desligar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        		pararSom();
        	}
        });
        desligar.setIcon(new ImageIcon(JavierLigando.class.getResource("/Cartao_Visitas/desligando.png")));
        desligar.setBounds(121, 272, 64, 57);
        contentPane.add(desligar);

		JLabel background = new JLabel(new ImageIcon(getClass().getResource("/Cartao_Visitas/PitufinoVisita.png")));
		background.setBounds(-12, -47, 338, 457);
		contentPane.add(background);

		
	}
}
