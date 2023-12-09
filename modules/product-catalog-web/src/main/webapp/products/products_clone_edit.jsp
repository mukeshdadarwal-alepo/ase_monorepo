
<%@ include file="../init.jsp"%>
<%
PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
editURL.setWindowState(LiferayWindowState.NORMAL);
editURL.setParameter("mvcPath","/products/products_edit_360.jsp");
editURL.setParameter("CMD","360edit");
editURL.setParameter("planrecId","recId_value");
editURL.setParameter("ENTITY",Plan.class.getName());

actionURL2.setParameter("ENTITY",Plan.class.getName());
actionURL2.setParameter("CMD","clonePlan");
actionURL2.setParameter("generatePrimaryKey", String.valueOf(true));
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
		window.open(url,"_parent");
	}
}
</script>
<fieldset>
	<form id="alepo-ratePlanClone-fm" name="fm" action="<%=actionURL2 %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>planIndexForClone" id="planIndexForClone" value="<%=request.getParameter("planIndexForClone") %>" />
		<div class="taglib-search-iterator row px-4" >
			<alepo-core:div dependson="planName" class="col-md-6 pb-2">
					<alepo-core:div class="row">
					   <label>
					      <alepo-core:message key="PRODUCTS_PRODUCT_NAME"  dependson="planName"/>
					   </label>
					  </alepo-core:div>
					  <alepo-core:div class="row">
					   <alepo-core:input type="text"  maxchars="240" id='planName_to_display_on_tab' name="planName"> </alepo-core:input>
					  </alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="tagToken" style="display: none;" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="PLAN_TAG" dependson="tagToken"/></label>
				</alepo-core:div>
				<alepo-core:div  style="display: inline-block; margin-right: 4em;" class="row">
					<alepo-core:textarea id="tagToken_clone" name="tagToken"></alepo-core:textarea>
				</alepo-core:div>
			</alepo-core:div>
		</div>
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