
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
	document.getElementById("tagToken_clone").value=parent.document.getElementById("tagToken").value;
			makeAjaxSubmit('alepo-ratePlanClone-fm', false, true);
});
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
<alepo-core:div class="container-fluid">
<form id="alepo-ratePlanClone-fm" name="fm" action="<%=actionURL2 %>" method="POST">
	<alepo-core:div class="row px-4 taglib-search-iterator">
		<input type="hidden" name="<portlet:namespace/>planIndexForClone" id="planIndexForClone" value="<%=request.getParameter("planIndexForClone") %>" />
		<alepo-core:div class="col-sm-6 pb-2" dependson="planName">
			<alepo-core:div class="row">
			<label>
			    <alepo-core:message key="PRODUCTS_PRODUCT_NAME"  dependson="planName"/>
			</label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<alepo-core:input type="text"  maxchars="240" id='planName_to_display_on_tab' name="planName"> </alepo-core:input>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-sm-6 pb-2" dependson="tagToken" style="display: none;">
			<alepo-core:div class="row">
				<label><alepo-core:message key="PLAN_TAG" dependson="tagToken"/></label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<alepo-core:textarea id="tagToken_clone" name="tagToken"></alepo-core:textarea>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<alepo-core:submit class="save-button" languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="save"/>
		<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
</form>
</alepo-core:div>