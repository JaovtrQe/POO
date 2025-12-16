package br.com.faculdade.model;
import br.com.faculdade.interfaces.IPessoa;

public class Professor implements IPessoa {

    private String nome;
    private String cpf;
    private String area;

    public Professor(String nome, String cpf, String area) {
        this.nome = nome;
        this.cpf = cpf;
        this.area = area;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String getCpf() {
        return cpf;
    }

    @Override
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}