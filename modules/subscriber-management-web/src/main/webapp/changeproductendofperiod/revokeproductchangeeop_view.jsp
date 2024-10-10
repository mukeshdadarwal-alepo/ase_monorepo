<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>

<%
	String userIndex=String.valueOf(request.getParameter("userIndex"));
	final Log logger = LogFactoryUtil.getLog("revokeproductchangeeop_view.jsp");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	
	actionURL.setParameter("CMD", "RevokeSwitchProductConfigEOP");
	actionURL.setParameter("subscriberIndex", userIndex);
	
	List<SwitchProductConfigEOP> switchProductConfigEOP = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(Long.parseLong(userIndex), "SWITCHPRODUCT_EOP");
	Date createDate = null;
	if (!switchProductConfigEOP.isEmpty()) {
		SwitchProductConfigEOP firstItem = switchProductConfigEOP.get(0);
		createDate = firstItem.getCreateDate();
	} else {
		logger.info("No SwitchProductConfigEOP items found for the user.");
	}
	String formattedDate = "";
	if (createDate != null) {
		formattedDate = DateUtil.getDate(createDate, AjaxHelper.getAlepoDateTimeFormat(), Locale.getDefault());
	}

	
	OperationsEvent operationEvent = OperationsEventLocalServiceUtil.getOperationsEvent("SwitchProductEOP");
	String switchEOPIndex = String.valueOf(operationEvent.getOperationsEventIndex());
    OperationsHistory operationhistory = OperationsHistoryLocalServiceUtil.getByUserAndEventIndex(Long.parseLong(userIndex), Long.parseLong(switchEOPIndex));
    String operationDate = operationhistory.getEventDate()!=null?DateUtil.getDate((Date) operationhistory.getEventDate(),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault()):" ";
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('revoke-changeproduct-eop-fm', false, true);
	});
	function onSuccessExecute(data){
		$('.update-button').css('display','none');
		$('#reload-account-summary').click();
	}
</script>

<div class="container-fluid">
   <form id="revoke-changeproduct-eop-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
    <input type="hidden" id="operation" name="<portlet:namespace/>onExpireAction" value="0">
      <alepo-core:div class="row">
         <alepo-core:div class="col-6 pb-2" >
         	<label><liferay-ui:message key="EFFECTIVE_PLAN_AFTER_REVOKE"/></label>
         </alepo-core:div>
         <alepo-core:div class="col-6 pb-2" >
         	<label style="text-wrap: balance;"><%=subscriber.getProductName()%></label>
         </alepo-core:div>
         <alepo-core:div class="col-6 pb-2" >
         	<label><liferay-ui:message key="PLAN_CHANGE_REQUESTED"/><input type="hidden" name="listType" value="cancelSwitchPlanEop"/></label>
         </alepo-core:div>
         <alepo-core:div class="col-6 pb-2" >
         	<label><%=formattedDate %></label>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 px-4 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="COMMENTS"/><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <alepo-core:submit class="update-button" languageKey="UPDATE"  iconClass="fa-solid fa-floppy-disk btn-icon"/>
         <alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);"/>
      </div>
   </form>
</div>