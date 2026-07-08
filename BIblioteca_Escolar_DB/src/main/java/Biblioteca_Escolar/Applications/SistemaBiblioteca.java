package Biblioteca_Escolar.Applications;

import java.sql.SQLException;

public class SistemaBiblioteca {
    static void main(String[] args) throws SQLException {
        System.out.println("Bem vindo ao sistema de biblioteca");
        Menu menu = new Menu();
        menu.menuPrincipal();
    }
}
