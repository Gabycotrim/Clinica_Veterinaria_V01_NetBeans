/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package negocio;

import java.sql.SQLException;
import java.util.List;
import model.Tutor;
import persistencia.PTutor;

/**
 * Classe responsável pelas regras de negócio do Tutor.
 * Faz a ponte entre o controller e a camada de persistência.
 * @author gabyc
 */

public class NTutor {
    
    // Objeto da camada de persistência
    PTutor persistencia;
    
    // Método construtor que inicializa a persistência
    public NTutor() {
        persistencia = new PTutor();
    }
    
    // Método para salvar um tutor (inclui se código = 0, altera se código > 0)
    public void salvar(Tutor tutor) throws SQLException, Exception {
        validar(tutor);
        if (tutor.getCodigo() == 0) {
            persistencia.incluir(tutor);
        } else {
            persistencia.alterar(tutor);
        }
    }
    
    // Método para excluir um tutor
    public void excluir(Tutor tutor) throws SQLException {
        persistencia.excluir(tutor);
    }
    
    // Método para consultar um tutor pelo código
    public Tutor consultar(int codigo) {
        return persistencia.consultar(codigo);
    }
    
    // Método para listar todos os tutores
    public List<Tutor> listar() {
        return persistencia.listar();
    }
    
    // Método privado para validar os dados do tutor antes de salvar
    private void validar(Tutor tutor) throws Exception {
        if (tutor.getNome() == null || tutor.getNome().isEmpty()) {
            throw new Exception("É necessário informar o nome do tutor.");
        }
        if (tutor.getCpf() == null || tutor.getCpf().isEmpty()) {
            throw new Exception("É necessário informar o CPF do tutor.");
        }
    }
}