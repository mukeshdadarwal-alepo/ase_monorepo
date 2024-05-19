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
			return '<a href="#" onclick="return modalPopup( \'Update Operation\',\''+popupURL+'\' , 650 , 380)"><i class="fa-solid fa-pen pr-1"></i>'+row['operationName']+' </a>';
		}
</script>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="
		checkBox,
		table.ConfOperations.recId,
		table.ConfOperations.operationName,
		table.ConfOperations.operationType"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfOperations.list"
	languageKeyPrefix="NODETYPES_MANAGE_OPERATIONS"
	entityClass="<%=ConfOperations.class.getName() %>"
	addVisible="true"
	addMvcPath="/nodetypes/addoperation.jsp"
	updateMvcPath="/nodetypes/addoperation.jsp"
	pushVariables=""
	deleteKeyColumnIndex="1"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	addUpdateWithPopup="true"

	deleteCMD="opsdelete"
	beforecallbackfunction="confOperationsPushfunction"
	popupWidthHeight="650,380">
	<fnrender columnIndex="2">
		return editURL(row);                  						
	</fnrender>
	
</alepo-datatable:datatable>