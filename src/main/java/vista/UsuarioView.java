package vista;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class UsuarioView extends JFrame {

    private JTextField txtNombre, txtEmail;
    private JTable tabla;
    private DefaultTableModel modelo;
    private UsuarioDAO dao = new UsuarioDAO();
    private int idSeleccionado = -1;

    public UsuarioView() {
        setTitle("CRUD Usuarios");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 25);
        add(txtNombre);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 60, 80, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(100, 60, 150, 25);
        add(txtEmail);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(300, 20, 100, 25);
        add(btnAgregar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(300, 60, 100, 25);
        add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(300, 100, 100, 25);
        add(btnEliminar);

        modelo = new DefaultTableModel(new Object[]{"ID", "Nombre", "Email"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 150, 440, 200);
        add(scroll);

        listar();

        // EVENTOS
        btnAgregar.addActionListener(e -> {
            dao.insertar(new Usuario(txtNombre.getText(), txtEmail.getText()));
            listar();
        });

        btnActualizar.addActionListener(e -> {
            Usuario u = new Usuario(txtNombre.getText(), txtEmail.getText());
            u.setId(idSeleccionado);
            dao.actualizar(u);
            listar();
        });

        btnEliminar.addActionListener(e -> {
            dao.eliminar(idSeleccionado);
            listar();
        });

        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                idSeleccionado = Integer.parseInt(tabla.getValueAt(fila, 0).toString());
                txtNombre.setText(tabla.getValueAt(fila, 1).toString());
                txtEmail.setText(tabla.getValueAt(fila, 2).toString());
            }
        });
    }

    private void listar() {
        modelo.setRowCount(0);
        List<Usuario> lista = dao.listar();

        for (Usuario u : lista) {
            modelo.addRow(new Object[]{u.getId(), u.getNombre(), u.getEmail()});
        }
    }
}