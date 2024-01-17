
<%@ include file="../init.jsp" %>



<%
	String strutsPath = "/ase/customerdetails_action";
	
	actionURL.setParameter("CMD", "deleteSubscriber");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	
	String importStatusName = "importutility_WAR_importexport5231";
	long importStatusPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexport5231");
  
  
	PortletURL importStatusURL = new PortletURLImpl(request, importStatusName, importStatusPlidVal, PortletRequest.RENDER_PHASE);
	importStatusURL.setParameter("CMD", "edit");
	importStatusURL.setParameter("p_p_state","normal");
	
	importStatusURL.setParameter("fromDeleteSubscriber", String.valueOf(true));
	importStatusURL.setParameter("fromimport", String.valueOf(true));
	  
%>

<script>

	function submitForm(){
			var postData = {operationIdentifer:'processMultiple',processParamName:'deleteItem','deleteItem' : []};
			var userIndexes=new Array();
			var index=0;
			var items = document.getElementsByName("<portlet:namespace/>deleteItem");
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
			var actionHTML ="";
			$.ajax({
				url:  url,
				type: 'POST',
				dataType: 'json',
				data:postData,
				beforeSend: function(){
					$('.response').remove();
					if($('#deleteusers-customer-fm').valid()){
						actionHTML = $('#deleteusers-customer-fm').find('.actions').html();
						$('#deleteusers-customer-fm').find('.actions').html('<span class="processing">&nbsp;</span>');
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
			              	$('#alepo-customerdetails-list').before('<span class="response portlet-msg-success"> '+ data.statusText +' <a href='+importStatusURL + '&recId=' + data.additional.BatchLogIndex+'>See Status</a> </span>');
			            }
			            else{
					    	$('#alepo-customerdetails-list').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
			            }
						$('#deleteusers-customer-fm').find('.actions').html(actionHTML);
						$('.cancel-button').click();
						oTableCustomerDetails.draw(true);
					}
					else
					{
						$('#deleteusers-customer-fm').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
						$('#deleteusers-customer-fm').find('.actions').html(actionHTML);
						oTableCustomerDetails.draw(true);
					}
					
				},
				error: function(data)
				{
					$('#deleteusers-customer-fm').before('<span class="response portlet-msg-error"> Unkown Error </span>');
					$('#deleteusers-customer-fm').find('.actions').html(actionHTML);
				}
				
			});
		}
	}
</script>




<div class="card">
<form id="deleteusers-customer-fm" action="<%= actionURL %>" method="POST">
	<h4 class="alepo-card-header generic-text-color">
		<%	
			String mbrString = request.getParameter("MBRUSER");
			if(mbrString.equals("isMBR")){ %>
	</h4>
	<div class="alepo-card-body">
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
			<alepo-core:div class="col-md-6 pb-2"><alepo-core:div class="row"> &nbsp; </alepo-core:div><br></alepo-core:div>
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
		<br>
		<hr/>
		<br>
		<div class="actions alepo-card-footer p-3 mx-2">
			<alepo-core:button id="delete-button"  class="delete-button" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER"  onClick="javascript:submitForm();" />
			<alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);"/>
		</div>
	</div>
</form>
</div>	