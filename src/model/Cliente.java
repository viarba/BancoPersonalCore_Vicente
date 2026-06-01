/**
 * 
 */
package model;

import java.time.LocalDateTime;

/**
 * Esta clase almacena los caracteristicas del cliente
 */
public class Cliente {
	
	private int id;
	private String nombre;
	private String apellidos;
	private String dni;
	private String email;
	private String telefono;
	private LocalDateTime fecha_alta;
	private String nacionalidad;
	
	public Cliente() {
		super();
		this.id = 0;
		this.nombre = "";
		this.apellidos = "";
		this.dni = "";
		this.email = "";
		this.telefono = "";
		this.fecha_alta = null;
		this.nacionalidad = "";
		
		
	}

	public Cliente(int id, String nombre, String apellidos, String dni, String email, String telefono,
			LocalDateTime fecha_alta, String nacionalidad) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.dni = dni;
		this.email = email;
		this.telefono = telefono;
		this.fecha_alta = fecha_alta;
		this.nacionalidad = nacionalidad;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public LocalDateTime getFecha_alta() {
		return fecha_alta;
	}

	public void setFecha_alta(LocalDateTime fecha_alta) {
		this.fecha_alta = fecha_alta;
	}
	
	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Cliente: {idCliente=" + id 
				+ ", nombre= " + nombre 
				+ ", apellido= " + apellidos 
				+ ", dni= " + dni
				+ ", email= " + email
				+ ", telefono= " + telefono
				+ ", fecha de alta= " + fecha_alta
				+ ", nacionalidad= " + nacionalidad
				+ "}";
	}
	
	

}

