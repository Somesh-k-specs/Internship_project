<%@ page import="com.ims.dto.Student"%>

<%
Student s=(Student)request.getAttribute("student");
%>

<jsp:include page="commonNavbar.jsp"/>

<style>

.profile-box{
width:60%;
margin:40px auto;
background:white;
padding:30px;
border-radius:10px;
box-shadow:0 0 10px rgba(0,0,0,0.2);
font-family:Segoe UI;
}

.profile-box h2{
text-align:center;
margin-bottom:20px;
}

.profile-item{
margin:10px 0;
font-size:16px;
}

</style>

<div class="profile-box">

<h2>My Profile</h2>

<div class="profile-item">
<b>College:</b> <%=s.getCollege()%>
</div>

<div class="profile-item">
<b>Branch:</b> <%=s.getBranch()%>
</div>

<div class="profile-item">
<b>CGPA:</b> <%=s.getCgpa()%>
</div>

<div class="profile-item">
<b>Skills:</b> <%=s.getSkills()%>
</div>

<div class="profile-item">
<b>Resume:</b> <%=s.getResume()%>
</div>

</div>