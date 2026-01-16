package projetopizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Color;

public class pagamentoespecie {

	private JFrame frame;
	private JTextField txtpagamento;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					pagamentoespecie window = new pagamentoespecie();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public pagamentoespecie() {
		initialize();
	}
	public void visivel() {
		pagamentoespecie window = new pagamentoespecie();
		window.frame.setVisible(true);
	}
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(5, 122, 35));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel especie = new JLabel("");
		especie.setBackground(Color.RED);
		especie.setHorizontalAlignment(SwingConstants.CENTER);
		especie.setFont(new Font("Times New Roman", Font.BOLD, 23));
		especie.setBounds(131, 38, 165, 33);
		frame.getContentPane().add(especie);
		telacompra compra = new telacompra();
		especie.setOpaque(true); // Necessário para a cor de fundo aparecer
       especie.setBackground(Color.WHITE);
		especie.setText(String.valueOf(compra.vtotal));
		
		JLabel lblNewLabel = new JLabel("Preço Total:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(30, 38, 100, 38);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblTrocoPara = new JLabel("Troco para:");
		lblTrocoPara.setHorizontalAlignment(SwingConstants.CENTER);
		lblTrocoPara.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTrocoPara.setBounds(30, 91, 94, 31);
		frame.getContentPane().add(lblTrocoPara);
		
		txtpagamento = new JTextField();
		txtpagamento.setForeground(new Color(0, 0, 0));
		txtpagamento.setBackground(new Color(255, 255, 255));
		txtpagamento.setHorizontalAlignment(SwingConstants.CENTER);
		txtpagamento.setFont(new Font("Arial", Font.BOLD, 14));
		txtpagamento.setBounds(131, 97, 165, 20);
		frame.getContentPane().add(txtpagamento);
		txtpagamento.setColumns(10);
		
		JButton btnpagar = new JButton("Pagar");
		btnpagar.setForeground(new Color(0, 0, 0));
		btnpagar.setBackground(new Color(0, 128, 255));
		btnpagar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnpagar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String pagamento = txtpagamento.getText();
				if(pagamento.matches("[0-9]+")) {
				double especie = Double.parseDouble(pagamento);
				if(especie >= compra.vtotal) {
					double troco = especie-compra.vtotal;
					JOptionPane.showMessageDialog(null, "Pagamento realizado com sucesso!\n" + "Seu troco é de: R$ " +troco, "Resultado",JOptionPane.INFORMATION_MESSAGE);
					telaresumo tel = new telaresumo();
					tel.visivel();
					frame.dispose();
				}else {
					JOptionPane.showMessageDialog(null,"Valor insuficiente.","AVISO",JOptionPane.WARNING_MESSAGE);
				}
				}else {
					JOptionPane.showMessageDialog(null,"Digite somente valores!","AVISO",JOptionPane.WARNING_MESSAGE);
				}
				
			}
		});
		btnpagar.setBounds(153, 137, 108, 23);
		frame.getContentPane().add(btnpagar);
		
		JButton btnvoltar = new JButton("Voltar");
		btnvoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int prosseguir = JOptionPane.showConfirmDialog(frame, "Deseja retornar para Forma de Pagamento?","Voltar",JOptionPane.YES_NO_OPTION);
        		if(prosseguir ==JOptionPane.YES_OPTION) {
        			telapagamento tel = new telapagamento();
        			tel.visivel();
        			frame.dispose();
			}
			}
		});
		btnvoltar.setBackground(new Color(251, 4, 90));
		btnvoltar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnvoltar.setBounds(153, 171, 109, 23);
		frame.getContentPane().add(btnvoltar);
		
	}
}
