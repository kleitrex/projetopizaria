package projetopizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Color;

public class telapagamento {

	private JFrame frame;
	private JTextField txtcalctotal;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telapagamento window = new telapagamento();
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
	public telapagamento() {
		initialize();
	}
	public void visivel() {
		telapagamento window = new telapagamento();
		window.frame.setVisible(true);
	}
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		telacompra compra = new telacompra();
		double valortotal = compra.vtotal;
		frame = new JFrame();
		frame.setBounds(100, 100, 530, 458);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Valor Total :");
		lblNewLabel.setForeground(new Color(245, 255, 250));
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 19));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(168, 59, 169, 38);
		frame.getContentPane().add(lblNewLabel);
		
		txtcalctotal = new JTextField();
		txtcalctotal.setBackground(new Color(255, 255, 255));
		txtcalctotal.setForeground(new Color(0, 0, 0));
		txtcalctotal.setFont(new Font("Tahoma", Font.BOLD, 24));
		txtcalctotal.setHorizontalAlignment(SwingConstants.CENTER);
		txtcalctotal.setBounds(168, 109, 169, 38);
		frame.getContentPane().add(txtcalctotal);
		txtcalctotal.setColumns(10);
		txtcalctotal.setText(String.valueOf(valortotal));
		
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Tahoma", Font.BOLD, 14));
		comboBox.setForeground(new Color(0, 0, 0));
		comboBox.setBackground(new Color(255, 255, 255));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Selecione:", "Espécie.", "Cartão Crédito/Débito.", "PIX.", "Vale Alimentação."}));
		comboBox.setBounds(168, 207, 169, 31);
		frame.getContentPane().add(comboBox);
		
		JLabel lblFormaDePagamento = new JLabel("Forma de Pagamento :");
		lblFormaDePagamento.setForeground(new Color(245, 245, 245));
		lblFormaDePagamento.setHorizontalAlignment(SwingConstants.CENTER);
		lblFormaDePagamento.setFont(new Font("Arial", Font.BOLD, 19));
		lblFormaDePagamento.setBounds(144, 158, 217, 38);
		frame.getContentPane().add(lblFormaDePagamento);
		
		JButton btnavancar = new JButton("Avançar");
		btnavancar.setForeground(new Color(255, 255, 255));
		btnavancar.setBackground(new Color(0, 0, 255));
		btnavancar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(comboBox.getSelectedItem()=="Espécie.") {
			pagamentoespecie tela1 = new pagamentoespecie();
			tela1.visivel();
			frame.dispose();
			
				}else if(comboBox.getSelectedItem()=="Cartão Crédito/Débito.") {
					pagamentocredito tela2 = new pagamentocredito();
					tela2.visivel();
					frame.dispose();
					
				/*}else if(comboBox.getSelectedItem()=="Cartão Débito.") {
					pagamentocardebito tela3 = new pagamentocardebito();
					tela3.visivel();
					frame.dispose();*/
					
				}else if(comboBox.getSelectedItem()=="PIX.") {
					pagamentopix tela3 = new pagamentopix();
					tela3.visivel();
					frame.dispose();
					
				}else if(comboBox.getSelectedItem()=="Vale Alimentação.") {
					pagamentocaraliment tela4 = new pagamentocaraliment();
					tela4.visivel();
					frame.dispose();
				}
			}
		});
		btnavancar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnavancar.setBounds(168, 249, 169, 23);
		frame.getContentPane().add(btnavancar);
		
		JButton btnvoltar = new JButton("Voltar");
		btnvoltar.setBackground(new Color(247, 9, 68));
		btnvoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int prosseguir = JOptionPane.showConfirmDialog(frame, "Deseja retornar para o menu?","Voltar",JOptionPane.YES_NO_OPTION);
        		if(prosseguir ==JOptionPane.YES_OPTION) {
        			telacompra tel = new telacompra();
        			tel.visivel();
        			frame.dispose();
        		}
			}
		});
		btnvoltar.setFont(new Font("Arial", Font.BOLD, 14));
		btnvoltar.setBounds(168, 283, 169, 23);
		frame.getContentPane().add(btnvoltar);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(telapagamento.class.getResource("/conexao/image/tela de fundo 33333.jpg")));
		lblNewLabel_1.setBounds(0, 0, 516, 408);
		frame.getContentPane().add(lblNewLabel_1);
	}
}
