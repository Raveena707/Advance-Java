<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
HttpSession hs=request.getSession(false);

if(hs!=null){
	
	hs.invalidate();
}
%>
<h2>Logout Done</h2>
<p>You will be redirected </p>

</body>
</html>