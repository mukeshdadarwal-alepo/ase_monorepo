<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>

<%
ResourceURL standardReplyURL = renderResponse.createResourceURL();
standardReplyURL.setParameter("BLOCK_MODE", "true");
long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "ttstandardreply_WAR_troubleticket5231");
PortletURL addReplay = new PortletURLImpl(request, "ttstandardreply_WAR_troubleticket5231", plidVal1, PortletRequest.RENDER_PHASE);

String strutsPath = "/ase/ttstandardreply_action";
addReplay.setParameter("struts_action", strutsPath);
addReplay.setParameter("CMD", "form");
addReplay.setWindowState(LiferayWindowState.POP_UP);
%>	

<script>
		function onSuccessExecute(data){
			oTableKB.fnDraw(false);
		}

		function returnRenderURL(dataValue, displayVal)
		{
			var url = Liferay.PortletURL.createRenderURL();
			url.setWindowState('exclusive');
			url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "ttstandardreply_WAR_troubleticket5231")%>');
			url.setPortletId('ttstandardreply_WAR_troubleticket5231');
			url.setParameter("CMD","edit");
			
			url.setParameter("recId",dataValue);
			return '<a href="javascript:modalPopup(\'Update Reply\',\'' + url + '\');">' + displayVal + '</a>';
		}
</script>

<alepo-datatable:datatable tableIdentifier="oTableKB"
	datatableColumns="table.STANDARDREPLY.ttStandardReplyIndex,
		table.STANDARDREPLY.title,
		table.STANDARDREPLY.status,
		table.STANDARDREPLY.visibility,
		table.STANDARDREPLY.REPLYTEXT,
		table.DEPARTMENT.NAME,
		checkbox"
	queryId="TTSTANDARDREPLY.REPLYLISTQUERY"	
	searchColumns="table.STANDARDREPLY.REPLYTEXT,
		table.STANDARDREPLY.status,
		table.STANDARDREPLY.title,
		table.DEPARTMENT.NAME,
		table.STANDARDREPLY.visibility"
	languageKeyPrefix="TROUBLETICKET_STANDARDREPLY"
	entityClass="<%=TTStandardReply.class.getName() %>"
	sAjaxSource="<%=standardReplyURL.toString() %>"
	deleteCMD="deleteReply"
	addVisible="false" 
	hidddenColumnsIndex="0">
 	<fnrender columnIndex="1"> 
		return returnRenderURL(oObj.aData[0], oObj.aData[1]);
	</fnrender>
	<fnrender columnIndex="2"> 
		if(oObj.aData[2] ==1){
			return "Active";
		}else{
			return "Inactive";
		}
	</fnrender>
	
	<fnrender columnIndex="3"> 
		if(oObj.aData[3] ==1){
			return "Internal comments";
		}else if(oObj.aData[3] ==2){
			return "External comments";
		}else {
		return "Both";
		}
	</fnrender>
	
	<fnrender columnIndex="4"> 
	   return '<div style="word-wrap: break-word; width: 200px" >'+oObj.aData[4]+'</div>';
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
	<rowGroupingJS>
			rowGrouping({
			iGroupingColumnIndex: 5,
			bExpandableGrouping:true,
			sEmptyGroupLabel:'N/A',
		});
	</rowGroupingJS>
	<actionHTML> 
		<input id="add-button"  class="add-button" type="Button" value="<liferay-ui:message key="ADD"/>" onClick="popup('Add Reply','<%=addReplay.toString()%>');" />
	</actionHTML>
</alepo-datatable:datatable>