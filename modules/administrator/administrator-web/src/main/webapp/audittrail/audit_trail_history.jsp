<%@page import="com.alepo.se.administrator.portlet.helper.audit.*"%>
<%@ include file="../init.jsp" %>
<%
List<AuditTrailHistoryVO> items = new ArrayList<AuditTrailHistoryVO>();
if( request.getAttribute("auditTrailHisotryList") != null ) {
	items = (List<AuditTrailHistoryVO>) request.getAttribute("auditTrailHisotryList");
}

String recordId ="";
String tableName = "";

if(request.getAttribute("recordId")!= null){
	recordId = (String) request.getAttribute("recordId");
}

if(request.getAttribute("tableName")!= null){
	tableName = (String) request.getAttribute("tableName");
}
Long actionLogIndex = 0L;
if(request.getAttribute("actionLogIndex")!= null){
    actionLogIndex = (Long) request.getAttribute("actionLogIndex");
}
if(request.getParameter("actionLogIndex")!= null){
    actionLogIndex = Long.parseLong( request.getParameter("actionLogIndex"));
}
actionURL.setParameter("mvcPath", "/audittrail/audit_trail_compare.jsp");
actionURL.setParameter("recordId", recordId);
actionURL.setParameter("actionLogIndex", String.valueOf( actionLogIndex ));
actionURL.setParameter("CMD", "compareRevision");

PortletURL renderBackURL = renderResponse.createRenderURL();
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		//TODO : TableToolsInit
		//TableToolsInit.sSwfPath = swfPath;
		//TableToolsInit.oFeatures.bCopy = false;
		//TableToolsInit.oFeatures.bXls =  false;
		//TableToolsInit.oFeatures.bPrint = false;
		oTableAuditTrail = jQuery('#alepo-audittrail-table').dataTable({
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]]
		});
	});
	function checkCheckbox()
	{
		if($("[name=deleteItem]:checked").length <= 2)
		{
			return true;
		}
		else
		{
			alert("Only two entries can be compared at a time!");
			return false;
		}
	}
</script>
<div class="container-fluid container-fluid-max-xl">
<form id="fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<fieldset>
		<legend><big><liferay-ui:message key="AUDIT_TRAIL_HISOTRY"/> </big></legend>
		<table class="taglib-search-iterator" width="90%">
			<tr>
				<td width="10%"><label><liferay-ui:message key="AUDIT_TRAIL_RECORD_ID"/></label></td>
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
		<input type="button" class="cancel-button"
			value="<liferay-ui:message key='CANCEL'/>"
			onClick="location.href='<%=renderBackURL.toString()%>'">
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
					String checkBox2 = "<input type='checkbox' name='deleteItem' value='" + auditTrailHistoryVO.getAuditLogIndex() + "' onClick='return checkCheckbox();' />";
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
</div>