<jsp:include page="header.jsp" />
<div class="container">
	<div class="jumbotron">
		<h1>Simple Page</h1>
		<p>This example is a quick exercise to illustrate how the default,
			static and fixed to top navbar work. It includes the responsive CSS
			and HTML, so it also adapts to your viewport and device.</p>
		<p>To see the difference between static and fixed top navbars,
			just scroll.</p>
		<p>
			<a class="btn btn-lg btn-primary" href="${pageContext.request.contextPath}/"
				role="button">Home</a>
		</p>
	</div>
</div>
<jsp:include page="footer.jsp" />