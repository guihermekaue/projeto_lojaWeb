<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>
        <c:choose>
            <c:when test="${not empty produto.id_Produto}">Alterar Produto</c:when>
            <c:otherwise>Incluir Produto</c:otherwise>
        </c:choose>
    </title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page page-center">
    <div class="form-card">

        <h1>
            <c:choose>
                <c:when test="${not empty produto.id_Produto}">Alterar Produto</c:when>
                <c:otherwise>Incluir Produto</c:otherwise>
            </c:choose>
        </h1>
        <p class="subtitle">
            Preencha os campos abaixo e salve para retornar à consulta de produtos.
        </p>

        <%-- Formulário único para inclusão e alteração (RF05, RF06, regra de negócio) --%>
        <form action="${pageContext.request.contextPath}/produtos" method="post" class="form-grid">

            <%-- Campo oculto: presente apenas na alteração; ausente na inclusão --%>
            <input type="hidden" name="idProduto" value="${produto.id_Produto}">

            <%-- Nome do produto --%>
            <div class="form-group">
                <label for="nomeProduto">Nome do produto</label>
                <input id="nomeProduto"
                       type="text"
                       name="nomeProduto"
                       value="${produto.nome_Produto}"
                       required
                       maxlength="150"
                       placeholder="Ex.: Notebook Dell Inspiron">
            </div>

            <%-- Preço --%>
            <div class="form-group">
                <label for="preco">Preço (R$)</label>
                <input id="preco"
                       type="number"
                       name="preco"
                       value="${produto.preco}"
                       required
                       min="0"
                       step="0.01"
                       placeholder="0.00">
            </div>

            <%-- Estoque --%>
            <div class="form-group">
                <label for="estoque">Estoque (unidades)</label>
                <input id="estoque"
                       type="number"
                       name="estoque"
                       value="${produto.estoque}"
                       required
                       min="0"
                       step="1"
                       placeholder="0">
            </div>

            <%-- Categoria – select populado pelo Servlet via listaCategorias (RF10) --%>
            <div class="form-group">
                <label for="idCategoria">Categoria</label>
                <select id="idCategoria" name="idCategoria" required>
                    <option value="">— Selecione uma categoria —</option>
                    <c:forEach var="cat" items="${listaCategorias}">
                        <%-- Marca a opção como selecionada se for a categoria do produto --%>
                        <option value="${cat.idCategoria}"
                            <c:if test="${cat.idCategoria == produto.id_Categoria}">selected</c:if>>
                            ${cat.nomeCategoria}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <%-- Ações do formulário --%>
            <div class="form-actions">
                <button class="btn btn-primary" type="submit">Salvar</button>
                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/produtos">Cancelar</a>
            </div>

        </form>
    </div>
</div>
</body>
</html>