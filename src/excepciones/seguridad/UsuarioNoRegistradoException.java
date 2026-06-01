package excepciones.seguridad;

import excepciones.base.BancoException;
/**
 * Esta clase lanza la excepcion si el usuario no existe en la base de datos
 */
public class UsuarioNoRegistradoException extends BancoException{
	
	private static final long serialVersionUID = 1L;
	
	public UsuarioNoRegistradoException(String usuario) {
		super("El usuario '" + usuario + "' no esta registrado en el sistema", "ERR_AUTH_002");
	}

}

