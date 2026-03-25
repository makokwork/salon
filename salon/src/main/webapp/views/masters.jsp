<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="domain.Master" %>

<%
List<Master> masters = (List<Master>) request.getAttribute("masters");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Мастера</title>

    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>

<jsp:include page="/views/header.jsp" />

<div class="container-fluid mt-4">

    <div class="row">

       
        <div class="col-8 border bg-light p-3">

            <h3>Список мастеров</h3>

            <table class="table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>ФИО</th>
                    <th>Должность</th>
                    <th>Телефон</th>
                    <th>Ред.</th>
                    <th>Удал.</th>
                </tr>
                </thead>

                <tbody>
                <%
                    for (Master m : masters) {
                %>
                <tr>
                    <td><%= m.getId() %></td>
                    <td><%= m.getFullName() %></td>
                    <td><%= m.getPosition() %></td>
                    <td><%= m.getPhone() %></td>

                    <td>
                        <a href="editmaster?id=<%= m.getId() %>" class="btn btn-outline-primary btn-sm">✏️</a>
                    </td>

                    <td>
                        <a href="deletemaster?id=<%= m.getId() %>" 
   						onclick="return confirm('Удалить мастера?')" 
   						class="btn btn-outline-danger btn-sm">🗑</a>
                    </td>
                </tr>
                <%
                    }
                %>
                </tbody>
            </table>

        </div>

       
        <div class="col-4 border p-3">

            <h3>Новый мастер</h3>

            <form method="POST">

                <div class="mb-3">
                    <label class="form-label">ФИО</label>
                    <input type="text" name="name" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Должность</label>
                    <input type="text" name="position" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Телефон</label>
                    <input type="text" name="phone" class="form-control">
                </div>

                <button class="btn btn-primary">Добавить</button>

            </form>

        </div>

    </div>

</div>

<jsp:include page="/views/footer.jsp" />

<script src="js/bootstrap.bundle.min.js"></script>

</body>
</html>