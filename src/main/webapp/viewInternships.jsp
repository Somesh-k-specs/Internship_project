<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*,com.ims.dto.Internship,com.ims.dto.User"%>

<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}

User user=(User)session.getAttribute("user");
List<Internship> list=(List<Internship>)request.getAttribute("internships");
boolean isCompany="COMPANY".equalsIgnoreCase(user.getRole());
%>

<html>
<head>
<style>

*{
    box-sizing:border-box;
}

body{
    background:#eef2f3;
    font-family:Segoe UI;
    margin:0;
}

/* TITLE */
.title{
    text-align:center;
    font-size:26px;
    font-weight:600;
    margin-top:25px;
    color:#2c3e50;
}

/* TABLE */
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
    padding:10px;
}

a{
    text-decoration:none;
    color:#2980b9;
    font-weight:bold;
}

a:hover{
    color:#1abc9c;
}

</style>
</head>

<body>

<jsp:include page="commonNavbar.jsp"/>

<div class="title">Available Internships</div>
<%
com.ims.dao.StudentDAO sdao = new com.ims.dao.StudentDAOImpl();
int sid = sdao.getStudentIdByUserId(user.getId());
out.println("User ID: " + user.getId());
out.println(" | Student SID: " + sid);
%>

<table border="1" width="80%" align="center" cellpadding="10">

<tr>
<th>Title</th>
<th>Description</th>
<th>Stipend</th>

<% if(!isCompany){ %>
<th>Apply</th>
<% } %>
</tr>

<%
for(Internship i:list){
%>

<tr>
<td><%=i.getTitle()%></td>
<td><%=i.getDescription()%></td>
<td><%=i.getStipend()%></td>

<% if(!isCompany){ 

    // 🔥 Get student SID using user ID
    com.ims.dao.StudentDAO sdaoo = new com.ims.dao.StudentDAOImpl();
    int siid = sdaoo.getStudentIdByUserId(user.getId());

    com.ims.dao.ApplicationDAO appDao = new com.ims.dao.ApplicationDAOImpl();
    boolean alreadyApplied = appDao.isAlreadyApplied(i.getIid(), siid);
%>

<td>
<% if(alreadyApplied){ %>
    <span style="color:green;font-weight:bold;">Already Applied</span>
<% } else { %>
    <a href="apply?iid=<%=i.getIid()%>">Apply</a>
<% } %>
</td>

<% } %>

</tr>

<%
}
%>

</table>

</body>
</html>