/**
 * 
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import excepciones.persistencia.ConexionFallidaException;
import excepciones.persistencia.PersistenceException;
import model.Rol;
import model.Usuario;
import util.HikariConexion;

/**
 * Acceso de datos de la tabla usuario Cuando no encuentra filas devuelve null.
 * Cuando la base de datos falla, lanza PersistenceException para que las capas
 * superiores lo controlen
 * 
 * @author Vicente
 */
public class UsuarioDAO {
	
	/**
	 * Buscas un usuario por su nombre de usuario
	 * @param username es el nombre del usuario a buscar
	 * @return retorna el usuario encontrado, o null si no existe ninguno con ese username
	 * @throws PersistenceException si ocurre un error en la base de datos
	 */
	
	public Usuario buscarPorUsername(String username) {
		String sql = "SELECT id, username, password, rol, id_cliente FROM usuario WHERE username = ?";
		try (Connection connection = HikariConexion.getConnection()){
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ps.setString(1, username);
			
			try (ResultSet rs = ps.executeQuery()){
				
				if (rs.next()) {
					//Encontrado: mapeamos la fila al objeto usuario
					
					Usuario usuario = new Usuario();
					
					//TODO mapeo de los atributos
					usuario.setId(rs.getInt("id"));
					usuario.setUsername(rs.getString("username"));
					usuario.setPassword(rs.getString("password"));
					//String rolDB = rs.getString("rol");
					//usuario.setRol(Rol.valueOf(rolDB));
					usuario.setRol(Rol.valueOf(rs.getString("rol")));
					usuario.setId_cliente(rs.getInt("id_cliente"));
					return usuario;
					
				}
				// No encontrado: devolvemos null. El servicio decidira que hacer
				return null;
				
			} catch (Exception e) {
				// TODO: handle exception
				throw new PersistenceException("Error al mapear al usuario", e);
			}
		} catch (Exception e) {
			// TODO: handle exception
			throw new ConexionFallidaException(e);
		}
		
	}
}
