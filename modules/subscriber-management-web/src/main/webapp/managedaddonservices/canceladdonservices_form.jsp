<%@ include file="../init.jsp" %>
<%
    Log logger = LogFactoryUtil.getLog("canceladdonservices_form_jsp");
    PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    cancelURL.setParameter("CMD", "cancelService");
    String serviceName = ParamUtil.getString(request, "Name");
    String serviceOptionName = ParamUtil.getString(request, "OptionName");
    String serviceTransactionIndex = ParamUtil.getString(request, "serviceTransactionIndex");
    String userIndex = ParamUtil.getString(request,"userIndex");
    String subscriberId = ParamUtil.getString(request,"subscriberId");
    boolean isAlreadyScheduled = ParamUtil.getBoolean(request, "isAlreadyScheduled");
	Services service=ServicesLocalServiceUtil.getServices(serviceName);
    boolean omsFlag = service.isExternalCancellationRequired();
   %>
   <style type="text/css">		
		@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css";
	</style>
<script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-manageservice-fm', false, true);
});

function onSuccessExecute(data){
	$('.save-button').hide();
	$('#reload-account-summary').click();
	parent.oTableManageAddonServices.draw(true);
	parent.oTableAddonServices.draw(true);
	loadLeftTreePane();
}

</script>
	
	<% if (isAlreadyScheduled) { %>
    	<br/>  
	    <div class="note-message">
	        <liferay-ui:message key="IMMEDIATE_CANCEL_REVOKES_EOP"/>
	    </div>
	    <br/>
	<% } %>
	
     
    <div>
    <form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=cancelURL%>" method="POST">
	<input type="hidden"  name="subscriberId" value="<%=subscriberId%>"/>
		<div class="taglib-search-iterator row px-4">
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="SERVICE_NAME" /></label>
				<b> : <%=serviceName%></b>
				<input type="hidden"  name="serviceName" value="<%=serviceName%>"/></div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="Service Option Name" /></label>
				<b> : <%=serviceOptionName%> </b>
					<input type="hidden" name="serviceOptionName" value="<%=serviceOptionName%>"> 
					<input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>"></div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
				</div>
				<div class="row">
				<textarea name="operationComment" 
					class="required" maxchars="500" ></textarea>
				</div>
			</div>
		</div>
	<div class="actions alepo-card-footer  mr-0 pr-0 alepo-card-footer p-2 mx-2">
		<button type="submit" class="save-button"><i class="fa-solid fa-xmark btn-icon"></i><liferay-ui:message key="Cancel"/>
		</button>
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
		</button>
	</div>
	</form>
	</div>
