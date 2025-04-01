
<%@ include file="../../init.jsp" %>

<%
	String strutsPath = "/ase/customerdetails_action";
	
	actionURL.setParameter("CMD", "deleteSubscriber");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	String recId = (String) request.getParameter("recId");
	String selectedUsers = (String) request.getParameter("selectedUsers");
	int noOfChilds = ParamUtil.getInteger(request, "NOOFCHILDS");
	
	PortletURL esimURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	esimURL.setWindowState(LiferayWindowState.POP_UP);
	esimURL.setParameter("mvcPath", "/managedaddonservices/esimswitchservice.jsp");
	
%>
<script>
	var isEsimForceCancellation = false;
	
	function submitForm(){
		var postData = {operationIdentifer:'processMultiple',processParamName:'deleteItem',overridePrimaryKeyWith:'subscriberIndex'};
		var url = '<%=actionURL%>' + '&' + '<portlet:namespace/>operationComment=' + $('[name=<portlet:namespace/>operationComment]').val()+ '&' + '<portlet:namespace/>deleteItem=' + '<%=recId%>';	
		if (isEsimForceCancellation) {
            url += '&forceCancellationOfEsimService=true';
            isEsimForceCancellation = false;
        }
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
						showProgressAlert('#deleteusers-fm');
						return true;
					}
					return false;
				},
				success:    function(data) {
					if(data.statusCode == 0)
					{	
						$('.actions').html(actionHTML);
						if(<%=recId%> == null){
							parent.showSuccessAlert('#oTableCustomerDetails-list',data.statusText);
							parent.callSearch();
						}else{
							parent.$('.subscriber-wrapper').html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
						}	
						$('.cancel-button').click();				
					}
					else
					{	
						$('.actions').html(actionHTML);
						if (data.statusText.includes('<liferay-ui:message key="ESIM_SERVICE_CANCEL_NOT_ALLOWED"/>')){
							modalPopup('<liferay-ui:message key="ESIM_SWITCH_SERVICES"/>', '<%=esimURL%>','500','310','esimPopup');
						}
						else{
							showErrorAlert('#deleteusers-fm',data.statusText);
						}
					}
					resetProgressAlert('#deleteusers-fm');
				},
				error: function(data)
				{
					$('.actions').html(actionHTML);
					showErrorAlert('#deleteusers-fm',"Unkown Error");
					resetProgressAlert('#deleteusers-fm');
				}
				
			});
		}
	
	function forceCancellationOfEsimService()
	{
		isEsimForceCancellation = true;
		document.getElementById('delete-button').click();
	}
</script>
<alepo-core:div class="container-fluid">
<form id="deleteusers-fm" action="<%= actionURL %>" method="POST">
		<% String mbrString = request.getParameter("MBRUSER");
		boolean isParent = mbrString.equals("isMBR");
		boolean from360 = GetterUtil.getBoolean((request.getParameter("from360")));
		if ((isParent && !from360) || (from360 && noOfChilds>0)) { %>
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="SUBSCRIBER_HAS_CHILD" /></label>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		<% }if(!((isParent && from360) || (from360 && noOfChilds>0)) ) { %>
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">&nbsp;</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="COMMENTS" /><font color="red">*</font></label>
						<br/>
						<alepo-core:textarea name="operationComment" maxlength="750" cols="100" rows="5" class="required"></alepo-core:textarea>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		<alepo-core:div class="actions alepo-card-footer mx-2">
			<alepo-core:button id="delete-button"  class="delete-button" iconClass="fa-solid fa-trash-can btn-icon" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER"  onClick="javascript:submitForm();" />
			<alepo-core:button class="cancel-button" languageKey="Cancel"  iconClass="fa-solid fa-xmark btn-outline-icon" onclick="closePopup();"/>
		</alepo-core:div>
		<%} %>

</form>	
</alepo-core:div>