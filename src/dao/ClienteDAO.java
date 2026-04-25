package dao;

import conexion.Conexion;
import modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    Connection con = Conexion.conectar();

    public void insertar(Cliente c) {
        try {
            String sql = "INSERT INTO cliente(nombre, apellido, email, telefono) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getTelefono());

            ps.executeUpdate();
            System.out.println("Cliente insertado correctamente");

        } catch (Exception e) {
            System.out.println("Error insert: " + e);
        }
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();

        try {
            String sql = "SELECT * FROM cliente";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Cliente c = new Cliente();

                c.setId_cliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setEmail(rs.getString("email"));
                c.setTelefono(rs.getString("telefono"));

                lista.add(c);
            }

        } catch (Exception e) {
            System.out.println("Error listar: " + e);
        }

        return lista;
    }
}