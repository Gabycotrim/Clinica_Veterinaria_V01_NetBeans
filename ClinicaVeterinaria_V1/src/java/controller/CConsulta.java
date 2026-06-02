/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Consulta;
import model.Pet;
import negocio.NConsulta;
import negocio.NPet;
/**
 * Servlet responsavel por controlar as acoes relacionadas a Consulta.
 * Segue o padrao MVC, fazendo a ponte entre a camada de negocio e as paginas JSP.
 * @author gabyc
 */
@WebServlet(name = "CConsulta", urlPatterns = {"/CConsulta"})
public class CConsulta extends HttpServlet {
    // Constantes com os nomes das paginas JSP de destino
    private static final String LISTAR = "listaConsulta.jsp";
    // Objeto da camada de negocio para operacoes com Consulta
    private final NConsulta nConsulta;
    // Objeto da camada de negocio para carregar a lista de pets
    private final NPet nPet;
    // Construtor que inicializa os objetos de negocio
    public CConsulta() {
        super();
        nConsulta = new NConsulta();
        nPet = new NPet();
    }
    /**
     * Metodo doGet - trata as requisicoes do tipo GET.
     * Recebe o parametro "acao" pela URL e decide qual operacao executar.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Recupera o parametro "acao" enviado pela URL
        String acao = request.getParameter("acao");
        String avancar = "";
        // Se nenhuma acao for informada, define "listar" como padrao
        if (acao == null) {
            acao = "listar";
        }
        // Verifica qual acao foi solicitada e executa o bloco correspondente
        if (acao.equalsIgnoreCase("listar")) {
            // Busca a lista de consultas e envia para o JSP
            List<Consulta> lista = nConsulta.listar();
            request.setAttribute("listaconsultas", lista);
            // Busca a lista de pets para o formulario de cadastro
            List<Pet> listaPets = nPet.listar();
            request.setAttribute("listapets", listaPets);
            avancar = LISTAR;
        } else if (acao.equalsIgnoreCase("excluir")) {
            // Cria o objeto consulta com o codigo recebido e solicita a exclusao
            int codigo = Integer.parseInt(request.getParameter("codigo"));
            Consulta consulta = new Consulta();
            consulta.setCodigo(codigo);
            try {
                nConsulta.excluir(consulta);
            } catch (SQLException ex) {
                Logger.getLogger(CConsulta.class.getName()).log(Level.SEVERE, null, ex);
            }
            // Apos excluir, atualiza a lista e volta para a listagem
            List<Consulta> lista = nConsulta.listar();
            request.setAttribute("listaconsultas", lista);
            // Busca a lista de pets para o formulario de cadastro
            List<Pet> listaPets = nPet.listar();
            request.setAttribute("listapets", listaPets);
            avancar = LISTAR;
        } else {
            // Acao nao reconhecida - redireciona para a listagem por padrao
            avancar = LISTAR;
        }
        // Encaminha a requisicao para a pagina JSP definida na variavel avancar
        RequestDispatcher tela = request.getRequestDispatcher(avancar);
        tela.forward(request, response);
    }
    /**
     * Metodo doPost - trata as requisicoes do tipo POST.
     * Recebe os dados do formulario e salva (inclui ou altera) uma consulta.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Recupera os dados enviados pelo formulario
        String dataConsultaParam = request.getParameter("dataConsulta");
        String prontuario = request.getParameter("prontuario");
        String qtdDiasParam = request.getParameter("quantidadeDiasTratamento");
        String retornoParam = request.getParameter("retorno");
        String valorParam = request.getParameter("valorConsulta");
        String codigoParam = request.getParameter("codigo");
        String petCodigoParam = request.getParameter("petCodigo");
        // Se o codigo estiver vazio ou nulo, define como 0 (novo cadastro)
        int codigo = (codigoParam == null || codigoParam.isEmpty()) ? 0 : Integer.parseInt(codigoParam);
        // Cria o objeto consulta e preenche com os dados do formulario
        Consulta consulta = new Consulta();
        consulta.setCodigo(codigo);
        consulta.setProntuario(prontuario);
        consulta.setQuantidadeDiasTratamento(Integer.parseInt(qtdDiasParam));
        consulta.setRetorno(retornoParam != null && retornoParam.equals("true"));
        consulta.setValorConsulta(Double.parseDouble(valorParam));
        consulta.setPetCodigo(Integer.parseInt(petCodigoParam));
        try {
            // Converte a data recebida como String para o formato Date
            consulta.setDataConsulta(new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dataConsultaParam));
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Tenta salvar a consulta (inclui se codigo = 0, altera se codigo > 0)
        try {
            nConsulta.salvar(consulta);
        } catch (Exception ex) {
            Logger.getLogger(CConsulta.class.getName()).log(Level.SEVERE, null, ex);
        }
        // Apos salvar, redireciona para a listagem atualizada
        response.sendRedirect(request.getContextPath() + "/CConsulta?acao=listar");
    }
    /**
     * Retorna uma descricao resumida do Servlet.
     */
    @Override
    public String getServletInfo() {
        return "Servlet de controle da entidade Consulta";
    }
}