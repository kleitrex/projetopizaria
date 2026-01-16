package projetopizzaria;

import javax.mail.*;
import javax.mail.internet.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class email {
    public void enviar(String email) {
        // Configurações do servidor de e-mail
        String host = "smtp.gmail.com";
        final String user = "napnemaracanau@gmail.com";
        final String password = "evuh wfdf xwgf tere";
        // Propriedades do servidor
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        props.put("mail.smtp.port", "587");
    
      
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, password);
            }
        });

        try {
            // Criando a mensagem
        	bdados bd= new bdados();
        	bd.conectar();
        	String dadosComanda = buscarDadosComanda(bd);
        	//String dadosComanda = bd.listarcomanda2();
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(user));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(""+email+""));
            message.setSubject("Pedido");
            message.setText(dadosComanda+"\n"+"");

            Transport.send(message);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
    private String buscarDadosComanda(bdados bd) {
        StringBuilder comandaDados = new StringBuilder();
        ResultSet resultSet = bd.listarcomanda();

        try {
            while (resultSet != null && resultSet.next()) {
                String produto = resultSet.getString("produto");
                double valor = resultSet.getDouble("valor");
                comandaDados.append("Produto: ").append(produto)
                            .append(", Valor: R$").append(valor).append("\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return comandaDados.length() > 0 ? comandaDados.toString() : "Nenhum dado encontrado.";
    }
}


