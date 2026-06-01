package excepciones.validacion;

import excepciones.base.BancoException;

public class FormatoPasswordInvalidoException extends BancoException{
	
	private static final long serialVersionUID = 1L; // <- Añade esto
	
	public FormatoPasswordInvalidoException() {
		super("El formato de la password no es valido.", "ERR_VAL_004");
	}

}