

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
			$("#u1").click(function(){
				if($('#updateusers-fm').valid()){
					parent.window.jQuery("#<%=operationComment%>").val($("#operationComment").val());
					parent.window.jQuery('#<%=formId%>').submit();
					$('[name=popup-close]').click();
				}			
			});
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
		<button id="u1" type="button" class="save-button">
			<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
		</button>
		
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" name="popup-close">
			<i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>		
	</alepo-core:div>
</form>	
</alepo-core:div>