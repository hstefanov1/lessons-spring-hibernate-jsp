<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<style>
   .close {
   display: none;
   }
</style>
<div class="modal fade" id="carNewModal" tabindex="-1" role="dialog"
   aria-labelledby="carModelLabel" aria-hidden="true" data-backdrop="static" data-keyboard="false">
   <div class="modal-dialog modal-lg" role="document">
      <div class="modal-content">
         <div class="modal-header">
            <h5 class="modal-title">New Car</h5>
            <button type="button" class="close" data-dismiss="modal"
               aria-label="Close">
            <span aria-hidden="true">&times;</span>
            </button>
         </div>
         <div class="modal-body">
            <form id="carNewForm" action="/car/add" method="post">
               <div class="row">
                  <div class="col-3">
                     <label for="uuid">UUID:</label> <input type="text"
                        class="form-control" id="uuid" name="uuid">
                  </div>
                  <div class="col-3">
                     <label for="brand">Brand:</label> <input type="text"
                        class="form-control" id="brand" name="brand">
                  </div>
                  <div class="col-3">
                     <label for="model">Model:</label> <input type="text"
                        class="form-control" id="model" name="model">
                  </div>
                  <div class="col-3">
                     <label for="model">Fuel:</label> <select class="form-control"
                        id="fuel" name="fuel">
                     <%@ page import="com.findmore.car.dealership.enums.FuelEnum" %>
                     <%
                        FuelEnum[] fuels = FuelEnum.values();
                        for (FuelEnum f : fuels) {
                        	out.print("<option value=\"" + f + "\">" + f.getDescription() + "</option>");
                        }
                        %>
                     </select>
                  </div>
               </div>
            </form>
         </div>
         <div class="modal-footer">
            <button type="button" class="btn btn-danger" data-dismiss="modal"
               id="btnClose">
               <spring:message code="car.modal.new.button.cancel" text="Cancel" />
            </button>
            <button type="button" class="btn btn-success" id="btnSave">
               <spring:message code="car.modal.new.button.save" text="Save" />
            </button>
         </div>
      </div>
   </div>
</div>
<script type="text/javascript">
   $(document).ready(function() {
   	$("#btnSave").on("click", function(e) {
   		$("#carNewModal #carNewForm").submit();
   	});
   });
</script>