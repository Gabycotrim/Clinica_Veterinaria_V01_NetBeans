<%-- 
    Document   : listaTutor
    Created on : 25/05/2026, 23:03:26
    Author     : gabyc
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listar Tutores</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
        <style>
            /* Cor laranja fluorescente para o botao Alterar */
            .btn-alterar {
                background-color: #FF6600;
                color: white;
                border: none;
            }
            .btn-alterar:hover {
                background-color: #FF4500;
                color: white;
            }
            /* Vermelho mais vivo para o botao Excluir */
            .btn-excluir {
                background-color: #FF0000;
                color: white;
                border: none;
            }
            .btn-excluir:hover {
                background-color: #CC0000;
                color: white;
            }
        </style>
    </head>
    <body>
        <jsp:include page="menu.jsp" />
        <div class="container mt-4">
            <h4>Listar Tutores</h4>
            <br/>
            <table class="table table-bordered table-striped">
                <thead class="table-dark">
                    <tr>
                        <th>Codigo</th>
                        <th>Nome</th>
                        <th>CPF</th>
                        <th>Idade</th>
                        <th>Data Cadastro</th>
                        <th>Convenio</th>
                        <th colspan="2">Acao</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="tutor" items="${listatutores}">
                        <tr>
                            <td>${tutor.codigo}</td>
                            <td>${tutor.nome}</td>
                            <td>${tutor.cpf}</td>
                            <td>${tutor.idade}</td>
                            <td>${tutor.dataCadastroFormatada}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${tutor.possuiConvenio}">Sim</c:when>
                                    <c:otherwise>Nao</c:otherwise>
                                </c:choose>
                            </td>
                            <%-- Botao para abrir formulario de alteracao --%>
                            <td>
                                <a href="${pageContext.request.contextPath}/CTutor?acao=editar&codigo=${tutor.codigo}"
                                   class="btn btn-sm btn-alterar">
                                    Alterar
                                </a>
                            </td>
                            <%-- Botao para excluir o tutor pedindo confirmacao --%>
                            <td>
                                <a href="${pageContext.request.contextPath}/CTutor?acao=excluir&codigo=${tutor.codigo}"
                                   class="btn btn-sm btn-excluir"
                                   onclick="return confirm('Confirma a exclusao?')">
                                    Excluir
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <hr/>
            <%-- Formulario de alteracao — aparece ao clicar em Alterar --%>
            <c:if test="${not empty tutorEditar}">
                <h5>Alterar Tutor</h5>
                <form action="${pageContext.request.contextPath}/CTutor" method="post">
                    <input type="hidden" name="codigo" value="${tutorEditar.codigo}"/>
                    <div class="d-flex align-items-center gap-2 flex-wrap">
                        <input type="text" class="form-control form-control-sm"
                               style="width:150px" name="nome"
                               value="${tutorEditar.nome}" placeholder="Nome" required/>
                        <input type="text" class="form-control form-control-sm"
                               style="width:130px" name="cpf"
                               value="${tutorEditar.cpf}" placeholder="CPF" required/>
                        <input type="number" class="form-control form-control-sm"
                               style="width:80px" name="idade"
                               value="${tutorEditar.idade}" placeholder="Idade" required/>
                        <input type="date" class="form-control form-control-sm"
                               style="width:150px" name="dataCadastro"
                               value="${tutorEditar.dataCadastro}" required/>
                        <select class="form-select form-select-sm" style="width:120px" name="possuiConvenio">
                            <option value="true" ${tutorEditar.possuiConvenio ? 'selected' : ''}>Sim</option>
                            <option value="false" ${!tutorEditar.possuiConvenio ? 'selected' : ''}>Nao</option>
                        </select>
                        <button type="submit" class="btn btn-sm btn-alterar">Salvar</button>
                        <a href="${pageContext.request.contextPath}/CTutor?acao=listar"
                           class="btn btn-sm btn-secondary">Cancelar</a>
                    </div>
                </form>
                <hr/>
            </c:if>
            <%-- Formulario para cadastrar um novo tutor --%>
            <h5>Novo Tutor</h5>
            <form action="${pageContext.request.contextPath}/CTutor" method="post">
                <input type="hidden" name="codigo" value="0"/>
                <div class="d-flex align-items-center gap-2 flex-wrap">
                    <input type="text" class="form-control form-control-sm"
                           style="width:150px" name="nome" placeholder="Nome" required/>
                    <input type="text" class="form-control form-control-sm"
                           style="width:130px" name="cpf" placeholder="CPF" required/>
                    <input type="number" class="form-control form-control-sm"
                           style="width:80px" name="idade" placeholder="Idade" required/>
                    <input type="date" class="form-control form-control-sm"
                           style="width:150px" name="dataCadastro" required/>
                    <select class="form-select form-select-sm" style="width:120px" name="possuiConvenio">
                        <option value="true">Sim</option>
                        <option value="false">Nao</option>
                    </select>
                    <button type="submit" class="btn btn-primary btn-sm">Salvar</button>
                </div>
            </form>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>