/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package negocio;

import java.sql.SQLException;
import java.util.List;
import model.Pet;
import persistencia.PPet;

/**
 * Classe responsável pelas regras de negócio do Pet.
 * Faz a ponte entre o controller e a camada de persistência.
 * @author gabyc
 */

public class NPet {
    
    // Objeto da camada de persistência
    PPet persistencia;
    
    // Método construtor que inicializa a persistência
    public NPet() {
        persistencia = new PPet();
    }
    
    // Método para salvar um pet (inclui se código = 0, altera se código > 0)
    public void salvar(Pet pet) throws SQLException, Exception {
        validar(pet);
        if (pet.getCodigo() == 0) {
            persistencia.incluir(pet);
        } else {
            persistencia.alterar(pet);
        }
    }
    
    // Método para excluir um pet
    public void excluir(Pet pet) throws SQLException {
        persistencia.excluir(pet);
    }
    
    // Método para consultar um pet pelo código
    public Pet consultar(int codigo) {
        return persistencia.consultar(codigo);
    }
    
    // Método para listar todos os pets
    public List<Pet> listar() {
        return persistencia.listar();
    }
    
    // Método privado para validar os dados do pet antes de salvar
    private void validar(Pet pet) throws Exception {
        if (pet.getNome() == null || pet.getNome().isEmpty()) {
            throw new Exception("É necessário informar o nome do pet.");
        }
        if (pet.getEspecie() == null || pet.getEspecie().isEmpty()) {
            throw new Exception("É necessário informar a espécie do pet.");
        }
    }
}