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
import model.Tutor;
import negocio.NTutor;
/**
 * Servlet responsavel por controlar as acoes relacionadas ao Tutor.
 * Segue o padrao MVC, fazendo a ponte entre a camada de negocio e as paginas JSP.
 * @author gabyc
 */
@WebServlet(name = "CTutor", urlPatterns = {"/CTutor"})
public class CTutor extends HttpServlet {
    // Constantes com os nomes das paginas JSP de destino
    private static final String LISTAR = "listaTutor.jsp";
    // Objeto da camada de negocio para operacoes com Tutor
    private final NTutor nTutor;
    // Construtor que inicializa o objeto de negocio
    public CTutor() {
        super();
        nTutor = new NTutor();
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
            // Busca a lista de tutores e envia para o JSP
            List<Tutor> lista = nTutor.listar();
            request.setAttribute("listatutores", lista);
            avancar = LISTAR;
        } else if (acao.equalsIgnoreCase("editar")) {
            // Busca o tutor pelo codigo e envia para o formulario de edicao
            int codigo = Integer.parseInt(request.getParameter("codigo"));
            Tutor tutorEditar = nTutor.consultar(codigo);
            request.setAttribute("tutorEditar", tutorEditar);
            // Busca a lista de tutores para exibir na tabela
            List<Tutor> lista = nTutor.listar();
            request.setAttribute("listatutores", lista);
            avancar = LISTAR;
        } else if (acao.equalsIgnoreCase("excluir")) {
            // Cria o objeto tutor com o codigo recebido e solicita a exclusao
            int codigo = Integer.parseInt(request.getParameter("codigo"));
            Tutor tutor = new Tutor();
            tutor.setCodigo(codigo);
            try {
                nTutor.excluir(tutor);
            } catch (SQLException ex) {
                Logger.getLogger(CTutor.class.getName()).log(Level.SEVERE, null, ex);
            }
            // Apos excluir, atualiza a lista e volta para a listagem
            List<Tutor> lista = nTutor.listar();
            request.setAttribute("listatutores", lista);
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
     * Recebe os dados do formulario e salva (inclui ou altera) um tutor.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Recupera os dados enviados pelo formulario
        String nome = request.getParameter("nome");
        String cpf = request.getParameter("cpf");
        String idadeParam = request.getParameter("idade");
        String dataCadastroParam = request.getParameter("dataCadastro");
        String possuiConvenioParam = request.getParameter("possuiConvenio");
        String codigoParam = request.getParameter("codigo");
        // Se o codigo estiver vazio ou nulo, define como 0 (novo cadastro)
        int codigo = (codigoParam == null || codigoParam.isEmpty()) ? 0 : Integer.parseInt(codigoParam);
        // Cria o objeto tutor e preenche com os dados do formulario
        Tutor tutor = new Tutor();
        tutor.setCodigo(codigo);
        tutor.setNome(nome);
        tutor.setCpf(cpf);
        tutor.setIdade(Integer.parseInt(idadeParam));
        tutor.setPossuiConvenio(possuiConvenioParam != null && possuiConvenioParam.equals("true"));
        try {
            // Converte a data recebida como String para o formato Date
            tutor.setDataCadastro(new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dataCadastroParam));
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Tenta salvar o tutor (inclui se codigo = 0, altera se codigo > 0)
        try {
            nTutor.salvar(tutor);
        } catch (Exception ex) {
            Logger.getLogger(CTutor.class.getName()).log(Level.SEVERE, null, ex);
        }
        // Apos salvar, redireciona para a listagem atualizada
        response.sendRedirect(request.getContextPath() + "/CTutor?acao=listar");
    }
    /**
     * Retorna uma descricao resumida do Servlet.
     */
    @Override
    public String getServletInfo() {
        return "Servlet de controle da entidade Tutor";
    }
}