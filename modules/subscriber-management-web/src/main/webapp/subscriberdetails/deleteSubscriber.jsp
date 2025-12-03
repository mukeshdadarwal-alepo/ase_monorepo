
<%@ include file="../init.jsp" %>



<%
	String strutsPath = "/subscriberdetails/deleteSubscriber.jsp";
	
	actionURL.setParameter("CMD", "deleteSubscriber");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	
	String importStatusName = "importutility_WAR_importexportweb";
	long importStatusPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexportweb");
  
  
	PortletURL importStatusURL =PortletURLFactoryUtil.create(request, importStatusName, importStatusPlidVal, PortletRequest.RENDER_PHASE);
	importStatusURL.setParameter("CMD", "edit");
	importStatusURL.setParameter("p_p_state","normal");
	
	importStatusURL.setParameter("fromDeleteSubscriber", String.valueOf(true));
	importStatusURL.setParameter("fromimport", String.valueOf(true));

	PortletURL esimURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	esimURL.setWindowState(LiferayWindowState.POP_UP);
	esimURL.setParameter("mvcPath", "/managedaddonservices/esimswitchservice.jsp");  
%>

<script>
	var isEsimForceCancellation = false;

	function submitForm(){
			var postData = {operationIdentifer:'processMultiple',processParamName:'deleteItem','deleteItem' : [],overridePrimaryKeyWith:'subscriberIndex'};
			var userIndexes=new Array();
			var index=0;
			var items = parent.document.getElementsByName("<portlet:namespace/>deleteItem");
			for (i=0; i< items.length;i++)
			{
			    if(items[i].checked)
			    {
			      	userIndexes[index]=items[i].value;
			      	postData['deleteItem'].push(items[i].value);
			      	index++;	
			    }
			}
			if(confirm("Are you sure you want to delete records?")) {
			var url = '<%=actionURL%>' + '&' + '<portlet:namespace/>operationComment=' + $('[name=<portlet:namespace/>operationComment]').val();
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
					if($('#deleteusers-customer-fm').valid()){
						actionHTML = $('.actions').html();
						var $button = $('#delete-button');
                        $button.prop('disabled', true);
                        // Find existing icon and replace with spinner
                        var $icon = $button.find('i');
                        if ($icon.length > 0) {
                            $icon.data('original-class', $icon.attr('class'));
                            $icon.attr('class', 'spin-icon fa fa-spinner fa-spin');
                        } else {
                            // If no icon exists, prepend spinner
                            $button.prepend('<i class="spin-icon fa fa-spinner fa-spin"></i> ');
                        }
						return true;
					}
					return false;
				},
				success:    function(data) {
					if(data.statusCode == 0)
					{	
						var bulkOperationThreshold = <%=GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("BulkOperation", "BulkOperationThreshold", ""), 50)%>;
			            if(index >= bulkOperationThreshold){
							var importStatusURL = '<%=importStatusURL%>';
							parent.showSuccessAlert('#oTableCustomerDetails-list',(data.statusText +' <a href='+importStatusURL + '&recId=' + data.additional.BatchLogIndex+'>See Status</a> </span>'));
							parent.callSearch();	
						}			            
			            else{
					    	parent.showSuccessAlert('#oTableCustomerDetails-list',data.statusText);
							parent.callSearch();	
			            }
						$('.actions').html(actionHTML);
						parent.$('input[name="check"]').prop('checked', false);
						$('#cancel-button').click();										
					}
					else
					{	
						$('.actions').html(actionHTML);
						if (data.statusText.includes('<liferay-ui:message key="ESIM_SERVICE_CANCEL_NOT_ALLOWED"/>')){
							modalPopup('<liferay-ui:message key="ESIM_SWITCH_SERVICES"/>', '<%=esimURL%>','500','310','esimPopup');
						}
						else{
							showErrorAlert('#deleteusers-customer-fm',data.statusText);
						}
					}
					resetProgressAlert('#deleteusers-customer-fm');
				},
				error: function(data)
				{
					showErrorAlert('#deleteusers-customer-fm',"Unkown Error");
					$('#deleteusers-customer-fm').find('.actions').html(actionHTML);
					resetProgressAlert('#deleteusers-customer-fm');
				}
				
			});
		}
	}

	function forceCancellationOfEsimService()
	{
		isEsimForceCancellation = true;
		document.getElementById('delete-button').click();
	}
</script>




<div class="container-fluid">
<form id="deleteusers-customer-fm" action="<%= actionURL %>" method="POST">
	<div class="alepo-card-body p-0">
		<div class="row px-4">
			<%	
				String mbrString = request.getParameter("MBRUSER");
				if(mbrString.equals("isMBR")){ %>
			<alepo-core:div class="col-md-6 pb-2"> 
				<alepo-core:div class="row"> 
					<label>
						<alepo-core:message key="delete.user.parent" /> 
					</label>
				</alepo-core:div>
			</alepo-core:div>
			<%} %>
			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label>
						<alepo-core:message key="COMMENTS" />
						<font color="red">*</font>
					</label>
					<br/>
					<alepo-core:textarea name="operationComment" maxlength="750" cols="100" rows="5" class="required"></alepo-core:textarea>
				</alepo-core:div>
			</alepo-core:div>
		</div>
		<div class="actions alepo-card-footer mx-2">
			<alepo-core:button id="delete-button"  class="delete-button" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER" iconClass="fa-regular fa-trash-can btn-icon"  onClick="javascript:submitForm();" />
			<alepo-core:button class="cancel-button" id="cancel-button" iconClass="fa-solid fa-xmark btn-outline-icon"languageKey="Cancel" onclick="Liferay.Popup.close(this);"/>
		</div>
	</div>
</form>
</div>	