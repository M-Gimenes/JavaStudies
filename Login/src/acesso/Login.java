package acesso;

public class Login {

	public static Usuario logar(UsuarioPersist up) {

		System.out.println("Digite o login:");
		String login = Main.scan.nextLine();
		System.out.println("Digite o senha:");
		String senha = Main.scan.nextLine();

		try {
			System.out.println("Bem vindo ao sistema!");
			return up.validarUsuario(login, senha);
		} catch (LoginInvalidoException e) {
			System.out.println(e.getMessage());
			logar(up);
		} catch (LoginInativoException e) {
			System.out.println(e.getMessage());
			logar(up);
		}
		return null;
	}
}
