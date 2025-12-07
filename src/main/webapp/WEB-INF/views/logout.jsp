<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logout Page</title>
<style>
	body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #4facfe, #00f2fe);
        margin: 0;
        padding: 0;
    }
    h2 {
        text-align: center;
        color: #fff;
        margin-top: 40px;
        font-size: 28px;
        text-shadow: 1px 1px 2px #333;
    }
    .msg {
        text-align: center;
        
        font-weight: bold;
        margin-bottom: 10px;
    }
</style>
</head>
<body>
<h2>Hello ${sessionScope.user_details.firstName} ${sessionScope.user_details.lastName}</h2>
<div class="msg">${param.msg}</div>
<%session.invalidate();%>
<h2>Byee!!</h2>
</body>
</html>