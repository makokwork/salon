<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Салон услуг</title>
</head>
<body>

<div class="container-fluid">

    <jsp:include page="/views/header.jsp" />

    <div class="container mt-5 text-center">

        <h2>Функции системы</h2>

        <ul class="list-group mt-4">
            <li class="list-group-item list-group-item-primary">
                <a href="services">Услуги</a>
            </li>
            <li class="list-group-item list-group-item-info">
                <a href="masters">Мастера</a>
            </li>
        </ul>

    </div>

    <jsp:include page="/views/footer.jsp" />

</div>

<script src="js/jquery-3.6.4.js"></script>
<script src="js/bootstrap.bundle.min.js"></script>

</body>
</html>