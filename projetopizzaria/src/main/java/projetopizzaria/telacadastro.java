package projetopizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.MaskFormatter;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.ImageIcon;
import java.awt.Color;

public class telacadastro {

	private JFrame frame;
	private JTextField txtNome;
	private JTextField txtUsu;
	private JTextField txtTel;
	private JTextField txtEnd;
	private JPasswordField txtSen;
	private JTextField txtBairro;
	private JTextField txtCep;
	private JTextField txtComp;
	private JTextField txtEmail;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telacadastro window = new telacadastro();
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
	public telacadastro() {
		initialize();
	}

	public void visivel() {
		telacadastro window = new telacadastro();
		window.frame.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(0, 128, 255));
		frame.setBounds(100, 100, 414, 503);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel labelnome = new JLabel("Nome:");
		labelnome.setHorizontalAlignment(SwingConstants.LEFT);
		labelnome.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelnome.setBounds(69, 58, 74, 14);
		frame.getContentPane().add(labelnome);

		txtNome = new JTextField();
		txtNome.setBounds(142, 52, 150, 20);
		frame.getContentPane().add(txtNome);
		txtNome.setColumns(10);

		JLabel labelusuario = new JLabel("Usuario:");
		labelusuario.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelusuario.setBounds(69, 317, 57, 14);
		frame.getContentPane().add(labelusuario);

		txtUsu = new JTextField();
		txtUsu.setColumns(10);
		txtUsu.setBounds(130, 316, 167, 20);
		frame.getContentPane().add(txtUsu);

		JLabel labelsenha = new JLabel("Senha:");
		labelsenha.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelsenha.setBounds(74, 355, 48, 14);
		frame.getContentPane().add(labelsenha);
		MaskFormatter mask,mask2;
		try {
			mask = new MaskFormatter("(##) 9####-####");
			txtTel = new JFormattedTextField(mask);
			mask2 = new MaskFormatter("#####-###");
			txtCep = new JFormattedTextField(mask2);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Erro ao formatar", "erro", JOptionPane.ERROR_MESSAGE);
		}
		JLabel labeltelefone = new JLabel("Telefone: ");
		labeltelefone.setHorizontalAlignment(SwingConstants.LEFT);
		labeltelefone.setFont(new Font("Tahoma", Font.BOLD, 14));
		labeltelefone.setBounds(69, 86, 74, 14);
		frame.getContentPane().add(labeltelefone);
		// JFormattedTextField txtTel = new JFormattedTextField();
		txtTel.setBounds(142, 83, 150, 17);
		frame.getContentPane().add(txtTel);

		JLabel labelendereco = new JLabel("Endereço:");
		labelendereco.setHorizontalAlignment(SwingConstants.LEFT);
		labelendereco.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelendereco.setBounds(69, 138, 74, 14);
		frame.getContentPane().add(labelendereco);

		txtEnd = new JTextField();
		txtEnd.setColumns(10);
		txtEnd.setBounds(142, 138, 150, 20);
		frame.getContentPane().add(txtEnd);

		JLabel lblNewLabel_2 = new JLabel("Preencha os Campos abaixo:");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setBounds(20, 11, 372, 30);
		frame.getContentPane().add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Escolha Login e Senha:");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setBounds(10, 269, 372, 37);
		frame.getContentPane().add(lblNewLabel_3);

		JButton btncadastrar = new JButton("Cadastrar");
		btncadastrar.setForeground(new Color(255, 255, 255));
		btncadastrar.setBackground(new Color(0, 0, 255));
		btncadastrar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btncadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				bdados bd = new bdados();
				bd.conectar();
				String Nome = txtNome.getText();
				String Tel = txtTel.getText();
				String Endereco = txtEnd.getText();
				String Bairro = txtBairro.getText();
				String CEP = txtCep.getText();
				String Comp = txtComp.getText();
				String Email = txtEmail.getText();
				String Login = txtUsu.getText();
				String Senha = txtSen.getText();
				if (Nome.isEmpty() == false && Tel.isEmpty() == false && Endereco.isEmpty() == false
						&& Login.isEmpty() == false && Senha.isEmpty() == false && Bairro.isEmpty() == false && CEP.isEmpty() == false && Email.isEmpty() == false) {
					if (Nome.matches("[A-Za-z ]+")) {
					if(Email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
					if(CEP.matches("^[0-9]{5}-[0-9]{3}$")) {
						
							
						
						if (bd.verificarUsuario(Login)) {
							bd.inserirCliente(Nome, Tel, Endereco, Bairro, CEP, Comp, Login, Senha, Email);
							JOptionPane.showMessageDialog(null, "usuário cadastrado com sucesso!","Cadastro",JOptionPane.INFORMATION_MESSAGE);
							telalogin tel = new telalogin();
							tel.visivel();
							frame.dispose();
						} else {
							JOptionPane.showMessageDialog(null, "Usuário já cadastrado", "Erro",JOptionPane.ERROR_MESSAGE);
						}
						} else {
							JOptionPane.showMessageDialog(null, "CEP inválido", "Erro",JOptionPane.ERROR_MESSAGE);
						}
					}else {
						JOptionPane.showMessageDialog(null, "Email inválido", "Erro", JOptionPane.ERROR_MESSAGE);
					}
					}else {
						JOptionPane.showMessageDialog(null, "Nome inválido", "Erro", JOptionPane.ERROR_MESSAGE);
					}
				} else {
					JOptionPane.showMessageDialog(null, "Não pode fica campos vazios", "Erro",
							JOptionPane.ERROR_MESSAGE);
			
				}
			}
		});
		btncadastrar.setBounds(142, 380, 111, 23);
		frame.getContentPane().add(btncadastrar);

		JFormattedTextField formattedTextField = new JFormattedTextField();
		formattedTextField.setBounds(302, 287, 7, -18);
		frame.getContentPane().add(formattedTextField);

		txtSen = new JPasswordField();
		txtSen.setBounds(130, 349, 167, 20);
		frame.getContentPane().add(txtSen);
		
		JLabel labelbairro = new JLabel("Bairro:");
		labelbairro.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelbairro.setHorizontalAlignment(SwingConstants.LEFT);
		labelbairro.setForeground(new Color(0, 0, 0));
		labelbairro.setBounds(69, 167, 74, 14);
		frame.getContentPane().add(labelbairro);
		
		JLabel labelcep = new JLabel("CEP:");
		labelcep.setHorizontalAlignment(SwingConstants.LEFT);
		labelcep.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelcep.setBounds(69, 113, 74, 14);
		frame.getContentPane().add(labelcep);
		
		JLabel labelcomp = new JLabel("Comp:");
		labelcomp.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelcomp.setBounds(69, 194, 74, 20);
		frame.getContentPane().add(labelcomp);
		
		txtBairro = new JTextField();
		txtBairro.setBounds(142, 166, 150, 20);
		frame.getContentPane().add(txtBairro);
		txtBairro.setColumns(10);
		
		//txtCep = new JTextField();
		txtCep.setColumns(10);
		txtCep.setBounds(142, 107, 150, 20);
		frame.getContentPane().add(txtCep);
		// Adiciona um DocumentListener ao campo de CEP
        txtCep.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                atualizarInformacoes();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                atualizarInformacoes();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                atualizarInformacoes();
            }
        });
		txtComp = new JTextField();
		txtComp.setColumns(10);
		txtComp.setBounds(142, 194, 150, 20);
		frame.getContentPane().add(txtComp);
		
		JLabel labelemail = new JLabel("Email:");
		labelemail.setFont(new Font("Tahoma", Font.BOLD, 14));
		labelemail.setBounds(69, 225, 74, 20);
		frame.getContentPane().add(labelemail);
		
		txtEmail = new JTextField();
		txtEmail.setColumns(10);
		txtEmail.setBounds(142, 227, 150, 20);
		frame.getContentPane().add(txtEmail);
		
		JButton btnvoltar = new JButton("Voltar");
		btnvoltar.setForeground(new Color(0, 0, 0));
		btnvoltar.setBackground(new Color(245, 10, 45));
		btnvoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int prosseguir = JOptionPane.showConfirmDialog(frame, "Deseja retornar para a tela inicial?","Voltar",JOptionPane.YES_NO_OPTION);
        		if(prosseguir ==JOptionPane.YES_OPTION) {
        			telalogin tel = new telalogin();
        			tel.visivel();
        			frame.dispose();
        		}
			}
		});
		btnvoltar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnvoltar.setBounds(142, 414, 111, 23);
		frame.getContentPane().add(btnvoltar);
		

	}
	private void atualizarInformacoes() {
        String cep = txtCep.getText().trim().replace("-", "").replace(".", "");

        // Verifica se o CEP tem exatamente 8 dígitos
        if (cep.length() != 8 || !cep.matches("\\d+")) {
            // Limpa os campos se o CEP não for válido
            txtEnd.setText("");
            txtBairro.setText("");
            
            return;
        }

        try {
            // Consulta o CEP na API ViaCEP
            String url = "https://viacep.com.br/ws/" + cep + "/json/";
            URL obj = new URL(url);
            HttpURLConnection con = (HttpURLConnection) obj.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder response = new StringBuilder();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Parse JSON response
            JsonObject jsonResponse = JsonParser.parseString(response.toString()).getAsJsonObject();
            if (jsonResponse.has("cadastro") && jsonResponse.get("erro").getAsBoolean()) {
                JOptionPane.showMessageDialog(frame, "cadastro realizado com sucesso.", "cadastro", JOptionPane.ERROR_MESSAGE);
                // Limpa os campos se o CEP não for encontrado
                txtEnd.setText("");
                txtBairro.setText("");
                
            } else {
                String logradouro = jsonResponse.get("logradouro").getAsString();
                String bairro = jsonResponse.get("bairro").getAsString();
                String localidade = jsonResponse.get("localidade").getAsString();
                String uf = jsonResponse.get("uf").getAsString();

                txtEnd.setText(logradouro);
                txtBairro.setText(bairro);
                
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Erro ao buscar o CEP.", "Erro", JOptionPane.ERROR_MESSAGE);
            // Limpa os campos em caso de erro
            txtEnd.setText("");
            txtBairro.setText("");
           
        }
    }

}
