package it.unipv.sfw.model;

public class Operatore {
	private String username;
	private String password;
	
	public Operatore(String username, String password) {
		this.username = username;
		this.password = password;
	}
	
	public String getUsername() {
		return username;
	}

	public boolean verificaCredenziali(String user, String pass) {
		if (user == null || pass == null) {
			return false;
		}
		return this.username.equals(user) && this.password.equals(pass);
	}
}
