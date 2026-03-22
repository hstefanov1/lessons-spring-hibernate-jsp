<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<style>
   .close {
   display: none;
   }
</style>
<div class="modal fade" id="userEditModal" tabindex="-1" role="dialog"
   aria-labelledby="carModelLabel" aria-hidden="true" data-backdrop="static" data-keyboard="false">
   <div class="modal-dialog modal-md" role="document">
      <div class="modal-content">
         <div class="modal-header">
            <h5 class="modal-title">Edit User</h5>
            <button type="button" class="close" data-dismiss="modal"
               aria-label="Close">
            <span aria-hidden="true">&times;</span>
            </button>
         </div>
         <div class="modal-body">
            <form id="userEditForm"
               action="/user/update" method="post">
               <input type="hidden" id="id" name="id" />
               <div class="row">
                  <div class="col-7">
                     <label for="license">License:</label> <input type="text"
                        class="form-control" id="license" name="license">
                  </div>
                  <div class="col-3">
                  	  <label for="carsCount">Total Cars:</label><input type='text' 
                      	class="form-control" id="carsCount" name="carsCount" readonly />
               	  </div>
               </div>
               <div class="row">&nbsp;</div>
               <div class="row">
                   <div class="col-10">
                     <label for="name">Name:</label> <input type="text"
                        class="form-control" id="name" name="name">
                  </div>
               </div>
			</form>
			<div class="row">&nbsp;</div>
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
   	$("#userEditModal").on("show.bs.modal", function(e) {
   		let data = $(this).data();
   		$.each(data, function(key, value) {
   			$("#userEditModal #" + key).val(value)
    	});   		
   	});
   	$("#userEditModal #btnSave").on("click", function(e) {
   		$("#userEditModal #userEditForm").submit();
   	});
   });
</script>