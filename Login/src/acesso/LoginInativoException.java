package acesso;

public class LoginInativoException extends Exception {
	public LoginInativoException() {
		super("Usuario inativo");
	}
}
