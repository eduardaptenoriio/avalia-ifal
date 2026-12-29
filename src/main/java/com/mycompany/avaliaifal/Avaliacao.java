package com.mycompany.avaliaifal;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Avaliacao {

    private int id;
    private String titulo;
    private int idDisciplina;
    private int idTurma;
    private int idProfessor;
    private Date dataInicio;
    private Date dataFim;
    private boolean ativo;

    // Lista para guardar as questões associadas (Regra das 10 questões)
    private List<Questao> questoes;

    // Construtor padrão
    public Avaliacao() {
        this.questoes = new ArrayList<>();
        this.ativo = true;
    }

    // Construtor completo
    public Avaliacao(int id, String titulo, int idDisciplina, int idTurma, int idProfessor, Date dataInicio, Date dataFim, boolean ativo) {
        this.id = id;
        this.titulo = titulo;
        this.idDisciplina = idDisciplina;
        this.idTurma = idTurma;
        this.idProfessor = idProfessor;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.ativo = ativo;
        this.questoes = new ArrayList<>();
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public int getIdTurma() {
        return idTurma;
    }

    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim;
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public List<Questao> getQuestoes() {
        return questoes;
    }

    public void setQuestoes(List<Questao> questoes) {
        this.questoes = questoes;
    }

    public void adicionarQuestao(Questao questao) {
        if (this.questoes == null) {
            this.questoes = new ArrayList<>();
        }
        this.questoes.add(questao);
    }
}