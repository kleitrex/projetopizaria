package projetopizzaria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.table.DefaultTableModel;

public class bdados {
	private Connection connection = null;
	private Statement statement = null;
	private ResultSet resultset = null;
	String nome;
	String endereco;
	String telefone;
	String bairro;
	String cep;
	String email;
	private String usuario;
	 StringBuilder comandaDados = new StringBuilder();
	public void conectar() {
		String servidor = "jdbc:mysql://localhost:3306/pizzaria";
		String usuario = "root";
		String senha = "Aluno";
		String driver = "com.mysql.cj.jdbc.Driver";
		
		try {
			Class.forName(driver);
			this.connection = DriverManager.getConnection(servidor,usuario,senha);
			this.statement = this.connection.createStatement();
			
		}catch(Exception e) {
			System.out.println("Error:"+e.getMessage());
		}
	}
	
	public boolean estaConectado() {
		if(this.connection!=null)  {
			return true;
			
		}else {
			return false;
		}
	}
	public void inserirCliente(String Nome, String Tel, String Endereco, String Bairro, String CEP, String Comp, String Login, String Senha, String Email) {
		try {
			String query = "insert into cliente(nome,telefone,endereco,Bairro,Cep,Comp,login,senha,email) values ('"+Nome+"','"+Tel+"','"+Endereco+"','"+Bairro+"','"+CEP+"','"+Comp+"','"+Login+"','"+Senha+"','"+Email+"');";
			this.statement.executeUpdate(query);
			
		}catch(Exception e) {
			System.out.println("Error:"+e.getLocalizedMessage());
		}
	}
	public boolean verificarUsuario(String usuario) {
		try {
			String query = "select login From cliente where login = '"+usuario+"'";
			this.resultset = this.statement.executeQuery(query);
			while(this.resultset.next()) {
				return false;
			}
		}catch(Exception e) {
			System.out.println("Error: "+e.getMessage());
		}
		return true;
	}
	public boolean verificarLogin(String usuario, String Senha) {
		try {
			String query = "select login,senha From cliente where login = '"+usuario+"'and senha = '"+Senha+"'";
			this.resultset = this.statement.executeQuery(query);
			while(this.resultset.next()) {
				return true;
			}
		}catch(Exception e) {
			System.out.println("Error: "+e.getMessage());
		}
		return false;
	}
	public void inserirComanda(String produto,Double valor) {
		try {
			String query = "insert into comanda(produto,valor) values('"+produto+"','"+valor+"');";
			this.statement.executeUpdate(query);
			
		}catch(Exception e) {
			System.out.println("Error:"+e.getLocalizedMessage());
		}
	}
	public void inserirComanda2(String produto,Double valor) {
		 String query = "INSERT INTO comanda (produto, valor) VALUES (?, ?)";

		try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, produto);
            preparedStatement.setDouble(2, valor);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace(); // Utilize um logger para registrar os erros
        }
		
	}
	
	public void limparcomanda() {
		try {
			String query = "truncate table comanda";
			this.statement.executeUpdate(query);
			
		}catch(Exception e) {
			System.out.println("Error:"+e.getLocalizedMessage());
		}
	}
	public ResultSet listarcomanda3() {
        ResultSet resultSet = null;
        try {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM comanda";
            resultSet = statement.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultSet;
    }
	/*public boolean listarcliente(String usuario) {
        ResultSet resultSet = null;
        try {
            Statement statement = connection.createStatement();
            String query = "SELECT nome,telefone,endereco,bairro,cep FROM cliente where login = '"+usuario+"'";
            resultSet = statement.executeQuery(query);
            while(this.resultset.next()) {
            	nome = this.resultset.getString("nome");
            	telefone = this.resultset.getString("telefone");
            	endereco = this.resultset.getString("endereco");
            	bairro = this.resultset.getString("bairro");
            	cep = this.resultset.getString("cep");
            	return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }*/
	public boolean listarcliente(String usuario) {
	    ResultSet resultSet = null; // Mantenha esta variável local
	    String query = "SELECT nome, telefone, endereco, bairro, cep FROM cliente WHERE login = ?";
	    try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
	        preparedStatement.setString(1, usuario);
	        resultSet = preparedStatement.executeQuery();
	        
	        if (resultSet.next()) {
	            // Atribua os valores à variável de instância
	            this.nome = resultSet.getString("nome");
	            this.telefone = resultSet.getString("telefone");
	            this.endereco = resultSet.getString("endereco");
	            this.bairro = resultSet.getString("bairro");
	            this.cep = resultSet.getString("cep");
	            
	            return true;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // Fechar o ResultSet se necessário
	        try {
	            if (resultSet != null) {
	                resultSet.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return false;
	}
	public ResultSet listarcomanda2() {
        ResultSet resultSet = null;
        try {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM comanda";
            resultSet = statement.executeQuery(query);
            while(this.resultset.next()) {
            	 String produto = resultSet.getString("produto");
                 String valor = resultSet.getString("valor");
                 comandaDados.append("Produto: ").append(produto).append(", Valor: ").append(valor).append("\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultSet;
    }
	public boolean buscarmeail1(String usuario) {
		ResultSet resultSet = null;
		try {
            Statement statement = connection.createStatement();
            String query = "SELECT email FROM cliente where login = '"+usuario+"'";
            this.resultset = this.statement.executeQuery(query);
            while(this.resultset.next()) {
            	this.email = resultSet.getString("email");
            	return true;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
		return false;
	}
	 public ResultSet listarcomanda() {
	        ResultSet resultSet = null;
	        try {
	            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM comanda");
	            resultSet = preparedStatement.executeQuery();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return resultSet;
	    }
	public boolean buscaremail(String usuario) {
	    ResultSet resultSet = null; // Mantenha esta variável local
	    String query = "SELECT email FROM cliente WHERE login = ?";
	    try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
	        preparedStatement.setString(1, usuario);
	        resultSet = preparedStatement.executeQuery();
	        
	        if (resultSet.next()) {
	            // Atribua os valores à variável de instância
	            this.email = resultSet.getString("email");
	           
	            
	            return true;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // Fechar o ResultSet se necessário
	        try {
	            if (resultSet != null) {
	                resultSet.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return false;
	}

}
