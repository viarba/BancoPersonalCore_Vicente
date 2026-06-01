package excepciones.seguridad;

import excepciones.base.BancoException;
/**
 * Esta clase lanza una excepcion si cuando se intenta acceder a una funcionalidad protegida 
 * antes de realizar el login
 */
public class SesionNoIniciadaException extends BancoException{
	
	private static final long serialVersionUID = 1L;
	
	public SesionNoIniciadaException() {
		super("No se ha iniciado sesion", "ERR_AUTH_003");
	}

}
