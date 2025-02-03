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
		oTableAuditTrail = jQuery('#alepo-audittrail-table').DataTable({
			"sPaginationType": "numbers",
			"sDom": '<"alptabletop"l>rtip<"alptablebottom">',
			"autoWidth": false,
			"order": [[ 1, "asc" ]],
			"columns": [
				{ "width": "20%" },
				{ "width": "20%" },
				{ "width": "20%" },
				{ "width": "20%" },
				{ "width": "25%" }
			],
			"drawCallback": function() {
				jQuery(".dataTables_paginate.paging_numbers").addClass("btn-group btn-group-toggle");
				jQuery(".paginate_button").removeClass("paginate_button");
				jQuery(".current").addClass("btn btn-sm btn-primary");
			}
		});

		jQuery(".dataTables_paginate.paging_numbers").addClass("btn-group btn-group-toggle");
		jQuery(".paginate_button").removeClass("paginate_button");
		jQuery(".current").addClass("btn btn-sm btn-primary");
	});
	function checkCheckbox()
	{
		if($("[name=deleteItem]:checked").length == 2)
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

<div class="card">
<form id="fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="AUDIT_TRAIL_HISOTRY"/></h4>
  	<div class="alepo-card-body">
    	<div class="row px-4">
			<div class="col-md-2 pb-2">
					<label><liferay-ui:message key="AUDIT_TRAIL_RECORD_ID"/></label>
			</div>
			<div class="col-md-2 pb-2">
					<%=recordId %>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-2 pb-2">
					<label><liferay-ui:message key="TABLE_NAME"/></label>
			</div>
			<div class="col-md-2 pb-2">
					<%=tableName %>
			</div>
		</div>
		<br/>
		<div class="actions alepo-card-footer mr-0 pr-0">
			<button class="save-button" type="submit" onclick="return checkCheckbox();"><i class="fa-solid fa-exchange-alt btn-icon"></i><liferay-ui:message key='COMPARE_SELECTED_REVISIONS'/>
			</button>
			<button type="button" class="cancel-button" onClick="location.href='<%=renderBackURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
			</button>
		</div>
		<br/>
		<div class="alptablewrapper">
		<table id="alepo-audittrail-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="REVISION_SELECTED"/></th>
					<th><liferay-ui:message key="ACTION"/></th>
					<th><liferay-ui:message key="USER_ID"/></th>
					<th><liferay-ui:message key="TIME"/></th>
					<th><liferay-ui:message key="IP_ADDRESS"/></th>
				</tr>
			</thead>
			<tbody>
				<%
					String auditIndex = "";
					for(Iterator itr = items.iterator(); itr.hasNext();)
					{
						AuditTrailHistoryVO auditTrailHistoryVO = (AuditTrailHistoryVO) itr.next();
						String checkBox2 = "<input type='checkbox' name='deleteItem' value='" + auditTrailHistoryVO.getAuditLogIndex() + "' onClick='checkAllRev(this);' />";
						auditIndex = auditTrailHistoryVO.getAuditLogIndex();
				%>
				<tr>
					<td><%= checkBox2 %></td>
					<td><%=auditTrailHistoryVO.getAction() %></td>
					<td><%=auditTrailHistoryVO.getUserId() %></td>
					<td><%=auditTrailHistoryVO.getAuditLogTime() %></td>
					<td><%=auditTrailHistoryVO.getIpAddress() %></td>
				</tr>
				<%
					}
				%>
			</tbody>
		</table>
		</div>
	</div>
</form>
</div>