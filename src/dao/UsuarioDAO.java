package dao;

import conexion.Conexion;
import java.sql.*;

public class UsuarioDAO {

    Connection con = Conexion.conectar();

    public boolean validar(String user, String pass) {
        boolean acceso = false;

        try {
            String sql = "SELECT * FROM usuarios WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                acceso = true;
            }

        } catch (Exception e) {
            System.out.println("Error login: " + e);
        }

        return acceso;
    }
}