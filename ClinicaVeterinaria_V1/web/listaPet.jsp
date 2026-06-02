<%-- 
    Document   : listaPet
    Created on : 25/05/2026, 23:03:26
    Author     : gabyc
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listar Pets</title>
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
            <h4>Listar Pets</h4>
            <br/>
            <table class="table table-bordered table-striped">
                <thead class="table-dark">
                    <tr>
                        <th>Codigo</th>
                        <th>Nome</th>
                        <th>Especie</th>
                        <th>Idade</th>
                        <th>Data Nascimento</th>
                        <th>Vacinado</th>
                        <th>Tutor</th>
                        <th>Prontuario</th>
                        <th colspan="2">Acao</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="pet" items="${listapets}">
                        <tr>
                            <td>${pet.codigo}</td>
                            <td>${pet.nome}</td>
                            <td>${pet.especie}</td>
                            <td>${pet.idade}</td>
                            <td>${pet.dataNascimentoFormatada}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${pet.vacinado}">Sim</c:when>
                                    <c:otherwise>Nao</c:otherwise>
                                </c:choose>
                            </td>
                            <td>${pet.tutorNome}</td>
                            <td>${pet.prontuario}</td>
                            <%-- Botao para abrir formulario de alteracao --%>
                            <td>
                                <a href="${pageContext.request.contextPath}/CPet?acao=editar&codigo=${pet.codigo}"
                                   class="btn btn-sm btn-alterar">
                                    Alterar
                                </a>
                            </td>
                            <%-- Botao para excluir o pet pedindo confirmacao --%>
                            <td>
                                <a href="${pageContext.request.contextPath}/CPet?acao=excluir&codigo=${pet.codigo}"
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
            <c:if test="${not empty petEditar}">
                <h5>Alterar Pet</h5>
                <form action="${pageContext.request.contextPath}/CPet" method="post">
                    <input type="hidden" name="codigo" value="${petEditar.codigo}"/>
                    <div class="d-flex align-items-center gap-2 flex-wrap">
                        <input type="text" class="form-control form-control-sm"
                               style="width:150px" name="nome"
                               value="${petEditar.nome}" placeholder="Nome" required/>
                        <input type="text" class="form-control form-control-sm"
                               style="width:120px" name="especie"
                               value="${petEditar.especie}" placeholder="Especie" required/>
                        <input type="number" class="form-control form-control-sm"
                               style="width:80px" name="idade"
                               value="${petEditar.idade}" placeholder="Idade" required/>
                        <input type="date" class="form-control form-control-sm"
                               style="width:150px" name="dataNascimento"
                               value="${petEditar.dataNascimento}" required/>
                        <select class="form-select form-select-sm" style="width:100px" name="vacinado">
                            <option value="true" ${petEditar.vacinado ? 'selected' : ''}>Sim</option>
                            <option value="false" ${!petEditar.vacinado ? 'selected' : ''}>Nao</option>
                        </select>
                        <select class="form-select form-select-sm" style="width:150px" name="tutorCodigo" required>
                            <option value="">Tutor...</option>
                            <c:forEach var="tutor" items="${listatutores}">
                                <option value="${tutor.codigo}"
                                        ${tutor.codigo == petEditar.tutorCodigo ? 'selected' : ''}>
                                    ${tutor.nome}
                                </option>
                            </c:forEach>
                        </select>
                        <button type="submit" class="btn btn-sm btn-alterar">Salvar</button>
                        <a href="${pageContext.request.contextPath}/CPet?acao=listar"
                           class="btn btn-sm btn-secondary">Cancelar</a>
                    </div>
                </form>
                <hr/>
            </c:if>
            <%-- Formulario para cadastrar um novo pet --%>
            <h5>Novo Pet</h5>
            <form action="${pageContext.request.contextPath}/CPet" method="post">
                <input type="hidden" name="codigo" value="0"/>
                <div class="d-flex align-items-center gap-2 flex-wrap">
                    <input type="text" class="form-control form-control-sm"
                           style="width:150px" name="nome" placeholder="Nome" required/>
                    <input type="text" class="form-control form-control-sm"
                           style="width:120px" name="especie" placeholder="Especie" required/>
                    <input type="number" class="form-control form-control-sm"
                           style="width:80px" name="idade" placeholder="Idade" required/>
                    <input type="date" class="form-control form-control-sm"
                           style="width:150px" name="dataNascimento" required/>
                    <select class="form-select form-select-sm" style="width:100px" name="vacinado">
                        <option value="true">Sim</option>
                        <option value="false">Nao</option>
                    </select>
                    <select class="form-select form-select-sm" style="width:150px" name="tutorCodigo" required>
                        <option value="">Tutor...</option>
                        <c:forEach var="tutor" items="${listatutores}">
                            <option value="${tutor.codigo}">${tutor.nome}</option>
                        </c:forEach>
                    </select>
                    <button type="submit" class="btn btn-primary btn-sm">Salvar</button>
                </div>
            </form>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>