




<%	
	String recId1 = (String) request.getParameter("recId");
	SubscriberDetail subscriberDetailObject =SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId1));
	
	
	
	actionURL.setParameter("userIndex",(String) request.getParameter("recId"));
	actionURL.setParameter("CMD", "updateSubscriberDetailAdditionalInformation");
	actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePopup1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openUpdatePopup1.setParameter("mvcPath", "/360customerview/contactinfo/updateUsers.jsp");
	openUpdatePopup1.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePopup1.setParameter("formId", "customFields-fm");
	openUpdatePopup1.setParameter("functionId", "customFields");
	openUpdatePopup1.setParameter("operationComment", "operationComment4");
	openUpdatePopup1.setWindowState(LiferayWindowState.POP_UP);
	SubscriberState currentState = subscriberOj.getState();
%>

<script type="text/javascript">	
	jQuery(document).ready(function() {
		// Define success callback for custom fields update
		window.onCustomFieldsUpdateSuccess = function(data) {
			// Close the updateUsers popup if it's open
			if (window.updateUsersPopup && window.updateUsersPopup.closeUpdateUsersPopup) {
				window.updateUsersPopup.closeUpdateUsersPopup();
				window.updateUsersPopup = null;
			}
		};

		makeAjaxSubmit('customFields-fm', false, true, window.onCustomFieldsUpdateSuccess);
		$('#customFields-fm td').each(function(){
			$(this).removeAttr("width");
		});
		$('#customFields-fm label').each(function () { 
			$(this).parents("td:first").attr("width","24%");
		});
		
		function customFieldsUpdateOperationComment(newValue) {
  	        $('#operationComment4').val(newValue);
  	      }
  	
  	      // Expose the function globally so it can be called from the iframe
  	      window.customFieldsUpdateOperationComment = customFieldsUpdateOperationComment;
  		
  		
  	});
  	function customFieldsSubmitClick(){
  		$('#customFields-fm').submit();
  	}
</script>

	<form id="customFields-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<customfields:customfields entity="SubscriberDetail" recordId="<%=String.valueOf(subscriberDetailObject.getUserIndex())%>" />
		
		<div>
 		<%if(currentState != SubscriberState.FINALIZED){ 
		if(isShowable("updateOtherDetails")){%>
			<alepo-core:div class="actions alepo-card-footer mx-2">
				<button class="update-button float-right" type="button" onclick="validateAndPopup('customFields-fm', 'Update Custom Details', '<%=openUpdatePopup1.toString() %>', 450, 400);">
					<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
				</button>				
			</alepo-core:div>
		<%}}%>
		</div>	
		<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment4" />
	</form>