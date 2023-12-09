
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/servicescost_action";
PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
editURL.setWindowState(LiferayWindowState.NORMAL);
editURL.setParameter("mvcPath","/serviceOptions/servicescost_update.jsp");
editURL.setParameter("CMD","update");
editURL.setParameter("recId","recId_value");
editURL.setParameter("ENTITY",ServiceOptions.class.getName());
editURL.setParameter("isOptionAddEvent","1");
editURL.setParameter("serviceIndex","service_Index");

actionURL2.setParameter("ENTITY",ServiceOptions.class.getName());
actionURL2.setParameter("CMD","cloneServiceOption");
%>
<script>
jQuery(document).ready(function() 
{ 
			makeAjaxSubmit('alepo-serviceOptionClone-fm', false, true);
});
function onSuccessExecute(data)	
{
	if(data.statusCode == 0) 
	{
		var url="<%= editURL %>";
		url=url.replace('recId_value',data.entity.ServiceOptionIndex);
		url=url.replace('service_Index',data.entity.ServiceIndex);
		window.open(url,"_parent");
	}
}
</script>
<fieldset>
	<form id="alepo-serviceOptionClone-fm" name="fm" action="<%=actionURL2 %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>serviceOptionIndex" id="serviceOptionIndex" value="<%=request.getParameter("serviceOptionIndex") %>" />
		<table class="taglib-search-iterator" >
			<alepo-core:tr valign="top" dependson="serviceName">
					    <alepo-core:td class="text">
							<label><alepo-core:message key="SERVICES_SERVICEOPTIONNAME" dependson="serviceOptionName"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:input class="" id="serviceOptionName" name="serviceOptionName" maxlength="50" />
						</alepo-core:td>
			</alepo-core:tr>
		</table>
	<br/>
	<br/>
	<br/>
	<br/>
    <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		<alepo-core:submit class="save-button" languageKey="SAVE"  dependson="save" />
		<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
	 </form>
</fieldset>