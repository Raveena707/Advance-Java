<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.logic.bean.BookBean" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>View Book By ID</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: Arial, Helvetica, sans-serif;
}

body{
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background: linear-gradient(to right, #16222A, #3A6073);
    padding:30px;
}

.container{
    width:700px;
    background:white;
    padding:40px;
    border-radius:20px;
    box-shadow:0px 10px 30px rgba(0,0,0,0.3);
}

h2{
    text-align:center;
    margin-bottom:30px;
    color:#16222A;
    font-size:36px;
}

table{
    width:100%;
    border-collapse:collapse;
    border-radius:12px;
    overflow:hidden;
}

th{
    background:#16222A;
    color:white;
    padding:16px;
    font-size:18px;
}

td{
    padding:15px;
    text-align:center;
    border-bottom:1px solid #ddd;
    font-size:17px;
}

tr:hover{
    background:#eef7ff;
    transition:0.3s;
}

.no-record{
    text-align:center;
    color:red;
    font-size:24px;
    font-weight:bold;
    margin-top:20px;
}

.try-again{
    text-align:center;
    margin-top:25px;
}

.try-again a{
    text-decoration:none;
    background:#16222A;
    color:white;
    padding:12px 25px;
    border-radius:10px;
    font-size:17px;
    font-weight:bold;
    transition:0.3s;
}

.try-again a:hover{
    background:#0d1418;
    letter-spacing:1px;
}

.back{
    text-align:center;
    margin-top:30px;
}

.back a{
    text-decoration:none;
    color:#16222A;
    font-weight:bold;
    font-size:16px;
}

.back a:hover{
    text-decoration:underline;
}

</style>

</head>

<body>

<div class="container">

<h2> Book Details</h2>

<%

BookBean bb =
(BookBean) request.getAttribute("bean");

if(bb == null){

%>

<p class="no-record">❌ No Record Found</p>

<div class="try-again">
    <a href="ViewById.jsp">Try Again</a>
</div>

<%

}else{

%>

<table>

<tr>
    <th>Book ID</th>
    <th>Book Name</th>
    <th>Book Price</th>
    <th>Book Author</th>
</tr>

<tr>

<td><%= bb.getId() %></td>

<td><%= bb.getName() %></td>

<td> <%= bb.getPrice() %></td>

<td><%= bb.getAuthor() %></td>

</tr>

</table>

<%

}

%>

<div class="back">
    <a href="index.html"> Back To Home</a>
</div>

</div>

</body>
</html>