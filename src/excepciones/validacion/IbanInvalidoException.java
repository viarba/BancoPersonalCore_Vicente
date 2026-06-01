/**
 * 
 */
package excepciones.validacion;

import excepciones.base.BancoException;

/**
 * @author Pedro
 *
 */
public class IbanInvalidoException extends BancoException {

	private static final long serialVersionUID = 1L; // <- Añade esto

	public IbanInvalidoException(String dni) {
		super("El DNI '" + dni + "' no tiene un formato válido.", "ERR_VAL_001");
	}
}