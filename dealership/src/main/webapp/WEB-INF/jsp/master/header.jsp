<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<!DOCTYPE html>
<html lang="en">
   <head>
      <meta charset="utf-8">
      <meta http-equiv="X-UA-Compatible" content="IE=edge">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <link rel="stylesheet" type="text/css" href="/webjars/font-awesome/5.11.2/css/all.css" />
      <link rel="stylesheet" type="text/css" href="/webjars/bootstrap/4.3.1/css/bootstrap.css" />
      <script type="text/javascript" src="/webjars/jquery/3.4.1/jquery.js"></script>
      <script type="text/javascript" src="/webjars/popper.js/1.14.3/umd/popper.js"></script>
      <script type="text/javascript" src="/webjars/bootstrap/4.3.1/js/bootstrap.js"></script>
      <title>
         <spring:message code="header.name" text="CarNext" />
      </title>
   </head>
   <body>
      <nav class="navbar navbar-default navbar-static-top">
         <div class="container">
            <div class="navbar">
               <a class="navbar-brand" href="/">
                  <spring:message code="header.title" text="CarNext" />
               </a>
               <a class="navbar nav-item"
                  href="/car/list">
                  <spring:message
                     code="header.vehicles" text="Vehicles" />
               </a>
               <a class="navbar nav-item"
                  href="/user/list">
                  <spring:message
                     code="header.customers" text="Customers" />
               </a>
            </div>
         </div>
      </nav>