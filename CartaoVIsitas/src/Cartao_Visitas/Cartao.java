package Cartao_Visitas;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.*;

public class Cartao extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel Panel;
	private JTextField txt_mensagem;
	private JTable TabelaFudida;
	private JScrollPane scrollPane;
	private Chat Chat;
	
	

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Cartao frame = new Cartao();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Cartao() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 643, 523);
		setLocationRelativeTo(null);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("Arquivo");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Abrir Cartão de Visita");
		mntmNewMenuItem_1.setAccelerator(KeyStroke.getKeyStroke('C', InputEvent.CTRL_DOWN_MASK));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CartaoDeVisitas CartaoDeVisitas = new CartaoDeVisitas();
				CartaoDeVisitas.setVisible(true);
				
			}
		});
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Mensagem");
		mntmNewMenuItem.setAccelerator(KeyStroke.getKeyStroke('M', InputEvent.CTRL_DOWN_MASK));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, "Mensagem muito importante na qual você com certeza não perdeu tempo lendo!!");
			}
		});
		mnNewMenu.add(mntmNewMenuItem);
		mnNewMenu.add(mntmNewMenuItem_1);

		JMenu mnNewMenu_1 = new JMenu("Ajuda");
		menuBar.add(mnNewMenu_1);

		Panel = new JPanel();
		Panel.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(Panel);
		Panel.setLayout(null);

		JSeparator separator = new JSeparator();
		separator.setBounds(0, 166, 627, 14);
		Panel.add(separator);

		JLabel lblNewLabel = new JLabel("Digite uma Mensagem: ");
		lblNewLabel.setBounds(24, 76, 134, 14);
		Panel.add(lblNewLabel);

		txt_mensagem = new JTextField();
		txt_mensagem.setBounds(24, 101, 241, 20);
		Panel.add(txt_mensagem);
		txt_mensagem.setColumns(10);

		JButton btnMensagem = new JButton("Mostra Mensagem");
		btnMensagem.addActionListener(e -> {
			String mensagem = txt_mensagem.getText().trim();
			JOptionPane.showMessageDialog(null, mensagem);
		});
		btnMensagem.setBounds(22, 132, 156, 23);
		Panel.add(btnMensagem);

		JComboBox<String> CoresTabela = new JComboBox<>();
		CoresTabela.setModel(new DefaultComboBoxModel<>(new String[] {
				"Selecione uma cor para a Tabela", "Azul", "Verde", "Amarelo", "Vermelho"
		}));
		CoresTabela.setBounds(376, 133, 241, 22);
		Panel.add(CoresTabela);

		JCheckBox check_jornal = new JCheckBox("Jornal");
		check_jornal.setBounds(26, 187, 97, 23);
		Panel.add(check_jornal);

		JCheckBox check_revista = new JCheckBox("Revista");
		check_revista.setBounds(26, 213, 97, 23);
		Panel.add(check_revista);

		JCheckBox check_CDDVD = new JCheckBox("CD/DVD");
		check_CDDVD.setBounds(26, 239, 97, 23);
		Panel.add(check_CDDVD);

		JButton btnNewButton_1 = new JButton("Itens Selecionados");
		btnNewButton_1.addActionListener(e -> {
			StringBuilder itensSelecionados = new StringBuilder();

			if (check_jornal.isSelected()) itensSelecionados.append("Jornal\n");
			if (check_revista.isSelected()) itensSelecionados.append("Revista\n");
			if (check_CDDVD.isSelected()) itensSelecionados.append("CD/DVD\n");

			if (itensSelecionados.length() > 0) {
				JOptionPane.showMessageDialog(null, "Itens selecionados:\n" + itensSelecionados);
			} else {
				JOptionPane.showMessageDialog(null, "Nenhum item selecionado.");
			}
		});
		btnNewButton_1.setBounds(129, 213, 156, 23);
		Panel.add(btnNewButton_1);

		JRadioButton Masculino = new JRadioButton("Masculino");
		Masculino.setBounds(24, 325, 109, 23);
		Panel.add(Masculino);

		JRadioButton Feminino = new JRadioButton("Feminino");
		Feminino.setBounds(26, 352, 109, 23);
		Panel.add(Feminino);

		JEditorPane Sexo = new JEditorPane();
		Sexo.setEditable(false);
		Sexo.setBounds(139, 325, 146, 80);
		Panel.add(Sexo);

		JButton btnNewButton_2 = new JButton("Inserir");
		btnNewButton_2.addActionListener(e -> {
			if (Masculino.isSelected()) {
				Sexo.setText("Você é homem");
			} else if (Feminino.isSelected()) {
				Sexo.setText("Você é mulher");
			}
		});
		btnNewButton_2.setBounds(26, 382, 89, 23);
		Panel.add(btnNewButton_2);

		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(0, 416, 627, 14);
		Panel.add(separator_1);

		ButtonGroup grupoSexo = new ButtonGroup();
		grupoSexo.add(Feminino);
		grupoSexo.add(Masculino);

		JButton btnSair = new JButton("Sair");
		btnSair.setToolTipText("Vai fechar a tela");
		btnSair.setBounds(528, 427, 89, 23);
		btnSair.addActionListener(e -> System.exit(0));
		Panel.add(btnSair);

		JEditorPane Pane_one = new JEditorPane();
		Pane_one.setBounds(324, 182, 146, 181);
		Panel.add(Pane_one);

		JEditorPane Pane_two = new JEditorPane();
		Pane_two.setEditable(false);
		Pane_two.setBounds(473, 182, 146, 181);
		Panel.add(Pane_two);

		JButton btnNewButton_3 = new JButton("Confirma");
		btnNewButton_3.addActionListener(e -> {
			String PaneOne = Pane_one.getText().trim();
			Pane_two.setText(PaneOne);
			Pane_one.setText(null);
		});
		btnNewButton_3.setBounds(419, 374, 109, 23);
		Panel.add(btnNewButton_3);

		TabelaFudida = new JTable();
		TabelaFudida.setModel(new DefaultTableModel(
				new Object[][] {
						{ 1, "Petri" },
						{ 2, "Francini" },
						{ 3, "Claudia" },
						{ 4, "Talita" },
				},
				new String[] {
						"Código", "Nome"
				}
		));

		scrollPane = new JScrollPane(TabelaFudida);
		scrollPane.setBounds(324, 11, 293, 96);
		Panel.add(scrollPane);

		CoresTabela.addActionListener(e -> {
			String corSelecionada = (String) CoresTabela.getSelectedItem();
			Color cor = Color.WHITE;

			switch (corSelecionada) {
				case "Azul":
					cor = Color.BLUE;
					break;
				case "Verde":
					cor = Color.GREEN;
					break;
				case "Amarelo":
					cor = Color.YELLOW;
					break;
				case "Vermelho":
					cor = Color.RED;
					break;
			}

			TabelaFudida.setBackground(cor);
			scrollPane.getViewport().setBackground(cor);
		});
	}
}
