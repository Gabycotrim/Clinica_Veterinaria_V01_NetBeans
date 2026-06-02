/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;
import java.util.Date;
/**
 * Classe que representa o Pet (animal) no sistema.
 * Contém os atributos correspondentes à tabela 'pet' do banco de dados.
 * @author gabyc
 */
public class Pet {
    // Atributos da classe
    private int codigo;
    private Date dataNascimento;
    private String especie;
    private int idade;
    private String nome;
    private boolean vacinado;
    private int tutorCodigo;
    private String tutorNome;
    // Prontuario como identificador unico do pet
    private String prontuario;
    // Construtor da Classe Pet
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public Date getDataNascimento() {
        return dataNascimento;
    }
    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    // Metodo que retorna a data de nascimento formatada no padrao brasileiro
    public String getDataNascimentoFormatada() {
        return util.Data.formatarData(dataNascimento);
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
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
    public boolean isVacinado() {
        return vacinado;
    }
    public void setVacinado(boolean vacinado) {
        this.vacinado = vacinado;
    }
    public int getTutorCodigo() {
        return tutorCodigo;
    }
    public void setTutorCodigo(int tutorCodigo) {
        this.tutorCodigo = tutorCodigo;
    }
    public String getTutorNome() {
        return tutorNome;
    }
    public void setTutorNome(String tutorNome) {
        this.tutorNome = tutorNome;
    }
    public String getProntuario() {
        return prontuario;
    }
    public void setProntuario(String prontuario) {
        this.prontuario = prontuario;
    }
}