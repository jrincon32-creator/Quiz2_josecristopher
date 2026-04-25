package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL  = "jdbc:oracle:thin:@192.168.254.215:1521:orcl";
    private static final String USER = "quiz1jc";
    private static final String PASS = "hola123";

    public static Connection conectar() {
        Connection con = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("CONEXION EXITOSA A ORACLE");

        } catch (Exception e) {
            System.out.println("ERROR DE CONEXION: " + e.getMessage());
        }

        return con;
    }
}