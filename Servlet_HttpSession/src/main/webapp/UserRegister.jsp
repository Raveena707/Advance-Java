<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="uReg" method="post">
        UserID:
        <input type="number" name="uId" placeholder="User ID" required>
        <br>
        <br>
         First Name :
        <input type="text" name="fname" placeholder="First name" required>
        <br>
        <br>
         Last Name :
        <input type="text" name="lname" placeholder="Last Name" required>
        <br>
        <br>
         Email :
        <input type="email" name="email" placeholder="Email Address" required>
        <br>
        <br>
         Phone No :
        <input type="number" name="phone" placeholder="Contact number" required>
        <br>
        <br>
         Address :
        <input type="text" name="address" placeholder="Address" required>
        <br>
        <br>
        Username :
        <input type="text" name="uname" placeholder="Username here">
        <br>
        <br>
        
        Enter your password :
        <input type="password" name="pass" id="pass1" placeholder="Password here" required>
        <br>
        <br>
        Re-Enter your password :
        <input type="password" name="pass" id="pass2" placeholder="Password here" required>
        <br>
        <br>
        <button type="submit">Register</button>
      </form>  
</body>
</html>