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
import model.Pet;
import model.Tutor;
import negocio.NPet;
import negocio.NTutor;
/**
 * Servlet responsavel por controlar as acoes relacionadas ao Pet.
 * Segue o padrao MVC, fazendo a ponte entre a camada de negocio e as paginas JSP.
 * @author gabyc
 */
@WebServlet(name = "CPet", urlPatterns = {"/CPet"})
public class CPet extends HttpServlet {
    // Constantes com os nomes das paginas JSP de destino
    private static final String LISTAR = "listaPet.jsp";
    // Objeto da camada de negocio para operacoes com Pet
    private final NPet nPet;
    // Objeto da camada de negocio para carregar a lista de tutores
    private final NTutor nTutor;
    // Construtor que inicializa os objetos de negocio
    public CPet() {
        super();
        nPet = new NPet();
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
            // Busca a lista de pets e envia para o JSP
            List<Pet> lista = nPet.listar();
            request.setAttribute("listapets", lista);
            // Busca a lista de tutores para o formulario de cadastro
            List<Tutor> listaTutores = nTutor.listar();
            request.setAttribute("listatutores", listaTutores);
            avancar = LISTAR;
        } else if (acao.equalsIgnoreCase("editar")) {
            // Busca o pet pelo codigo e envia para o formulario de edicao
            int codigo = Integer.parseInt(request.getParameter("codigo"));
            Pet petEditar = nPet.consultar(codigo);
            request.setAttribute("petEditar", petEditar);
            // Busca a lista de pets e tutores para exibir na tabela
            List<Pet> lista = nPet.listar();
            request.setAttribute("listapets", lista);
            List<Tutor> listaTutores = nTutor.listar();
            request.setAttribute("listatutores", listaTutores);
            avancar = LISTAR;
        } else if (acao.equalsIgnoreCase("excluir")) {
            // Cria o objeto pet com o codigo recebido e solicita a exclusao
            int codigo = Integer.parseInt(request.getParameter("codigo"));
            Pet pet = new Pet();
            pet.setCodigo(codigo);
            try {
                nPet.excluir(pet);
            } catch (SQLException ex) {
                Logger.getLogger(CPet.class.getName()).log(Level.SEVERE, null, ex);
            }
            // Apos excluir, atualiza a lista e volta para a listagem
            List<Pet> lista = nPet.listar();
            request.setAttribute("listapets", lista);
            // Busca a lista de tutores para o formulario de cadastro
            List<Tutor> listaTutores = nTutor.listar();
            request.setAttribute("listatutores", listaTutores);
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
     * Recebe os dados do formulario e salva (inclui ou altera) um pet.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Recupera os dados enviados pelo formulario
        String nome = request.getParameter("nome");
        String especie = request.getParameter("especie");
        String idadeParam = request.getParameter("idade");
        String dataNascimentoParam = request.getParameter("dataNascimento");
        String vacinadoParam = request.getParameter("vacinado");
        String codigoParam = request.getParameter("codigo");
        String tutorCodigoParam = request.getParameter("tutorCodigo");
        // Se o codigo estiver vazio ou nulo, define como 0 (novo cadastro)
        int codigo = (codigoParam == null || codigoParam.isEmpty()) ? 0 : Integer.parseInt(codigoParam);
        // Cria o objeto pet e preenche com os dados do formulario
        Pet pet = new Pet();
        pet.setCodigo(codigo);
        pet.setNome(nome);
        pet.setEspecie(especie);
        pet.setIdade(Integer.parseInt(idadeParam));
        pet.setVacinado(vacinadoParam != null && vacinadoParam.equals("true"));
        pet.setTutorCodigo(Integer.parseInt(tutorCodigoParam));
        try {
            // Converte a data recebida como String para o formato Date
            pet.setDataNascimento(new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dataNascimentoParam));
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Tenta salvar o pet (inclui se codigo = 0, altera se codigo > 0)
        try {
            nPet.salvar(pet);
        } catch (Exception ex) {
            Logger.getLogger(CPet.class.getName()).log(Level.SEVERE, null, ex);
        }
        // Apos salvar, redireciona para a listagem atualizada
        response.sendRedirect(request.getContextPath() + "/CPet?acao=listar");
    }
    /**
     * Retorna uma descricao resumida do Servlet.
     */
    @Override
    public String getServletInfo() {
        return "Servlet de controle da entidade Pet";
    }
}