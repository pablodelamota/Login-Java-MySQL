package dao;

import conexion.Conexion;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/*
 Esta clase se encarga de realizar las operaciones
 relacionadas con los usuarios en la base de datos.
 */
public class UsuarioDAO {
/*
  Registra un nuevo usuario en la tabla usuarios.
*/
    public boolean registrar(Usuario usuario) {

        String sql = """
                INSERT INTO usuarios
                (usuario, nombre, apellido, telefono, correo, contrasena)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {
               // Se colocan los datos del usuario en la consulta.
            sentencia.setString(1, usuario.getUsuario());
            sentencia.setString(2, usuario.getNombre());
            sentencia.setString(3, usuario.getApellido());
            sentencia.setString(4, usuario.getTelefono());
            sentencia.setString(5, usuario.getCorreo());
            sentencia.setString(6, usuario.getContrasena());

             // Retorna true si el usuario fue registrado correctamente.
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }
    

    /*
     Busca un usuario usando su nombre de usuario
      y contraseña para permitir el inicio de sesión.
     */
    public Usuario iniciarSesion(String nombreUsuario, String contrasena) {

        String sql = """
                SELECT *
                FROM usuarios
                WHERE usuario = ? AND contrasena = ?
                """;

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(1, nombreUsuario);
            sentencia.setString(2, contrasena);

            try (ResultSet resultado = sentencia.executeQuery()) {
                
                 // Si encuentra un usuario, guarda sus datos en un objeto.
                if (resultado.next()) {

                    Usuario usuario = new Usuario();

                    usuario.setId(resultado.getInt("id"));
                    usuario.setUsuario(resultado.getString("usuario"));
                    usuario.setNombre(resultado.getString("nombre"));
                    usuario.setApellido(resultado.getString("apellido"));
                    usuario.setTelefono(resultado.getString("telefono"));
                    usuario.setCorreo(resultado.getString("correo"));
                    usuario.setContrasena(resultado.getString("contrasena"));

                    return usuario;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión: " + e.getMessage());
        }
  
            // Retorna null si el usuario no fue encontrado.
        return null;
    }

      /*
     Actualiza los datos de un usuario existente
      utilizando su identificador.
     */
    public boolean actualizar(Usuario usuario) {

        String sql = """
                UPDATE usuarios
                SET usuario = ?,
                    nombre = ?,
                    apellido = ?,
                    telefono = ?,
                    correo = ?,
                    contrasena = ?
                WHERE id = ?
                """;

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setString(1, usuario.getUsuario());
            sentencia.setString(2, usuario.getNombre());
            sentencia.setString(3, usuario.getApellido());
            sentencia.setString(4, usuario.getTelefono());
            sentencia.setString(5, usuario.getCorreo());
            sentencia.setString(6, usuario.getContrasena());
            sentencia.setInt(7, usuario.getId());

            // Retorna true si los datos fueron modificados.
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }
 
    /*
     Elimina un usuario de la base de datos
      usando su identificador.
     */
    public boolean eliminar(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(1, id);
         
            // Retorna true si el usuario fue eliminado.
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
    /*
     Obtiene todos los usuarios registrados
     para mostrarlos en la tabla principal.
     */
    public java.util.List<Usuario> listarUsuarios() {

    java.util.List<Usuario> usuarios = new java.util.ArrayList<>();

    String sql = "SELECT * FROM usuarios";

    try (
        Connection conexion = Conexion.conectar();
        PreparedStatement sentencia = conexion.prepareStatement(sql);
        ResultSet resultado = sentencia.executeQuery()
    ) {
       
          // Recorre todos los registros encontrados.
        while (resultado.next()) {

            Usuario usuario = new Usuario();

            usuario.setId(resultado.getInt("id"));
            usuario.setUsuario(resultado.getString("usuario"));
            usuario.setNombre(resultado.getString("nombre"));
            usuario.setApellido(resultado.getString("apellido"));
            usuario.setTelefono(resultado.getString("telefono"));
            usuario.setCorreo(resultado.getString("correo"));
            usuario.setContrasena(resultado.getString("contrasena"));

            usuarios.add(usuario);
        }

    } catch (SQLException e) {
        System.out.println(
                "Error al listar usuarios: " + e.getMessage()
        );
    }

    return usuarios;
}
}