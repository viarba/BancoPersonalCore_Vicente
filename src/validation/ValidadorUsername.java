package validation;

import excepciones.validacion.FormatoUserNameException;

public class ValidadorUsername {
	
	public static void validarUsername(String username) {
		
		String regex = "^(?=.*[A-Za-z])(?=.*\\d)\\S{6,30}$";
		
		if (username == null || !username.matches(regex)) {
			throw new FormatoUserNameException(username);
		}
	}

}
