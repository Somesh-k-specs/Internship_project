<!DOCTYPE html>
<html>
<head>
<style>
body{background:#eef2f3;font-family:Segoe UI;margin:0;}

/* LOGIN BOX */
.box{
width:350px;
margin:120px auto;
background:white;
padding:25px;
border-radius:12px;
box-shadow:0 0 12px gray;
}

input{
width:100%;
padding:10px;
margin:10px 0;
border-radius:8px;
border:1px solid #ccc;
}

button{
width:100%;
padding:10px;
background:#2c5364;
color:white;
border:none;
border-radius:8px;
cursor:pointer;
}

button:hover{
background:#1e3c47;
}
</style>
</head>

<body>

<!-- COMMON NAVBAR -->
<jsp:include page="commonNavbar.jsp"/>

<div class="box">
<h2 align="center">Login</h2>

<form action="login" method="post">
<input type="text" name="email" placeholder="Email">
<input type="password" name="password" placeholder="Password">
<button>Login</button>
</form>

<p align="center"><a href="index.jsp">Back to Home</a></p>
</div>

</body>
</html>
