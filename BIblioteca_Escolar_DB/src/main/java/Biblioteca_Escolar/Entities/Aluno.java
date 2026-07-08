package Biblioteca_Escolar.Entities;

import Biblioteca_Escolar.BancoDe_Dados.ConnectionClass;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Aluno {

    private int numMatricula;
    private int numMultas;
    private int numLivros;


    public Aluno() throws SQLException {

    }
    public Aluno(int numMatricula, int numMultas, int numLivros) throws SQLException {
        this.numMatricula = numMatricula;
        this.numMultas = numMultas;
        this.numLivros = numLivros;

    }

    public static Aluno[] alunos;

    static {
        try {
            alunos = new Aluno[]{
                    new Aluno(1, 0, 2),
                    new Aluno(2, 2, 1),
                    new Aluno(3, 0, 4),
                    new Aluno(4, 0, 1)
            };
        } catch (SQLException e) {
        }
    }

    public int getNumLivros() {
        return numLivros;
    }

    public void setNumLivros(int numLivros) {
        this.numLivros = numLivros;
    }

    public int getNumMatricula() {
        return numMatricula;
    }

    public void setNumMatricula(int numMatricula) {
        this.numMatricula = numMatricula;
    }

    public int getNumMultas() {
        return numMultas;
    }

    public void setNumMultas(int numMultas) {
        this.numMultas = numMultas;
    }
    public boolean verificarMatricula(int matricula){
        for (int i = 0; i<alunos.length; i++) {
            if (alunos[i].getNumMatricula() == matricula) {
                this.numMatricula = alunos[i].getNumMatricula();
                this.numMultas = alunos[i].getNumMultas();
                this.numLivros = alunos[i].getNumLivros();

                return true;
            }
        }
        return false;
    }

    public boolean verificarMultas(){
        boolean multa = false;
        if (getNumMultas() > 0){
            System.out.println("Possui multa");
            multa = true;
        }
        return multa;
    }

    public boolean verificarLivros() {
        boolean livrosEmprestados = false;
        if (getNumLivros() >= 3) {
            livrosEmprestados = true;
        }
        return livrosEmprestados;
    }
    @Override
    public String toString() {
        return "Matricula do aluno: "+numMatricula+ " Multas do aluno: "+numMultas+ " Livros emprestados: "+numLivros;
    }

    Connection connection = ConnectionClass.getConnection();

    public void colocarDados() throws SQLException {
        String sql = "INSERT INTO biblioteca_escolar.alunos (Matricula, LivrosEmprestados, Multas) VALUES(" + numMatricula + ", "
                + numLivros + ","
                + numMultas+")";
        Statement stmt = connection.createStatement();
        stmt.execute(sql);
    }
    public void selectDados() throws SQLException {
        String sql = "SELECT * FROM alunos";

        try(Connection conexao = ConnectionClass.getConnection()){


            Statement stmt = conexao.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                int Matricula = rs.getInt("Matricula");
                int livrosEmprestados = rs.getInt("LivrosEmprestados");
                int multas = rs.getInt("Multas");

                System.out.println("Matriculas: "+Matricula+ " Livros emprestados:"+livrosEmprestados+" Multas: "+multas);

            }
        }

    }

}

