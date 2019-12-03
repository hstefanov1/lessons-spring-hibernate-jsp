<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
		Integer result = (Integer) request.getAttribute("result");
		String type;	
		if (result > 0) {
			type = "POSITIVE";
		} else if (result == 0) {
			type = "NEUTRAL";
		} else {
			type = "NEGATIVE";
		}
	%>
	<span><%=type%>:&nbsp; ${result}</span>

</body>
</html>