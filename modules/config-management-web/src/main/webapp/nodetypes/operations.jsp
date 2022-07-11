<%@ include file="../init.jsp"%>
<%

PortletURL addOps = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
addOps.setWindowState(LiferayWindowState.POP_UP);
addOps.setParameter("mvcPath", "/nodetypes/addoperation.jsp");
addOps.setParameter("CMD", "addops");
addOps.setParameter("ENTITY", ConfOperations.class.getName());
addOps.setParameter("nodeType", request.getParameter("nodeType"));
String globalValue = GetterUtil.getString(request.getParameter("global"));
addOps.setParameter("global",globalValue);


%>
<script type="text/javascript">

		function onSuccessExecute(data){
			 oTableNodeList.draw(true);
		}
		
		function pushfunction(formId, data){
				//data['appFilter']="table.ConfOperations.nodeType:"+ <%=request.getParameter("nodeType")%>,isGlobal:<%=request.getParameter("global")%>
		}
		function editURL(row){
			var popupURL = '<%=addOps%>''
				popupURL = +'&recId='+row['recId'];
			return '<a href="#" onclick="return modalPopup( \'Update Operation\',\''+popupURL+'\' , 500 , 250)">'+row['operationName']+' </a>';
		}
</script>
Test Operations
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="table.ConfOperations.recId,
		table.ConfOperations.operationName,
		table.ConfOperations.operationType,
		checkBox"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfOperations.list"
	languageKeyPrefix="NODETYPES_MANAGE_OPERATIONS"
	entityClass="<%=ConfOperations.class.getName() %>"
	addVisible="true"
	addMvcPath="/nodetypes/addoperation.jsp"
	updateMvcPath="/nodetypes/addoperation.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	addUpdateWithPopup="true"
	deleteCMD="opsdelete"
	beforecallbackfunction="pushfunction"
	popupWidthHeight="600,550">
	<fnrender columnIndex="1">
		return editURL(row);                  						
	</fnrender>
	
</alepo-datatable:datatable>