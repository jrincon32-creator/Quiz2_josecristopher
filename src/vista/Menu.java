package vista;

import javax.swing.*;

public class Menu extends JFrame {

    public Menu() {
        setTitle("Menú");
        setSize(300, 200);
        setLayout(null);

        JButton btnCliente = new JButton("Clientes");
        btnCliente.setBounds(80, 40, 120, 30);
        add(btnCliente);

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBounds(80, 100, 120, 30);
        add(btnSalir);

        btnCliente.addActionListener(e -> new ClienteVista().setVisible(true));
        btnSalir.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
    }
}