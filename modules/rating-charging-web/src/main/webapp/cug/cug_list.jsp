<jsp:directive.include file="../init.jsp" />

<%
	String showAddButton=ParamUtil.getString(request, "showAddButton","true");
	String eleID=ParamUtil.getString(request, "eleID","");
	PortletURL deleteCUG = actionURL;
	deleteCUG.setParameter("CMD", "deleteCug");
	deleteCUG.setParameter("ENTITY",CUG.class.getName());
	
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/cug/cug_form.jsp");
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recId_value");
    editURL.setParameter("ENTITY",CUG.class.getName());
%>

<script src="${pageContext.request.contextPath}/js/cug_helper.js?t=<%=new Date()%>"></script>
<script>
	function deleteCUG()
	{
		javascript:confirmDelRecords('delmultiple', '<%=deleteCUG.toString()%>',
				oTableCug,'','Deleting this records will Delete associated Cug Members!! Are you sure you want to delete records?','json');
	}
	
	function getEditUrl(pKey,url)
	{
		url = url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCug"	
	datatableColumns="
		table.cug.cugId,
		table.cug.cugDescription,
		checkbox"
	searchColumns="
		table.cug.cugId"	
	queryId="CUGOCS.LIST" 	
	languageKeyPrefix="CUG"
	entityClass="<%=CUG.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="<%=showAddButton%>"
	addMvcPath="/cug/cug_form.jsp"
	updateMvcPath="/cug/cug_form.jsp"  
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false" >		
	<fnrender columnIndex="0"> 
		return getUpdateLink(row,"<%=showAddButton%>","<%=eleID%>","<%=editURL%>");
	</fnrender>	
	
	<actionHTML>
		<%if("true".equalsIgnoreCase(showAddButton)){ %>
		 <input id="oTableCug_delete-button" class="delete-button" type="Button" value="<liferay-ui:message key="CUG_DELETE_CUG"/>" onClick="deleteCUG();" style="display: none;" />
		 <%} %>
	</actionHTML>
</alepo-datatable:datatable>

<!-- Following script is for feeling the default value on service parameter page -->
<input style="display: none" type="button" onclick=" Liferay.Popup.close(this);" value="Close" class="oTableCUG-cancel-button">