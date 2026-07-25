import vista.Login;

import javax.swing.SwingUtilities;

/*
 Clase principal del proyecto.
 Desde aquí se inicia la aplicación y se muestra
 la ventana de inicio de sesión.
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });

    }
}