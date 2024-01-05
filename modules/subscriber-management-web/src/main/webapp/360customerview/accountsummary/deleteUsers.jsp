<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@ include file="../../init.jsp" %>

<%
	String strutsPath = "/ase/customerdetails_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "deleteSubscriber");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	String recId = (String) request.getParameter("recId");
	int noOfChilds = ParamUtil.getInteger(request, "NOOFCHILDS");
	
%>
<script>

	function submitForm(){
			var postData = {operationIdentifer:'processMultiple',processParamName:'deleteItem'};
			var url = '<%=actionURL%>' + '&' + '<portlet:namespace/>operationComment=' + $('[name=<portlet:namespace/>operationComment]').val()+ '&' + '<portlet:namespace/>deleteItem=' + '<%=recId%>';
			var actionHTML ="";
			$.ajax({
				url:  url,
				type: 'POST',
				dataType: 'json',
				data:postData,
				beforeSend: function(){
					$('.response').remove();
					if($('#deleteusers-fm').valid()){
						actionHTML = $('.actions').html();
						$('.actions').html('<span class="processing">&nbsp;</span>');
						return true;
					}
					return false;
				},
				success:    function(data) {
					if(data.statusCode == 0)
					{
					   $('.customtabs').html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
						$('.actions').html(actionHTML);
						$(".ui-dialog-titlebar-close").click();
						
							 
						
						
					}
					else
					{
						$('#deleteusers-fm').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
						$('.actions').html(actionHTML);
					}
					
				},
				error: function(data)
				{
					$('#deleteusers-fm').before('<span class="response portlet-msg-error"> Unkown Error </span>');
					$('.actions').html(actionHTML);
				}
				
			});
		}
</script>

<form id="deleteusers-fm" action="<%= actionURL %>" method="POST">
	<fieldset>
	<table>
		<%	
			if(noOfChilds>0){ %>
		<alepo-core:tr> 
			<alepo-core:td> 
			 <label>
			    <alepo-core:message key="SUBSCRIBER_HAS_CHILD" /> 
			 </label>
			</alepo-core:td>
		 </alepo-core:tr>
		<%}else{ %>
		<alepo-core:tr><alepo-core:td> &nbsp; </alepo-core:td><br></alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
			 <label>
					<alepo-core:message key="COMMENTS" />
					<font color="red">*</font>
			</label>
			<br/>
		    <alepo-core:textarea name="operationComment" maxlength="750" cols="100" rows="5" class="required"></alepo-core:textarea>
		   </alepo-core:td>
	  </alepo-core:tr>
	</table>
	<br>
		<hr/>
		<br>
		<div class="actions">
		<alepo-core:button id="delete-button"  class="delete-button" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER"  onClick="javascript:submitForm();" />
		<alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);"/>
		</div>
		<%} %>
</fieldset>
</form>	
