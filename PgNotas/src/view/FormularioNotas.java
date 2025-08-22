package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.JButton;

import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioNotas extends JFrame {
	
	private JLabel lbNome;                                    
	private JTextField txNome1, txNome2, txNome3, txNome4, txDisc;
	private JButton btExibir;
	
	public FormularioNotas () {
		setTitle("Média das notas");
		setSize(900,700); //LARGURA E ALTURA
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(rootPane);
		setResizable(false);
		setLayout(null);
		getContentPane().setBackground(Color.WHITE);
		
		//TEXTO
		lbNome = new JLabel();
		lbNome.setText("Média de Notas");
		lbNome.setBounds(350, 60, 300, 30);
		lbNome.setFont(new Font("Times New Roman", Font.PLAIN, 35));
		add(lbNome);
		
		lbNome = new JLabel();
		lbNome.setText("Digite a Disciplina:");
		lbNome.setBounds(50, 150, 200, 30);
		lbNome.setFont(new Font("Arial", Font.PLAIN, 20));
		add(lbNome);
		
		lbNome = new JLabel();
		lbNome.setText("Digite a 1º nota:");
		lbNome.setBounds(50, 200, 200, 30);
		lbNome.setFont(new Font("Arial", Font.PLAIN, 20));
		add(lbNome);
		
		lbNome = new JLabel();
		lbNome.setText("Digite a 2º nota:");
		lbNome.setBounds(50, 250, 200, 30);
		lbNome.setFont(new Font("Arial", Font.PLAIN, 20));
		add(lbNome);
		
		lbNome = new JLabel();
		lbNome.setText("Digite a 3º nota:");
		lbNome.setBounds(50, 300, 200, 30);
		lbNome.setFont(new Font("Arial", Font.PLAIN, 20));
		add(lbNome);
		
		lbNome = new JLabel();
		lbNome.setText("Digite a 4º nota:");
		lbNome.setBounds(50, 350, 200, 30);
		lbNome.setFont(new Font("Arial", Font.PLAIN, 20));
		add(lbNome);
		
		//CAIXAS DE TEXTO
		txDisc = new JTextField();
		txDisc.setBounds (220, 150, 130, 30);
		txDisc.setFont(new Font("Arial", Font.PLAIN, 20));
		add(txDisc);
		
		txNome1 = new JTextField();
		txNome1.setBounds (200, 200, 130, 30);
		txNome1.setFont(new Font("Arial", Font.PLAIN, 20));
		add(txNome1);
		
		txNome2 = new JTextField();
		txNome2.setBounds (200, 250, 130, 30);
		txNome2.setFont(new Font("Arial", Font.PLAIN, 20));
		add(txNome2);
		
		txNome3 = new JTextField();
		txNome3.setBounds (200, 300, 130, 30);
		txNome3.setFont(new Font("Arial", Font.PLAIN, 20));
		add(txNome3);
		
		txNome4 = new JTextField();
		txNome4.setBounds (200, 350, 130, 30);
		txNome4.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		add(txNome4);
		
		//BOTAO
		btExibir = new JButton();
		btExibir.setText("Exibir Média");
		btExibir.setBounds(350, 450, 170, 30);
		btExibir.setForeground(Color.WHITE);
		btExibir.setBackground(Color.DARK_GRAY);
		btExibir.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		
		//ADICIONAR EVENTO
		
		btExibir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String disc = txDisc.getText();
				double media = (Double.parseDouble(txNome1.getText())
								+ Double.parseDouble(txNome2.getText())
									+ Double.parseDouble(txNome3.getText())
										+ Double.parseDouble(txNome4.getText()))/4;
				JOptionPane.showMessageDialog(null, "Nome da Disciplina: "+ disc +"\n Média Final: " + media);	
			}
		});
		
		add(btExibir);
		setVisible(true); //ULTIMA LINHA DO CONSTRUTOR
	}
}

