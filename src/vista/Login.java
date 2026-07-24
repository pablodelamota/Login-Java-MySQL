package vista;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    private JButton btnIngresar;
    private JButton btnRegistrar;

    public Login() {

        setTitle("Inicio de Sesión");
        setSize(520, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        crearInterfaz();
    }

    private void crearInterfaz() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        JLabel titulo = new JLabel(
                "INICIAR SESIÓN",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        // ==========================
        // FORMULARIO
        // ==========================

        JPanel panelFormulario = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        txtUsuario = new JTextField(15);
        txtContrasena = new JPasswordField(15);

        // Usuario
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(new JLabel("Usuario:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(txtUsuario, gbc);

        // Contraseña
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(new JLabel("Contraseña:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(txtContrasena, gbc);

        // ==========================
        // BOTONES
        // ==========================

        JPanel panelBotones = new JPanel();

        btnIngresar = new JButton("Ingresar");
        btnRegistrar = new JButton("Registrarse");

        panelBotones.add(btnIngresar);
        panelBotones.add(btnRegistrar);

        panelPrincipal.add(titulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        btnIngresar.addActionListener(e -> iniciarSesion());

        btnRegistrar.addActionListener(e -> {

            new Registro().setVisible(true);
            dispose();

        });
    }

    private void iniciarSesion() {

        String usuario = txtUsuario.getText().trim();

        String contrasena =
                new String(txtContrasena.getPassword());

        if (usuario.isEmpty() || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,
                    "Debe ingresar su usuario y contraseña.\n"
                            + "Si no está registrado debe registrarse.",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        Usuario usuarioEncontrado =
                usuarioDAO.iniciarSesion(
                        usuario,
                        contrasena
                );

        if (usuarioEncontrado != null) {

            JOptionPane.showMessageDialog(

                    this,
                    "Bienvenido, "
                            + usuarioEncontrado.getNombre()

            );

            new Principal(usuarioEncontrado).setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(

                    this,
                    "Usuario o contraseña incorrectos.",
                    "Error de inicio de sesión",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}