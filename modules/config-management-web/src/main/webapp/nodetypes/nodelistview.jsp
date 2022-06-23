<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("mvcPath", "/nodetypes/nodelistview.jsp"); 
actionURL.setParameter("CMD", "deletedependentcheck"); 
actionURL.setParameter("ENTITY", ConfNode.class.getName()); 
actionURL.setParameter("DEPENDENTDELETEENTITIES",ConfigurationNodes.class.getName()+",nodeId");
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";


PortletURL addNode = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);

addNode.setWindowState(LiferayWindowState.POP_UP);
addNode.setParameter("CMD", "addnode");
addNode.setParameter("nodeType", request.getParameter("nodeType"));
addNode.setParameter("mvcPath", "/nodetypes/addnode.jsp");

PortletURL cloneNode = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);

cloneNode.setWindowState(LiferayWindowState.POP_UP);
cloneNode.setParameter("CMD", "addnode");
cloneNode.setParameter("nodeType", request.getParameter("nodeType"));
cloneNode.setParameter("clone", "1");
cloneNode.setParameter("mvcPath", "/nodetypes/addnode.jsp");

%>
<script type="text/javascript">

function onSuccessExecute(data){
	oTableNodeList.draw(true);
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="table.ConfNodes.recId,
		table.ConfNodes.host,
		table.ConfNodes.port,
		clone,
		checkBox"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodes.list"
	languageKeyPrefix="NODETYPES_NODELIST"
	entityClass="<%=ConfNode.class.getName() %>"
	addVisible="true"
	addMvcPath="/nodetypes/addnode.jsp"
	updateMvcPath="/nodetypes/addnode.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true"
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	popupWidthHeight="550,450">
	</alepo-datatable:datatable>