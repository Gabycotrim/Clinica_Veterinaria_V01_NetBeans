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
import model.Consulta;
import util.Conexao;
/**
 * Classe responsável pela persistência dos dados da Consulta no banco de dados.
 * Realiza as operações de incluir, alterar, excluir, consultar e listar.
 * @author gabyc
 */
public class PConsulta {
    // Objeto local para a conexão com o banco
    private Connection cnn;
    // Método construtor para carregar a conexão
    public PConsulta() {
        cnn = Conexao.getConnection();
    }
    // Método para consultar uma consulta pelo código
    public Consulta consultar(int codigo) {
        Consulta consulta = new Consulta();
        try {
            String sql = "SELECT c.*, p.nome as pet_nome, p.prontuario as pet_prontuario "
                       + "FROM consulta c "
                       + "LEFT JOIN pet p ON c.pet_codigo = p.codigo "
                       + "WHERE c.codigo = ?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setInt(1, codigo);
            ResultSet rst = prd.executeQuery();
            if (rst.next()) {
                consulta.setCodigo(rst.getInt("codigo"));
                consulta.setDataConsulta(rst.getDate("data_consulta"));
                consulta.setProntuario(rst.getString("prontuario"));
                consulta.setQuantidadeDiasTratamento(rst.getInt("quantidade_dias_tratamento"));
                consulta.setRetorno(rst.getBoolean("retorno"));
                consulta.setValorConsulta(rst.getDouble("valor_consulta"));
                consulta.setPetCodigo(rst.getInt("pet_codigo"));
                consulta.setPetNome(rst.getString("pet_nome"));
                consulta.setPetProntuario(rst.getString("pet_prontuario"));
            }
            rst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return consulta;
    }
    // Método para listar todas as consultas cadastradas com o nome do pet
    public List<Consulta> listar() {
        List<Consulta> lista = new ArrayList<Consulta>();
        try {
            String sql = "SELECT c.*, p.nome as pet_nome, p.prontuario as pet_prontuario "
                       + "FROM consulta c "
                       + "LEFT JOIN pet p ON c.pet_codigo = p.codigo "
                       + "ORDER BY c.codigo";
            Statement prd = this.cnn.createStatement();
            ResultSet rst = prd.executeQuery(sql);
            while (rst.next()) {
                Consulta consulta = new Consulta();
                consulta.setCodigo(rst.getInt("codigo"));
                consulta.setDataConsulta(rst.getDate("data_consulta"));
                consulta.setProntuario(rst.getString("prontuario"));
                consulta.setQuantidadeDiasTratamento(rst.getInt("quantidade_dias_tratamento"));
                consulta.setRetorno(rst.getBoolean("retorno"));
                consulta.setValorConsulta(rst.getDouble("valor_consulta"));
                consulta.setPetCodigo(rst.getInt("pet_codigo"));
                consulta.setPetNome(rst.getString("pet_nome"));
                consulta.setPetProntuario(rst.getString("pet_prontuario"));
                lista.add(consulta);
            }
            rst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    // Método para incluir uma nova consulta no banco
    public void incluir(Consulta consulta) throws SQLException {
        try {
            this.cnn.setAutoCommit(false);
            String sql = "INSERT INTO consulta(data_consulta, prontuario, quantidade_dias_tratamento, retorno, valor_consulta, pet_codigo) VALUES(?,?,?,?,?,?)";
            PreparedStatement prd = cnn.prepareStatement(sql);
            prd.setDate(1, new java.sql.Date(consulta.getDataConsulta().getTime()));
            prd.setString(2, consulta.getProntuario());
            prd.setInt(3, consulta.getQuantidadeDiasTratamento());
            prd.setBoolean(4, consulta.isRetorno());
            prd.setDouble(5, consulta.getValorConsulta());
            prd.setInt(6, consulta.getPetCodigo());
            prd.executeUpdate();
            // Recupera o código gerado automaticamente pelo banco
            sql = "SELECT currval('consulta_codigo_seq') as codigo";
            Statement stm = this.cnn.createStatement();
            ResultSet rst = stm.executeQuery(sql);
            if (rst.next()) {
                consulta.setCodigo(rst.getInt("codigo"));
            }
            rst.close();
            this.cnn.commit();
        } catch (Exception e) {
            this.cnn.rollback();
        } finally {
            this.cnn.setAutoCommit(true);
        }
    }
    // Método para alterar os dados de uma consulta existente
    public void alterar(Consulta consulta) throws SQLException {
        try {
            String sql = "UPDATE consulta SET data_consulta=?, prontuario=?, quantidade_dias_tratamento=?, retorno=?, valor_consulta=?, pet_codigo=? WHERE codigo=?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setDate(1, new java.sql.Date(consulta.getDataConsulta().getTime()));
            prd.setString(2, consulta.getProntuario());
            prd.setInt(3, consulta.getQuantidadeDiasTratamento());
            prd.setBoolean(4, consulta.isRetorno());
            prd.setDouble(5, consulta.getValorConsulta());
            prd.setInt(6, consulta.getPetCodigo());
            prd.setInt(7, consulta.getCodigo());
            prd.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Método para excluir uma consulta pelo código
    public void excluir(Consulta consulta) throws SQLException {
        try {
            String sql = "DELETE FROM consulta WHERE codigo = ?";
            PreparedStatement prd = this.cnn.prepareStatement(sql);
            prd.setInt(1, consulta.getCodigo());
            prd.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}