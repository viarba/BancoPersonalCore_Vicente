package excepciones.validacion;

import excepciones.base.BancoException;

public class FormatoUserNameException extends BancoException{
	
	private static final long serialVersionUID = 1L; // <- Añade esto
	
	public FormatoUserNameException(String username) {
		super("El formato del usuario '" + username + "' no es valido.", "ERR_VAL_003");
	}

}
