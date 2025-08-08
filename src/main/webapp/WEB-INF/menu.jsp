<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MovieLibrary</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css">
<style>
h1 {
	text-align: center;
	color: white;
	background-color: black;
}

h2 {
	text-align: center;
	margin-bottom: 10px;
}

table {
	margin-left: auto;
	margin-right: auto;
	background-color:silver;
}

#re {
	text-align: center;
}

table {
	margin-top: 120px;
	border: 0.5px solid #C4A484;
	border-collapse: separate;
	border-spacing: inherit;
}

input {
	width: 250px;
	height: 30px;
}

#lo {
	width: 100px;
	height: 30px;
	border-radius: revert;
}

#button {
	text-align: center;
}

body {
	background-image: url('../m3.jpeg');
	background-size: 115%;
}
</style>
<script type="text/javascript">
	var s = "${msg}";
	if (s.length != 0) {
		alert(s)
		s = "";
	}
</script>
</head>
<body>

	<header>
		<h1>Movie Library</h1>
		<a href="/logout" class="btn btn-primary">Logout</a>
	</header>

	<form method="post" action="/addMovie">
		<table>
			<tr>
				<th id="admin" colspan="2"><h2>ADD Movie</h2></th>
			</tr>
			<tr>
				<th>MOVIE ID:</th>
				<td><input type="text" name="movieId" required /><br /></td>

			</tr>

			<tr>
				<th>MOVIE NAME:</th>
				<td><input type="text" name="movieName" required /><br /></td>

			</tr>

			<tr>
				<th>MOVIE COLLECTION:</th>
				<td><input type="Number" name="movieCollection" required /><br /></td>

			</tr>
			<tr>
				<th id="button" colspan="2"><input
					style="margin-top: 10px; margin-bottom: 10px" id="lo"
					class="btn btn-primary" type="submit" value="Add" /></th>
			</tr>
			<tr>
				<th id="button" colspan="2"><a href="/modify"
					class="btn btn-primary">Modify Movie</a></th>
			</tr>

		</table>
	</form>
</body>
</html>