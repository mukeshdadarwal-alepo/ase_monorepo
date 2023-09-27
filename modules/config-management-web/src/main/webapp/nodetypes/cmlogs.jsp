<%@ include file="../init.jsp"%>
<%
ConfNode node = null;
StringBuilder mapStringBuilder = new StringBuilder();
try{
    node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(request.getParameter("nodeId")));
    
    DynamicQuery query1 = ConfigurationsLocalServiceUtil.dynamicQuery();
    query1.setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("configurationFile")));
    List<Object> list = ConfigurationsLocalServiceUtil.dynamicQuery(query1);
    
    
    for(Object obj :list ) {
        if(obj!=null){
			String cnf =(String) obj;
			mapStringBuilder.append(cnf);
		    mapStringBuilder.append("=");
		    mapStringBuilder.append(cnf);
		    mapStringBuilder.append(",");
        }
	}
}
catch(Exception e){
    
}

%>
<script>
function pushFunctionCMLogs(formId, data){
	<%if(node != null ) { %>
		data['appFilter']= "table.cn.nodeid:<%=node.getRecId()%>";
	<% } %>
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableCMLogsList"	
	datatableColumns="table.cn.recId,
		table.c.configId,
		table.c.configurationfile,
		table.n.host,
		table.cn.UPDATEDDATE,
		table.cn.ISPROCESSED,
		table.c.UPDATINGHOST,
		table.c.updatingUser"
	searchColumns="table.c.configurationfile,
	table.cn.ISPROCESSED"
	sAjaxSource="<%=resourceURL.toString() %>"	
	queryId="conf.configuration.list"
	languageKeyPrefix="NODETYPES_CONFIG_CHANGE_LOGS"
	entityClass="<%=ConfNode.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="false"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	popupWidthHeight="450,450"
	beforecallbackfunction="pushFunctionCMLogs"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<searchColumnCriterias columnName="table.c.configurationfile">
            eq=Equals,ne=Not Equals
	</searchColumnCriterias>
	<searchColumnValues columnName="table.c.configurationfile">
		=All,<%=mapStringBuilder.toString()%>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.cn.ISPROCESSED">
            eq=Equals,ne=Not Equals
	</searchColumnCriterias>
	<searchColumnValues columnName="table.cn.ISPROCESSED">
		=All,0=Yes,1=No
	</searchColumnValues>
</alepo-datatable:datatable>