<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Search Book By ID</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: Arial, Helvetica, sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background: linear-gradient(to right, #232526, #414345);
}

.container{
    width:420px;
    background:white;
    padding:40px;
    border-radius:18px;
    box-shadow:0px 10px 30px rgba(0,0,0,0.3);
    text-align:center;
}

h2{
    margin-bottom:30px;
    color:#232526;
    font-size:30px;
}

label{
    display:block;
    text-align:left;
    margin-bottom:10px;
    font-weight:bold;
    color:#333;
    font-size:17px;
}

input{
    width:100%;
    padding:14px;
    border:2px solid #ddd;
    border-radius:10px;
    font-size:16px;
    margin-bottom:25px;
    transition:0.3s;
}

input:focus{
    border-color:#232526;
    outline:none;
    box-shadow:0px 0px 8px rgba(35,37,38,0.4);
}

button{
    width:100%;
    padding:14px;
    border:none;
    border-radius:10px;
    background:#232526;
    color:white;
    font-size:17px;
    font-weight:bold;
    cursor:pointer;
    transition:0.3s;
}

button:hover{
    background:#111;
    transform:scale(1.03);
    letter-spacing:1px;
}

.back{
    margin-top:20px;
}

.back a{
    text-decoration:none;
    color:#232526;
    font-weight:bold;
}

.back a:hover{
    text-decoration:underline;
}

</style>

</head>

<body>

<div class="container">

    <h2>🔍 Search Book By ID</h2>

    <form action="viewBy" method="post">

        <label>Book ID</label>

        <input type="number"
               name="id"
               placeholder="Enter Your Book ID"
               required>

        <button type="submit">
            📚 Search Book
        </button>

    </form>

    <div class="back">
        <a href="index.html">⬅ Back to Home</a>
    </div>

</div>

</body>
</html>