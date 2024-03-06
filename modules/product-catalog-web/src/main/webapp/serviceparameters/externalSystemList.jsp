<%@ include file="../init.jsp" %>
<%
	Log logger = LogFactoryUtil.getLog("External System List");
	logger.info("operation >> "+request.getParameter("operation"));
	String eleID=request.getParameter("eleID");
	ResourceURL url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	url.setParameter("MODE", "REMOTE");
	url.setParameter("REMOTE_COMMAND", "getAllGroups");
	url.setParameter("apiversion", "12.0");
%>
<script type="text/javascript">
		
	function selectDefaultValue(value)
	{
	   var elemId = '<%=eleID%>';
       parent.jQuery('#'+elemId).val(value);
		try{
			parent.window[0].setDefaultValue(value,'<%=eleID%>');
		}catch(e){}
		try{
			parent.setDefaultValue(value,'<%=eleID%>');
		}catch(e){}
		closePopup('listsPopup');
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableExternalServiceList"	
	datatableColumns="
		table.groupName,
		table.groupIndex,
		table.active"
	languageKeyPrefix="EXTERNAL_SYSTEM"
	entityClass=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=url.toString() %>"
	sortedColumnIndex="1"
	aaSorting="[[ 1, 'asc' ]]"
	hidddenColumnsIndex="1,2"
	addVisible="false"
	deleteVisible="false">
	
	<fnrender columnIndex="0">
		return '<a href="javascript: ;;" onclick=selectDefaultValue("'+row['groupName']+'") >'+row['groupName']+'</a>';
	</fnrender>
		
</alepo-datatable:datatable>
<br>
<input type="button" class="cancel-button" id="cancel-button-ext" value="<liferay-ui:message key="CANCEL"/>" onclick="closePopup('listsPopup');">
