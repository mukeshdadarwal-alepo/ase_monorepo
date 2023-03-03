<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.CUG"/>
<alepo-core:help name="cug-guide"></alepo-core:help>
<%
	String showAddButton=ParamUtil.getString(request, "showAddButton","true");
	String eleID=ParamUtil.getString(request, "eleID","");
	String strutsPath = "/ase/cug_action";
	PortletURL deleteCUG = actionURL;
	deleteCUG.setParameter("struts_action", strutsPath);
	deleteCUG.setParameter("CMD", "deleteCug");
	deleteCUG.setParameter("ENTITY",CUG.class.getName());
	
%>

<script src="${pageContext.request.contextPath}/html/js/cug_helper.js?t=<%=new Date()%>"></script>
<script>
	function deleteCUG()
	{
		javascript:confirmDelRecords('delmultiple', '<%=deleteCUG.toString()%>',
				oTableCug,'','Deleting this records will Delete associated Cug Members!! Are you sure you want to delete records?','json');
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableCug"	
	datatableColumns="
		table.cug.cugId@al,
		table.cug.cugId,
		table.cug.cugDescription,
		checkbox"
	searchColumns="
		table.cug.cugId"	
	queryId="CUGOCS.LIST" 	
	languageKeyPrefix="CUG"
	entityClass="<%=CUG.class.getName()%>"
	hidddenColumnsIndex="0"
	addVisible="<%=showAddButton%>" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false" >		
	<fnrender columnIndex="1"> 
		return getUpdateLink(oObj,"<%=showAddButton%>","<%=eleID%>");
	</fnrender>	
	
	<actionHTML>
		<%if("true".equalsIgnoreCase(showAddButton)){ %>
		 <input class="delete-button" type="Button" value="<liferay-ui:message key="CUG_DELETE_CUG"/>" onClick="deleteCUG();" style="display: none;" />
		 <%} %>
	</actionHTML>
</alepo-datatable:datatable>

<!-- Following script is for feeling the default value on service parameter page -->
<input style="display: none" type="button" onclick=" Liferay.Popup.close(this);" value="Close" class="oTableCUG-cancel-button">
