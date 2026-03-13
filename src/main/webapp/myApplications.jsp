<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*,com.ims.dto.Application"%>

<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}

List<Application> list=(List<Application>)request.getAttribute("apps");
%>

<html>
<head>
<style>
body{
    background:#eef2f3;
    font-family:Segoe UI;
    margin:0;
}

.title{
    text-align:center;
    font-size:26px;
    font-weight:600;
    margin-top:25px;
    color:#2c3e50;
}

table{
    margin:30px auto;
    border-collapse:collapse;
    background:white;
    box-shadow:0px 3px 8px rgba(0,0,0,0.15);
}

th{
    background:#34495e;
    color:white;
}

td,th{
    padding:12px;
    text-align:center;
}
</style>
</head>

<body>

<!-- COMMON NAVBAR -->
<jsp:include page="commonNavbar.jsp"/>

<div class="title">My Applications</div>

<table border="1" width="80%" align="center" cellpadding="10">

<tr>
<th>Application ID</th>
<th>Internship</th>
<th>Company</th>
<th>Stipend</th>
<th>Status</th>
</tr>

<% for(Application a:list){ %>
<tr>

<td><%=a.getAid()%></td>
<td><%=a.getTitle()%></td>
<td><%=a.getCompanyName()%></td>
<td><%=a.getStipend()%></td>
<td><%=a.getStatus()%></td>

</tr>
<% } %>

</table>

</body>
</html>
