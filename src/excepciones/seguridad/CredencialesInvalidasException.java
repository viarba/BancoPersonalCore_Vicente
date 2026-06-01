package excepciones.seguridad;

import excepciones.base.BancoException;
/**
 * @author Vicente
 * @version 1.0
 * 
 * Esta clase lanza una excepcion cuando el usario existe pero la contraseña no
 * IMPORTANTE! El usuario no debe saber en que campo ha fallado al inroducir las credenciales
 */
public class CredencialesInvalidasException extends BancoException {
	
	private static final long serialVersionUID = 1L;
	
	public CredencialesInvalidasException() {
		super("Usuario o contraseña incorrecta", "ERR_AUTH_001");
		
	}

}
