<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="domain.Master" %>

<%
Master m = (Master) request.getAttribute("masterEdit");
if (m == null) {
%>
    <h3>Ошибка: мастер не найден</h3>
<%
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактирование мастера</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/bootstrap.min.css">
</head>
<body>

<jsp:include page="/views/header.jsp" />

<div class="container-fluid mt-4">
    <div class="row">

        <div class="col-6 offset-3 border bg-light p-4">

            <h3>Редактировать мастера</h3>

            <form method="POST">

                <input type="hidden" name="id" value="<%= m.getId() %>">

                <div class="mb-3">
                    <label class="form-label">ФИО</label>
                    <input type="text" name="name" value="<%= m.getFullName() %>" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Должность</label>
                    <input type="text" name="position" value="<%= m.getPosition() %>" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Телефон</label>
                    <input type="text" name="phone" value="<%= m.getPhone() %>" class="form-control">
                </div>

                <button class="btn btn-primary">Сохранить</button>
                <a href="masters" class="btn btn-secondary">Назад</a>

            </form>

        </div>

    </div>
</div>

<jsp:include page="/views/footer.jsp" />

<script src="<%= request.getContextPath() %>/js/bootstrap.bundle.min.js"></script>

</body>
</html>