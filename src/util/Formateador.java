/**
 * 
 */
package util;

/**
 * Clase que da soporte técnico transversal.
 * 
 * @author Pedro
 *
 */
public class Formateador {
	public static String formatoMoneda(double cantidad) {
		return String.format("%.2f €", cantidad);
	}
	
	public static String normalizarUsername(String username) {
		return username.trim().toLowerCase();
	}
	
	public static String normalizarPassword(String password) {
		return password.trim();
	}
}

