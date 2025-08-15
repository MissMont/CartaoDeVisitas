package Cartao_Visitas;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class JavierLigando extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Clip clip;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                JavierLigando frame = new JavierLigando();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public JavierLigando() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 329, 396);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setBackground(new Color(134, 203, 240));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblNewLabel_1_1 = new JLabel("(91) 1233-7854");
        lblNewLabel_1_1.setBounds(106, 79, 96, 14);
        contentPane.add(lblNewLabel_1_1);

        JLabel lblNewLabel_1 = new JLabel("Javier Pitufo");
        lblNewLabel_1.setForeground(Color.BLACK);
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 25));
        lblNewLabel_1.setBounds(68, 29, 189, 64);
        contentPane.add(lblNewLabel_1);

        JButton desligar = new JButton("");
        desligar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pararSom();
                dispose();
            }
        });
        desligar.setIcon(new ImageIcon(JavierLigando.class.getResource("/Cartao_Visitas/desligando.png")));
        desligar.setBounds(68, 277, 64, 57);
        contentPane.add(desligar);

        JButton atender = new JButton("");
        atender.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pararSom();
                tocarSomLoop("/Cartao_Visitas/pitufos.wav");
            }
        });
        atender.setIcon(new ImageIcon(JavierLigando.class.getResource("/Cartao_Visitas/atender.png")));
        atender.setBounds(183, 277, 64, 57);
        contentPane.add(atender);

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(JavierLigando.class.getResource("/Cartao_Visitas/pitufinoVisita.png")));
        lblNewLabel.setBounds(0, 0, 313, 363);
        contentPane.add(lblNewLabel);

        tocarSomLoop("/Cartao_Visitas/JavierLigando.wav");

        // Garante que som será parado ao fechar pela janela
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                pararSom();
            }
        });
    }

    private void tocarSomLoop(String caminhoSom) {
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
}
