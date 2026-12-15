<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.logic.bean.UserBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
</head>
<body>
<%

HttpSession hs= request.getSession(false);

if(hs==null || hs.getAttribute("ubean")==null){
	request.setAttribute("msg","Session Expired");
	
	RequestDispatcher rd=request.getRequestDispatcher("UserLogin.jsp");
	rd.include(request,response);
	
}
else{
	
	UserBean ub=(UserBean)hs.getAttribute("ubean");
	%>
	
	<h1>Welcome <%=ub.getFname() %></h1>
	
	<%} %>
	
	<a href="UserDetail.jsp">View Details</a>
	<a href="EditProfile.jsp">Edit Details</a>
	<a href="Logout.jsp">Logout </a>
	

	
	








</body>
</html>