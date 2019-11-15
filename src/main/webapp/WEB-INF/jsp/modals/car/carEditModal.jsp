<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<style>
   .close {
   display: none;
   }
</style>
<div class="modal fade" id="carEditModal" tabindex="-1" role="dialog"
   aria-labelledby="carModelLabel" aria-hidden="true" data-backdrop="static" data-keyboard="false">
   <div class="modal-dialog modal-lg" role="document">
      <div class="modal-content">
         <div class="modal-header">
            <h5 class="modal-title">Edit Car</h5>
            <button type="button" class="close" data-dismiss="modal"
               aria-label="Close">
            <span aria-hidden="true">&times;</span>
            </button>
         </div>
         <div class="modal-body">
            <form id="carEditForm"
               action="/car/update" method="post">
               <input type="hidden" id="id" name="id" />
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
                     <%@ page import="com.findmore.car.dealership.enums.FuelEnum"%>
                     <%
                        FuelEnum[] fuels = FuelEnum.values();
                        for (FuelEnum f : fuels) {
                        	out.print("<option value=\"" + f + "\">" + f.getDescription() + "</option>");
                        }
                        %>
                     </select>
                  </div>
               </div>
               <div class="row">&nbsp;</div>
               <div class="row">
                  <div class="col-5">
                     <label for="model">Owner:</label> 
                     <select class="form-control"
                        id="userId" name="userId">
                        <option value="" selected>-</option>
                        <%@ page import="java.util.List, com.findmore.car.dealership.forms.UserForm "%>
                        <%
                           final List<?> users = (List<?>) request.getAttribute("users");
                           if (users != null && !users.isEmpty()) {
                               for( Object o : users){
                              	 UserForm u = (UserForm) o;
                              	 out.print("<option value=" + u.getId() + ">" + u.getName() + " | " + u.getLicense() + "</option>");
                               }
                                     } %>
                     </select>
                  </div>
                  <div class="col-4">
                     <label for="assignedAt">Assigned At:</label>
                     <label style="font-size: 12px;">(dd/mm/yyyy hh:mm)</label>
                     <div class='input-group date'>
                        <input type='text' class="form-control" id="assignedAt"
                           name="assignedAt" readonly/>
                     </div>
                  </div>
               </div>
               <div class="row">&nbsp;</div>
               <div class="row">
                  <div class="col-2">
                     <label for="owners">Total assigns:</label><input type='text' 
                        class="form-control" id="owners"
                        name="owners" readonly />
                  </div>
               </div>
            </form>
         </div>
         <div class="modal-footer">
            <button type="button" class="btn btn-danger" data-dismiss="modal">Cancel</button>
            <button type="button" class="btn btn-success" id="btnSave">Save</button>
         </div>
      </div>
   </div>
</div>
<script type="text/javascript">
   $(document).ready(function() {
   	$("#carEditModal").on("show.bs.modal", function(e) {
   		let data = $(this).data();
   		$.each(data, function(key, value) {
   			$("#carEditModal #" + key).val(value)
    	});   		
   	});
   	$("#carEditModal #btnSave").on("click", function(e) {
   		$("#carEditModal #carEditForm").submit();
   	});
   });
</script>