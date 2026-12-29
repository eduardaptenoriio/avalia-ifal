package com.mycompany.avaliaifal;

public class UsuarioSessao {

    private static Professor professorLogado;
    private static int idTurma;
    private static int idEstudante;

    public static Professor getProfessorLogado() {
        return professorLogado;
    }

    public static void setProfessorLogado(Professor professor) {
        UsuarioSessao.professorLogado = professor;
    }

    public static int getIdTurma() {
        return idTurma;
    }

    public static void setIdTurma(int id) {
        UsuarioSessao.idTurma = id;
    }

    public static int getIdEstudante() {
        return idEstudante;
    }

    public static void setIdEstudante(int id) {
        UsuarioSessao.idEstudante = id;
    }

    public static void encerrar() {
        professorLogado = null;
        idTurma = 0;
        idEstudante = 0;
    }

    public static void limparSessao() {
        encerrar();
    }
}