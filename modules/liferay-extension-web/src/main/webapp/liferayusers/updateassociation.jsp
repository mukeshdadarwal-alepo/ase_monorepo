<%@ include file="../init.jsp"%>

<script>
	jQuery(document).ready(function() {
		$('#update-admin').click(function(){
			$.ajax({
						url:  '<%=ctxPath%>/liferayusers/setupAdmin.jsp',
						type: 'POST', 
						dataType: 'json',
						beforeSend: function(){
							$('.response').remove();
							var cnf = confirm("Are you sure you want to update Admin Association?");
							if (cnf){
								$.blockUI({ message: '<h3><img src="<%=ctxPath%>/html/images/wait30trans.gif" /> Updating Association...</h3>' }); 
								return true;
							}
							return false;
						}, 
						success: function(data) {
							$.unblockUI();
							$('#resultDiv').html('<div class="response portlet-msg-success">' + data.result + '</div>');
							
						},
						error: function(error, data){
							$.unblockUI();
							$('#resultDiv').html('<div class="response portlet-msg-error">Failed to update asssociation.</div>');
						}
					});
		});
	});
</script>


<alepo-core:button id="update-admin" class="update-button" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey="update-associations" />
  
	
		
	