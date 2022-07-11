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

String pushVariables = "appFilter=table.ConfOperations.nodeType:"+request.getParameter("nodeType")+",table.ConfOperations.isGlobal:"+request.getParameter("global");
%>
<script type="text/javascript">

		function onSuccessExecute(data){
			 oTableNodeList.draw(true);
		}
		
		function confOperationsPushfunction(formId, data){
				data['appFilter']='table.ConfOperations.nodeType:<%=request.getParameter("nodeType")%>,table.ConfOperations.isGlobal:<%=request.getParameter("global")%>';
		}
		function editURL(row){
			var popupURL = '<%=addOps%>';
				popupURL = popupURL+'&recId='+row['recId'];
				console.log('popupURL:',popupURL);
			return '<a href="#" onclick="return modalPopup( \'Update Operation\',\''+popupURL+'\' , 650 , 450)">'+row['operationName']+' </a>';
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
	pushVariables=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	addUpdateWithPopup="true"
	deleteCMD="opsdelete"
	beforecallbackfunction="confOperationsPushfunction"
	popupWidthHeight="600,550">
	<fnrender columnIndex="1">
		return editURL(row);                  						
	</fnrender>
	
</alepo-datatable:datatable>