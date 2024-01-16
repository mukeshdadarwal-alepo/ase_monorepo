

<%@ include file="../../init.jsp" %>

<%

actionURL.setParameter("CMD", "changePersonnelDetails");
actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
String formId=request.getParameter("formId");
String functionId=request.getParameter("functionId");
String operationComment=request.getParameter("operationComment");
%>

<script>
	
		$(document).ready(function() {
	      function submitParentForm() {
	    	  if($('#updateusers-fm').valid()){
	    	  	console.log( 'operationComment:', $('#operationComment').val());
	        	// Access the parent window and call the function
	    	  	window.parent['<%=functionId%>UpdateOperationComment']($('#operationComment').val());
	        	window.parent['<%=functionId%>SubmitClick']();
	        	$('[name=popup-close]').click();
	    	  }
	      }

	      $('#u1').click(submitParentForm);
	    });
		
	
</script>
<alepo-core:div class="container">
<form id="updateusers-fm" action="<%= actionURL %>"  method="POST">
	<br/>
	<alepo-core:div class="row px-4 taglib-search-iterator">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row">
				<label>
					<liferay-ui:message key="Comments" />
					<font color="red">*</font>
				</label>
			</alepo-core:div>
			
			<alepo-core:div class="row">	
				<textarea id="operationComment" name="<portlet:namespace/>operationComment" maxlength="750"
										cols="100" rows="5" class="required"></textarea></td>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>

	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
	<input id="u1" type="button" class="save-button"
		value="<liferay-ui:message key="UPDATE"/>">
	<input type="button" class="cancel-button" value="Cancel" onclick="Liferay.Popup.close(this);" name="popup-close">
	</alepo-core:div>
</form>	
</alepo-core:div>