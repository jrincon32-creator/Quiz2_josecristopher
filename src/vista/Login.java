
package vista;

import dao.UsuarioDAO;
import javax.swing.*;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    public Login() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setBounds(20, 30, 80, 20);
        add(lblUser);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(100, 30, 150, 20);
        add(txtUsuario);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(20, 70, 80, 20);
        add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(100, 70, 150, 20);
        add(txtPassword);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(100, 110, 100, 30);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

        setLocationRelativeTo(null);
    }

    private void login() {
        String user = txtUsuario.getText();
        String pass = new String(txtPassword.getPassword());

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.validar(user, pass)) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + user);
            new Menu().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}