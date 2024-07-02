<jsp:directive.include file="../init.jsp" />

<%
	String showAddButton=ParamUtil.getString(request, "showAddButton","true");
	String eleID=request.getParameter("eleID");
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
</script>

<alepo-datatable:datatable tableIdentifier="oTableCug"	
	datatableColumns="
		checkbox,
		table.cug.cugId,
		table.cug.cugDescription"
	searchColumns="
		table.cug.cugId"	
	queryId="CUGOCS.LIST" 	
	languageKeyPrefix="CUG"
	entityClass="<%=CUG.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="<%=showAddButton%>"
	deleteKeyColumnIndex="1"
	addMvcPath="/cug/cug_form.jsp"
	updateMvcPath="/cug/cug_form.jsp"  
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false" >		
	<fnrender columnIndex="1"> 
		return getUpdateLink(row,"<%=showAddButton%>","<%=eleID%>","<%=editURL%>");
	</fnrender>	
	
	<actionHTML>
		<%if("true".equalsIgnoreCase(showAddButton)){ %>
		 <button type="button" id="oTableCug_delete-button" class="delete-button float-right" style="display: none;" onclick="deleteCUG();">
             <i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key="CUG_DELETE_CUG" />
         </button>
		 <%} %>
	</actionHTML>
</alepo-datatable:datatable>

<!-- Following script is for feeling the default value on service parameter page -->
<button type="button" style="display: none;" onclick="Liferay.Popup.close(this);" class="oTableCUG-cancel-button">
    <i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
</button>
