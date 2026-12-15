<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.logic.bean.UserBean" %>
    <%@ page import="com.logic.bean.CustomerBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>UserDetail</title>
</head>
<body>

<%

HttpSession hs= request.getSession(false);
UserBean ub=(UserBean)hs.getAttribute("ubean");
CustomerBean cb=(CustomerBean)hs.getAttribute("cbean");

if(hs==null || ub==null){
	request.setAttribute("msg","Session Expired");
	
	RequestDispatcher rd=request.getRequestDispatcher("UserLogin.jsp");
	rd.include(request,response);
	
}
else{
	%>
	<table border=1px>
	<caption>User Details</caption>
	<tr>
	<th>User ID</th>
	<td><%= ub.getId()%></td>
	
	</tr>
	<tr>
	<th>Full Name</th>
	<td><%= ub.getFname()%></td>
	
	</tr>
	<tr>
	<th>Last Name</th>
	<td><%= ub.getLname()%></td>
	
	</tr>
	<tr>
	<th>Email-id</th>
	<td><%= ub.getMid()%></td>
	
	</tr>
	<tr>
	<th>Phone no</th>
	<td><%= ub.getPhone()%></td>
	
	</tr>
	<tr>
	<th>Address</th>
	<td><%= ub.getAddr()%></td>
	
	</tr>
	
	
	
	</table>
	
	<%} %>
	
	

</body>
</html>