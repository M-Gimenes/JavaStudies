package acesso;

public class Usuario {

	private String login;
	private String senha;
	private char status;
	private char admin;
	

	public Usuario(String login, String senha, char status, char admin) {
		this.login = login;
		this.senha = senha;
		this.status = status;
		this.admin = admin;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public char getAdmin() {
		return admin;
	}

	public void setAdmin(char admin) {
		this.admin = admin;
	}

	public char getStatus() {
		return status;
	}

	public void setStatus(char status) {
		this.status = status;
	}
	

}
