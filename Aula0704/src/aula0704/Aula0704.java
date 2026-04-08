/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula0704;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author IFSP
 */
public class Aula0704 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Connection conn = Conexao.getConexao();
        String sql = "INSERT INTO carros (marca, modelo) VALUES ('GM', 'MARAJO')";
        try {
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("Carro salvo com suceso");
           
            
        } catch (Exception e) {
            System.out.println("Erro" + e.getMessage());
        }
                }
    
}
