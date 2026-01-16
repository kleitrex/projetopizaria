package projetopizzaria;

import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JTextPane;
import javax.swing.JButton;
import javax.swing.JDialog;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class pagamentopix {
	private JDialog loadingDialog;
	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					pagamentopix window = new pagamentopix();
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
	public pagamentopix() {
		initialize();
	}
	public void visivel() {
		pagamentopix window = new pagamentopix();
		window.frame.setVisible(true);
	}
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(255, 255, 255));
		frame.setBounds(100, 100, 597, 573);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel labelpix = new JLabel("");
		labelpix.setIcon(new ImageIcon(pagamentopix.class.getResource("/conexao/image/qrcode.jpeg")));
		labelpix.setBounds(133, 59, 300, 280);
		frame.getContentPane().add(labelpix);
		
		JTextPane codigopix = new JTextPane();
		codigopix.setFont(new Font("Tahoma", Font.BOLD, 12));
		codigopix.setText("00020126470014br.gov.bcb.pix0125denis.silvace@hotmail.com5204000053039865802BR5922Denis Pereira Da Silva6009Sao Paulo62070503***630425B8");
		codigopix.setBounds(10, 350, 540, 44);
		frame.getContentPane().add(codigopix);
		
		JButton btnqrcodepix = new JButton("Pagar QR Code");
		btnqrcodepix.setForeground(new Color(0, 0, 0));
		btnqrcodepix.setBackground(new Color(0, 128, 255));
		btnqrcodepix.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnqrcodepix.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String textToCopy = codigopix.getText();
                
                // Cria um objeto StringSelection com o texto
                StringSelection stringSelection = new StringSelection(textToCopy);
                
                // Obtém o clipboard do sistema
                Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                
                // Coloca o texto no clipboard
                clipboard.setContents(stringSelection, null);
                
                // Opcional: mostra uma mensagem para confirmar que o texto foi copiado
                //JOptionPane.showMessageDialog(frame, "Texto copiado para a área de transferência.");
                // Mostrar o primeiro JOptionPane
               // JOptionPane.showMessageDialog(frame, "Aguarde uns instantes...");
                showLoadingDialog();
                new Thread(() -> {
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                    // Mostrar o segundo JOptionPane após o atraso
                    SwingUtilities.invokeLater(() -> {if (loadingDialog != null && loadingDialog.isVisible()) {
                        loadingDialog.dispose();
                    }
                    int option = JOptionPane.showConfirmDialog(frame, "Pagamento efetuado com sucesso!", "Sucesso", JOptionPane.DEFAULT_OPTION);
                    if (option == JOptionPane.OK_OPTION) {
                    	telaresumo tel = new telaresumo();
    					tel.visivel();
    					frame.dispose();
                    }
                    });
                }).start();
                
                }
		});
		btnqrcodepix.setBounds(197, 405, 163, 23);
		frame.getContentPane().add(btnqrcodepix);
		
		JLabel txtTexto = new JLabel("Faça a leitura do QR Code ou copie a chave Pix para realizar o pagamento.");
		txtTexto.setBackground(new Color(255, 255, 255));
		txtTexto.setForeground(new Color(0, 0, 0));
		txtTexto.setHorizontalAlignment(SwingConstants.CENTER);
		txtTexto.setFont(new Font("Tahoma", Font.BOLD, 14));
		txtTexto.setBounds(20, 11, 530, 37);
		frame.getContentPane().add(txtTexto);
		
		JButton btnchavepix = new JButton("Copiar Chave PIX");
		btnchavepix.setForeground(new Color(0, 0, 0));
		btnchavepix.setBackground(new Color(0, 128, 255));
		btnchavepix.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(frame, "Texto copiado para a área de transferência.");
				telaresumo tel = new telaresumo();
				tel.visivel();
				frame.dispose();
			}
		});
		btnchavepix.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnchavepix.setBounds(197, 439, 163, 23);
		frame.getContentPane().add(btnchavepix);
		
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
		btnvoltar.setBackground(new Color(249, 6, 55));
		btnvoltar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnvoltar.setBounds(197, 473, 163, 23);
		frame.getContentPane().add(btnvoltar);
	}
	private void showLoadingDialog() {
        // Cria um JDialog para mostrar a mensagem de carregamento
        loadingDialog = new JDialog(frame, "Aguarde", false);
        loadingDialog.setSize(200, 100);
        loadingDialog.setLocationRelativeTo(frame);
        loadingDialog.getContentPane().setLayout(new BorderLayout());
        JLabel label = new JLabel("Aguarde uns instantes...", SwingConstants.CENTER);
        loadingDialog.getContentPane().add(label, BorderLayout.CENTER);
        loadingDialog.setVisible(true);
    }
}
