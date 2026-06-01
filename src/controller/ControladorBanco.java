/**
 * 
 */
package controller;

import services.GestorCuentas;
import services.GestorAutentificador;
import dao.UsuarioDAO;
import model.Usuario;

/**
 * El controlador no imprime, no captura de teclado, solo coordina.
 * 
 * @author Pedro
 *
 */
public class ControladorBanco {
	private GestorCuentas servicio;
	private GestorAutentificador gestorAutentificador;
	private Usuario usuarioActual;

	public ControladorBanco() {
		servicio = new GestorCuentas();
		gestorAutentificador = new GestorAutentificador();
	}
	
	/**
	 * Valida las credenciales de acceso.
	 * Si la autenticacion tiene exito guarda el usuario en sesion y lo devuleve.
	 * Si falla, el servicio lanza la excepcion correspondiente
	 * y este metodo no la captura: la sube directamente a la vista
	 * @param username Nombre de usuario
	 * @param password contraseña
	 * @return Usuario autenticado
	 */
	public Usuario validarLogin(String username, String password) {
		
		usuarioActual = gestorAutentificador.Autenticar(username, password);
		
		return usuarioActual;
		
	}
	
	
	/**
	 * public void ejecutarTransferencia(double monto) {
	 * servicio.realizarTransferencia(monto); }
	 */

	/**
	 * public void ejecutarTransferencia(String iban, double monto) {
	 * servicio.transferir(iban, monto); }
	 */
	public String ejecutarTransferencia(String iban, double importe) throws Exception {
		// gestor.validarImporte(importe);
		// gestor.validarIban(iban);
		servicio.transferir(iban, importe);
		return "Transferencia realizada correctamente.";
	}
}