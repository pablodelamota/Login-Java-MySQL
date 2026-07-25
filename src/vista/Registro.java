package vista;
import dao.UsuarioDAO;
import modelo.Usuario;
import javax.swing.*;
import java.awt.*;

/*
 Esta clase permite registrar nuevos usuarios
 para que puedan acceder al sistema.
 */
public class Registro extends JFrame {
    private JTextField txtUsuario;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JPasswordField txtContrasena;
    private JPasswordField txtConfirmarContrasena;

    private JButton btnRegistrar;
    private JButton btnVolver;

    public Registro(){
        setTitle("Registro de Usuario");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Se crea la interfaz gráfica.
        crearInterfaz();
    }


    /*
     Construye todos los componentes de la ventana
      de registro.
     */
    private void crearInterfaz(){
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10,10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)
    );
    JLabel Titulo = new JLabel(
        "Registro de Usuario",
        SwingConstants.CENTER
    );
    Titulo.setFont(new Font("Arial", Font.BOLD, 20));

     // Panel donde se colocan los campos del formulario.
    JPanel panelFormulario = new JPanel();
    panelFormulario.setLayout(new GridLayout(7, 2, 10, 15));

    txtUsuario = new JTextField();
    txtNombre = new JTextField();
    txtApellido = new JTextField();
    txtTelefono = new JTextField();
    txtCorreo = new JTextField();
    txtContrasena = new JPasswordField();
    txtConfirmarContrasena = new JPasswordField();

    panelFormulario.add(new JLabel("Usuario:"));
    panelFormulario.add(txtUsuario);

    panelFormulario.add(new JLabel("Nombre:"));
    panelFormulario.add(txtNombre);

    panelFormulario.add(new JLabel("Apellido:"));
    panelFormulario.add(txtApellido);

    panelFormulario.add(new JLabel("Teléfono:"));
    panelFormulario.add(txtTelefono);

    panelFormulario.add(new JLabel("Correo:"));
    panelFormulario.add(txtCorreo);

    panelFormulario.add(new JLabel("Contraseña:"));
    panelFormulario.add(txtContrasena);

    panelFormulario.add(new JLabel("Confirmar contraseña:"));
    panelFormulario.add(txtConfirmarContrasena);

    // Panel donde estarán los botones.
    JPanel panelBotones = new JPanel();

    btnRegistrar = new JButton("Registrar");
    btnVolver = new JButton("Volver");


    panelBotones.add(btnRegistrar);
    panelBotones.add(btnVolver);  

    panelPrincipal.add(Titulo, BorderLayout.NORTH);
    panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
    panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

    add(panelPrincipal);

     // Ejecuta el proceso de registro.
    btnRegistrar.addActionListener(e -> registrarUsuario());

        // Regresa a la ventana de inicio de sesión.
    btnVolver.addActionListener(e -> {
        Login login = new Login();
        login.setVisible(true);
        dispose();
    
    });
}

 /*
      Obtiene los datos del formulario, verifica que
      estén completos y registra el nuevo usuario.
     */
private void registrarUsuario(){

    String usuario = txtUsuario.getText().trim();
    String nombre = txtNombre.getText().trim();
    String apellido = txtApellido.getText().trim();
    String telefono = txtTelefono.getText().trim();
    String correo = txtCorreo.getText().trim();
    String contrasena = new String(txtContrasena.getPassword());
    String confirmarContrasena =
        new String(txtConfirmarContrasena.getPassword());

    // Verifica que todos los campos obligatorios estén completos.
    if (usuario.isEmpty()) {
    mostrarCampoFaltante("Nombre de usuario");
    return;
}

if (nombre.isEmpty()) {
    mostrarCampoFaltante("Nombre");
    return;
}

if (apellido.isEmpty()) {
    mostrarCampoFaltante("Apellido");
    return;
}

if (telefono.isEmpty()) {
    mostrarCampoFaltante("Teléfono");
    return;
}

if (correo.isEmpty()) {
    mostrarCampoFaltante("Correo electrónico");
    return;
}

if (contrasena.isEmpty()) {
    mostrarCampoFaltante("Contraseña");
    return;
}

if (confirmarContrasena.isEmpty()) {
    mostrarCampoFaltante("Confirmar contraseña");
    return;
}
// Verifica que las dos contraseñas sean iguales.
if (!contrasena.equals(confirmarContrasena)) {

    JOptionPane.showMessageDialog(
        this,
        "Las contraseñas no coinciden.",
        "Error",
        JOptionPane.ERROR_MESSAGE
    );

    return;
}
       // Se crea el objeto con la información ingresada.
    Usuario nuevoUsuario = new Usuario(
        
        usuario,
        nombre,
        apellido,
        telefono,
        correo,
        contrasena
    );

        // Se envían los datos a la base de datos.
    UsuarioDAO usuarioDAO = new UsuarioDAO();

    if (usuarioDAO.registrar(nuevoUsuario)) {
        JOptionPane.showMessageDialog(
            this,
            "Usuario registrado exitosamente."
        );

        new Login().setVisible(true);
        dispose();
    } else{
        JOptionPane.showMessageDialog(

            this,
            "No se pudo registrar el usuario.\n"
            + "Puede que el nombre de usuario ya exista.",
            "Error al registrar",
            JOptionPane.ERROR_MESSAGE
        );
    }
  }

    /*
     Muestra un mensaje indicando qué campo
      obligatorio falta por completar.
     */
  private void mostrarCampoFaltante(String campo) {

    JOptionPane.showMessageDialog(
        this,
        "Debe completar el campo: " + campo,
        "Campo obligatorio",
        JOptionPane.WARNING_MESSAGE
    );
}
}
