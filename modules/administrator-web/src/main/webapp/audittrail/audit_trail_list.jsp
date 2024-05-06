<%@ include file="../init.jsp" %>
<%
    ResourceURL auditResourceURL = renderResponse.createResourceURL();
    auditResourceURL.setParameter("BLOCK_MODE", "true");
    auditResourceURL.setParameter("queryId", "auditTrail.list");
    String appFilter = "";
    String tableName = "";
    if (request.getParameter("tableName") != null)
    {
        tableName = request.getParameter("tableName").trim();
        appFilter = "table.tableName:" + tableName;
    }
    String recordId = "";
    if (request.getParameter("recordId") != null)
    {
        recordId = request.getParameter("recordId").trim();
        appFilter = appFilter + ",table.recordId:" + recordId;
    }
    if (recordId != "" && tableName != "")
    {
        auditResourceURL.setParameter("appFilter", appFilter);
    }
  //STCUP-1381: If limit is blank then restriction will not get applied.
    String limit = " ";
    int configuredLimit  = GetterUtil.getInteger(ConfUtil.get("ActionListRecordLimit"), 0);
    if(configuredLimit  >0 ){
        limit = "table.actionLog.actionTime:"+configuredLimit ;
    }
%>
<script type="text/javascript">
function addDetailLink(id){
	<%PortletURL renderURL2 = renderResponse.createRenderURL();
			renderURL2.setParameter("mvcPath", "/audittrail/audit_trail_detail.jsp");
            renderURL2.setParameter("CMD", "details");%>
	var url = '<%=renderURL2%>' + "&" + '<%=plns%>' + "actionLogIndex=" + id;
	return url;
}

function addHistoryLink(id){
	<%PortletURL renderURL3 = renderResponse.createRenderURL();
            renderURL3.setParameter("mvcPath", "/audittrail/audit_trail_history.jsp");
            renderURL3.setParameter("CMD", "history");%>
	var url = '<%=renderURL3%>' + "&" + '<%=plns%>' + "actionLogIndex=" + id;
	return url;
}

jQuery(document).ready(function() {
	// Options displayed in comma-separated list	
	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	//var searchFileds = validateAndGetSearchData('oTableAuditTrail-search','actionTimeFromCheck','actionTimeToCheck','10');
});

</script>
	<alepo-datatable:datatable tableIdentifier="oTableAuditTrail"	
		datatableColumns="
			table.actionLog.actionLogIndex,
			[d]table.actionLog.actionTime,
			table.actionLog.userId,
			table.actionLog.operation,
			table.actionLog.tableName,
			table.actionLog.recordId,
			[ip]table.actionLog.IPAddress,
			detailActionLog,
			history"
		searchColumns="
			table.actionLog.operation,
			table.actionLog.userId,
			[d]table.actionLog.actionTime,
			table.actionLog.tableName,
			table.actionLog.recordId"
		queryId="auditTrail.list" 	
		languageKeyPrefix="AUDITTRAIL_AHDITTRAIL"
		entityClass=""
		hidddenColumnsIndex="0"
		sortedColumnIndex="0,1,2,4,5,6"
		aaSorting="[[ 1, 'desc' ]]" 
		addVisible="false" 
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false"
		defaultDate="0"
		dataColumnToAddDefaultDateSearch="table.actionLog.actionTime"
		dateRangeRestriction="<%=limit%>">
		
		<searchColumnValues columnName="table.actionLog.operation">      
			[multiselect]=All,1=Add,2=Update,3=Delete,4=Transfer
		</searchColumnValues>
		
		<fnrender columnIndex="1">
			return toDateTimeFormat(row['actionTime']);
		</fnrender>
		
		<fnrender columnIndex="3">
			
			if (row['operation'] == 1){
				return 'Add';
			}
			if (row['operation'] == 2){
				return 'Update';
			}
			if (row['operation'] == 3){
				return 'Delete';
			}
			if (row['operation'] == 4){
				return 'Transfer';
			}
 			return '';
		</fnrender>
		<fnrender columnIndex="7">
			return '<a href="' + addDetailLink(row['actionLogIndex'])+ '"> <liferay-ui:message key="AUDIT_TRAIL_DETAILS"/>  </a>';
		</fnrender>
		<fnrender columnIndex="8">
			return '<a href="' + addHistoryLink(row['actionLogIndex'])+ '"> <liferay-ui:message key="AUDIT_TRAIL_HISTORY"/></a>';
		</fnrender>
	</alepo-datatable:datatable>