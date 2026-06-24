<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>

<style>

body{
    font-family:Arial;
    background:#f4f6f9;
    padding:40px;
}

.container{
    width:500px;
    margin:auto;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 0 15px rgba(0,0,0,0.1);
}

h1{
    text-align:center;
    margin-bottom:20px;
}

p{
    font-size:20px;
    margin:15px 0;
}

</style>

</head>
<body>

<div class="container">

    <h1>Student Details</h1>

    <p>
        <strong>Name:</strong>
        <%= request.getAttribute("name") %>
    </p>

    <p>
        <strong>Age:</strong>
        <%= request.getAttribute("age") %>
    </p>

    <p>
        <strong>Department:</strong>
        <%= request.getAttribute("department") %>
    </p>

    <p>
        <strong>Phone Number:</strong>
        <%= request.getAttribute("phoneNumber") %>
    </p>

</div>

</body>
</html>