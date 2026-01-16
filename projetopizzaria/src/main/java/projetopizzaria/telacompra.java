package projetopizzaria;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class telacompra {

    private JFrame frame;
    private JTextField txtTotal;
    static double vtotal ;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton[] removeButtons;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                telacompra window = new telacompra();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the application.
     */
    public telacompra() {
        initialize();
    }

    public void visivel() {
        telacompra window = new telacompra();
        window.frame.setVisible(true);
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        bdados bd = new bdados();
        bd.conectar();
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(60, 179, 113));
        frame.setBounds(100, 100, 1162, 1039);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        
        JComboBox comborefri = new JComboBox();
        comborefri.setFont(new Font("Tahoma", Font.BOLD, 14));
        comborefri.setModel(new DefaultComboBoxModel(new String[] {"Selecione:", "Coca-Cola", "Fanta Laranja", "Fanta Uva", "Sprite", "Guaraná Antartica", "Pepsi"}));
        comborefri.setBounds(336, 934, 148, 22);
        frame.getContentPane().add(comborefri);

        JLabel labelmista = new JLabel("");
        labelmista.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/mista.jpg")));
        labelmista.setBounds(40, 29, 100, 75);
        frame.getContentPane().add(labelmista);

        JLabel labelfrangocatupiry = new JLabel("");
        labelfrangocatupiry.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/frango.jpg")));
        labelfrangocatupiry.setBounds(40, 129, 100, 84);
        frame.getContentPane().add(labelfrangocatupiry);

        JLabel labelcalabresa = new JLabel("");
        labelcalabresa.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/85.Pizza-de-Calabresa-com-Catupiry.jpg")));
        labelcalabresa.setBounds(40, 236, 105, 75);
        frame.getContentPane().add(labelcalabresa);

        JLabel labelcarnedosol = new JLabel("");
        labelcarnedosol.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/Carne do sol (1).jpg")));
        labelcarnedosol.setBounds(40, 356, 100, 75);
        frame.getContentPane().add(labelcarnedosol);

        // Array de botões de remover
        removeButtons = new JButton[4];

        JButton btnadmista = new JButton("Adicionar");
        btnadmista.setBackground(new Color(0, 255, 0));
        btnadmista.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String produto = "Pizza Mista";
                Double valor = 30.00;
             //   bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
            }
        });
        btnadmista.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadmista.setBounds(524, 47, 116, 23);
        frame.getContentPane().add(btnadmista);

        JButton btnremmista = new JButton("Remover");
        btnremmista.setBackground(new Color(255, 128, 0));
        btnremmista.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeItem("Pizza Mista", 30.00);
            }
        });
        btnremmista.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremmista.setBounds(524, 81, 116, 23);
        frame.getContentPane().add(btnremmista);
        removeButtons[0] = btnremmista;

        JButton btnadfrango = new JButton("Adicionar");
        btnadfrango.setBackground(new Color(0, 255, 0));
        btnadfrango.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String produto = "Pizza Frango com Catupiry";
                Double valor = 35.00;
               // bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
            }
        });
        btnadfrango.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadfrango.setBounds(524, 156, 116, 23);
        frame.getContentPane().add(btnadfrango);

        JButton btnremfrango = new JButton("Remover");
        btnremfrango.setBackground(new Color(255, 128, 0));
        btnremfrango.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeItem("Pizza Frango com Catupiry", 35.00);
            }
        });
        btnremfrango.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremfrango.setBounds(524, 190, 116, 23);
        frame.getContentPane().add(btnremfrango);
        removeButtons[1] = btnremfrango;

        JButton btnadcalabresa = new JButton("Adicionar");
        btnadcalabresa.setBackground(new Color(0, 255, 0));
        btnadcalabresa.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String produto = "Pizza Calabresa";
                Double valor = 35.00;
               // bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
            }
        });
        btnadcalabresa.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadcalabresa.setBounds(524, 254, 116, 23);
        frame.getContentPane().add(btnadcalabresa);

        JButton btnremcalabresa = new JButton("Remover");
        btnremcalabresa.setBackground(new Color(255, 128, 0));
        btnremcalabresa.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeItem("Pizza Calabresa", 35.00);
            }
        });
        btnremcalabresa.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremcalabresa.setBounds(524, 288, 116, 23);
        frame.getContentPane().add(btnremcalabresa);
        removeButtons[2] = btnremcalabresa;

        JButton btnadcarnedosol = new JButton("Adicionar");
        btnadcarnedosol.setBackground(new Color(0, 255, 0));
        btnadcarnedosol.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String produto = "Pizza Carne do Sol";
                Double valor = 45.00;
               // bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
            }
        });
        btnadcarnedosol.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadcarnedosol.setBounds(524, 373, 116, 23);
        frame.getContentPane().add(btnadcarnedosol);

        JButton btnremcarnedosol = new JButton("Remover");
        btnremcarnedosol.setBackground(new Color(255, 128, 0));
        btnremcarnedosol.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeItem("Pizza Carne do Sol", 45.00);
            }
        });
        btnremcarnedosol.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremcarnedosol.setBounds(524, 408, 116, 23);
        frame.getContentPane().add(btnremcarnedosol);
        removeButtons[3] = btnremcarnedosol;

        JLabel txtmista = new JLabel("Pizza Mista");
        txtmista.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtmista.setHorizontalAlignment(SwingConstants.LEFT);
        txtmista.setBounds(35, 11, 105, 23);
        frame.getContentPane().add(txtmista);

        JLabel txtfrangocatupiry = new JLabel("Pizza Frango Catupiry");
        txtfrangocatupiry.setHorizontalAlignment(SwingConstants.LEFT);
        txtfrangocatupiry.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtfrangocatupiry.setBounds(35, 105, 204, 29);
        frame.getContentPane().add(txtfrangocatupiry);

        JLabel txtcalabresa = new JLabel("Pizza Calabresa");
        txtcalabresa.setHorizontalAlignment(SwingConstants.LEFT);
        txtcalabresa.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtcalabresa.setBounds(40, 208, 142, 23);
        frame.getContentPane().add(txtcalabresa);

        JLabel txtcarnedosol = new JLabel("Pizza Carne do Sol");
        txtcarnedosol.setHorizontalAlignment(SwingConstants.LEFT);
        txtcarnedosol.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtcarnedosol.setBounds(40, 322, 172, 23);
        frame.getContentPane().add(txtcarnedosol);

        JTextPane txtingmista = new JTextPane();
        txtingmista.setBackground(new Color(60, 179, 113));
        txtingmista.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtingmista.setText("Ingrediente: Mussarela, Presunto, Molho de Tomate e Óregano.\r\nValor: R$ 25,00\r\nTaxa: R$ 5,00");
        txtingmista.setBounds(180, 29, 304, 75);
        frame.getContentPane().add(txtingmista);

        JTextPane txtingfrangocatupiry = new JTextPane();
        txtingfrangocatupiry.setBackground(new Color(60, 179, 113));
        txtingfrangocatupiry.setText("Ingrediente: Mussarela, Molho de Tomate, Óregano, Frango, Catupiry e Maionese especial.\r\nValor: R$ 30,00\r\nTaxa: R$ 5,00");
        txtingfrangocatupiry.setFont(new Font("Tahoma", Font.BOLD, 12));
        txtingfrangocatupiry.setBounds(180, 138, 304, 75);
        frame.getContentPane().add(txtingfrangocatupiry);

        JTextPane txtingcalabresa = new JTextPane();
        txtingcalabresa.setBackground(new Color(60, 179, 113));
        txtingcalabresa.setText("Ingrediente: Mussarela, Molho de Tomate, Óregano, Frango, Catupiry e Maionese especial.\r\nValor: R$ 30,00\r\nTaxa: R$ 5,00");
        txtingcalabresa.setFont(new Font("Tahoma", Font.BOLD, 13));
        txtingcalabresa.setBounds(180, 236, 304, 84);
        frame.getContentPane().add(txtingcalabresa);

        JTextPane txtingcarnedosol = new JTextPane();
        txtingcarnedosol.setBackground(new Color(60, 179, 113));
        txtingcarnedosol.setText("Ingrediente: Mussarela, Molho de tomate, Carne do Sol, Catupiry, Óregano e Bacon.\r\nValor: R$ 40,00\r\nTaxa: R$ 5,00");
        txtingcarnedosol.setFont(new Font("Tahoma", Font.BOLD, 13));
        txtingcarnedosol.setBounds(180, 356, 304, 75);
        frame.getContentPane().add(txtingcarnedosol);

        JLabel txtVTotal = new JLabel("Valor Total:");
        txtVTotal.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtVTotal.setBounds(684, 236, 89, 23);
        frame.getContentPane().add(txtVTotal);

        
        txtTotal = new JFormattedTextField();
        txtTotal.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtTotal.setBounds(770, 238, 100, 20);
        frame.getContentPane().add(txtTotal);
        txtTotal.setColumns(10);
        JButton txtVoltar = new JButton("Voltar");
        txtVoltar.setBackground(new Color(225, 4, 65));
        txtVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int prosseguir = JOptionPane.showConfirmDialog(frame, "Deseja cancelar seu pedido?","Cancelar",JOptionPane.YES_NO_OPTION);
        		if(prosseguir ==JOptionPane.YES_OPTION) {
        			telalogin tel = new telalogin();
        			tel.visivel();
        			frame.dispose();
        		}
        	}
        });
        txtVoltar.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtVoltar.setBounds(881, 271, 116, 23);
        frame.getContentPane().add(txtVoltar);

        JButton txtAvançar = new JButton("Avançar");
        txtAvançar.setForeground(new Color(255, 255, 255));
        txtAvançar.setBackground(new Color(0, 0, 255));
        txtAvançar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int prosseguir = JOptionPane.showConfirmDialog(frame, "Total do pedido R$ "+""+vtotal+"\nProsseguir para o pagamento?","Confirmar Pedido",JOptionPane.YES_NO_OPTION);
        		if(prosseguir == JOptionPane.YES_OPTION) {
        			addTableDataToDatabase(table);
        			telapagamento tel = new telapagamento();
        			tel.visivel();
        			frame.dispose();
        		}else {
        			
        		}
        	}
        });
        txtAvançar.setFont(new Font("Tahoma", Font.BOLD, 14));
        txtAvançar.setBounds(881, 236, 116, 23);
        frame.getContentPane().add(txtAvançar);

        tableModel = new DefaultTableModel(new Object[]{"Produto", "Valor"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(684, 29, 400, 200);
        frame.getContentPane().add(scrollPane);
        
        JLabel labelmargherita = new JLabel("");
        labelmargherita.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/6405dff0d4d8d (2).jpg")));
        labelmargherita.setBounds(40, 476, 105, 84);
        frame.getContentPane().add(labelmargherita);
        
        JLabel txtmargherita = new JLabel("Pizza Margherita");
        txtmargherita.setHorizontalAlignment(SwingConstants.LEFT);
        txtmargherita.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtmargherita.setBounds(40, 442, 157, 23);
        frame.getContentPane().add(txtmargherita);
        
        JTextPane txtingmargherita = new JTextPane();
        txtingmargherita.setBackground(new Color(60, 179, 113));
        txtingmargherita.setText("Ingrediente: Mussarela, Tomate, Molho de tomate e Manjericão.\r\nValor: R$ 40,00\r\nTaxa: R$ 5,00");
        txtingmargherita.setFont(new Font("Tahoma", Font.BOLD, 13));
        txtingmargherita.setBounds(180, 476, 304, 84);
        frame.getContentPane().add(txtingmargherita);
        
        JButton btnadmargherita = new JButton("Adicionar");
        btnadmargherita.setBackground(new Color(0, 255, 0));
        btnadmargherita.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String produto = "Pizza Margherita";
                Double valor = 45.00;
                //bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
        	}
        });
        btnadmargherita.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadmargherita.setBounds(524, 495, 116, 23);
        frame.getContentPane().add(btnadmargherita);
        
        JLabel labelmussarela = new JLabel("");
        labelmussarela.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/pizza-mussarela.jpg")));
        labelmussarela.setBounds(40, 605, 126, 84);
        frame.getContentPane().add(labelmussarela);
        
        JLabel txtmussarela = new JLabel("Pizza Mussarela");
        txtmussarela.setHorizontalAlignment(SwingConstants.LEFT);
        txtmussarela.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtmussarela.setBounds(40, 571, 157, 23);
        frame.getContentPane().add(txtmussarela);
        
        JTextPane txtingmussarela = new JTextPane();
        txtingmussarela.setBackground(new Color(60, 179, 113));
        txtingmussarela.setText("Ingrediente: Mussarela, Molho de tomate e Óregano.\r\nValor: R$ 30,00\r\nTaxa: R$ 5,00");
        txtingmussarela.setFont(new Font("Tahoma", Font.BOLD, 13));
        txtingmussarela.setBounds(180, 605, 304, 84);
        frame.getContentPane().add(txtingmussarela);
        
        JButton btnadmussarela = new JButton("Adicionar");
        btnadmussarela.setBackground(new Color(0, 255, 0));
        btnadmussarela.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String produto = "Pizza Mussarela";
                Double valor = 35.00;
              //  bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
        	}
        });
        btnadmussarela.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadmussarela.setBounds(524, 619, 116, 23);
        frame.getContentPane().add(btnadmussarela);
        
        JButton btnremmussarela = new JButton("Remover");
        btnremmussarela.setBackground(new Color(255, 128, 0));
        btnremmussarela.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		removeItem("Pizza Mussarela", 35.00);
        	}
        });
        btnremmussarela.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremmussarela.setBounds(524, 653, 116, 23);
        frame.getContentPane().add(btnremmussarela);
        
        JLabel labelchocolate = new JLabel("");
        labelchocolate.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/pdoce.jpg")));
        labelchocolate.setBounds(40, 723, 116, 100);
        frame.getContentPane().add(labelchocolate);
        
        JLabel txtchocolate = new JLabel("Pizza Chocolate");
        txtchocolate.setHorizontalAlignment(SwingConstants.LEFT);
        txtchocolate.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtchocolate.setBounds(40, 689, 157, 23);
        frame.getContentPane().add(txtchocolate);
        
        JTextPane txtingchocolate = new JTextPane();
        txtingchocolate.setBackground(new Color(60, 179, 113));
        txtingchocolate.setText("Ingrediente: Creme de Leite, Chocolate e Morango.\r\nValor: R$ 30,00\r\nTaxa: R$ 5,00");
        txtingchocolate.setFont(new Font("Tahoma", Font.BOLD, 13));
        txtingchocolate.setBounds(180, 723, 304, 84);
        frame.getContentPane().add(txtingchocolate);
        
        JButton btnadchocolate = new JButton("Adicionar");
        btnadchocolate.setBackground(new Color(0, 255, 0));
        btnadchocolate.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String produto = "Pizza Chocolate";
                Double valor = 35.00;
                bd.inserirComanda(produto, valor);
                vtotal = vtotal + valor;
                txtTotal.setText("R$ "+String.valueOf(vtotal));
                updateTable(produto, valor);
        	}
        });
        btnadchocolate.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadchocolate.setBounds(524, 739, 116, 23);
        frame.getContentPane().add(btnadchocolate);
        
        JButton btnremchocolate = new JButton("Remover");
        btnremchocolate.setBackground(new Color(255, 128, 0));
        btnremchocolate.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		removeItem("Pizza Chocolate", 35.00);
        	}
        });
        btnremchocolate.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremchocolate.setBounds(524, 773, 116, 23);
        frame.getContentPane().add(btnremchocolate);
        
        JButton btnremmargherita = new JButton("Remover");
        btnremmargherita.setBackground(new Color(255, 128, 0));
        btnremmargherita.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		removeItem("Pizza Margherita", 45.00);
        	}
        });
        btnremmargherita.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnremmargherita.setBounds(524, 528, 116, 23);
        frame.getContentPane().add(btnremmargherita);
        
        JLabel labelbebidas = new JLabel("");
        labelbebidas.setIcon(new ImageIcon(telacompra.class.getResource("/conexao/image/refrigerantes.jpg")));
        labelbebidas.setBounds(35, 867, 105, 75);
        frame.getContentPane().add(labelbebidas);
        
        JTextPane txtbebida = new JTextPane();
        txtbebida.setBackground(new Color(60, 179, 113));
        txtbebida.setText("Lata de Refrigerante 350ml - Sabores: Coca-Cola, Fanta, Sprite, Guaraná Antártica e Pepsi.\r\nValor: R$ 6,00\r\nTaxa: R$ ----");
        txtbebida.setFont(new Font("Tahoma", Font.BOLD, 13));
        txtbebida.setBounds(180, 867, 304, 86);
        frame.getContentPane().add(txtbebida);
        
        JButton btnadbebidas = new JButton("Adicionar");
        btnadbebidas.setBackground(new Color(0, 255, 0));
        btnadbebidas.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(comborefri.getSelectedItem()=="Coca-Cola") {
        			String produto = "Lata de Refrigerante Coca-Cola";
                    Double valor = 6.00;
                    bd.inserirComanda(produto, valor);
                    vtotal = vtotal + valor;
                    txtTotal.setText("R$ "+String.valueOf(vtotal));
                    updateTable(produto, valor);
        		}else if(comborefri.getSelectedItem()=="Fanta Uva") {
        			String produto = "Lata de Refrigerante Fanta Uva";
                    Double valor = 6.00;
                    bd.inserirComanda(produto, valor);
                    vtotal = vtotal + valor;
                    txtTotal.setText("R$ "+String.valueOf(vtotal));
                    updateTable(produto, valor);
        		}else if(comborefri.getSelectedItem()=="Fanta Laranja") {
        			String produto = "Lata de Refrigerante Fanta Laranja";
                    Double valor = 6.00;
                    bd.inserirComanda(produto, valor);
                    vtotal = vtotal + valor;
                    txtTotal.setText("R$ "+String.valueOf(vtotal));
                    updateTable(produto, valor);
        		}else if(comborefri.getSelectedItem()=="Sprite") {
        			String produto = "Lata de Refrigerante Sprite";
                    Double valor = 6.00;
                    bd.inserirComanda(produto, valor);
                    vtotal = vtotal + valor;
                    txtTotal.setText("R$ "+String.valueOf(vtotal));
                    updateTable(produto, valor);
        		}else if(comborefri.getSelectedItem()=="Guaraná Antartica") {
        			String produto = "Lata de Refrigerante Guaraná";
                    Double valor = 6.00;
                    bd.inserirComanda(produto, valor);
                    vtotal = vtotal + valor;
                    txtTotal.setText("R$ "+String.valueOf(vtotal));
                    updateTable(produto, valor);
        		}else if(comborefri.getSelectedItem()=="Pepsi") {
        			String produto = "Lata de Refrigerante Pepsi";
                    Double valor = 6.00;
                    bd.inserirComanda(produto, valor);
                    vtotal = vtotal + valor;
                    txtTotal.setText("R$ "+String.valueOf(vtotal));
                    updateTable(produto, valor);
                    
        		}
        	}
        });
        btnadbebidas.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnadbebidas.setBounds(524, 867, 116, 23);
        frame.getContentPane().add(btnadbebidas);
       
        
        JButton btnrembebidas = new JButton("Remover");
        btnrembebidas.setBackground(new Color(255, 128, 0));
        btnrembebidas.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(comborefri.getSelectedItem()=="Coca-Cola") {		
        			removeItem("Lata de Refrigerante Coca-Cola", 6.00);
        		}else if(comborefri.getSelectedItem()=="Fanta Uva") {
        			removeItem("Lata de Refrigerante Fanta Uva", 6.00);
        		}else if(comborefri.getSelectedItem()=="Fanta Laranja") {
        			removeItem("Lata de Refrigerante Fanta Laranja", 6.00);
        		}else if(comborefri.getSelectedItem()=="Sprite") {
        			removeItem("Lata de Refrigerante Sprite", 6.00);
        		}else if(comborefri.getSelectedItem()=="Guaraná Antartica") {
        			removeItem("Lata de Refrigerante Guaraná", 6.00);
        		}else if(comborefri.getSelectedItem()=="Pepsi") {
                    removeItem("Lata de Refrigerante Pepsi", 6.00);
        		}
        		 removeItem("Lata de Refrigerante", 6.00);
        	}
        });
        btnrembebidas.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnrembebidas.setBounds(524, 901, 116, 23);
        frame.getContentPane().add(btnrembebidas);
        
        JLabel txtbebidas = new JLabel("Bebidas");
        txtbebidas.setHorizontalAlignment(SwingConstants.LEFT);
        txtbebidas.setFont(new Font("Arial Black", Font.BOLD, 15));
        txtbebidas.setBounds(40, 834, 89, 29);
        frame.getContentPane().add(txtbebidas);
    }
    
    
    private void updateTable(String produto, Double valor) {
        tableModel.addRow(new Object[]{produto, valor});
    }
    
    
    private void removeItem(String produto, Double valor) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String rowProduto = (String) tableModel.getValueAt(i, 0);
            Double rowValor = (Double) tableModel.getValueAt(i, 1);
            if (rowProduto.equals(produto) && rowValor.equals(valor)) {
                tableModel.removeRow(i);
                vtotal -= valor;
                txtTotal.setText(String.valueOf(vtotal));
                return;
            }
        }
    }
    public void addTableDataToDatabase(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();

        for (int row = 0; row < model.getRowCount(); row++) {
            String produto = (String) model.getValueAt(row, 0);
            Double valor = (Double) model.getValueAt(row, 1);
            bdados bd = new bdados();
            bd.conectar();
            bd.inserirComanda2(produto, valor);
        }
    }
}