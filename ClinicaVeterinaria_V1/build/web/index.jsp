<%-- 
    Document   : index
    Created on : 19/05/2026, 21:17:59
    Author     : gabyc
--%>

<%-- Página principal do sistema --%>
<%@page language="java" contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Clínica Veterinária</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <%-- Importação do Bootstrap para estilização da página --%>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
        <style>
            /* Estilo do título principal */
            .titulo-sistema {
                margin-top: 60px;
                margin-bottom: 10px;
                font-weight: bold;
                color: #0d6efd;
            }
            /* Linha decorativa abaixo do título */
            .linha-decorativa {
                width: 80px;
                height: 4px;
                background-color: #0d6efd;
                margin: 0 auto 20px auto;
                border-radius: 2px;
            }
            /* Subtítulo */
            .subtitulo {
                color: #6c757d;
                margin-bottom: 50px;
            }
            /* Efeito de hover nos cards */
            .card:hover {
                transform: translateY(-4px);
                transition: 0.3s;
                box-shadow: 0 6px 18px rgba(0,0,0,0.1);
            }
        </style>
    </head>
    <body class="bg-white">
        <%-- Inclusão do menu de navegação --%>
        <jsp:include page="menu.jsp" />

        <div class="container text-center">
            <%-- Título centralizado e bonito --%>
            <h2 class="titulo-sistema">Sistema de Gestão de Clínica Veterinária</h2>
            <div class="linha-decorativa"></div>
            <p class="subtitulo">Selecione um módulo para começar</p>

            <%-- Cards de acesso rápido --%>
            <div class="row justify-content-center g-4">

                <%-- Card Tutores --%>
                <div class="col-md-3">
                    <div class="card border-primary h-100">
                        <div class="card-body text-center py-4">
                            <h3>👤</h3>
                            <h6 class="card-title fw-bold text-primary">Tutores</h6>
                            <p class="card-text text-muted small">Gerencie os tutores dos pets.</p>
                            <%-- Link para acessar o módulo de Tutores --%>
                            <a href="${pageContext.request.contextPath}/CTutor?acao=listar"
                               class="btn btn-primary btn-sm">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

                <%-- Card Pets --%>
                <div class="col-md-3">
                    <div class="card border-success h-100">
                        <div class="card-body text-center py-4">
                            <h3>🐾</h3>
                            <h6 class="card-title fw-bold text-success">Pets</h6>
                            <p class="card-text text-muted small">Gerencie os animais cadastrados.</p>
                            <%-- Link para acessar o módulo de Pets --%>
                            <a href="${pageContext.request.contextPath}/CPet?acao=listar"
                               class="btn btn-success btn-sm">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

                <%-- Card Consultas --%>
                <div class="col-md-3">
                    <div class="card border-danger h-100">
                        <div class="card-body text-center py-4">
                            <h3>📋</h3>
                            <h6 class="card-title fw-bold text-danger">Consultas</h6>
                            <p class="card-text text-muted small">Gerencie as consultas veterinárias.</p>
                            <%-- Link para acessar o módulo de Consultas --%>
                            <a href="${pageContext.request.contextPath}/CConsulta?acao=listar"
                               class="btn btn-danger btn-sm">
                                Acessar
                            </a>
                        </div>
                    </div>
                </div>

            </div>
        </div>

        <%-- Bootstrap JS para menu responsivo --%>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>