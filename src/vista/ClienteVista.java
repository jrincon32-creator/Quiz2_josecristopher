package vista;

import dao.ClienteDAO;
import modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ClienteVista extends JFrame {

    private JTextField txtNombre, txtApellido, txtEmail, txtTelefono;
    private JTable tabla;
    private DefaultTableModel modelo;

    ClienteDAO dao = new ClienteDAO();

    public ClienteVista() {
        setTitle("Clientes");
        setSize(650, 400);
        setLayout(null);

        // Labels y campos
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 20);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 20);
        add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 50, 80, 20);
        add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(100, 50, 150, 20);
        add(txtApellido);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 80, 80, 20);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(100, 80, 150, 20);
        add(txtEmail);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, 110, 80, 20);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(100, 110, 150, 20);
        add(txtTelefono);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 150, 100, 30);
        add(btnGuardar);

        JButton btnListar = new JButton("Listar");
        btnListar.setBounds(130, 150, 100, 30);
        add(btnListar);

        // Tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Email");
        modelo.addColumn("Teléfono");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(280, 20, 330, 300);
        add(scroll);

        // Eventos
        btnGuardar.addActionListener(e -> guardar());
        btnListar.addActionListener(e -> listar());

        setLocationRelativeTo(null);
    }

    private void guardar() {
        Cliente c = new Cliente();

        c.setNombre(txtNombre.getText());
        c.setApellido(txtApellido.getText());
        c.setEmail(txtEmail.getText());
        c.setTelefono(txtTelefono.getText());

        dao.insertar(c);
        listar(); // refresca tabla
        limpiar();
    }

    private void listar() {
        modelo.setRowCount(0);

        for (Cliente c : dao.listar()) {
            modelo.addRow(new Object[]{
                    c.getId_cliente(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getEmail(),
                    c.getTelefono()
            });
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
    }
}