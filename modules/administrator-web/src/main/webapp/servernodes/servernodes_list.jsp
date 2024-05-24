<%@ include file="../init.jsp" %>
<%
	String serverNodesTableIdentifier = "oTableServerNodesConfig";
	renderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL.setParameter("mvcPath", "/servernodes/servernode_form.jsp");
	renderURL.setParameter("CMD", "form");
	renderURL.setParameter("serverNodesTableIdentifier", serverNodesTableIdentifier);
	renderURL.setWindowState(LiferayWindowState.POP_UP);

	Map<String, String> serverNameMap = new TreeMap<String, String>();
	List<ServerNode> configs = ServerNodeLocalServiceUtil.getServerNodes(0, ServerNodeLocalServiceUtil.getServerNodesCount());
	for (ServerNode nas : configs){
		serverNameMap.put(nas.getServerName(), nas.getServerName());
	}
%>
<script type="text/javascript">
	function createURL(recordId){
		var url = '<%=renderURL%>' + '&' + '<%=plns%>' + 'recId='+ recordId;
		console.log('<%=renderURL%>', '<%=plns%>', recordId, url)
		modalPopup('Details', url,500,650);
	}
	function onSuccessExecute(data){
		window['<%=serverNodesTableIdentifier%>'].draw(true)
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableServerNodesConfig"
						   datatableColumns="
                                checkbox,
                                table.servernodes.ip,
                                table.servernodes.serverName,
                                [ip]table.servernodes.ip@Ip2,
								table.servernodes.port"
						   searchColumns="table.servernodes.serverName,table.servernodes.ip"
						   queryId="servernodes.list"
						   languageKeyPrefix="SERVERNODE_CONFIG"
						   entityClass="<%=ServerNode.class.getName()%>"
						   processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
						   hiddenColumnsIndex="1"
						   deleteKeyColumnIndex="1"
						   addVisible="false"
						   aaSorting="[[4,'asc']]"
						   linkColumnIndex="2"
						   deleteCMD="deleteServerNodes"
						   deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
    <searchColumnCriterias columnName="table.servernodes.serverName">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.servernodes.serverName">
		<%= SearchCriteriasHelper.getCriteriaByMap(serverNameMap, true) %>
	</searchColumnValues>
	<fnrender columnIndex="2">
		return  '<a href="javascript:;;" onclick="return createURL('+row['ip']+')"><i class="fa-solid fa-pen pr-1"></i>' + row['serverName'] + '</a>';
	</fnrender>
</alepo-datatable:datatable>