<%@page import="com.voting.entities.Candidate"%>
<%@page import="java.util.List"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vote</title>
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
</style>
</head>
<body>
	<h2>Hello ${sessionScope.user_details.firstName} ${sessionScope.user_details.lastName}</h2>
	<form action="VoterServlet?msg=You Have Casted a Vote Successfully!" method="post">
	<h3>Candidates</h3>
	<table>
		<c:forEach var="a" items="${requestScope.candidate_list}">
            <tr>
                <td><input type="radio" name="votedTo" value="${a.candidateId}">${a.name}</td>
            </tr>
        </c:forEach>
   
        	<tr>
                <td><input type="submit" value="Vote"></td>
            </tr>
        </table>
	</form>
</body>
</html>