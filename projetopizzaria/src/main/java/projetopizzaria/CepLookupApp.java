package projetopizzaria;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CepLookupApp {
    private JFrame frame;
    private JTextField cepField;
    private JTextField logradouroField;
    private JTextField bairroField;
    private JTextField cidadeField;
    private JTextField estadoField;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CepLookupApp window = new CepLookupApp();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CepLookupApp() {
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new GridLayout(6, 2));

        JLabel lblCep = new JLabel("CEP:");
        frame.getContentPane().add(lblCep);

        cepField = new JTextField();
        frame.getContentPane().add(cepField);
        cepField.setColumns(10);

        JLabel lblLogradouro = new JLabel("Logradouro:");
        frame.getContentPane().add(lblLogradouro);

        logradouroField = new JTextField();
        logradouroField.setEditable(false);
        frame.getContentPane().add(logradouroField);
        logradouroField.setColumns(10);

        JLabel lblBairro = new JLabel("Bairro:");
        frame.getContentPane().add(lblBairro);

        bairroField = new JTextField();
        bairroField.setEditable(false);
        frame.getContentPane().add(bairroField);
        bairroField.setColumns(10);

        JLabel lblCidade = new JLabel("Cidade:");
        frame.getContentPane().add(lblCidade);

        cidadeField = new JTextField();
        cidadeField.setEditable(false);
        frame.getContentPane().add(cidadeField);
        cidadeField.setColumns(10);

        JLabel lblEstado = new JLabel("Estado:");
        frame.getContentPane().add(lblEstado);

        estadoField = new JTextField();
        estadoField.setEditable(false);
        frame.getContentPane().add(estadoField);
        estadoField.setColumns(10);

        cepField.getDocument().addDocumentListener(new DocumentListener() {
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
    }

    private void atualizarInformacoes() {
        String cep = cepField.getText().trim();

        // Verifica se o CEP tem exatamente 8 dígitos
        if (cep.length() != 8 || !cep.matches("\\d+")) {
            // Limpa os campos se o CEP não for válido
            logradouroField.setText("");
            bairroField.setText("");
            cidadeField.setText("");
            estadoField.setText("");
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
            if (jsonResponse.has("erro") && jsonResponse.get("erro").getAsBoolean()) {
                JOptionPane.showMessageDialog(frame, "CEP não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                // Limpa os campos se o CEP não for encontrado
                logradouroField.setText("");
                bairroField.setText("");
                cidadeField.setText("");
                estadoField.setText("");
            } else {
                String logradouro = jsonResponse.get("logradouro").getAsString();
                String bairro = jsonResponse.get("bairro").getAsString();
                String localidade = jsonResponse.get("localidade").getAsString();
                String uf = jsonResponse.get("uf").getAsString();

                logradouroField.setText(logradouro);
                bairroField.setText(bairro);
                cidadeField.setText(localidade);
                estadoField.setText(uf);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Erro ao buscar o CEP.", "Erro", JOptionPane.ERROR_MESSAGE);
            // Limpa os campos em caso de erro
            logradouroField.setText("");
            bairroField.setText("");
            cidadeField.setText("");
            estadoField.setText("");
        }
    }
}

