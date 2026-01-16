package projetopizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.ImageIcon;

public class telalogin {
    private JFrame frame;
    private JTextField txtLogin;
    private JPasswordField txtSenha;
   // public String usuario;
    public static String usuario;

    // Método principal para iniciar a aplicação
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    telalogin window = new telalogin();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    // Construtor da classe
    public telalogin() {
        initialize();
    }

    // Tornar a janela visível
    public void visivel() {
        telalogin window = new telalogin();
        window.frame.setVisible(true);
    }

    // Inicializa o conteúdo do frame
    private void initialize() {
        bdados bd = new bdados();
        bd.conectar();
      
        frame = new JFrame();
        frame.setBounds(100, 100, 705, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        // Configurações dos componentes
        JLabel labellogin = new JLabel("LOGIN:");
        labellogin.setForeground(new Color(255, 255, 255));
        labellogin.setFont(new Font("Tahoma", Font.BOLD, 13));
        labellogin.setHorizontalAlignment(SwingConstants.CENTER);
        labellogin.setBounds(442, 136, 54, 14);
        frame.getContentPane().add(labellogin);

        JLabel lblSenha = new JLabel("SENHA:");
        lblSenha.setForeground(new Color(255, 255, 255));
        lblSenha.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblSenha.setHorizontalAlignment(SwingConstants.CENTER);
        lblSenha.setBounds(442, 167, 54, 14);
        frame.getContentPane().add(lblSenha);

        txtLogin = new JTextField();
        txtLogin.setBounds(501, 130, 151, 20);
        frame.getContentPane().add(txtLogin);
        txtLogin.setColumns(10);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(501, 161, 151, 20);
        frame.getContentPane().add(txtSenha);

        JButton btnCadastrar = new JButton("CADASTRAR");
        btnCadastrar.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnCadastrar.setBackground(new Color(0, 255, 0));
        btnCadastrar.setForeground(new Color(0, 0, 0));
        btnCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                telacadastro tel = new telacadastro();
                tel.visivel();
                frame.dispose();
            }
        });
        btnCadastrar.setBounds(425, 237, 227, 23);
        frame.getContentPane().add(btnCadastrar);

        JButton btnEntrar = new JButton("ENTRAR");
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bd.conectar();
                usuario = txtLogin.getText();
                
                String senha = new String(txtSenha.getPassword());
                if (bd.verificarLogin(usuario, senha)) {
                	 bd.limparcomanda();
                    telacompra tel = new telacompra();
                    tel.visivel();
                    frame.dispose();
                  
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Usuário ou senha inválidos", "Aviso", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnEntrar.setForeground(new Color(255, 255, 255));
        btnEntrar.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnEntrar.setBackground(new Color(15, 57, 227));
        btnEntrar.setBounds(425, 203, 227, 23);
        frame.getContentPane().add(btnEntrar);

        JLabel labeltexto = new JLabel("PARA COMEÇARMOS, FAÇA O LOGIN OU CADASTRE-SE.");
        labeltexto.setForeground(new Color(128, 255, 255));
        labeltexto.setBackground(Color.DARK_GRAY);
        labeltexto.setHorizontalAlignment(SwingConstants.CENTER);
        labeltexto.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labeltexto.setBounds(80, 52, 552, 35);
        frame.getContentPane().add(labeltexto);

        JLabel labeltexto1 = new JLabel("OLÁ, SEJA BEM-VINDO À PIZZARIA CRIAS DO SENAC!");
        labeltexto1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labeltexto1.setHorizontalAlignment(SwingConstants.CENTER);
        labeltexto1.setForeground(new Color(255, 255, 255));
        labeltexto1.setBounds(79, 11, 532, 30);
        frame.getContentPane().add(labeltexto1);

        JLabel lblNewLabel_2 = new JLabel("");
        lblNewLabel_2.setIcon(new ImageIcon(telalogin.class.getResource("/conexao/image/fundo para loguin.png")));
        lblNewLabel_2.setBounds(0, 0, 689, 481);
        frame.getContentPane().add(lblNewLabel_2);
    }
    
    
}
