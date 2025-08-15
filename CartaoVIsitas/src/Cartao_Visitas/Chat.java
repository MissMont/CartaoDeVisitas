package Cartao_Visitas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;

public class Chat extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txt_mensagem1, txt_mensagem2, txt_mensagem3, txt_mensagem4, txt_mensagem5, txt_mensagem6;
    private JLabel lbRecomendacao;
    private JTextPane txt_mensagem;
    private int contador = 0;
    private JPanel panel;
    private JLabel lblNewLabel, lb_figurinha;
    private JButton btnNewButton;
    private JPanel panelConteudo;
    private JScrollPane scrollPane;
    private JLabel lblNewLabel_1;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Chat frame = new Chat();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Chat() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 369, 611);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(134, 203, 240));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        txt_mensagem = new JTextPane();
        txt_mensagem.setBounds(10, 495, 227, 57);
        contentPane.add(txt_mensagem);

        JButton btn_enviar = new JButton("Enviar");
        btn_enviar.setBounds(247, 495, 75, 23);
        contentPane.add(btn_enviar);

        lbRecomendacao = new JLabel("<html>Recomendações:<br>1) Oi Javier<br>2) Eaí mano Javier<br>3) Bom dia, Javier</html>");
        lbRecomendacao.setForeground(Color.WHITE);
        lbRecomendacao.setBounds(10, 411, 245, 65);
        contentPane.add(lbRecomendacao);

        panel = new JPanel();
        panel.setBackground(new Color(31, 177, 248));
        panel.setBounds(10, 11, 342, 46);
        panel.setLayout(null);
        contentPane.add(panel);

        lblNewLabel = new JLabel("Javier Pitufo - online");
        lblNewLabel.setForeground(Color.WHITE);
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel.setBounds(66, 11, 163, 14);
        panel.add(lblNewLabel);
        
        lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon(Chat.class.getResource("/Cartao_Visitas/iconechat.png")));
        lblNewLabel_1.setBounds(0, 0, 56, 46);
        panel.add(lblNewLabel_1);

        btnNewButton = new JButton("Sair");
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        	}
        });
        btnNewButton.setBounds(247, 529, 75, 23);
        contentPane.add(btnNewButton);

        panelConteudo = new JPanel();
        panelConteudo.setLayout(null);
        panelConteudo.setPreferredSize(new Dimension(320, 600));
        panelConteudo.setBackground(new Color(134, 203, 240));

        scrollPane = new JScrollPane(panelConteudo);
        scrollPane.setBounds(10, 68, 342, 328);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        contentPane.add(scrollPane);

        txt_mensagem1 = criarCampoTexto(79, 11, 217, 46);
        txt_mensagem2 = criarCampoTexto(10, 69, 209, 46);
        txt_mensagem3 = criarCampoTexto(79, 126, 217, 46);
        txt_mensagem4 = criarCampoTexto(10, 183, 209, 46);
        txt_mensagem5 = criarCampoTexto(93, 240, 203, 46);
        txt_mensagem6 = criarCampoTexto(10, 297, 209, 46);

        panelConteudo.add(txt_mensagem1);
        panelConteudo.add(txt_mensagem2);
        panelConteudo.add(txt_mensagem3);
        panelConteudo.add(txt_mensagem4);
        panelConteudo.add(txt_mensagem5);
        panelConteudo.add(txt_mensagem6);

        lb_figurinha = new JLabel("");
        lb_figurinha.setBounds(229, 354, 67, 74);
        lb_figurinha.setIcon(new ImageIcon(Chat.class.getResource("/Cartao_Visitas/ae.png")));
        lb_figurinha.setVisible(false);
        panelConteudo.add(lb_figurinha);

        btn_enviar.addActionListener(e -> processarMensagem());
    }

    private JTextField criarCampoTexto(int x, int y, int w, int h) {
        JTextField campo = new JTextField();
        campo.setBounds(x, y, w, h);
        campo.setEditable(false);
        campo.setVisible(false);
        campo.setColumns(10);
        return campo;
    }

    private void processarMensagem() {
        String textoUsuario = txt_mensagem.getText().trim();

        if (textoUsuario.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Você precisa escrever algo pra enviar pra Javier");
            return;
        }

        txt_mensagem.setText("");

        switch (contador) {
            case 0:
                if (textoUsuario.equalsIgnoreCase("Oi Javier") ||
                    textoUsuario.equalsIgnoreCase("Eaí mano Javier") ||
                    textoUsuario.equalsIgnoreCase("Bom dia, Javier")) {

                    txt_mensagem1.setText(textoUsuario);
                    txt_mensagem1.setVisible(true);

                    txt_mensagem2.setText("Javier: Eaí qual a boa hoje?");
                    txt_mensagem2.setVisible(true);
                    contador++;

                    lbRecomendacao.setText("<html>Recomendações:<br>1) Vem construir um muro pra mim<br>2) Tá podendo levantar laje?<br>3) Vai trabalhar não vagabundo?</html>");
                    rolarAteOFim();

                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, use uma das recomendações.");
                }
                break;

            case 1:
                if (textoUsuario.equalsIgnoreCase("Vem construir um muro pra mim") ||
                    textoUsuario.equalsIgnoreCase("Tá podendo levantar laje?") ||
                    textoUsuario.equalsIgnoreCase("Vai trabalhar não vagabundo?")) {

                    txt_mensagem3.setText(textoUsuario);
                    txt_mensagem3.setVisible(true);

                    txt_mensagem4.setText("Javier: Só se me pagar");
                    txt_mensagem4.setVisible(true);
                    contador++;

                    lbRecomendacao.setText("<html>Recomendações:<br>1) Duas coxinhas e uma coca 2l gelada<br>2) Tem desconto no pix? <br>3) Se eu gostar do trabalho eu pago</html>");
                    rolarAteOFim();

                } else {
                    JOptionPane.showMessageDialog(null, "Mensagem inválida! Por favor, use uma das recomendações.");
                }
                break;

            case 2:
                if (textoUsuario.equalsIgnoreCase("Duas coxinhas e uma coca 2l gelada") ||
                    textoUsuario.equalsIgnoreCase("Tem desconto no pix?") ||
                    textoUsuario.equalsIgnoreCase("Se eu gostar do trabalho eu pago")) {

                    txt_mensagem5.setText(textoUsuario);
                    txt_mensagem5.setVisible(true);

                    txt_mensagem6.setText("Javier: Amanhã tô aí");
                    txt_mensagem6.setVisible(true);

                    lbRecomendacao.setText("");
                    lb_figurinha.setVisible(true);
                    rolarAteOFim();

                } else {
                    JOptionPane.showMessageDialog(null, "Mensagem inválida! Por favor, use uma das recomendações.");
                }
                break;

            default:
                contador = 0;
                break;
        }
    }

    private void rolarAteOFim() {
        JScrollBar scrollBar = scrollPane.getVerticalScrollBar();
        scrollBar.setValue(scrollBar.getMaximum());
    }
}
