<%-- 
    Document   : menu
    Created on : 25/05/2026, 23:02:44
    Author     : gabyc
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">

        <%-- Marca (Nome do Sistema com emoji) --%>
        <a class="navbar-brand d-flex align-items-center" href="${pageContext.request.contextPath}/index.jsp" style="text-decoration: none; padding: 5px 0;">
    
    <%-- Emoji com filtro para ficar branco --%>
    <div style="font-size: 2.5rem; margin-right: 15px; display: flex; align-items: center; filter: brightness(0) invert(1);">
        🐾
    </div>
    
    <%-- Bloco de texto --%>
    <div class="d-flex flex-column justify-content-center">
        <span style="font-size: 1.6rem; font-weight: 800; color: #ffffff; line-height: 1.0; margin-bottom: 2px;">PetVida</span>
        <span style="font-size: 0.85rem; font-weight: 300; color: rgba(255, 255, 255, 0.9); letter-spacing: 0.5px;">Clínica Veterinária</span>
    </div>
</a>

        <%-- Botão para colapsar o menu em telas menores --%>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menuNavbar">
            <span class="navbar-toggler-icon"></span>
        </button>

        <%-- Links de navegação --%>
        <div class="collapse navbar-collapse" id="menuNavbar">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">Início</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/CTutor?acao=listar">Tutores</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/CPet?acao=listar">Pets</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/CConsulta?acao=listar">Consultas</a>
                </li>
            </ul>
        </div>
    </div>
</nav>