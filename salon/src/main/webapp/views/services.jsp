<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="domain.Service" %>

<%
Service s1 = new Service(1L, "Стрижка", 1000, 60);
Service s2 = new Service(2L, "Окрашивание", 2000, 120);

Service[] services = new Service[]{s1, s2};
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Услуги</title>

   
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
<jsp:include page="/views/header.jsp" />
<div class="container-fluid mt-4">

    <div class="row">

       
        <div class="col-8 border bg-light p-3">

            <h3>Список услуг</h3>

            <table class="table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Название</th>
                    <th>Цена</th>
                    <th>Длительность</th>
                    <th>Ред.</th>
                    <th>Удал.</th>
                </tr>
                </thead>

                <tbody>
                <%
                    for (Service s : services) {
                %>
                <tr>
                    <td><%= s.getId() %></td>
                    <td><%= s.getName() %></td>
                    <td><%= s.getPrice() %></td>
                    <td><%= s.getDuration() %> мин</td>

                    <td>
                        <a href="#" class="btn btn-outline-primary btn-sm">✏️</a>
                    </td>

                    <td>
                        <a href="#" class="btn btn-outline-danger btn-sm">🗑</a>
                    </td>
                </tr>
                <%
                    }
                %>
                </tbody>
            </table>

        </div>

       
        <div class="col-4 border p-3">

            <h3>Новая услуга</h3>

            <form method="POST">

                <div class="mb-3">
                    <label class="form-label">Название</label>
                    <input type="text" name="name" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Цена</label>
                    <input type="number" name="price" class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Длительность (мин)</label>
                    <input type="number" name="duration" class="form-control">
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