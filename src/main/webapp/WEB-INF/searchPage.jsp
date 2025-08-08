<%@page import="org.springframework.web.servlet.ModelAndView"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"
	import="java.util.*,com.wipro.movielibrary.model.Movie"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MovieLibrary</title>
</head>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css">
<style type="text/css">
h1 {
	text-align: center;
	color: white;
}

h2 {
	text-align: center;
	margin-bottom: 10px;
}

table {
	text-align: center;
	color: black;
	margin-left: 2%;
	background-color: white;
}

body {
	background-color: lightblue;
}

th {
	text-align: center;
}

body {
	background-image: url("m2.jpg");
	background-size: 100%;
}

nav {
	border-radius: 62px;
	display: flex;
	align-items: center;
	background-color: transparent;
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
	<header>
		<h1>Movie Library</h1>
		<a id="back" href="/backHome" class="btn btn-primary">back</a>

	</header>
	<div id="container">
		<nav>
			<div id="logo">Search Movies By -></div>
			<ul>
				<li><a href="/searchTest?id=1" class="btn btn-secondary">Movie
						Id</a></li>
				<li><a href="/searchTest?id=2" class="btn btn-secondary">Movie
						Name</a></li>
				<li><a href="/searchTest?id=3" class="btn btn-secondary">Movie
						Collection</a></li>
			</ul>
		</nav>
	</div>
	<%
	if (request.getAttribute("id").equals("1")) {
	%>

	<table>
		<tr>
			<th>
				<form action="searchId" method="get">
					Search Movie by Entering Movie Id: <input type="search" name="name"
						required="required"> <input type="submit" value="Search">
				</form>
			</th>
		</tr>
	</table>

	<%
	} else if (request.getAttribute("id").equals("2")) {
	%>

	<table>
		<tr>
			<th>
				<form action="searchName" method="get">
					Search Movie by Entering Movie Name: <input type="search"
						name="name" required="required"> <input type="submit"
						value="Search">
				</form>
			</th>
		</tr>
	</table>

	<%
	} else if (request.getAttribute("id").equals("3")) {
	%>

	<table>
		<tr>
			<th>
				<form action="searchCollection" method="get">
					Search Movie by Entering Movie Collection: <input type="number"
						name="first" required="required"> Between <input
						type="number" name="second" required="required"> <input
						type="submit" value="Search">
				</form>
			</th>
		</tr>
	</table>

	<%
	}
	%>
	<%
	if (session.getAttribute("movie") != null) {
	%>
	<h1>Movie List</h1>
	<table class="table table-bordered table-striped" >
		<tr>
			<th style="color: black;">Movie Id</th>
			<th style="color: black;">Movie Name</th>
			<th style="color: black;">Movie Collection</th>
		</tr>
		<%
		List<Movie> l = (List<Movie>) session.getAttribute("movie");
		for (int i = 0; i < l.size(); i++) {
		%>
		<tr>
			<td style="color: black;"><%=l.get(i).getMovieId()%></td>
			<td style="color: black;"><%=l.get(i).getMovieName()%></td>
			<td style="color: black;"><%=l.get(i).getMovieCollection()%></td>
		</tr>
		<%
		}
		%>
	</table>
	<%
	}
	%>
</body>
</html>