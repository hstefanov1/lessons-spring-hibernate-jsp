<jsp:include page="master/header.jsp" />
<div class="container">
	<div class="jumbotron">
		<h1>Customers</h1>
		<p>We have <span class="badge badge-success">${usersWithCars}</span>
		 <%@ page import="java.lang.Long"%>
         <%
            final Long uwc = (Long) request.getAttribute("usersWithCars");
            if(uwc == 0 || uwc > 1){
            	out.print("users");
            }else {
            	out.print("user");
            }
         %>
		 with car(s) and 
		 <span class="badge badge-danger">${usersWithoutCars}</span> without.
		</p>
		<div class="row">
			<div class="col-md-2">
				<button type="button" class="form-control btn btn-dark"
					data-toggle="modal" data-target="#userNewModal">
					<i class="fa fa-plus" aria-hidden="true"></i> Add new
				</button>
			</div>
			<div class="col-md-6"></div>
			<div class="col-md-3">
				<form id="searchForm" style="margin-bottom: 0px;"
					action="/user/search" method="post">
					<input type="text" class="form-control" placeholder="Search"
						name="q" value="${q}">
				</form>
			</div>
			<div class="col-xs-1">
				<button type="button" id="btnSearch"
					class="form-control btn btn-dark">
					<i class="fa fa-search" aria-hidden="true"></i>
				</button>
			</div>
		</div>
		<div class="row">&nbsp;</div>
		 <%@ page import="java.util.List, com.findmore.car.dealership.forms.UserForm "%>
      	 <%
         final List<?> users = (List<?>) request.getAttribute("users");
         if (users != null && !users.isEmpty()) {
         %>
		<table class="table table-hover ">
			<thead>
				<tr>
					<th scope="col"></th>
					<th scope="col">Name</th>
					<th scope="col" class="text-center">Cars</th>
				</tr>
			</thead>
			<tbody>
            <% for (int i = 0; i < users.size(); i++) {
            	final UserForm u = (UserForm) users.get(i);
            	out.print("<tr class=\"table-row\" data-license=\"" + u.getLicense() + "\">");
            	out.print("<th scope=\"row\">");
        		out.print(u.getLicense());
        		out.print("</th>");
        		out.print("<td>");
        		out.print(u.getName());
        		out.print("</td>");
        		out.print("<td  class=\"text-center\">");
        		if (u.getCarsCount() != null && u.getCarsCount() > 0){
					%><i class="fa fa-car" aria-hidden="true"></i>&nbsp;<%         		
        			out.print(u.getCarsCount());
        		}
        		out.print("</td>");
        		out.print("</tr>");
            }%>
            </tbody>
		</table>
		<% } else { %>
        <p>The system does not have customers!</p>
        <% } %>
	</div>
</div>
<jsp:include page="modals/user/userEditModal.jsp" />
<jsp:include page="modals/user/userNewModal.jsp" />
<script type="text/javascript">
	$(document).ready(function() {

		$("#btnSearch").click(function(e) {
			$("#searchForm").submit();
		});

		$(".table-row").click(function(e) {
			let license = $(e.currentTarget).data("license");
			$.ajax({
				type : "GET",
				url : "/user/get/" + license,
				success : function(data) {
					if (data != undefined) {
						$.each(data, function(key, value) {
							$("#userEditModal").data(key, value);
						});
						$("#userEditModal").modal('show');
					}
				},
				error : function(xhr) { // if error occured
					alert("Error occured. Please try again");
					console.log("StatusText=" + xhr.statusText);
					console.log("ResponseText=" + xhr.responseText);
				},
				complete : function() {
				},
			});

		});
	});
</script>
<jsp:include page="master/footer.jsp" />
