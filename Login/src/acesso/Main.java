package acesso;

import java.util.Scanner;

public class Main {
	public static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		 
		Usuario u1 = new Usuario("Matheus", "123", 'A', 'S');
		Usuario u2 = new Usuario("Caio", "321", 'A', 'N');
		Usuario u3 = new Usuario("Henrique", "111", 'I', 'N');
		
		UsuarioPersist up = new UsuarioPersist();
		up.bd.add(u1);
		up.bd.add(u2);
		up.bd.add(u3);
		
		Menu.start(up);
	}
}
