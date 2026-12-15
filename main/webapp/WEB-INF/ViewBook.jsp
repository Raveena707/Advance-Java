<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import ="com.logic.bean.BookBean"%>
<%@ page import ="java.util.ArrayList"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>View Books</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: Arial, Helvetica, sans-serif;
}

body{
    background: linear-gradient(to right, #0f2027, #203a43, #2c5364);
    min-height:100vh;
    padding:40px;
}

.container{
    width:90%;
    margin:auto;
    background:white;
    padding:35px;
    border-radius:18px;
    box-shadow:0px 10px 30px rgba(0,0,0,0.3);
}

h2{
    text-align:center;
    margin-bottom:30px;
    color:#203a43;
    font-size:38px;
}

table{
    width:100%;
    border-collapse:collapse;
    overflow:hidden;
    border-radius:12px;
}

th{
    background:#203a43;
    color:white;
    padding:16px;
    font-size:18px;
}

td{
    padding:14px;
    text-align:center;
    border-bottom:1px solid #ddd;
    font-size:17px;
}

tr:nth-child(even){
    background:#f4f4f4;
}

tr:hover{
    background:#dff6ff;
    transition:0.3s;
}

.no-record{
    text-align:center;
    color:red;
    font-size:22px;
    margin-top:20px;
    font-weight:bold;
}

.back{
    text-align:center;
    margin-top:30px;
}

.back a{
    text-decoration:none;
    background:#203a43;
    color:white;
    padding:12px 25px;
    border-radius:10px;
    font-size:17px;
    font-weight:bold;
    transition:0.3s;
}

.back a:hover{
    background:#10232b;
    letter-spacing:1px;
}

</style>

</head>

<body>

<div class="container">

<h2> Book List</h2>

<%

ArrayList<BookBean> al =
(ArrayList<BookBean>) request.getAttribute("list");

if(al == null || al.isEmpty()){

%>

<p class="no-record">❌ No Record Found</p>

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

<%

for(BookBean bb : al){

%>

<tr>

<td><%= bb.getId() %></td>

<td><%= bb.getName() %></td>

<td> <%= bb.getPrice() %></td>

<td><%= bb.getAuthor() %></td>

</tr>

<%

}

%>

</table>

<%

}

%>

<div class="back">
    <a href="index.html"> Back to Home</a>
</div>

</div>

</body>
</html>