package com.mycompany.avaliaifal;

public class Questao {
    private int id;
    private String enunciado;
    private String assunto;
    private String disciplina;
    private String opcaoA;
    private String opcaoB;
    private String opcaoC;
    private String opcaoD;
    private String opcaoE;
    private String respostaCorreta;

    public Questao() {}

    public Questao(int id, String enunciado, String assunto) {
        this.id = id;
        this.enunciado = enunciado;
        this.assunto = assunto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }

    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public String getOpcaoA() { return opcaoA; }
    public void setOpcaoA(String opcaoA) { this.opcaoA = opcaoA; }

    public String getOpcaoB() { return opcaoB; }
    public void setOpcaoB(String opcaoB) { this.opcaoB = opcaoB; }

    public String getOpcaoC() { return opcaoC; }
    public void setOpcaoC(String opcaoC) { this.opcaoC = opcaoC; }

    public String getOpcaoD() { return opcaoD; }
    public void setOpcaoD(String opcaoD) { this.opcaoD = opcaoD; }

    public String getOpcaoE() { return opcaoE; }
    public void setOpcaoE(String opcaoE) { this.opcaoE = opcaoE; }

    public String getRespostaCorreta() { return respostaCorreta; }
    public void setRespostaCorreta(String respostaCorreta) { this.respostaCorreta = respostaCorreta; }
}