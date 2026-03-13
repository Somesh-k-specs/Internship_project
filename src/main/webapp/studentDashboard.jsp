<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ims.dto.User" %>
<%@ page import="com.ims.dao.StudentDAO" %>
<%@ page import="com.ims.dao.StudentDAOImpl" %>

<%
User user = (User)session.getAttribute("user");

StudentDAO dao = new StudentDAOImpl();
boolean profileExists = dao.profileExists(user.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>

    <style>

        body{
            font-family: Arial;
            background-color:#f5f5f5;
            text-align:center;
        }

        h1{
            margin-top:40px;
        }

        .dashboard-container{
            margin-top:50px;
        }

        .btn{
            display:block;
            width:250px;
            margin:20px auto;
            padding:12px;
            font-size:16px;
            border:none;
            border-radius:5px;
            background-color:#007BFF;
            color:white;
            cursor:pointer;
        }

        .btn:hover{
            background-color:#0056b3;
        }

    </style>

</head>

<body>
<!-- COMMON NAVBAR -->
<jsp:include page="commonNavbar.jsp"/>

<h1>Student Dashboard</h1>

<div class="dashboard-container">

    <form action="student.jsp">
    	@create profile if not ?
        <button class="btn">Create Profile</button>
    </form>

   <%
if(profileExists){
%>

<form action="myApplications">
<button class="btn">My Applications</button>
</form>

<%
}else{
%>

<button class="btn" onclick="showMessage()">
View Internships
</button>

<%
}
%>
<%
if(profileExists){
%>

<form action="myApplications">
<button class="btn">My Applications</button>
</form>

<%
}else{
%>
<button class="btn" onclick="showMessage()">
My Applications
</button>

<%
}
%>

</div>

<script>
function showMessage(){
    alert("Please create your profile first!");
}
</script>

</body>
</html>