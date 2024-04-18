<%
ResourceURL standardReplyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
standardReplyURL.setParameter("BLOCK_MODE", "true");
long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "ttstandardreply_WAR_troubleticket");
PortletURL addReplay = new PortletURLImpl(request, "ttstandardreply_WAR_troubleticket", plidVal1, PortletRequest.RENDER_PHASE);
String strutsPath = "/ase/ttstandardreply_action";
addReplay.setParameter("mvcPath", "/standardreply/standardreply_form.jsp");
addReplay.setParameter("CMD", "form");
addReplay.setWindowState(LiferayWindowState.POP_UP);
%>	
<script>
		function onSuccessExecute(data){
			oTableKB.draw(false);
		}
		function returnRenderURL(dataValue, displayVal)
		{
			var url = Liferay.PortletURL.createRenderURL();
			url.setWindowState('exclusive');
			url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "ttstandardreply_WAR_troubleticket")%>');
			url.setPortletId('ttstandardreply_WAR_troubleticket');
			url.setParameter("CMD","edit");
			url.setParameter("recId",dataValue);
			return '<a href="javascript:modalPopup(\'Update Reply\',\'' + url + '\');">' + displayVal + '</a>';
		}
</script>
<alepo-datatable:datatable tableIdentifier="oTableKB"
	datatableColumns="checkbox,
		table.STANDARDREPLY.ttStandardReplyIndex,
		table.STANDARDREPLY.title,
		table.STANDARDREPLY.status,
		table.STANDARDREPLY.visibility,
		table.STANDARDREPLY.REPLYTEXT,
		table.DEPARTMENT.NAME,
		table.STANDARDREPLY.FORAFFILIATES"
	queryId="TTSTANDARDREPLY.REPLYLISTQUERY"	
	searchColumns="table.STANDARDREPLY.REPLYTEXT,
		table.STANDARDREPLY.status,
		table.STANDARDREPLY.title,
		table.DEPARTMENT.NAME,
		table.STANDARDREPLY.FORAFFILIATES,
		table.STANDARDREPLY.visibility"
	languageKeyPrefix="TROUBLETICKET_STANDARDREPLY"
	entityClass="<%=TTStandardReply.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	sAjaxSource="<%=standardReplyURL.toString() %>"
	deleteCMD="deleteReply"
	addVisible="false" 
	hidddenColumnsIndex="1"
	deleteKeyColumnIndex="1">
 	<fnrender columnIndex="2"> 
		return returnRenderURL(row['ttStandardReplyIndex'], row['title']);
	</fnrender>
	<fnrender columnIndex="3"> 
		if(row['status'] ==1){
			return "Active";
		}else{
			return "Inactive";
		}
	</fnrender>
	<fnrender columnIndex="4"> 
		if(row['visibility'] ==1){
			return "Internal comments";
		}else if(row['visibility'] ==2){
			return "External comments";
		}else {
		return "Both";
		}
	</fnrender>
	<fnrender columnIndex="5"> 
	   return '<div style="word-wrap: break-word; width: 200px" >'+row['REPLYTEXT']+'</div>';
	</fnrender>
	<fnrender columnIndex="6">
		if((row['NAME'] != null) && (row['NAME'] != ""))
		{
			return row['NAME'];
		}
		else
		{
			return "N/A";
		}
		</fnrender>
		
		 <fnrender columnIndex="7"> 
			if(row['FORAFFILIATES'] ==1)
			{
				return "Yes";
			}
			else if(row['FORAFFILIATES'] ==0)
			{
				return "No";
			}
		</fnrender>
	<searchColumnValues columnName="table.STANDARDREPLY.status">
			 =All,1=Active,0=Inactive
	</searchColumnValues>
	<searchColumnCriterias columnName="table.STANDARDREPLY.status">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.STANDARDREPLY.visibility">
			 =All,1=Internal comments,2=External comments,0=Both
	</searchColumnValues>
	<searchColumnCriterias columnName="table.STANDARDREPLY.visibility">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.STANDARDREPLY.FORAFFILIATES">
			=All,1=Yes,0=No
	</searchColumnValues>
	<searchColumnCriterias columnName="table.STANDARDREPLY.FORAFFILIATES">
	</searchColumnCriterias>
	<actionHTML> 
		<input id="add-button"  class="add-button" type="Button" value="<liferay-ui:message key="ADD"/>" onClick="modalPopup('<liferay-ui:message key="ADD_REPLY"/>', '<%=addReplay.toString()%>');" />
	</actionHTML>
</alepo-datatable:datatable>