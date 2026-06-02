/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Pet;
import util.Conexao;
/**
 * Classe responsável pela persistência dos dados do Pet no banco de dados.
 * Realiza as operações de incluir, alterar, excluir, consultar e listar.
 * @author gabyc
 */
public class PPet {
    // Objeto local para a conexão com o banco
    private Connection cnn;
    // Método construtor para carregar a conexão
    public PPet() {
        cnn = Conexao.getConnection();
    }
    // Método para consultar um pet pelo código
    public Pet consultar(int codigo) {
        Pet pet = new Pet();
        try {
            String sql = "SELECT p.*, t.nome as tutor_nome FROM pet p "
                       + "LEFT JOIN tutor t ON p.tutor_codigo = t.codigo "
                       + "WHERE p.codigo = ?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setInt(1, codigo);
            ResultSet rst = prd.executeQuery();
            if (rst.next()) {
                pet.setCodigo(rst.getInt("codigo"));
                pet.setNome(rst.getString("nome"));
                pet.setEspecie(rst.getString("especie"));
                pet.setIdade(rst.getInt("idade"));
                pet.setDataNascimento(rst.getDate("data_nascimento"));
                pet.setVacinado(rst.getBoolean("vacinado"));
                pet.setTutorCodigo(rst.getInt("tutor_codigo"));
                pet.setTutorNome(rst.getString("tutor_nome"));
                pet.setProntuario(rst.getString("prontuario"));
            }
            rst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pet;
    }
    // Método para listar todos os pets cadastrados com o nome do tutor
    public List<Pet> listar() {
        List<Pet> lista = new ArrayList<Pet>();
        try {
            String sql = "SELECT p.*, t.nome as tutor_nome FROM pet p "
                       + "LEFT JOIN tutor t ON p.tutor_codigo = t.codigo "
                       + "ORDER BY p.codigo";
            Statement prd = this.cnn.createStatement();
            ResultSet rst = prd.executeQuery(sql);
            while (rst.next()) {
                Pet pet = new Pet();
                pet.setCodigo(rst.getInt("codigo"));
                pet.setNome(rst.getString("nome"));
                pet.setEspecie(rst.getString("especie"));
                pet.setIdade(rst.getInt("idade"));
                pet.setDataNascimento(rst.getDate("data_nascimento"));
                pet.setVacinado(rst.getBoolean("vacinado"));
                pet.setTutorCodigo(rst.getInt("tutor_codigo"));
                pet.setTutorNome(rst.getString("tutor_nome"));
                pet.setProntuario(rst.getString("prontuario"));
                lista.add(pet);
            }
            rst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    // Método para incluir um novo pet no banco
    public void incluir(Pet pet) throws SQLException {
        try {
            this.cnn.setAutoCommit(false);
            // Insere o pet sem o prontuario
            String sql = "INSERT INTO pet(nome, especie, idade, data_nascimento, vacinado, tutor_codigo) VALUES(?,?,?,?,?,?)";
            PreparedStatement prd = cnn.prepareStatement(sql);
            prd.setString(1, pet.getNome());
            prd.setString(2, pet.getEspecie());
            prd.setInt(3, pet.getIdade());
            prd.setDate(4, new java.sql.Date(pet.getDataNascimento().getTime()));
            prd.setBoolean(5, pet.isVacinado());
            prd.setInt(6, pet.getTutorCodigo());
            prd.executeUpdate();
            // Recupera o código gerado automaticamente pelo banco
            sql = "SELECT currval('pet_codigo_seq') as codigo";
            Statement stm = this.cnn.createStatement();
            ResultSet rst = stm.executeQuery(sql);
            if (rst.next()) {
                pet.setCodigo(rst.getInt("codigo"));
            }
            rst.close();
            // Gera o prontuario automaticamente no formato PET-00001
            sql = "UPDATE pet SET prontuario = 'PET-' || LPAD(nextval('pet_prontuario_seq')::text, 5, '0') WHERE codigo = ?";
            PreparedStatement prdProntuario = this.cnn.prepareStatement(sql);
            prdProntuario.setInt(1, pet.getCodigo());
            prdProntuario.executeUpdate();
            this.cnn.commit();
        } catch (Exception e) {
            this.cnn.rollback();
        } finally {
            this.cnn.setAutoCommit(true);
        }
    }
    // Método para alterar os dados de um pet existente
    public void alterar(Pet pet) throws SQLException {
        try {
            // Nao altera o prontuario pois e um identificador unico
            String sql = "UPDATE pet SET nome=?, especie=?, idade=?, data_nascimento=?, vacinado=?, tutor_codigo=? WHERE codigo=?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setString(1, pet.getNome());
            prd.setString(2, pet.getEspecie());
            prd.setInt(3, pet.getIdade());
            prd.setDate(4, new java.sql.Date(pet.getDataNascimento().getTime()));
            prd.setBoolean(5, pet.isVacinado());
            prd.setInt(6, pet.getTutorCodigo());
            prd.setInt(7, pet.getCodigo());
            prd.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Método para excluir um pet pelo código
    public void excluir(Pet pet) throws SQLException {
        try {
            String sql = "DELETE FROM pet WHERE codigo = ?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setInt(1, pet.getCodigo());
            prd.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}