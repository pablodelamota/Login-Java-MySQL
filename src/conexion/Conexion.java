package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/login_usuarios?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static final String USUARIO = "root";
    private static final String CONTRASENA = "220610";

    public static Connection conectar() {

        try {

            Connection con = DriverManager.getConnection(URL, USUARIO, CONTRASENA);

            System.out.println("Conexión exitosa");

            return con;

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

            return null;
        }
    }
}