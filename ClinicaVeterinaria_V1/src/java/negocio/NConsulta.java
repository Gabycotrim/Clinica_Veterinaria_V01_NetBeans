/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package negocio;

import java.sql.SQLException;
import java.util.List;
import model.Consulta;
import persistencia.PConsulta;

/**
 * Classe responsável pelas regras de negócio da Consulta.
 * Faz a ponte entre o controller e a camada de persistência.
 * @author gabyc
 */

public class NConsulta {
    
    // Objeto da camada de persistência
    PConsulta persistencia;
    
    // Método construtor que inicializa a persistência
    public NConsulta() {
        persistencia = new PConsulta();
    }
    
    // Método para salvar uma consulta (inclui se código = 0, altera se código > 0)
    public void salvar(Consulta consulta) throws SQLException, Exception {
        validar(consulta);
        if (consulta.getCodigo() == 0) {
            persistencia.incluir(consulta);
        } else {
            persistencia.alterar(consulta);
        }
    }
    
    // Método para excluir uma consulta
    public void excluir(Consulta consulta) throws SQLException {
        persistencia.excluir(consulta);
    }
    
    // Método para consultar uma consulta pelo código
    public Consulta consultar(int codigo) {
        return persistencia.consultar(codigo);
    }
    
    // Método para listar todas as consultas
    public List<Consulta> listar() {
        return persistencia.listar();
    }
    
    // Método privado para validar os dados da consulta antes de salvar
    private void validar(Consulta consulta) throws Exception {
        if (consulta.getDataConsulta() == null) {
            throw new Exception("É necessário informar a data da consulta.");
        }
        if (consulta.getProntuario() == null || consulta.getProntuario().isEmpty()) {
            throw new Exception("É necessário informar o prontuário da consulta.");
        }
        if (consulta.getValorConsulta() <= 0) {
            throw new Exception("É necessário informar um valor válido para a consulta.");
        }
    }
}