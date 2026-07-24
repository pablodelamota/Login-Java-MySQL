package vista;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Principal extends JFrame {

    private Usuario usuarioSesion;
    private UsuarioDAO usuarioDAO;

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    private JButton btnNuevo;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnCerrar;

    public Principal(Usuario usuario) {

        this.usuarioSesion = usuario;
        this.usuarioDAO = new UsuarioDAO();

        setTitle("Panel Principal");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        crearInterfaz();
        cargarTabla();
    }

    private void crearInterfaz() {

        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "USUARIOS REGISTRADOS",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 10, 10)
        );

        String[] columnas = {
                "ID",
                "Usuario",
                "Nombre",
                "Apellido",
                "Teléfono",
                "Correo"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);

        tablaUsuarios.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla =
                new JScrollPane(tablaUsuarios);

        scrollTabla.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        JPanel panelBotones = new JPanel();

        btnNuevo = new JButton("Nuevo");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar sesión");

        panelBotones.add(btnNuevo);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        panelBotones.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 20, 10)
        );

        add(titulo, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnNuevo.addActionListener(e -> abrirRegistro());

        btnActualizar.addActionListener(
                e -> actualizarUsuarioSeleccionado()
        );

        btnEliminar.addActionListener(
                e -> eliminarUsuarioSeleccionado()
        );

        btnCerrar.addActionListener(e -> cerrarSesion());
    }

    private void cargarTabla() {

        modeloTabla.setRowCount(0);

        List<Usuario> usuarios =
                usuarioDAO.listarUsuarios();

        for (Usuario usuario : usuarios) {

            Object[] fila = {
                    usuario.getId(),
                    usuario.getUsuario(),
                    usuario.getNombre(),
                    usuario.getApellido(),
                    usuario.getTelefono(),
                    usuario.getCorreo()
            };

            modeloTabla.addRow(fila);
        }
    }

    private Usuario obtenerUsuarioSeleccionado() {

        int filaSeleccionada =
                tablaUsuarios.getSelectedRow();

        if (filaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un usuario de la tabla.",
                    "Usuario no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return null;
        }

        int id = Integer.parseInt(
                modeloTabla.getValueAt(
                        filaSeleccionada,
                        0
                ).toString()
        );

        List<Usuario> usuarios =
                usuarioDAO.listarUsuarios();

        for (Usuario usuario : usuarios) {

            if (usuario.getId() == id) {
                return usuario;
            }
        }

        return null;
    }

    private void abrirRegistro() {

        new Registro().setVisible(true);
        dispose();
    }

    private void actualizarUsuarioSeleccionado() {

        Usuario usuarioSeleccionado =
                obtenerUsuarioSeleccionado();

        if (usuarioSeleccionado == null) {
            return;
        }

        JTextField txtUsuario = new JTextField(
                usuarioSeleccionado.getUsuario()
        );

        JTextField txtNombre = new JTextField(
                usuarioSeleccionado.getNombre()
        );

        JTextField txtApellido = new JTextField(
                usuarioSeleccionado.getApellido()
        );

        JTextField txtTelefono = new JTextField(
                usuarioSeleccionado.getTelefono()
        );

        JTextField txtCorreo = new JTextField(
                usuarioSeleccionado.getCorreo()
        );

        JPasswordField txtContrasena =
                new JPasswordField(
                        usuarioSeleccionado.getContrasena()
                );

        JPanel panelFormulario =
                new JPanel(new GridLayout(6, 2, 10, 10));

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

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                panelFormulario,
                "Actualizar usuario",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (respuesta != JOptionPane.OK_OPTION) {
            return;
        }

        String nuevoUsuario =
                txtUsuario.getText().trim();

        String nuevoNombre =
                txtNombre.getText().trim();

        String nuevoApellido =
                txtApellido.getText().trim();

        String nuevoTelefono =
                txtTelefono.getText().trim();

        String nuevoCorreo =
                txtCorreo.getText().trim();

        String nuevaContrasena =
                new String(txtContrasena.getPassword());

        if (nuevoUsuario.isEmpty()
                || nuevoNombre.isEmpty()
                || nuevoApellido.isEmpty()
                || nuevoTelefono.isEmpty()
                || nuevoCorreo.isEmpty()
                || nuevaContrasena.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Todos los campos son obligatorios.",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        usuarioSeleccionado.setUsuario(nuevoUsuario);
        usuarioSeleccionado.setNombre(nuevoNombre);
        usuarioSeleccionado.setApellido(nuevoApellido);
        usuarioSeleccionado.setTelefono(nuevoTelefono);
        usuarioSeleccionado.setCorreo(nuevoCorreo);
        usuarioSeleccionado.setContrasena(nuevaContrasena);

        if (usuarioDAO.actualizar(usuarioSeleccionado)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario actualizado correctamente."
            );

            cargarTabla();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo actualizar el usuario.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void eliminarUsuarioSeleccionado() {

        Usuario usuarioSeleccionado =
                obtenerUsuarioSeleccionado();

        if (usuarioSeleccionado == null) {
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que desea eliminar al usuario "
                        + usuarioSeleccionado.getUsuario()
                        + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (usuarioDAO.eliminar(
                usuarioSeleccionado.getId()
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario eliminado correctamente."
            );

            cargarTabla();

            if (usuarioSeleccionado.getId()
                    == usuarioSesion.getId()) {

                JOptionPane.showMessageDialog(
                        this,
                        "El usuario de la sesión fue eliminado."
                );

                new Login().setVisible(true);
                dispose();
            }

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo eliminar el usuario.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cerrarSesion() {

        new Login().setVisible(true);
        dispose();
    }
}