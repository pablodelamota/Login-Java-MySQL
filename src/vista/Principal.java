package vista;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/*
 Esta clase representa el panel principal del sistema.
  Desde aquí se pueden visualizar, registrar,
  actualizar y eliminar usuarios.
 */
public class Principal extends JFrame {

    // Guarda la información del usuario que inició sesión.
    private Usuario usuarioSesion;
      // Se utiliza para realizar operaciones con la base de datos.
    private UsuarioDAO usuarioDAO;
     // Tabla donde se muestran los usuarios registrados.
    private JTable tablaUsuarios;
     // Modelo que administra las filas y columnas de la tabla.
    private DefaultTableModel modeloTabla;
    // Botones principales de la ventana.
    private JButton btnNuevo;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnCerrar;


    /*
     Constructor del panel principal.
     Recibe el usuario que inició sesión y prepara la ventana.
     */
    public Principal(Usuario usuario) {


        // Guarda el usuario que actualmente utiliza el sistema.
        this.usuarioSesion = usuario;
         // Inicializa el objeto que se comunica con la base de datos.
        this.usuarioDAO = new UsuarioDAO();

        setTitle("Panel Principal");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);


        // Crea los componentes y carga los usuarios registrados.
        crearInterfaz();
        cargarTabla();
    }

    /*
      Construye los componentes gráficos
      que forman el panel principal.
     */

    private void crearInterfaz() {

         // Organiza la ventana utilizando un BorderLayout.
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "USUARIOS REGISTRADOS",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 10, 10)
        );
   // Nombres de las columnas que tendrá la tabla.
        String[] columnas = {
                "ID",
                "Usuario",
                "Nombre",
                "Apellido",
                "Teléfono",
                "Correo"
        };

        /*
         Crea el modelo de la tabla.
         Se sobrescribe isCellEditable para evitar
          que los datos puedan editarse directamente.
         */
        modeloTabla = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

         // Crea la tabla utilizando el modelo definido anteriormente.
        tablaUsuarios = new JTable(modeloTabla);

         // Permite seleccionar solamente una fila a la vez.
        tablaUsuarios.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

         // Agrega barras de desplazamiento a la tabla.
        JScrollPane scrollTabla =
                new JScrollPane(tablaUsuarios);

        scrollTabla.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

          // Panel donde se colocan los botones principales.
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

        // Agrega los componentes a sus posiciones correspondientes.
        add(titulo, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

           // Abre la ventana de registro para agregar otro usuario.
        btnNuevo.addActionListener(e -> abrirRegistro());

           // Actualiza los datos del usuario seleccionado.
        btnActualizar.addActionListener(
                e -> actualizarUsuarioSeleccionado()
        );

         // Elimina el usuario seleccionado.
        btnEliminar.addActionListener(
                e -> eliminarUsuarioSeleccionado()
        );

        // Cierra la sesión y regresa al Login.
        btnCerrar.addActionListener(e -> cerrarSesion());
    }


    /*
      Consulta todos los usuarios registrados
      y los muestra dentro de la tabla.
     */
    private void cargarTabla() {
        // Elimina las filas anteriores antes de volver a cargar.
        modeloTabla.setRowCount(0);

        // Obtiene la lista completa de usuarios.
        List<Usuario> usuarios =
                usuarioDAO.listarUsuarios();

    // Recorre la lista para agregar cada usuario a la tabla.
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
    /*
     usca y devuelve el usuario correspondiente
      a la fila seleccionada en la tabla.
     */
    private Usuario obtenerUsuarioSeleccionado() {

          // Obtiene el número de la fila seleccionada.
        int filaSeleccionada =
                tablaUsuarios.getSelectedRow();

    // Verifica que el usuario haya seleccionado una fila.
        if (filaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un usuario de la tabla.",
                    "Usuario no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return null;
        }
 // Obtiene el ID que se encuentra en la primera columna.
        int id = Integer.parseInt(
                modeloTabla.getValueAt(
                        filaSeleccionada,
                        0
                ).toString()
        );

         // Consulta nuevamente la lista de usuarios.
        List<Usuario> usuarios =
                usuarioDAO.listarUsuarios();


        /*
         Busca en la lista el usuario que tenga
         el mismo ID de la fila seleccionada.
         */
        for (Usuario usuario : usuarios) {

            if (usuario.getId() == id) {
                return usuario;
            }
        }

        // Retorna null si el usuario no fue encontrado.
        return null;
    }
    /*
      Abre la ventana de registro para crear
      un nuevo usuario.
     */
    private void abrirRegistro() {

        new Registro().setVisible(true);
        dispose();
    }

    /*
     Permite modificar los datos del usuario
      que se encuentre seleccionado en la tabla.
     */
    private void actualizarUsuarioSeleccionado() {

         // Obtiene la información del usuario seleccionado.
        Usuario usuarioSeleccionado =
                obtenerUsuarioSeleccionado();

        // Detiene el proceso si no se seleccionó ningún usuario.
        if (usuarioSeleccionado == null) {
            return;
        }

         /*
          Crea los campos del formulario y coloca
         los datos actuales del usuario.
         */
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

         // Panel que organiza los campos del formulario.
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

         /*
        Muestra el formulario dentro de una ventana
         de confirmación.
         */
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                panelFormulario,
                "Actualizar usuario",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

         // Cancela el proceso si no se presiona el botón aceptar.
        if (respuesta != JOptionPane.OK_OPTION) {
            return;
        }

          // Obtiene la nueva información escrita en el formulario.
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

         // Comprueba que todos los campos estén completos.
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

         // Actualiza los atributos del objeto seleccionado.
        usuarioSeleccionado.setUsuario(nuevoUsuario);
        usuarioSeleccionado.setNombre(nuevoNombre);
        usuarioSeleccionado.setApellido(nuevoApellido);
        usuarioSeleccionado.setTelefono(nuevoTelefono);
        usuarioSeleccionado.setCorreo(nuevoCorreo);
        usuarioSeleccionado.setContrasena(nuevaContrasena);

         // Envía la información actualizada a la base de datos.
        if (usuarioDAO.actualizar(usuarioSeleccionado)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario actualizado correctamente."
            );

         // Vuelve a cargar la tabla para mostrar los cambios.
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
    /*
      Elimina de la base de datos el usuario
      que se encuentre seleccionado.
     */
    private void eliminarUsuarioSeleccionado() {

         // Obtiene la información del usuario seleccionado.
        Usuario usuarioSeleccionado =
                obtenerUsuarioSeleccionado();


        // Detiene el proceso si no se seleccionó un usuario.
        if (usuarioSeleccionado == null) {
            return;
        }

        // Solicita una confirmación antes de eliminar.
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que desea eliminar al usuario "
                        + usuarioSeleccionado.getUsuario()
                        + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
  // Cancela el proceso si la respuesta no es afirmativa.
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        // Intenta eliminar el usuario utilizando su ID.
        if (usuarioDAO.eliminar(
                usuarioSeleccionado.getId()
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario eliminado correctamente."
            );

             // Actualiza la tabla después de eliminar.
            cargarTabla();


            /*
              Si el usuario eliminado es el mismo que inició
              la sesión, se regresa a la ventana de Login.
             */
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
     /*
     Cierra la sesión actual y muestra nuevamente
      la ventana de inicio de sesión.
     */
    private void cerrarSesion() {

        new Login().setVisible(true);
        dispose();
    }
}