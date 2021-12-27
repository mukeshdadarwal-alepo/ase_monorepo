<%@page import="com.alepo.action.audit.helper.AuditTrailVO"%>
<%@page import="com.alepo.action.audit.helper.AuditTrailHistoryVO"%>
<%@ include file="../init.jsp" %>

<%

System.out.println("I am in Audit Trail History List Page");

List<AuditTrailHistoryVO> items = new ArrayList<AuditTrailHistoryVO>();
if( session.getAttribute("auditTrailHisotryList") != null ) {
	items = (List<AuditTrailHistoryVO>) session.getAttribute("auditTrailHisotryList");

}

String recordId ="";
String tableName = "";
if(session.getAttribute("recordId")!= null){
	recordId = (String) session.getAttribute("recordId");
}

if(session.getAttribute("tableName")!= null){
	tableName = (String) session.getAttribute("tableName");
}

actionURL.setParameter("struts_action", "/ase/auditTrail_action");
actionURL.setParameter("CMD", "compareRevision");

PortletURL renderURL2 = renderResponse.createRenderURL();
renderURL2.setParameter("struts_action", "/ase/auditTrail_action");

%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableAuditTrail = jQuery('#alepo-audittrail-table').dataTable({
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]]
		});
	});
	function checkCheckbox()
	{
		if($("[name=<portlet:namespace/>deleteItem]:checked").size() == 2)
		{
			return true;
		}
		else
		{
			alert("Please select two entries to compare");
			return false;
		}
	}
</script>
<form id="fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<fieldset>
		<legend><big><liferay-ui:message key="AUDIT_TRAIL_HISOTRY"/> </big></legend>
		<table class="taglib-search-iterator" width="90%">
			<tr>
				<td width="1%"><label><liferay-ui:message key="AUDIT_TRAIL_RECORD_ID"/></label></td>
				<td><%=recordId %></td>
				<td></td>
			</tr>
			<tr>
				<td ><label><liferay-ui:message key="TABLE_NAME"/></label></td>
				<td ><%=tableName %></td>
			</tr>
		</table>
		<br/><hr/><br/>
		<input class="save-button" type="submit" value="<liferay-ui:message key='COMPARE_SELECTED_REVISIONS'/>" onclick="return checkCheckbox();">
		<br/><br/>
		<table id="alepo-audittrail-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="ACTION"/></th>
				<th><liferay-ui:message key="USER_ID"/></th>
				<th><liferay-ui:message key="TIME"/></th>
				<th><liferay-ui:message key="IP_ADDRESS"/></th>
				<th><liferay-ui:message key="REVISION_SELECTED"/></th>
			</tr>
		</thead>
		<tbody>
			<%
				String auditIndex = "";
				for(Iterator itr = items.iterator(); itr.hasNext();)
				{
					AuditTrailHistoryVO auditTrailHistoryVO = (AuditTrailHistoryVO) itr.next();
					String checkBox2 = "<input type='checkbox' name='" + plns + "deleteItem' value='" + auditTrailHistoryVO.getAuditLogIndex() + "' onClick='" + plns + "checkAllRev(this);' />";
					auditIndex = auditTrailHistoryVO.getAuditLogIndex();
			 %>
			<tr>
				<td><%=auditTrailHistoryVO.getAction() %></td>
				<td><%=auditTrailHistoryVO.getUserId() %></td>
				<td><%=auditTrailHistoryVO.getAuditLogTime() %></td>
				<td><%=auditTrailHistoryVO.getIpAddress() %></td>
				<td><%= checkBox2 %></td>
			</tr>
			<%
				}
			 %>
		</tbody>
	</table>
</fieldset>
</form>




