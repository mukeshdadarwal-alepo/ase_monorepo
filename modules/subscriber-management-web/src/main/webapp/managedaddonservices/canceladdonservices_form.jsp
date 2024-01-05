






<%@ include file="../init.jsp" %>
<%
    Log logger = LogFactoryUtil.getLog("canceladdonservices_form_jsp");
    PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    cancelURL.setParameter("CMD", "cancelService");
    cancelURL.setParameter("mvcPath", "/ase/cancelService_action");
    String serviceName = ParamUtil.getString(request, "Name");
    String serviceOptionName = ParamUtil.getString(request, "OptionName");
    String serviceTransactionIndex = ParamUtil.getString(request, "serviceTransactionIndex");
    String userIndex = ParamUtil.getString(request,"userIndex");
    String subscriberId = ParamUtil.getString(request,"subscriberId");
    Services service=ServicesLocalServiceUtil.getServices(serviceName);
    boolean omsFlag = service.isExternalActivationRequired();
   %>
<script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-manageservice-fm', false, true);
});

function onSuccessExecute(data){
	$('.save-button').hide();
	$('#reload-account-summary').click();
	oTableManageAddonServices.draw(true);
	oTableAddonServices.draw(true);
	loadLeftTreePane();
}

</script>
<fieldset>
	
<form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=cancelURL%>" method="POST">
	<input type="hidden"  name="subscriberId" value="<%=subscriberId%>"/>
		<table class="taglib-search-iterator">
			<tr>
				<td><label><liferay-ui:message key="SERVICE_NAME" /></label></td>
				<td><b> <%=serviceName%> </b>
				<input type="hidden"  name="serviceName" value="<%=serviceName%>"> </td>	
			</tr>
			<tr>
				<td><label><liferay-ui:message key="Service Option Name" /></label></td>
				<td><b> <%=serviceOptionName%> </b>
					<input type="hidden" name="serviceOptionName" value="<%=serviceOptionName%>"> 
					<input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>">	
				</td>		
			</tr>
			<tr>
				<td><label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
				</td>
				<td>
				<textarea name="operationComment" 
					class="required" maxchars="500" ></textarea>
				</td>
			</tr>
		</table>
		
		<br/>
		<hr/>
		<br/>
	<div class="actions">
		<input type="submit" class="save-button" value="<liferay-ui:message key="Cancel"/>" />
		<input type="button" class="cancel-button" 	value="<liferay-ui:message key="CLOSE"/>" onclick="Liferay.Popup.close(this);"/>
	</div>
	</form>
</fieldset>