<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Candidates</title>
</head>
<body>
<table>
<c:forEach var="a" items="${requestScope.can_list}">
            <tr>
                <td>${a.name}</td>
                <td>${a.party}</td>
                <td>${a.votes}</td>
             </tr>
</c:forEach>
</table>

<a href="/WEB-INF/views/admin.jsp">Back</a>

<!--   <a href="add_new_candidate.jsp">Add New Candidate</a>
-->
</body>
</html>