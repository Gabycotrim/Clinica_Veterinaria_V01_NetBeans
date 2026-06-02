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
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Tutor;
import util.Conexao;

/**
 * Classe responsável pela persistência dos dados do Tutor no banco de dados.
 * Realiza as operações de incluir, alterar, excluir, consultar e listar.
 * @author gabyc
 */

public class PTutor {
    
    // Objeto local para a conexão com o banco
    private Connection cnn;
    
    // Método construtor para carregar a conexão
    public PTutor() {
        cnn = Conexao.getConnection();
        try {
            // Define o encoding UTF-8 para suporte a acentuação
            cnn.createStatement().execute("SET client_encoding TO 'UTF8'");
        } catch (SQLException ex) {
            Logger.getLogger(PTutor.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    // Método para consultar um tutor pelo código
    public Tutor consultar(int codigo) {
        Tutor tutor = new Tutor();
        try {
            String sql = "SELECT * FROM tutor WHERE codigo = ?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setInt(1, codigo);
            ResultSet rst = prd.executeQuery();
            if (rst.next()) {
                tutor.setCodigo(rst.getInt("codigo"));
                tutor.setNome(rst.getString("nome"));
                tutor.setCpf(rst.getString("cpf"));
                tutor.setIdade(rst.getInt("idade"));
                tutor.setDataCadastro(rst.getDate("data_cadastro"));
                tutor.setPossuiConvenio(rst.getBoolean("possui_convenio"));
            }
            rst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tutor;
    }
   
    // Método para listar todos os tutores cadastrados
    public List<Tutor> listar() {
        List<Tutor> lista = new ArrayList<Tutor>();
        try {
            String sql = "SELECT * FROM tutor ORDER BY codigo";
            Statement prd = this.cnn.createStatement();
            ResultSet rst = prd.executeQuery(sql);
            while (rst.next()) {
                Tutor tutor = new Tutor();
                tutor.setCodigo(rst.getInt("codigo"));
                tutor.setNome(rst.getString("nome"));
                tutor.setCpf(rst.getString("cpf"));
                tutor.setIdade(rst.getInt("idade"));
                tutor.setDataCadastro(rst.getDate("data_cadastro"));
                tutor.setPossuiConvenio(rst.getBoolean("possui_convenio"));
                lista.add(tutor);
            }
            rst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    // Método para incluir um novo tutor no banco
    public void incluir(Tutor tutor) throws SQLException {
        try {
            this.cnn.setAutoCommit(false);
            String sql = "INSERT INTO tutor(nome, cpf, idade, data_cadastro, possui_convenio) VALUES(?,?,?,?,?)";
            PreparedStatement prd = cnn.prepareStatement(sql);
            prd.setString(1, tutor.getNome());
            prd.setString(2, tutor.getCpf());
            prd.setInt(3, tutor.getIdade());
            prd.setDate(4, new java.sql.Date(tutor.getDataCadastro().getTime()));
            prd.setBoolean(5, tutor.isPossuiConvenio());
            prd.executeUpdate();
            // Recupera o código gerado automaticamente pelo banco
            sql = "SELECT currval('tutor_codigo_seq') as codigo";
            Statement stm = this.cnn.createStatement();
            ResultSet rst = stm.executeQuery(sql);
            if (rst.next()) {
                tutor.setCodigo(rst.getInt("codigo"));
            }
            rst.close();
            this.cnn.commit();
        } catch (Exception e) {
            this.cnn.rollback();
        } finally {
            this.cnn.setAutoCommit(true);
        }
    }
    
    // Método para alterar os dados de um tutor existente
    public void alterar(Tutor tutor) throws SQLException {
        try {
            String sql = "UPDATE tutor SET nome=?, cpf=?, idade=?, data_cadastro=?, possui_convenio=? WHERE codigo=?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setString(1, tutor.getNome());
            prd.setString(2, tutor.getCpf());
            prd.setInt(3, tutor.getIdade());
            prd.setDate(4, new java.sql.Date(tutor.getDataCadastro().getTime()));
            prd.setBoolean(5, tutor.isPossuiConvenio());
            prd.setInt(6, tutor.getCodigo());
            prd.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Método para excluir um tutor pelo código
    public void excluir(Tutor tutor) throws SQLException {
        try {
            String sql = "DELETE FROM tutor WHERE codigo = ?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setInt(1, tutor.getCodigo());
            prd.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}