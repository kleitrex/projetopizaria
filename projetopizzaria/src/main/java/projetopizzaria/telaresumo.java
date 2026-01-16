package projetopizzaria;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class telaresumo {

    private JFrame frame;
    private JTable table;
    private JLabel lblNewLabel;
    private JLabel lblNewLabel_1;
    private JLabel labeldadosentrega;
    private JLabel lblNewLabel_3;
    private JLabel lblNewLabel_4;
    private JLabel lblNewLabel_5;
    private JLabel lblnome;
    private JLabel lblend;
    private JLabel lbltel;
    private JLabel lblbairro;
    private JLabel lblcep;
  //  public String usuario;
    public static String usuario;
    public static String email;
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                telaresumo window = new telaresumo();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the application.
     */
    public telaresumo() {
        initialize();
    }
    public void visivel() {
    	 telaresumo window = new telaresumo();
         window.frame.setVisible(true);
 			
        
    }
    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(0, 128, 255));
        frame.setBounds(100, 100, 624, 646);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        bdados bd = new bdados();
        bd.conectar();
        
       
       
       
        DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"Produto", "Valor"}, 0);
        frame.getContentPane().setLayout(null);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 0, 615, 307);
        frame.getContentPane().add(scrollPane);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        
        lblNewLabel = new JLabel("Nome:");
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel.setBounds(23, 357, 62, 14);
        frame.getContentPane().add(lblNewLabel);
       
        lblNewLabel_1 = new JLabel("Endereço:");
        lblNewLabel_1.setForeground(new Color(255, 255, 255));
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1.setBounds(23, 382, 62, 15);
        frame.getContentPane().add(lblNewLabel_1);
        
        labeldadosentrega = new JLabel("Dados de Entrega:");
        labeldadosentrega.setHorizontalAlignment(SwingConstants.LEFT);
        labeldadosentrega.setForeground(new Color(255, 255, 255));
        labeldadosentrega.setFont(new Font("Arial", Font.BOLD, 18));
        labeldadosentrega.setBounds(23, 318, 175, 28);
        frame.getContentPane().add(labeldadosentrega);
        
        lblNewLabel_3 = new JLabel("Telefone:");
        lblNewLabel_3.setForeground(new Color(255, 255, 255));
        lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_3.setBounds(23, 407, 62, 14);
        frame.getContentPane().add(lblNewLabel_3);
        
        lblNewLabel_4 = new JLabel("Bairro:");
        lblNewLabel_4.setForeground(new Color(255, 255, 255));
        lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_4.setBounds(23, 432, 62, 14);
        frame.getContentPane().add(lblNewLabel_4);
        
        lblNewLabel_5 = new JLabel("CEP:");
        lblNewLabel_5.setForeground(new Color(255, 255, 255));
        lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_5.setBounds(23, 455, 62, 14);
        frame.getContentPane().add(lblNewLabel_5);
        
        lblnome = new JLabel("");
        lblnome.setHorizontalAlignment(SwingConstants.LEFT);
        lblnome.setForeground(new Color(255, 255, 255));
        lblnome.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblnome.setBounds(95, 357, 330, 14);
        frame.getContentPane().add(lblnome);
        
        lblend = new JLabel("");
        lblend.setHorizontalAlignment(SwingConstants.LEFT);
        lblend.setForeground(new Color(255, 255, 255));
        lblend.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblend.setBounds(95, 383, 330, 14);
        frame.getContentPane().add(lblend);
        
        lbltel = new JLabel("");
        lbltel.setHorizontalAlignment(SwingConstants.LEFT);
        lbltel.setForeground(new Color(255, 255, 255));
        lbltel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lbltel.setBounds(95, 408, 330, 14);
        frame.getContentPane().add(lbltel);
        
        lblbairro = new JLabel("");
        lblbairro.setHorizontalAlignment(SwingConstants.LEFT);
        lblbairro.setForeground(new Color(255, 255, 255));
        lblbairro.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblbairro.setBounds(95, 433, 330, 14);
        frame.getContentPane().add(lblbairro);
        
        lblcep = new JLabel("");
        lblcep.setHorizontalAlignment(SwingConstants.LEFT);
        lblcep.setForeground(new Color(255, 255, 255));
        lblcep.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblcep.setBounds(95, 456, 330, 14);
        frame.getContentPane().add(lblcep);
        telalogin tel = new telalogin();
        usuario = tel.usuario;
        
        JButton btnenviarpedido = new JButton("ENVIAR PEDIDO");
        btnenviarpedido.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(bd.buscaremail(usuario)) {
        			email mail = new email();
        			email = bd.email;
            		mail.enviar(email);
            		JOptionPane.showMessageDialog(null,"Pedido enviado com sucesso!\n O comprovante com detalhes de seu pedido foi enviado para seu email.","Aviso",JOptionPane.INFORMATION_MESSAGE);
            		JOptionPane.showMessageDialog(null,"Obrigado pela preferência!\n Seu pedido chegará em instantes.","Aviso",JOptionPane.INFORMATION_MESSAGE);
            		telalogin tel = new telalogin();
         			tel.visivel();
         			frame.dispose();
        		}
        		
        	}
        });
        btnenviarpedido.setBackground(new Color(0, 255, 0));
        btnenviarpedido.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnenviarpedido.setBounds(189, 533, 168, 23);
        frame.getContentPane().add(btnenviarpedido);
        
        JLabel txttotal = new JLabel("Total:");
        txttotal.setForeground(new Color(255, 255, 255));
        txttotal.setFont(new Font("Tahoma", Font.BOLD, 12));
        txttotal.setBounds(23, 480, 46, 14);
        frame.getContentPane().add(txttotal);
        
        JLabel lbltotal = new JLabel("a");
        lbltotal.setHorizontalAlignment(SwingConstants.LEFT);
        lbltotal.setForeground(Color.WHITE);
        lbltotal.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lbltotal.setBounds(95, 481, 330, 14);
        frame.getContentPane().add(lbltotal);
        telacompra tel2 = new telacompra();
        lbltotal.setText(String.valueOf(tel2.vtotal));
        
       
        
      
       
       if(bd.listarcliente(tel.usuario)) {
    	   lblnome.setText(bd.nome);
    	   lbltel.setText(bd.telefone);
    	   lblcep.setText(bd.cep);
    	   lblend.setText(bd.endereco);
    	   lblbairro.setText(bd.bairro);
       }
        ResultSet resultSet = null;
        try {
            bd.conectar();
            resultSet = bd.listarcomanda();
            populateTable(tableModel, resultSet);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Fechar o ResultSet e outros recursos
            try {
                if (resultSet != null) resultSet.close();
              
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        }
    

    private static void populateTable(DefaultTableModel tableModel, ResultSet resultSet) {
        try {
            // Limpar o modelo da tabela antes de adicionar novos dados
            tableModel.setRowCount(0);

            // Adicionar os dados ao modelo da tabela
            while (resultSet.next()) {
                String produto = resultSet.getString("produto");
                Double valor = resultSet.getDouble("valor");
                tableModel.addRow(new Object[]{produto, valor});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}