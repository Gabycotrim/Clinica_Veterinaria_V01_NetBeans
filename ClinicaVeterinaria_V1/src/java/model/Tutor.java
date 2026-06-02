/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;
import java.util.Date;
/**
 * Classe que representa o Tutor (dono do pet) no sistema.
 * @author gabyc
 */
public class Tutor {
    
// Atributos da classe
    private int codigo;
    private String cpf;
    private Date dataCadastro;
    private int idade;
    private String nome;
    private boolean possuiConvenio;
    
// Construtor da Classe Tutor
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public Date getDataCadastro() {
        return dataCadastro;
    }
    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    // Método que retorna a data de cadastro formatada no padrão brasileiro
    public String getDataCadastroFormatada() {
        return util.Data.formatarData(dataCadastro);
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public boolean isPossuiConvenio() {
        return possuiConvenio;
    }
    public void setPossuiConvenio(boolean possuiConvenio) {
        this.possuiConvenio = possuiConvenio;
    }
}