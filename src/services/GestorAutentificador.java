/**
 * 
 */
package services;

import dao.UsuarioDAO;
import excepciones.seguridad.CredencialesInvalidasException;
import excepciones.seguridad.UsuarioNoRegistradoException;
import model.Usuario;


/**
 * Interpreta lo que devuelve el DAO, decide si es un error o existe.
 * No imprime, no lee del teclado y no accede a la base de datos.
 * 
 * @author Vicente
 */
public class GestorAutentificador {
	
	private UsuarioDAO usuarioDao;
	
	public GestorAutentificador() {
		System.out.println(">>> Constructor ACTUAL ejecutado");
		this.usuarioDao = new UsuarioDAO();
	}
	
	public GestorAutentificador(UsuarioDAO usuarioDao) {
		this.usuarioDao = usuarioDao;
	}


	/**
	 * Este metodo verifica las credenciales de un usuario
	 * @param username es el nombre del usuario introducido
	 * @param password contraseña introducida
	 * @return El usuario autenticado
	 */
	public Usuario Autenticar(String username, String password) {
		Usuario u = usuarioDao.buscarPorUsername(username);
		if (u == null) {
			throw new UsuarioNoRegistradoException(username);
		}
		if (!u.getPassword().equals(password)) {
			throw new CredencialesInvalidasException();
		}
		
		return u;
		
	}

}