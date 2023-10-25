/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Connection;
import java.sql.Connection;
import java.sql.SQLException;
/**
 *
 * @author Richard
 */
public class TestaConexao {
     public static void main(String[] args) throws SQLException { 
        Connection connection = new ConectarBd().getConnection(); 
        System.out.println("Conexão aberta!");
         connection.close();  
   }
}
