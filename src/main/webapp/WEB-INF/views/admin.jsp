<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Page</title>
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
    	background: #fff;
        padding: 25px;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.2);
        width: 350px;
        margin: 30px auto;
        border:thin red;
    }
    td {
        padding: 10px;
        font-weight: bold;
        color: #333;
    }
</style>
</head>
<body>
<h2>Top 2 candidates with max Votes:</h2>
rank 1: ${requestScope.can_list[0].name} (${requestScope.can_list[0].party}) Votes: ${requestScope.can_list[0].votes} 
<br>
rank 2: ${requestScope.can_list[1].name} (${requestScope.can_list[1].party}) Votes: ${requestScope.can_list[1].votes}


<h2>Votes Analysis</h2>
<table>
<thead>
<tr>
<th>PARTY</th>
<th>TOTAL VOTES</th>
</tr>
</thead>
<tbody>
<c:forEach var="p" items="${requestScope.analysis}">

	<tr>
		<td>${p.party}</td>
		<td>${p.votes}</td>
	</tr>	
	
</c:forEach>
</tbody>
</table>
<!-- 
<% boolean clicked=false; %>
<button onclick="<% clicked=true;%>">List All Candidates</button>
<c:if test="clicked">
<c:forEach var="a" items="${requestScope.can_list}">
            <tr>
                <td>${a.name}</td>
                <td>${a.party}</td>
                <td>${a.votes}</td>
             </tr>
</c:forEach>

</c:if>
-->

<a href="listCandidates" >List All</a>
<a href="login" >Log Out</a>
</body>
</html>