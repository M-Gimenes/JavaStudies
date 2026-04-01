package acesso;

public class Menu {

	public static void start(UsuarioPersist up) {
		Usuario user = Login.logar(up);
		int op = getOp("1-Básico\n2-Avançado\n", 2);
		switch (op) {
		case 1:
			basic();
			break;
		case 2:
			if (permission(up, user)) {
				advanced();
			}
			break;
		}
	}

	private static int getOp(String text, int ops) {
		int op;
		do {
			System.out.println(text+"\nInsira uma opção: ");
			op = Main.scan.nextInt();
		} while (op < 1 || op > ops);
		return op;
	}
	
	private static boolean permission(UsuarioPersist up, Usuario user) {
		try {
			return up.checarAdm(user);
		} catch (AdminInvalidoException e) {
			System.out.println(e.getMessage());
		}
		return false;
	}

	private static void advanced() {
		System.out.println("Mostrando opções avançadas:");
		int op = getOp("1-Ativar um usuário\n2-Desativar um usuário\n", 2);
	}

	private static void basic() {
		System.out.println("Mostrando opções básicas...");
	}

}
