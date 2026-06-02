/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;
import java.util.Date;
/**
 * Classe que representa a Consulta veterinaria no sistema.
 * Contém os atributos correspondentes à tabela 'consulta' do banco de dados.
 * @author gabyc
 */
public class Consulta {
    // Atributos da classe
    private int codigo;
    private Date dataConsulta;
    private String prontuario;
    private int quantidadeDiasTratamento;
    private boolean retorno;
    private double valorConsulta;
    // Atributo que relaciona a consulta ao pet
    private int petCodigo;
    private String petNome;
    private String petProntuario;
    // Construtor da Classe Consulta
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public Date getDataConsulta() {
        return dataConsulta;
    }
    public void setDataConsulta(Date dataConsulta) {
        this.dataConsulta = dataConsulta;
    }
    // Metodo que retorna a data da consulta formatada no padrao brasileiro
    public String getDataConsultaFormatada() {
        return util.Data.formatarData(dataConsulta);
    }
    public String getProntuario() {
        return prontuario;
    }
    public void setProntuario(String prontuario) {
        this.prontuario = prontuario;
    }
    public int getQuantidadeDiasTratamento() {
        return quantidadeDiasTratamento;
    }
    public void setQuantidadeDiasTratamento(int quantidadeDiasTratamento) {
        this.quantidadeDiasTratamento = quantidadeDiasTratamento;
    }
    public boolean isRetorno() {
        return retorno;
    }
    public void setRetorno(boolean retorno) {
        this.retorno = retorno;
    }
    public double getValorConsulta() {
        return valorConsulta;
    }
    public void setValorConsulta(double valorConsulta) {
        this.valorConsulta = valorConsulta;
    }
    public int getPetCodigo() {
        return petCodigo;
    }
    public void setPetCodigo(int petCodigo) {
        this.petCodigo = petCodigo;
    }
    public String getPetNome() {
        return petNome;
    }
    public void setPetNome(String petNome) {
        this.petNome = petNome;
    }
    public String getPetProntuario() {
        return petProntuario;
    }
    public void setPetProntuario(String petProntuario) {
        this.petProntuario = petProntuario;
    }
}