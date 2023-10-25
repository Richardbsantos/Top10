package Connection;

import java.sql.*;
import java.sql.DriverManager;

public class ConectarBd {

    public static Connection conectabd() {
        String driver = "com.mysql.jdbc.Driver";

        String url = "jdbc:mysql://localhost:3306/Top10";
        String user = "root";
        String password = "fg123456";
  //  estabelecer uma conecxão
        try {
            Class.forName(driver);
            Connection conexao = DriverManager.getConnection(url,user,password);
            return conexao;
            
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
            
    }

    public Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
