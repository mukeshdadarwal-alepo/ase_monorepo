
<%@ include file="../init.jsp" %>



<%
	String strutsPath = "/ase/customerdetails_action";
	
	actionURL.setParameter("CMD", "updateSubscriberTags");
	actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	String importStatusName = "importutility_WAR_importexport";
	long importStatusPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexport");
  
    PortletURL importStatusURL = PortletURLFactoryUtil.create(request, importStatusName,importStatusPlidVal, PortletRequest.RENDER_PHASE);
	importStatusURL.setParameter("CMD", "edit");
	importStatusURL.setWindowState(WindowState.NORMAL);
	
	importStatusURL.setParameter("fromDeleteSubscriber", String.valueOf(true));
	importStatusURL.setParameter("fromimport", String.valueOf(true));
	
	String availableGlobalTags = ConfUtil.getInstance().getMapValuesAsCommaSeparatedString("admin", "", "SubscriberTags");
	  
%>

<link href="<%=ctxPath %>/js/tagsinput/tagsinput.css?t=<%=new Date()%>" rel="stylesheet">
<script type="text/javascript" src="<%=ctxPath %>/js/tagsinput/tagsinput.js?t=<%=new Date()%>"></script>
<script type="text/javascript">
  document.addEventListener('DOMContentLoaded', function() {
    const tags = new Tags('#myTags',[],availableGlobalTagsArray,'tags');
  });
</script>
<script type="text/javascript">
	var availableGlobalTagsArray = [];
	<%
	 for(String availableSubscriberTag: availableGlobalTags.split(",")){
		 if(!availableSubscriberTag.equalsIgnoreCase("")){
			 %>
			 availableGlobalTagsArray.push('<%=availableSubscriberTag.trim()%>');
			 <%
		 }
	 }
	%>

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
			
			var url = '<%=actionURL%>' 
			+ '&' + '<portlet:namespace/>operationComment=' + $('[name=<portlet:namespace/>operationComment]').val()
			+ '&' + 'tags=' + $('[name=tags]').val()
			+ '&' + 'tagaction=' + $('#tagaction').val();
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
					console.log('data',data);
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
	
	function chooseAction(ele){
 		var choice = $(ele).val();
		console.log('choice:',choice);
		$('#tagaction').val(choice);
	}
</script>




<div class="container-fluid">
<form id="deleteusers-customer-fm" action="<%= actionURL %>" method="POST">
		<div class="alepo-card-body p-0">
		<div class="row px-4">
			<alepo-core:div dependson="tags" class="col-md-6 pb-2">
				<alepo-core:div class="row"><label><alepo-core:message key="SUBSCRIBER_TAGS" dependson="tags"/></label></alepo-core:div>
				<alepo-core:div dependson="tags" class="row">	
					<div class="scrollContainer">
						<div class="tagContainer">
							<div id="myTags" class="simple-tags autocomplete"></div>
						</div>
					</div>
					<input type="hidden" id="tags" name="tags" value=""/>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<input type="radio" id="add" name="tagaction" class=""  value="add"  onClick="javascript:chooseAction(this)" checked>&nbsp;&nbsp;<label>Add</label> </input>
				</alepo-core:div>
				<alepo-core:div class="row"> 
					<input type="radio" id="replace" name="tagaction" class=""  value="replace"  onClick="javascript:chooseAction(this)" >&nbsp;&nbsp;<label>Replace</label></input>
					<input type="hidden" id="tagaction" value="add">
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div class="row" colspan="2">
				 <label>
						<alepo-core:message key="COMMENTS" />
						<font color="red">*</font>
				</label>
				<br/>
				<alepo-core:textarea name="operationComment" maxlength="750" cols="100" rows="5" class="required"></alepo-core:textarea>
			   </alepo-core:div>
		  </alepo-core:div>
		</div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<alepo-core:button id="delete-button"  class="delete-button" languageKey="UPDATE"  onClick="javascript:submitForm();" />
			<alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);"/>
		</div>
	</div>
</form>
</div>	