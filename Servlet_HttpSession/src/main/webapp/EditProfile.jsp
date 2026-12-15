<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.logic.bean.UserBean" %>
    <%@ page import="com.logic.bean.CustomerBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit profile</title>
</head>
<body>
<%

HttpSession hs= request.getSession(false);

if(hs==null ||hs.getAttribute("ubean")==null){
	request.setAttribute("msg","Session Expired");
	
	RequestDispatcher rd=request.getRequestDispatcher("UserLogin.jsp");
	rd.include(request,response);
	
}
else{
	UserBean ub=(UserBean)hs.getAttribute("ubean");
	CustomerBean cb=(CustomerBean)hs.getAttribute("cbean");
    
	String uname=(cb!=null)? cb.getUname():"";

	%>
	<h2>Edit profile</h2>
	<form action="edit" method="post">
	<table border="1px">
	<tr>
	<th>User Id:</th>
	<td><input type="text" name="uId" readonly value="<%=ub.getId()%>"></td>
	</tr>
	
	<tr>
	<th>First Name:</th>
	<td><input type="text" name="fname"  value="<%=ub.getFname()%> "></td>
	</tr>
	
	<tr>
	<th>Last Name:</th>
	<td><input type="text" name="lname"  value="<%=ub.getLname()%> "></td>
	</tr>
	
	<tr>
	<th>Email Id:</th>
	<td><input type="text" name="email"  value="<%=ub.getMid()%> "></td>
	</tr>
	
	<tr>
	<th>Phone:</th>
	<td><input type="text" name="phone"  value="<%=ub.getPhone()%> "></td>
	</tr>
	
	<tr>
	<th>Address:</th>
	<td><input type="text" name="address"  value="<%=ub.getAddr()%> "></td>
	</tr>
	
	<tr>
	<th>Username:</th>
	<td><input type="text" name="uname"  value="<%=cb.getUname()%> "></td>
	</tr>
	
	
	<button type="submit">Update Profile</button>
	
	</table>
	</form>
	
	<%} %>

</body>
</html>