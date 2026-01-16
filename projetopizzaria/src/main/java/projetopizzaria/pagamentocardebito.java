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

public class pagamentocardebito {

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
					pagamentocardebito window = new pagamentocardebito();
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
	public pagamentocardebito() {
		initialize();
	}
	public void visivel() {
		pagamentocardebito window = new pagamentocardebito();
		window.frame.setVisible(true);
	}
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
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
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1.setBounds(18, 71, 80, 24);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Data Venc:");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1_1.setBounds(18, 100, 80, 24);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Cod CVV:");
		lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_1_2.setBounds(18, 131, 80, 24);
		frame.getContentPane().add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2 = new JLabel("Nome Titular:");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_2.setBounds(18, 167, 92, 24);
		frame.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Preencha os campos para o cadastro:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_3.setBounds(18, 22, 406, 38);
		frame.getContentPane().add(lblNewLabel_3);
		
		JButton btncadastrocartao = new JButton("Cadastrar");
		btncadastrocartao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String valcartao= txtncartao.getText();
				String nome = txtntitular.getText();
				String cvv = txtdtvenc.getText();
				validarcartao tela = new validarcartao();
				if(tela.isValidCardNumber(valcartao)) {
					if(nome.matches("[A-Za-z ]+")) {
						
							JOptionPane.showMessageDialog(null, "Pagamento realizado com sucesso!","Aviso.",JOptionPane.INFORMATION_MESSAGE);
						
					
					}else {
						JOptionPane.showMessageDialog(null, "Nome inválido!","Erro",JOptionPane.ERROR_MESSAGE);
					}
				}else {
					JOptionPane.showMessageDialog(null, "Número de cartão inválido!","Erro",JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btncadastrocartao.setFont(new Font("Tahoma", Font.BOLD, 14));
		btncadastrocartao.setBounds(108, 202, 121, 23);
		frame.getContentPane().add(btncadastrocartao);
		
		//txtncartao = new JFormattedTextField();
		txtncartao.setBounds(108, 73, 121, 20);
		frame.getContentPane().add(txtncartao);
		
		//txtdtvenc = new JFormattedTextField();
		txtdtvenc.setBounds(108, 103, 121, 20);
		frame.getContentPane().add(txtdtvenc);
		
		//txtcvv = new JFormattedTextField();
		txtcvv.setBounds(108, 134, 121, 20);
		frame.getContentPane().add(txtcvv);
		
		txtntitular = new JFormattedTextField();
		txtntitular.setBounds(108, 170, 121, 20);
		frame.getContentPane().add(txtntitular);
	}
}
