<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/rateplan_action";
PortletURL editURL = renderResponse.createRenderURL();
editURL.setWindowState(LiferayWindowState.NORMAL);
editURL.setParameter("struts_action",strutsPath);
editURL.setParameter("CMD","edit");
editURL.setParameter("recId","recId_value");
editURL.setParameter("ENTITY",RatePlan.class.getName());

actionURL2.setParameter("struts_action",strutsPath);
actionURL2.setParameter("ENTITY",RatePlan.class.getName());
actionURL2.setParameter("CMD","cloneRatePlan");
%>
<script>
jQuery(document).ready(function() 
{ 
			makeAjaxSubmit('alepo-ratePlanClone-fm', false, true);
});
function onSuccessExecute(data)	
{
	if(data.statusCode == 0) 
	{
		var url="<%= editURL %>";
		url=url.replace('recId_value',data.entity.RatePlanIndex);
		window.open(url,"_self");
	}
}
</script>
<fieldset>
	<form id="alepo-ratePlanClone-fm" name="fm" action="<%=actionURL2 %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>ratePlanIndexForClone" id="ratePlanIndexForClone" value="<%=request.getParameter("ratePlanIndexForClone") %>" />
		<table class="taglib-search-iterator" >
			<alepo-core:tr valign="top" dependson="name">
			    <alepo-core:td class="text">
					<label><alepo-core:message key="RATEPLAN_NAME" dependson="name"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:input class="" id="ratePlanName" dependson="name" name="name" maxlength="50" />
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="ratingGroupIdentifier">					
				<alepo-core:td>
					<label><alepo-core:message key="RATEPLAN_RATINGIDENTIFIER"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<input type="text" name="ratingGroupIdentifier" size="39" value =""   class="number"  maxchars="11"/>
				</alepo-core:td>					
			</alepo-core:tr>
			<alepo-core:tr dependson="serviceIdentifier">						
				<alepo-core:td>
					<label><alepo-core:message key="RATEPLAN_SERVICEIDENTIFIER"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<input type="text" name="serviceIdentifier"  size="39"  value ="" class="number"  maxchars="11"/>
				</alepo-core:td>			
			</alepo-core:tr>
		</table>
	<br/>
	<br/>
	<hr/>
	<br/>
    <alepo-core:div class="actions">
		<alepo-core:submit class="save-button" languageKey="SAVE"  dependson="save"/>
		<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
	 </form>
</fieldset>