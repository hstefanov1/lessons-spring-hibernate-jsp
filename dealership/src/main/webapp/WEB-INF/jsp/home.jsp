<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<jsp:include page="master/header.jsp" />
<div class="container">
   <div class="jumbotron">
      <h1>
         <spring:message code="home.title" text="Welcome to CarNext house!" />
      </h1>
      <p>
         <spring:message code="home.description"
            text="The best Car Management software at Findmore." />
      </p>
      <p class="text-right" style="margin-bottom: 0px;">${date}</p>
      <p class="text-right">${time}</p>
   </div>
</div>
<jsp:include page="master/footer.jsp" />