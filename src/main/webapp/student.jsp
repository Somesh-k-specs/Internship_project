<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.sql.*" %>
<%@ page import="com.ims.dto.User" %>
<%@ page import="com.ims.dto.User" %>
<%@ page import="com.ims.dao.StudentDAO" %>
<%@ page import="com.ims.dao.StudentDAOImpl" %>

<%
User user = (User)session.getAttribute("user");

StudentDAO dao = new StudentDAOImpl();
boolean profileExists = dao.profileExists(user.getId());
%>



<html>
<head>
<style>
body{background:#eef2f3;font-family:Segoe UI;margin:0;}

.container{
width:70%;
margin:30px auto;
background:white;
padding:25px;
border-radius:12px;
box-shadow:0 0 10px rgba(0,0,0,0.15);
}

input,textarea{
width:100%;
padding:10px;
margin:10px 0;
border-radius:8px;
border:1px solid #ccc;
}

button{
background:#2c5364;
color:white;
padding:10px;
border:none;
border-radius:8px;
cursor:pointer;
}

button:hover{
background:#1e3c47;
}

.links{
margin-bottom:15px;
}

.links a{
margin-right:20px;
text-decoration:none;
color:#2c5364;
font-weight:600;
}

.links a:hover{
color:#1abc9c;
}
</style>
</head>

<body>

<!-- COMMON NAVBAR -->
<jsp:include page="commonNavbar.jsp"/>

<div class="container">

<h3>Student Dashboard</h3>

<%
if(profileExists){
%>

<div class="links">
<a href="viewInternships">View Internships</a>
<a href="myApplications">My Applications</a>
</div>

<%
}else{
%>

<h3>Create Student Profile</h3>

<form action="saveStudent" method="post" enctype="multipart/form-data">
<input type="text" name="college" placeholder="College" required>
<input type="text" name="branch" placeholder="Branch" required>
<input type="text" name="cgpa" placeholder="CGPA" required>
<textarea name="skills" placeholder="Skills"></textarea>
<input type="file" name="resume">
<button>Save</button>
</form>

<%
}
%>

</div>

</body>
</html>