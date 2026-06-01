/**
 * 
 */
package vista;

import java.util.Scanner;

import controller.ControladorBanco;
import handler.ErrorHandler;
import model.Usuario;
import util.Formateador;

/**
 * Único lugar con input/output
 * 
 * Esta clase es la única que sabe que estamos en una consola.
 * 
 * @author Pedro
 *
 */
public class VistaConsola implements ErrorHandler.ErrorDisplay {

	private ControladorBanco controller;
	private Scanner sc;

	public VistaConsola() {
		controller = new ControladorBanco();
		sc = new Scanner(System.in);
	}

	public void iniciar() {
		mostrarBienvenida();
		mostrarLogin();
		
	}
	
	public void mostrarBienvenida() {
		System.out.println("==========================");
		System.out.println("  BANCO PERSONAL - v1.0   ");
		System.out.println("==========================");
	}
	
	public void mostrarLogin() {
		boolean loginCorrecto = false;
		
		while (!loginCorrecto) {
			//TODO FALTA LA VISTA DEL LOGIN
			System.out.println();
			System.out.println(" (Escribe 'salir' para cerrar)");
			System.out.println("\n  Username   :");
			String username = sc.nextLine().trim();
			String usernameNormalizado = Formateador.normalizarUsername(username);
			
			if ("salir".equalsIgnoreCase(usernameNormalizado)) {
				System.out.println("Hasta pronto");
				return;
			}
			
			System.out.println("  Password: ");
			String password = sc.nextLine().trim();
			String passwordNormalizado = Formateador.normalizarPassword(password);
			
			try {
				Usuario u = controller.validarLogin(usernameNormalizado, passwordNormalizado);
				loginCorrecto = true;
				System.out.println("\n Bienvenido, " + u.getUsername() + " [" + u.getRol() + "]");
				mostrarMenu();
				
			} catch (Exception e) {
				// E
				ErrorHandler.gestionar(e, this);
				System.out.println("  Intentalo de nuevo.\n");
			}
			
		}
	}
	
	public void mostrarMenu() {
		boolean salir = false;
		
		while (!salir) {
			System.out.println("Hola");
			break;
		}

	}

	@Override
	public void mostrarError(String mensaje) {
		System.err.println(">>> " + mensaje);
	}
}
