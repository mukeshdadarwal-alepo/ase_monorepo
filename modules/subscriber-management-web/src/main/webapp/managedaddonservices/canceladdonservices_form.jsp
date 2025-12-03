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

	PortletURL esimURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	esimURL.setWindowState(LiferayWindowState.POP_UP);
	esimURL.setParameter("mvcPath", "/managedaddonservices/esimswitchservice.jsp");
	esimURL.setParameter("userId", subscriberId);
   %>
   <style type="text/css">		
		@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css";
	</style>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-manageservice-fm', false, true, false, false, false, false, true);
	});

	function onSuccessExecute(data){
		$('.save-button').hide();
		$('#reload-account-summary').click();
		parent.oTableManageAddonServices.draw(true);
		parent.oTableAddonServices.draw(true);
		loadLeftTreePane();
	}

	function onErrorExecute(data)
	{
		if (data.statusCode == 900100206){

			modalPopup('<liferay-ui:message key="ESIM_SWITCH_SERVICES"/>', '<%=esimURL%>','500','280','esimPopup');
		}
		else{
			showErrorAlert('', data.statusText);
		}
	}

	function forceCancellationOfEsimService()
	{
		var actionForm = document.getElementById('alepo-manageservice-fm');
		actionForm.action = actionForm.action + '&forceCancellationOfEsimService=true';
		document.getElementById('update-button').click();
	}

</script>
	
	<% if (isAlreadyScheduled) { %>    	
		<div class="container mb-2">
			<div class="row">
			  <div class="col">
				<label><liferay-ui:message key="IMMEDIATE_CANCEL_REVOKES_EOP"/></label>
			  </div>
			</div>
		  </div>
	<% } %>
	
     
    <div>
    <form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=cancelURL%>" method="POST">
	<input type="hidden"  name="subscriberId" value="<%=subscriberId%>"/>
		<div class="taglib-search-iterator row px-4">
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="SERVICE_NAME" /></label>
				<span> : <%=serviceName%></span>
				<input type="hidden"  name="serviceName" value="<%=serviceName%>"/></div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="Service Option Name" /></label>
				<span> : <%=serviceOptionName%> </span>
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
	<div class="actions alepo-card-footer  mr-0 pr-0 alepo-card-footer mx-2">
		<button type="submit" id="update-button" class="save-button"><i class="fa-solid fa-xmark btn-icon"></i><liferay-ui:message key="Cancel"/>
		</button>
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
		</button>
	</div>
	</form>
	</div>
