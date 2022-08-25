<%@ include file="../init.jsp"%>

<script>
	jQuery(document).ready(function() {
		$('#update-admin').click(function(){
			$.ajax({
						url:  '<%=ctxPath%>/html/agentdetails/setupAdmin.jsp',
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


<input id="update-admin" type="button" value="<liferay-ui:message key="update-associations" />"/>
  
	
		
	