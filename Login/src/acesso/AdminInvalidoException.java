package acesso;

public class AdminInvalidoException extends Exception {

	public AdminInvalidoException() {
		super("Usuaário não é administrador");
	}
	
}
