<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Voter LogIn</title>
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
    form {
        background: #fff;
        padding: 25px;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.2);
        width: 350px;
        margin: 30px auto;
    }
    table {
        width: 100%;
    }
    td {
        padding: 10px;
        font-weight: bold;
        color: #333;
    }
    input[type="email"], input[type="password"] {
        width: 100%;
        padding: 8px;
        border: 1px solid #ccc;
        border-radius: 6px;
        transition: border-color 0.3s;
    }
    input[type="email"]:focus, input[type="password"]:focus {
        border-color: #4facfe;
        outline: none;
    }
    input[type="submit"] {
        width: 100%;
        padding: 10px;
        background: #4facfe;
        border: none;
        border-radius: 6px;
        color: #fff;
        font-size: 16px;
        cursor: pointer;
        transition: background 0.3s;
    }
    input[type="submit"]:hover {
        background: #00c6ff;
    }
    .msg {
        text-align: center;
        color: #ff4444;
        font-weight: bold;
        margin-bottom: 10px;
    }
</style>
</head>
<body>
    <h2>Voter Login</h2>
    <div class="msg">${param.msg}</div>
    <form action="login" method="get">
        <table>
            <tr>
                <td>Email :</td>
                <td><input type="email" name="em"></td>
            </tr>
            <tr>
                <td>Password :</td>
                <td><input type="password" name="pwd"></td>
            </tr>
            <tr>
                <td colspan="2"><input type="submit" value="Login"></td>
            </tr>
        </table>
    </form>
</body>
</html>
