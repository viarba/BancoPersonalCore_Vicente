/**
 * 
 */
package model;


/**
 * Esta clase almacena las credenciales de usuario (como entra el usuario)
 */
public class Usuario {
	
	private int id;
	private String username;
	private String password;
	private Rol rol;
	private int id_cliente;
	
	public Usuario() {
		super();
		this.id = 0;
		this.username = "";
		this.password = "";
		this.rol = Rol.CLIENTE;
		this.id_cliente = 0;
	}

	public Usuario(int id, String username, String password, Rol rol,int id_cliente) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.rol = Rol.CLIENTE;
		this.id_cliente = id_cliente;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	public int getId_cliente() {
		return id_cliente;
	}

	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}
	
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Usuario: {idUsuario=" + id 
				+ ", username= " + username
				+ ", password= " + password 
				+ ", rol= " + rol
				+ ", idCliente= " + id_cliente
				+ "}";
	}
	
	
	

}

