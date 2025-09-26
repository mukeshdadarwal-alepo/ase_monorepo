

<%	
	//subscribers = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong((String) request.getParameter("recId")));
	PortletURL accountInforUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	accountInforUpdateURL.setParameter("userIndex",(String) request.getParameter("recId"));
	accountInforUpdateURL.setParameter("CMD", "updateSubscriberAdditionalInformation");
	accountInforUpdateURL.setParameter("ENTITY", Subscriber.class.getName());
	
	PortletURL openUpdatePp = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openUpdatePp.setParameter("mvcPath", "/360customerview/contactinfo/updateUsers.jsp");
	openUpdatePp.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePp.setParameter("formId", "customFieldsUsers-fm");
	openUpdatePp.setParameter("functionId", "customFieldsUsers");
	openUpdatePp.setParameter("operationComment", "contactCustomUsersComments");
	openUpdatePp.setWindowState(LiferayWindowState.POP_UP);
	String recId2 = (String) request.getParameter("recId");
	Subscriber	subscriberObject = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId2));
	SubscriberState currentState = subscriberOj.getState();
%>


<script type="text/javascript">	
	jQuery(document).ready(function() {
		// Success callback for custom users update
		window.onCustomUsersUpdateSuccess = function(data) {
			// Close the updateUsers popup if it's open
			if (window.updateUsersPopup && window.updateUsersPopup.closeUpdateUsersPopup) {
				window.updateUsersPopup.closeUpdateUsersPopup();
				window.updateUsersPopup = null;
			}
		};

		makeAjaxSubmit('customFieldsUsers-fm', false, true, window.onCustomUsersUpdateSuccess);
		$('#customFieldsUsers-fm td').each(function(){
			$(this).removeAttr("width");
		});
		$('#customFieldsUsers-fm label').each(function () { 
			$(this).parents("td:first").attr("width","24%");
		});
		function customFieldsUsersUpdateOperationComment(newValue) {
  	        $('#contactCustomUsersComments').val(newValue);
  	      }
  	
  	      // Expose the function globally so it can be called from the iframe
  	      window.customFieldsUsersUpdateOperationComment = customFieldsUsersUpdateOperationComment;
  		
  		
  	});
  	function customFieldsUsersSubmitClick(){
  		$('#customFieldsUsers-fm').submit();
  	}
</script>
	<form id="customFieldsUsers-fm" name="<portlet:namespace/>fm" action="<%= accountInforUpdateURL %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<customfields:customfields entity="Subscriber" recordId="<%=String.valueOf(subscriberObject.getSubscriberIndex())%>" />
		
 		<%if(currentState != SubscriberState.FINALIZED){ 
		if(isShowable("updateCustomDetails")){%>
			<alepo-core:div class="actions alepo-card-footer mx-2">
				<button class="update-button float-right" type="button" onclick="validateAndPopup('customFieldsUsers-fm', 'Update Custom Users Details', '<%=openUpdatePp.toString() %>', 450, 400);">
					<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
				</button>				
			</alepo-core:div>
		<%}}%>
		<input type="hidden" name="<portlet:namespace/>operationComment" id="contactCustomUsersComments" />
	</form>
