package acesso;

import java.util.List;
import java.util.ArrayList;

public class UsuarioPersist {
	List<Usuario> bd = new ArrayList<Usuario>();

	public Usuario validarUsuario(String login, String senha) throws LoginInvalidoException, LoginInativoException {
		for (Usuario u : bd) {
			if (u.getLogin().equals(login) && u.getSenha().equals(senha)) {
				if (u.getStatus() == 'A') {
					return u;
				} else
					throw new LoginInativoException();
			}
		}
		throw new LoginInvalidoException();
	}
	
	public boolean checarAdm(Usuario user) throws AdminInvalidoException {
		if (user.getAdmin() == 'S'){
			return true;
		}
		throw new AdminInvalidoException();
	}
}
