
<%@ include file="../init.jsp"%>
<%
String recId = request.getParameter("recId");
PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
editURL.setWindowState(LiferayWindowState.NORMAL);
editURL.setParameter("mvcPath","/services/services_update.jsp");
editURL.setParameter("CMD","360edit");
editURL.setParameter("recId",recId);
editURL.setParameter("ENTITY",Services.class.getName());

actionURL2.setParameter("ENTITY",Services.class.getName());
actionURL2.setParameter("CMD","cloneServiceDefinition");
actionURL2.setParameter("generatePrimaryKey", String.valueOf(true));
%>
<script>
jQuery(document).ready(function()
{
  document.getElementById("serviceTag_clone").value=parent.document.getElementById("serviceTag").value;
  makeAjaxSubmit('alepo-serviceClone-fm', false, true);
});
</script>
<alepo-core:div class="container-fluid">
<form id="alepo-serviceClone-fm" name="fm" action="<%=actionURL2%>" method="POST">
    <input type="hidden" name="<portlet:namespace/>serviceIndexForClone" id="serviceIndexForClone" value="<%=request.getParameter("serviceIndexForClone") %>" />
	<alepo-core:div class="row px-4 taglib-search-iterator">
		<alepo-core:div class="col-sm-6 pb-2" dependson="serviceName">
			<alepo-core:div class="row">
			<label>
			    <alepo-core:message key="SERVICES_SERVICE_NAME" dependson="serviceName"/>
			</label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<alepo-core:input type="text"  maxchars="240" id='serviceName_to_display_on_tab' name="serviceName"> </alepo-core:input>
			</alepo-core:div>
			<alepo-core:div class="col-sm-6 pb-2" dependson="serviceTag" style="display: none;">
            			<alepo-core:div class="row">
            				<label><alepo-core:message key="SERVICES_TAGS" dependson="serviceTag"/></label>
            			</alepo-core:div>
            			<alepo-core:div class="row">
            				<input name="serviceTag" id="serviceTag_clone" type="text" placeholder="Enter tags" maxchars="720" class="serviceTag " value="${tags}">
            			</alepo-core:div>
            		</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<alepo-core:submit class="save-button" languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="save"/>
		<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
</form>
</alepo-core:div>