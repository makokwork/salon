<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="domain.Service" %>

<%
Service s = (Service) request.getAttribute("serviceEdit");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактирование услуги</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/bootstrap.min.css">
</head>
<body>
<jsp:include page="/views/header.jsp" />

<div class="container mt-5">

    <h3>Редактировать услугу</h3>

    <form method="POST">

        <input type="hidden" name="id" value="<%= s.getId() %>">

        <div class="mb-3">
            <label class="form-label">Название</label>
            <input type="text" name="name" value="<%= s.getName() %>" class="form-control">
        </div>

        <div class="mb-3">
            <label class="form-label">Цена</label>
            <input type="number" name="price" value="<%= s.getPrice() %>" class="form-control">
        </div>

        <div class="mb-3">
            <label class="form-label">Длительность</label>
            <input type="number" name="duration" value="<%= s.getDuration() %>" class="form-control">
        </div>

        <button class="btn btn-primary">Сохранить</button>

        <a href="services" class="btn btn-secondary">Назад</a>

    </form>

</div>

<jsp:include page="/views/footer.jsp" />

<script src="<%= request.getContextPath() %>/js/bootstrap.bundle.min.js"></script>

</body>
</html>