<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<jsp:include page="master/header.jsp" />
<div class="container">
   <div class="jumbotron">
      <h1>
         <spring:message code="error.title" text="Opps, something wrong" />
      </h1>
      <br />
      <h6>${url}</h6>
      <% if(request.getAttribute("exception") != null) { %>
      	<p class="alert alert-danger">${exception}</p>
      <% } else { %>
      <p>
         <spring:message code="error.description"
            text="Please contact the technical team indicating the date and time the problem occurred. Thank you!" />
      </p>
      <% } %>
   </div>
</div>
<jsp:include page="master/footer.jsp" />