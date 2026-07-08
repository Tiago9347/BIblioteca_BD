package Biblioteca_Escolar.BancoDe_Dados;

import java.sql.Connection;
import java.sql.DriverManager;

    public class ConexaoDB {
    static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306";
        String user = "root";
        String password = "";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("Conexão realizada com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
