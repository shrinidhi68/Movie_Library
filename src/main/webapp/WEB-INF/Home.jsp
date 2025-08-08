<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MovieLibrary</title>
<style type="text/css">
header {
	text-align: center;
	background-color: black;
}

h2 {
	color: white
}

h1 {
	margin-top: 20px;
	text-align: center;
	font-style: oblique;
}

body {
	background-color: lightblue;
}

th {
	text-align: center;
}

body {
	background-image: url("m1.jpeg");
	background-size: 100%;
}

nav {
	border-radius: 62px;
	display: flex;
	align-items: center;
	
}

nav ul {
	flex: 1;
	text-align: right;
	margin: 0px 22px;
}

nav ul li {
	display: inline-block;
	list-style: none;
	margin: 10px 10px
}

nav ul li a {
	font-weight: bold;
	font-size: 20px;
	text-decoration: none;
	color: orange;
}

tbody {
	box-shadow: 0 0 20px rgb(11 11 11/ 15%);
}

.table {
	width: 90vw;
	margin: 20px 20px 20px 73px;
}

#logo {
	font-weight: bold;
	font-size: 200%;
	margin: 0px 0px 0px 35px;
	color: orange;
}

#container {
	margin: 20px;
}
</style>
</head>
<script type="text/javascript">
	var s = "${msg}";
	if (s.length != 0) {
		alert(s)
		s = "";
	}
</script>
<body>
	<div id="container">
		<nav>
			<div id="logo">Movie Library</div>
			<ul>
				<li><a href="/adminLoginPage">Admin Login</a></li>
				<li><a href="/searchPage">Search Movies</a></li>

			</ul>
		</nav>
	</div>
</body>
</html>