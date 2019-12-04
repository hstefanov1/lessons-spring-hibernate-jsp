<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<style>
   .table-row {
   cursor: pointer;
   }
</style>
<jsp:include page="master/header.jsp" />
<div class="container">
   <div class="jumbotron">
      <h1>Vehicles</h1>
      <p>We have <span class="badge badge-success">${carsWithoutOwners}</span>
         <%@ page import="java.lang.Long"%>
         <%
            final Long cwo = (Long) request.getAttribute("carsWithoutOwners");
            if (cwo == 0 || cwo > 1){
            	out.print("cars");
            }else {
            	out.print("car");
            }
            
            %> available and
         <span class="badge badge-danger">${carsWithOwners}</span> unavailable.
      </p>
      <div class="row">
         <div class="col-md-2">
            <button type="button" class="form-control btn btn-dark" data-toggle="modal" data-target="#carNewModal">
            <i class="fa fa-plus" aria-hidden="true"></i> Add new
            </button>
         </div>
         <div class="col-md-6">
         </div>
         <div class="col-md-3">
            <form id="searchForm" style="margin-bottom: 0px;" action="/car/search" method="post">
               <input type="text" class="form-control" placeholder="Search" name="q" value="${q}">
            </form>
         </div>
         <div class="col-xs-1">
            <button type="button" id="btnSearch" class="form-control btn btn-dark">
            <i class="fa fa-search" aria-hidden="true"></i>
            </button>
         </div>
      </div>
      <div class="row">&nbsp;</div>
      <%@ page
         import="java.util.List, com.findmore.car.dealership.forms.CarForm, com.findmore.car.dealership.enums.FuelEnum"%>
      <%
         final List<?> cars = (List<?>) request.getAttribute("cars");
         if (cars != null && !cars.isEmpty()) {
         %>
      <table class="table table-hover ">
      <thead>
         <tr>
            <th scope="col"></th>
            <th scope="col">
               Brand
            </th>
            <th scope="col">
               Model
            </th>
            <th scope="col">
               Fuel
            </th>
            <th class="text-center" scope="col">
               Owner
            </th>
         </tr>
      </thead>
      <tbody>
         <%
            for (int i = 0; i < cars.size(); i++) {
            		final CarForm c = (CarForm) cars.get(i);
            		out.print("<tr class=\"table-row\" data-uuid=\"" + c.getUuid() + "\">");
            		out.print("<th scope=\"row\">");
            		out.print(c.getUuid());
            		out.print("</th>");
            		out.print("<td>");
            		out.print(c.getBrand());
            		out.print("</td>");
            		out.print("<td>");
            		out.print(c.getModel());
            		out.print("</td>");
            		out.print("<td>");
            		out.print(FuelEnum.findByValue(c.getFuel()).getDescription());
            		out.print("</td>");
            		out.print("<td  class=\"text-center\">");
            		if (c.getUserId() != null) { %>
         				<i class="fa fa-user-circle" aria-hidden="true"></i>
         			<% }
            		out.print("</td>");
            		out.print("</tr>");
            } %>
            </tbody>
            </table>
         <% } else { %>
         <p>The system does not have vehicles!</p>
         <%
            }
            %>
   </div>
</div>
<jsp:include page="modals/car/carNewModal.jsp" />
<jsp:include page="modals/car/carEditModal.jsp" />
<script type="text/javascript">
	$(document).ready(function() {
		$("#btnSearch").click(function(e) {
			$("#searchForm").submit();
		});

		$(".table-row").click(function(e) {
			let uuid = $(e.currentTarget).data("uuid");
			$.ajax({
				type : "GET",
				url : "/car/get/" + uuid,
				success : function(data) {
					if (data != undefined) {
						$.each(data, function(key, value) {
							$("#carEditModal").data(key, value);
						});
						$("#carEditModal").modal('show');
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