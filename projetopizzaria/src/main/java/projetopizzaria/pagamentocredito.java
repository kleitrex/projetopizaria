package projetopizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.text.MaskFormatter;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class pagamentocredito {

	private JFrame frame;
	JFormattedTextField txtncartao;
	JFormattedTextField txtdtvenc;
	JFormattedTextField txtcvv;
	JFormattedTextField txtntitular;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					pagamentocredito window = new pagamentocredito();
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
	public pagamentocredito() {
		initialize();
	}
	public void visivel() {
		pagamentocredito window = new pagamentocredito();
		window.frame.setVisible(true);
	}
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(34, 55, 157));
		frame.setBounds(100, 100, 450, 349);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		MaskFormatter mask,mask2,mask3;
		try {
			mask = new MaskFormatter("################");
			txtncartao = new JFormattedTextField(mask);
			mask2 = new MaskFormatter("##/####");
			txtdtvenc = new JFormattedTextField(mask2);
			mask3 = new MaskFormatter("###");
			txtcvv = new JFormattedTextField(mask3);
			
		}catch(Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage(),"erro",JOptionPane.ERROR_MESSAGE);
		}
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(71, 44, 52, -7);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nº do Cartão:");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1.setBounds(85, 71, 80, 24);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Data Venc:");
		lblNewLabel_1_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1_1.setBounds(85, 97, 80, 24);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Cod CVV:");
		lblNewLabel_1_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1_2.setBounds(85, 132, 80, 24);
		frame.getContentPane().add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2 = new JLabel("Nome Titular:");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(85, 167, 92, 24);
		frame.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Preencha os campos para o cadastro:");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_3.setBounds(18, 22, 406, 38);
		frame.getContentPane().add(lblNewLabel_3);
		
		JButton btncadastrocartao = new JButton("Cadastrar");
		btncadastrocartao.setForeground(new Color(0, 0, 0));
		btncadastrocartao.setBackground(new Color(0, 128, 255));
		btncadastrocartao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String valcartao= txtncartao.getText();
				String nome = txtntitular.getText();
				String cvv = txtdtvenc.getText();
				validarcartao tela = new validarcartao();
				if(tela.isValidCardNumber(valcartao)) {
					if(nome.matches("[A-Za-z ]+")) {
						
							JOptionPane.showMessageDialog(null, "Cartão cadastrado com sucesso!","Aviso.",JOptionPane.INFORMATION_MESSAGE);
							telaresumo tel = new telaresumo();
							tel.visivel();
							frame.dispose();
					}else {
						JOptionPane.showMessageDialog(null, "Nome inválido!","Erro",JOptionPane.ERROR_MESSAGE);
					}
				}else {
					JOptionPane.showMessageDialog(null, "Número de cartão inválido!","Erro",JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btncadastrocartao.setFont(new Font("Tahoma", Font.BOLD, 14));
		btncadastrocartao.setBounds(187, 202, 121, 23);
		frame.getContentPane().add(btncadastrocartao);
		
		//txtncartao = new JFormattedTextField();
		txtncartao.setBounds(187, 73, 121, 20);
		frame.getContentPane().add(txtncartao);
		
		//txtdtvenc = new JFormattedTextField();
		txtdtvenc.setBounds(187, 107, 121, 20);
		frame.getContentPane().add(txtdtvenc);
		
		//txtcvv = new JFormattedTextField();
		txtcvv.setBounds(187, 138, 121, 20);
		frame.getContentPane().add(txtcvv);
		
		txtntitular = new JFormattedTextField();
		txtntitular.setBounds(187, 171, 121, 20);
		frame.getContentPane().add(txtntitular);
		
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
		btnvoltar.setBackground(new Color(245, 10, 56));
		btnvoltar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnvoltar.setBounds(187, 236, 120, 23);
		frame.getContentPane().add(btnvoltar);
	}
}
