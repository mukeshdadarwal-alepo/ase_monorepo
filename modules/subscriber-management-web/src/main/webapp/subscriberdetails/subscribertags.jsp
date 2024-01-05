<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>

<%
	String strutsPath = "/ase/customerdetails_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "updateSubscriberTags");
	actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	String importStatusName = "importutility_WAR_importexport5231";
	long importStatusPlidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexport5231");
  
  
	PortletURL importStatusURL = new PortletURLImpl(request, importStatusName, importStatusPlidVal, PortletRequest.RENDER_PHASE);
	importStatusURL.setParameter("CMD", "edit");
	importStatusURL.setParameter("p_p_state","normal");
	
	importStatusURL.setParameter("fromDeleteSubscriber", String.valueOf(true));
	importStatusURL.setParameter("fromimport", String.valueOf(true));
	
	String availableGlobalTags = ConfUtil.getInstance().getMapValuesAsCommaSeparatedString("admin", "", "SubscriberTags");
	  
%>

<link href="<%=ctxPath %>/html/js/tagsinput/tagsinput.css?t=<%=new Date()%>" rel="stylesheet">
<script type="text/javascript" src="<%=ctxPath %>/html/js/tagsinput/tagsinput.js?t=<%=new Date()%>"></script>
<script>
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
	const tags = new Tags('#myTags',[],availableGlobalTagsArray,'tags');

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
						oTableCustomerDetails.fnDraw(true);
					}
					else
					{
						$('#deleteusers-customer-fm').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
						$('#deleteusers-customer-fm').find('.actions').html(actionHTML);
						oTableCustomerDetails.fnDraw(true);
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

<form id="deleteusers-customer-fm" action="<%= actionURL %>" method="POST">
	<fieldset>
	<table>
		<alepo-core:tr	dependson="tags">
			<alepo-core:td><label><alepo-core:message key="SUBSCRIBER_TAGS" dependson="tags"/></label></alepo-core:td>
			<alepo-core:td dependson="tags">	
				<div class="scrollContainer">
					<div class="tagContainer">
						<div id="myTags" class="simple-tags autocomplete" ></div>
					</div>
				</div>
				<input type="hidden" id="tags" name="tags" value=""/>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr >
			<alepo-core:td style="padding:15px">
				<input type="radio" id="add" name="tagaction" class=""  value="add"  onClick="javascript:chooseAction(this)" checked>&nbsp;&nbsp;<label>Add</label> </input>
			</alepo-core:td>
			<alepo-core:td style="padding:15px"> 
				<input type="radio" id="replace" name="tagaction" class=""  value="replace"  onClick="javascript:chooseAction(this)" >&nbsp;&nbsp;<label>Replace</label></input>
				<input type="hidden" id="tagaction" value="add">
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td colspan="2">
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
		<alepo-core:button id="delete-button"  class="delete-button" languageKey="UPDATE"  onClick="javascript:submitForm();" />
		<alepo-core:button class="cancel-button" languageKey="Cancel" onclick="Liferay.Popup.close(this);"/>
		</div>
</fieldset>
</form>	
