package Biblioteca_Escolar.Entities;

import Biblioteca_Escolar.BancoDe_Dados.ConnectionClass;
import Biblioteca_Escolar.Enums.StatusLivro;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Livros extends Aluno {
    private String nomeLivro;
    private int idLivro;
    private StatusLivro disponivel;

    Connection connection = ConnectionClass.getConnection();

    public Livros(String nomeLivro, int idLivro, StatusLivro disponivel) throws SQLException {
        this.nomeLivro = nomeLivro;
        this.idLivro = idLivro;
        this.disponivel = disponivel;
    }

    public Livros(int numMatricula, int numMultas, int numLivros, String nomeLivro, int idLivro, StatusLivro disponivel) throws SQLException {
        super(numMatricula, numMultas, numLivros);
        this.nomeLivro = nomeLivro;
        this.idLivro = idLivro;
        this.disponivel = disponivel;
    }

    public static Livros[] livros;

    static {
        try {
            livros = new Livros[]{
                    new Livros("Harry potter", 1, StatusLivro.DISPONIVEL),
                    new Livros("Batman", 2, StatusLivro.INDISPONIVEL),
                    new Livros("Diario de um Banana", 3, StatusLivro.INDISPONIVEL),
                    new Livros("Vidas Secas", 4, StatusLivro.DISPONIVEL)
            };
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Livros() throws SQLException {

    }


    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public static StatusLivro verificarIdDoLivro(int id) {
        for (int i = 0; i < livros.length; i++) {
            if (id == livros[i].getIdLivro()) {
                id = i;
                return StatusLivro.DISPONIVEL;
            }
        }
        return StatusLivro.INDISPONIVEL;
    }
    @Override
    public String toString(){
        return "Livro emprestado: "+nomeLivro;
    }


    @Override
    public void colocarDados() throws SQLException {
        String sql = "INSERT INTO biblioteca_escolar.livros (Titulo, IdLivro, StatusLivro) VALUES ("
                + "'" + this.nomeLivro + "', "
                + this.idLivro + ", "
                + "'" + this.disponivel + "'"
                + ")";
        Statement stmt = connection.createStatement();
        stmt.execute(sql);
    }
}