<%@ page import="com.ims.dto.User,com.ims.dao.StudentDAO,com.ims.dao.StudentDAOImpl" %>

<%
User navUser = (User) session.getAttribute("user");
boolean loggedIn = navUser != null;
boolean isCompany = false;
boolean isStudent = false;

int sid = 0;

if(loggedIn){

    if("COMPANY".equalsIgnoreCase(navUser.getRole()))
        isCompany = true;
    else
        isStudent = true;

    if(isStudent){
        StudentDAO dao = new StudentDAOImpl();
        sid = dao.getStudentIdByUserId(navUser.getId());
    }
}
%>

<style>

.navbar{
background:#0f2027;
color:white;
padding:15px 40px;
display:flex;
justify-content:space-between;
align-items:center;
box-sizing:border-box;
font-family:'Segoe UI';
}

/* PROJECT NAME */
.logo{
font-size:20px;
font-weight:600;
letter-spacing:0.5px;
}

/* RIGHT SIDE LINKS */
.nav-links a{
color:white;
margin-left:25px;
text-decoration:none;
font-weight:500;
transition:0.25s;
}

.nav-links a:hover{
color:#00d4ff;
}

.logout-btn{
background:#e74c3c;
padding:7px 16px;
border-radius:6px;
}

.logout-btn:hover{
background:#c0392b;
}

/* PROFILE ICON */
.profile-icon{
font-size:20px;
}

</style>

<div class="navbar">

    <!-- LEFT SIDE : PROJECT NAME -->
    <div class="logo">
        IMS Portal
    </div>

    <!-- RIGHT SIDE : ALL BUTTONS -->
    <div class="nav-links">

        <a href="index.jsp">Home</a>

        <% if(loggedIn && isStudent){ %>
            <a href="studentDashboard.jsp">Dashboard</a>
        <% } %>

        <% if(loggedIn && isCompany){ %>
            <a href="company.jsp">Dashboard</a>
        <% } %>

        <% if(!loggedIn){ %>
            <a href="login.jsp">Login</a>
            <a href="register.jsp">Register</a>
        <% } %>

        <!-- PROFILE ICON (only if student profile exists) -->
        <% if(loggedIn && isStudent && sid!=0){ %>
            <a class="profile-icon" href="studentProfile">👤</a>
        <% } %>

        <% if(loggedIn){ %>
            <a class="logout-btn" href="logout">Logout</a>
        <% } %>

    </div>

</div>