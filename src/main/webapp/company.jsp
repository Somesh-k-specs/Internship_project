<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}

/* receive flag from servlet */
Boolean profileExists=(Boolean)request.getAttribute("profileExists");
if(profileExists==null){
    response.sendRedirect("companyDashboard");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Company Dashboard</title>

<style>
body{
    background:#eef2f3;
    font-family:Segoe UI;
    margin:0;
}

/* CARD BOX */
.box{
    width:70%;
    margin:40px auto;
    background:white;
    padding:30px;
    border-radius:12px;
    box-shadow:0 0 10px rgba(0,0,0,0.15);
}

/* INPUTS */
input,textarea{
    width:100%;
    padding:12px;
    margin:10px 0;
    border-radius:6px;
    border:1px solid #ccc;
    font-size:14px;
}

/* BUTTON */
button{
    background:#2c5364;
    color:white;
    padding:12px;
    border:none;
    border-radius:8px;
    cursor:pointer;
    width:100%;
    font-size:15px;
    transition:0.3s;
}

button:hover{
    background:#1a2f36;
}

h3{
    color:#203a43;
}

.section-links{
    margin-bottom:20px;
}

.section-links button{
    width:auto;
    padding:10px 20px;
}
</style>

</head>

<body>

<!-- COMMON NAVBAR -->
<jsp:include page="commonNavbar.jsp"/>

<div class="box">

<!-- FIRST TIME: CREATE COMPANY -->
<% if(!profileExists){ %>

<h3>Create Company Profile</h3>
<form action="saveCompany" method="post">
    <input name="company_name" placeholder="Company Name" required>
    <input name="location" placeholder="Location" required>
    <textarea name="about" placeholder="About Company" required></textarea>
    <button>Save Company</button>
</form>

<% } else { %>

<!-- AFTER CREATED: POST INTERNSHIP -->
<h3>Post Internship</h3>
<form action="postInternship" method="post">
    <input name="title" placeholder="Internship Title" required>
    <textarea name="description" placeholder="Internship Description" required></textarea>
    <input name="stipend" placeholder="Stipend">
    <input name="duration" placeholder="Duration">
    <input type="date" name="last_date">
    <button>Post Internship</button>
</form>

<br><br>

<!-- VIEW MY INTERNSHIPS -->
<form action="viewInternships" method="get">
    <button type="submit">View My Posted Internships</button>
</form>

<% } %>

</div>

</body>
</html>
