<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "deletedependentcheck"); 
actionURL.setParameter("ENTITY", ConfNode.class.getName()); 
actionURL.setParameter("DEPENDENTDELETEENTITIES",ConfigurationNodes.class.getName()+",nodeId");
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";


PortletURL addNode = renderResponse.createRenderURL();
addNode.setWindowState(LiferayWindowState.POP_UP);
addNode.setParameter("CMD", "addnode");
addNode.setParameter("nodeType", request.getParameter("nodeType"));
addNode.setParameter("mvcPath", "/nodetypes/addnodetype.jsp");

PortletURL cloneNode = renderResponse.createRenderURL();
cloneNode.setWindowState(LiferayWindowState.POP_UP);
cloneNode.setParameter("CMD", "addnode");
cloneNode.setParameter("nodeType", request.getParameter("nodeType"));
cloneNode.setParameter("clone", "1");
cloneNode.setParameter("mvcPath", "/nodetypes/addnodetype.jsp");

%>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="table.ConfNodes.recId,
		table.ConfNodes.host,
		table.ConfNodes.port,
		clone,
		checkBox"
	sDom="<\\\"alptabletop\\\"lf>r<\\\"alptablewrapper\\\"t>ip<\\\"alptablebottom\\\">"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodes.list"
	languageKeyPrefix="NODETYPES_NODELIST"
	entityClass="<%=ConfNode.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="true"
	addMvcPath="/nodetypes/addnodetype.jsp"
	updateMvcPath="/nodetypes/addnodetype.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1">
</alepo-datatable:datatable>