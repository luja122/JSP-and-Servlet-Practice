<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h3>Please Fill the Form:</h3>
<form action="register" method="post">

<label for="name">Name:</label>
<br>
<input id="name" placeholder="Name" required="required" name="name">
<br>
<br>
<label for="email">Email:</label>
<br>
<input type="email" id="email" placeholder="abc@gmail.com" name="email" required="required">
<br>
<br>
<label for="password">Password:</label>
<br>
<input type="password" name="password" id="password" required="required" >
<br>
<br>
<label for="gender">
Gender:</label>
<br>
<input type="radio" value="Male" name="gender" id="Male"><label for="Male">Male</label>
<input type="radio" value="Female" name="gender" id="Female"><label for="Female">Female</label>
<br>
<br>
<label for="city">
City:</label>
<br>
<select id="city" name="city">
<option selected="selected">---Select---</option>
<option value="Kathmandu" >Kathmandu</option>
<option value="Pokhara"> Pokhara</option>
<option value="Lalitpur"> Lalitpur</option>
<option value="Gorkha">Gorkha</option>
</select>
<br>
<br>
<button type="submit"> Register</button>

</form>
<br>
<form action="display" method="post">
<button type="submit">Display data</button>
</form>
</body>
</html> 