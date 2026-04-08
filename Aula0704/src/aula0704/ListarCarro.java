/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula0704;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 *
 * @author IFSP
 */
public class ListarCarro {
    
    public static void main(String[] args){
        Connection conn = Conexao.getConexao();
        String sql = "SELECT * FROM carros";
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                System.out.println(marca + "-" + modelo);
            }
        } catch (Exception e) {
            System.out.println("Erro:" + e.getMessage());
        }
    
    }
    
}
