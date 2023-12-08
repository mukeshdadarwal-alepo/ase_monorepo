
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/products_action";
PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
editURL.setWindowState(LiferayWindowState.NORMAL);
editURL.setParameter("mvcPath",strutsPath);
editURL.setParameter("CMD","360edit");
editURL.setParameter("planrecId","recId_value");
editURL.setParameter("ENTITY",Plan.class.getName());

actionURL2.setParameter("mvcPath",strutsPath);
actionURL2.setParameter("ENTITY",Plan.class.getName());
actionURL2.setParameter("CMD","clonePlan");
actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
%>
<script>
jQuery(document).ready(function() 
{ 
			makeAjaxSubmit('alepo-ratePlanClone-fm', false, true);
});
jQuery("#tagToken_clone").val(jQuery("#tagToken").val());
function onSuccessExecute(data)	
{
	if(data.statusCode == 0) 
	{
		var url="<%= editURL %>";
		url=url.replace('recId_value',data.entity.PlanIndex);
		window.open(url,"_self");
	}
}
</script>
<fieldset>
	<form id="alepo-ratePlanClone-fm" name="fm" action="<%=actionURL2 %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>planIndexForClone" id="planIndexForClone" value="<%=request.getParameter("planIndexForClone") %>" />
		<table class="taglib-search-iterator" >
			<alepo-core:tr dependson="planName">
					<alepo-core:td>
					   <label>
					      <alepo-core:message key="PRODUCTS_PRODUCT_NAME"  dependson="planName"/>
					   </label>
					  </alepo-core:td>
					  <alepo-core:td>
					   <alepo-core:input type="text"  maxchars="240" id='planName_to_display_on_tab' name="planName"> </alepo-core:input>
					  </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="tagToken" style="display: none;">
				<alepo-core:td>
					<label><alepo-core:message key="PLAN_TAG" dependson="tagToken"/></label>
				</alepo-core:td>
				<alepo-core:td  style="display: inline-block; margin-right: 4em;">
					<alepo-core:textarea id="tagToken_clone" name="tagToken"></alepo-core:textarea>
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