<%@ page import="com.ims.dto.User" %>
<!DOCTYPE html>
<html>
<head>
<title>Internship Management System</title>

<style>
body{
margin:0;
font-family:'Segoe UI';
background:#f4f6f9;
color:#333;
}

/* HERO */
.hero{
height:520px;
background:linear-gradient(rgba(0,0,0,.65),rgba(0,0,0,.65)),
url("https://images.unsplash.com/photo-1551836022-d5d88e9218df?auto=format&fit=crop&w=1600&q=80");
background-size:cover;
background-position:center;
color:white;
display:flex;
flex-direction:column;
justify-content:center;
align-items:center;
text-align:center;
padding:20px;
}

.hero h1{font-size:52px;margin:10px}
.hero p{font-size:20px;width:60%;line-height:1.6}

.btn{
background:#00d4ff;
color:black;
padding:14px 26px;
border-radius:8px;
text-decoration:none;
margin-top:20px;
display:inline-block;
font-weight:600;
}

/* SECTIONS */
.section{
padding:70px 10%;
text-align:center;
}

.section h2{
font-size:34px;
margin-bottom:10px;
color:#203a43;
}

.section p.desc{
width:70%;
margin:auto;
color:#555;
}

/* CARDS */
.cards{
display:flex;
gap:30px;
justify-content:center;
margin-top:40px;
flex-wrap:wrap;
}

.card{
background:white;
padding:30px;
border-radius:14px;
box-shadow:0 5px 18px rgba(0,0,0,0.12);
width:280px;
transition:.3s;
}

.card:hover{
transform:translateY(-8px);
}

.card h3{color:#2c5364}

/* PROCESS STEPS */
.steps{
display:flex;
justify-content:space-around;
flex-wrap:wrap;
margin-top:40px;
}

.step{
width:220px;
}

.circle{
width:70px;
height:70px;
background:#2c5364;
color:white;
border-radius:50%;
display:flex;
align-items:center;
justify-content:center;
font-size:24px;
margin:0 auto 15px;
}

/* STATS */
.stats{
background:#203a43;
color:white;
display:flex;
justify-content:space-around;
padding:50px 10%;
flex-wrap:wrap;
}

.stat{
font-size:30px;
font-weight:700;
}

.stat small{
display:block;
font-size:15px;
font-weight:400;
margin-top:5px;
}

/* CTA */
.cta{
background:linear-gradient(135deg,#2c5364,#203a43);
color:white;
padding:70px 20px;
text-align:center;
}

.cta a{
background:#00d4ff;
padding:15px 30px;
border-radius:8px;
text-decoration:none;
color:black;
font-weight:bold;
}

/* FOOTER */
.footer{
background:#0f2027;
color:white;
text-align:center;
padding:20px;
}
</style>
</head>

<body>

<jsp:include page="commonNavbar.jsp"/>

<!-- HERO -->
<div class="hero">
<h1>Internship Management System</h1>
<p>A smart digital platform that connects students and companies, automating the internship recruitment process from application to selection.</p>
<a href="register.jsp" class="btn">Start Your Journey</a>
</div>

<!-- FEATURES -->
<div class="section">
<h2>What This Platform Provides</h2>
<p class="desc">IMS eliminates manual internship management and replaces it with a transparent digital workflow for students and recruiters.</p>

<div class="cards">
<div class="card">
<h3>Students</h3>
<p>Create profile, upload resume, apply to multiple companies and track application status in real time.</p>
</div>

<div class="card">
<h3>Companies</h3>
<p>Post internships, manage applicants, shortlist candidates and streamline hiring without paperwork.</p>
</div>

<div class="card">
<h3>Institutions</h3>
<p>Monitor placement activity and maintain records of student internships efficiently.</p>
</div>
</div>
</div>

<!-- PROCESS -->
<div class="section" style="background:#eef2f3">
<h2>How It Works</h2>

<div class="steps">
<div class="step">
<div class="circle">1</div>
<p>Register as Student or Company</p>
</div>

<div class="step">
<div class="circle">2</div>
<p>Create profile / Post internships</p>
</div>

<div class="step">
<div class="circle">3</div>
<p>Students apply for internships</p>
</div>

<div class="step">
<div class="circle">4</div>
<p>Company reviews & selects candidates</p>
</div>
</div>
</div>

<!-- WHY USE -->
<div class="section">
<h2>Why Use IMS?</h2>

<div class="cards">
<div class="card">
<h3>Paperless</h3>
<p>No manual forms, no emails, no confusion.</p>
</div>

<div class="card">
<h3>Transparent</h3>
<p>Students can track application status anytime.</p>
</div>

<div class="card">
<h3>Efficient</h3>
<p>Companies hire faster with filtered applicants.</p>
</div>
</div>
</div>

<!-- STATS -->
<div class="stats">
<div class="stat">100+<small>Students</small></div>
<div class="stat">50+<small>Companies</small></div>
<div class="stat">200+<small>Applications</small></div>
<div class="stat">95%<small>Satisfaction</small></div>
</div>

<!-- CTA -->
<div class="cta">
<h2>Start Your Career Journey Today</h2>
<p>Join the Internship Management System and connect with opportunities instantly.</p>
<br>
<a href="register.jsp">Create Account</a>
</div>

<!-- FOOTER -->
<div class="footer">
<p>© 2026 Internship Management System | Java JSP & Servlet Based Portal</p>
</div>

</body>
</html>
