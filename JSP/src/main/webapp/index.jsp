<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Hello JSP</h1>

<!-- Variable declare -->
<%--<% 
int a;
int b;
int c;
%> --%>

<!-- Declaration -->

<%-- <%!
 a=20;
 b=30;
 c= a+b;
--%>

<%-- <h1> <%= c %> </h1> --%>  <!-- for comment -->

<h2><%
String name="Rahul";
out.println("Welcome: "+ name);
%></h2>





</body>
</html>