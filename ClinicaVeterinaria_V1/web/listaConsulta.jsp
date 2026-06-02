<%-- 
    Document   : listaConsulta
    Created on : 26/05/2026, 00:16:56
    Author     : gabyc
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listar Consultas</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    </head>
    <body>
        <jsp:include page="menu.jsp" />
        <div class="container mt-4">
            <h4>Listar Consultas</h4>
            <br/>
            <table class="table table-bordered table-striped">
                <thead class="table-dark">
                    <tr>
                        <th>Codigo</th>
                        <th>Data Consulta</th>
                        <th>Pet</th>
                        <th>Prontuario Pet</th>
                        <th>Anotacoes</th>
                        <th>Dias Tratamento</th>
                        <th>Retorno</th>
                        <th>Valor</th>
                        <th colspan="2">Acao</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaconsultas}" var="consulta">
                        <tr>
                            <td>${consulta.codigo}</td>
                            <td>${consulta.dataConsultaFormatada}</td>
                            <td>${consulta.petNome}</td>
                            <td>${consulta.petProntuario}</td>
                            <td>${consulta.prontuario}</td>
                            <td>${consulta.quantidadeDiasTratamento}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${consulta.retorno}">Sim</c:when>
                                    <c:otherwise>Nao</c:otherwise>
                                </c:choose>
                            </td>
                            <td>${consulta.valorConsulta}</td>
                            <td>
                                <button class="btn btn-sm btn-warning"
                                        onclick="ativarEdicao(${consulta.codigo},
                                                '${consulta.dataConsulta}',
                                                '${consulta.prontuario}',
                                                '${consulta.quantidadeDiasTratamento}',
                                                '${consulta.retorno}',
                                                '${consulta.valorConsulta}',
                                                '${consulta.petCodigo}')">
                                    Alterar
                                </button>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/CConsulta?acao=excluir&codigo=${consulta.codigo}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Confirma a exclusao?')">
                                    Excluir
                                </a>
                            </td>
                        </tr>
                        <tr id="edicao-${consulta.codigo}" style="display:none; background-color:#fff3cd;">
                            <td colspan="10">
                                <form action="${pageContext.request.contextPath}/CConsulta" method="post">
                                    <input type="hidden" name="codigo" value="${consulta.codigo}"/>
                                    <div class="d-flex align-items-center gap-2 flex-wrap">
                                        <input type="date" class="form-control form-control-sm"
                                               style="width:150px" id="input-data-${consulta.codigo}"
                                               name="dataConsulta" required/>
                                        <select class="form-select form-select-sm" style="width:150px"
                                                id="input-pet-${consulta.codigo}" name="petCodigo" required>
                                            <option value="">Pet...</option>
                                            <c:forEach var="pet" items="${listapets}">
                                                <option value="${pet.codigo}">${pet.nome} - ${pet.prontuario}</option>
                                            </c:forEach>
                                        </select>
                                        <input type="text" class="form-control form-control-sm"
                                               style="width:150px" id="input-prontuario-${consulta.codigo}"
                                               name="prontuario" placeholder="Anotacoes" required/>
                                        <input type="number" class="form-control form-control-sm"
                                               style="width:80px" id="input-dias-${consulta.codigo}"
                                               name="quantidadeDiasTratamento" placeholder="Dias" required/>
                                        <select class="form-select form-select-sm" style="width:100px"
                                                id="input-retorno-${consulta.codigo}" name="retorno">
                                            <option value="true">Sim</option>
                                            <option value="false">Nao</option>
                                        </select>
                                        <input type="number" step="0.01" class="form-control form-control-sm"
                                               style="width:100px" id="input-valor-${consulta.codigo}"
                                               name="valorConsulta" placeholder="Valor" required/>
                                        <button type="submit" class="btn btn-sm btn-success">Salvar</button>
                                        <button type="button" class="btn btn-sm btn-secondary"
                                                onclick="cancelarEdicao(${consulta.codigo})">
                                            Cancelar
                                        </button>
                                    </div>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <hr/>
            <h5>Nova Consulta</h5>
            <form action="${pageContext.request.contextPath}/CConsulta" method="post">
                <input type="hidden" name="codigo" value="0"/>
                <div class="d-flex align-items-center gap-2 flex-wrap">
                    <input type="date" class="form-control form-control-sm"
                           style="width:150px" name="dataConsulta" required/>
                    <select class="form-select form-select-sm" style="width:180px" name="petCodigo" required>
                        <option value="">Selecione o Pet...</option>
                        <c:forEach var="pet" items="${listapets}">
                            <option value="${pet.codigo}">${pet.nome} - ${pet.prontuario}</option>
                        </c:forEach>
                    </select>
                    <input type="text" class="form-control form-control-sm"
                           style="width:150px" name="prontuario"
                           placeholder="Anotacoes" required/>
                    <input type="number" class="form-control form-control-sm"
                           style="width:80px" name="quantidadeDiasTratamento"
                           placeholder="Dias" required/>
                    <select class="form-select form-select-sm" style="width:100px" name="retorno">
                        <option value="true">Sim</option>
                        <option value="false">Nao</option>
                    </select>
                    <input type="number" step="0.01" class="form-control form-control-sm"
                           style="width:100px" name="valorConsulta"
                           placeholder="Valor" required/>
                    <button type="submit" class="btn btn-primary btn-sm">Salvar</button>
                </div>
            </form>
        </div>
        <script>
            function ativarEdicao(codigo, data, prontuario, dias, retorno, valor, petCodigo) {
                document.getElementById("input-data-" + codigo).value = data;
                document.getElementById("input-prontuario-" + codigo).value = prontuario;
                document.getElementById("input-dias-" + codigo).value = dias;
                document.getElementById("input-retorno-" + codigo).value = retorno;
                document.getElementById("input-valor-" + codigo).value = valor;
                document.getElementById("input-pet-" + codigo).value = petCodigo;
                document.getElementById("edicao-" + codigo).style.display = "table-row";
            }
            function cancelarEdicao(codigo) {
                document.getElementById("edicao-" + codigo).style.display = "none";
            }
        </script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>