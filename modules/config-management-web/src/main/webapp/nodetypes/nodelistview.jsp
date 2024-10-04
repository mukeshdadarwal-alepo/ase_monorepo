<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath);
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

String pushVariables = "appFilter=table.ConfNodes.nodeType:"+request.getParameter("nodeType");


%>
<script type="text/javascript">

function onSuccessExecute(data){
	oTableNodeList.draw(true);
}
function confNodepushfunction(formId, data){
		data['appFilter']='table.ConfNodes.nodeType:<%=request.getParameter("nodeType")%>';
}
function openAddButton(){
    modalPopup('Add Node', '<%=addNode.toString()%>',550,450);
}
function cloneNodeData(id){
	var url = '<%=cloneNode%>'+ '&' + 'recId='+ id;	
	modalPopup('Clone Node', url, 550,510);
	return false;
}

function showEditPopup(id){
	var url = '<%=addNode%>';
	modalPopup('Update Node',url+"&recId="+id,550,400);
	return false;
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="
		checkBox,
		table.ConfNodes.recId,
		table.ConfNodes.host,
		table.ConfNodes.port,
		clone"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodes.list"
	languageKeyPrefix="NODETYPES_NODELIST"
	entityClass="<%=ConfNode.class.getName() %>"
	addVisible="false"
	addMvcPath="/nodetypes/addnode.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="false" showUpdateLink="false"
	beforecallbackfunction="confNodepushfunction"
	deleteKeyColumnIndex="1"
	addUpdateWithPopup="true"
	popupWidthHeight="550,450">
	<fnrender columnIndex="2">
		var a =  '<a href="#" onclick="return showEditPopup('+row['recId']+')">'+row['host']+' </a>';
	    return a;
	</fnrender>
	<fnrender columnIndex="4">
		var b =  '<input type="button" class="clone-button btn btn-outline-primary btn-sm" onclick="return cloneNodeData('+row['recId']+')" value="Clone" />';
	    return b;
	</fnrender>
	
     <actionHTML>
        <alepo-core:button id="add-button" class="add-button float-right" languageKey="Add Node"  iconClass="fa-solid fa-plus btn-icon" onClick="openAddButton();"/>
        <button type="button" class="delete-button float-right" id="oTableNodeList_delete-button" style="display: none"onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableNodeList,'oTableNodeList-list','','json');loadTreeView();">
        <i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key="DELETE"/></button>
    </actionHTML>
	</alepo-datatable:datatable>