package org.example.model;

public class Usuario {
    private String nome;

    private String senha;

    private String matricula;

    private String tipo;

    public Usuario(String nome, String senha, String matricula, String tipo) {
        this.nome = nome;
        this.senha = senha;
        this.matricula = matricula;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
