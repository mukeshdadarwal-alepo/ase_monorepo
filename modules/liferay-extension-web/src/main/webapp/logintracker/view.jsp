<jsp:directive.include file="../init.jsp" />
<%
	Map<String, String> LoginEventMap = new LinkedHashMap<String, String>();
	LoginEventMap.put("1","Login");
	LoginEventMap.put("2","Logout");
	LoginEventMap.put("4","FailedLogin[Password Incorrect]");
	LoginEventMap.put("5","FailedLogin[Max Concurrent User Session Exceeded]");
%>

<script type="text/javascript">
	var oTableLoginTrackers;
	function getLoginEvent(event)
	{
		
		<% for (String c : LoginEventMap.keySet()){%>
			if(event=='<%=c%>')
			{
				return '<%=LoginEventMap.get(c)%>';
			}
		<%}%>
	}
	function fnFormatLoginTrackersDetails(aData )
	{
		var sOut = '';
		sOut += '<table class="taglib-search-iterator" width="90%">';
		sOut += '<tr>';			
		sOut += '<td width="5%" ><label><liferay-ui:message key="FIRST_NAME" /></label></td><td >' + aData['FIRSTNAME'] + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';			
		sOut += '<td width="5%" ><label><liferay-ui:message key="LAST_NAME" /></label></td><td >' + aData['LASTNAME'] + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="CUSTOMER_DETAILS_COMMENTS" /></label></td><td >' + aData['COMMENTS'] + '</td>';
		sOut += '</tr>';				
		sOut += '</table>';
		return sOut;
	}
	

	$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#oTableLoginTrackers-table tbody').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableLoginTrackers.row(tr);
			var icon = $(this).find('i');
			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				icon.removeClass('fa-angle-up').addClass('fa-angle-down');
				tr.removeClass('shown');
			} else {
				// Open this row
				row.child(fnFormatLoginTrackersDetails(row.data())).show();
				icon.removeClass('fa-angle-down').addClass('fa-angle-up');
				tr.addClass('shown');
			}
		});
	});
</script>
<div class="container-fluid">
<alepo-datatable:datatable tableIdentifier="oTableLoginTrackers"
	datatableColumns="
		table.LOGINTRACKER.LOGINTRACKERINDEX,
		table.LOGINTRACKER.USERID,
		table.LOGINTRACKER.HOST,
		table.LOGINTRACKER.STATUS,
		[d]table.LOGINTRACKER.EVENTDATE,
		table.LOGINTRACKER.COMMENTS,
		table.B.FIRSTNAME,
		table.B.LASTNAME,
		null"
	queryId="LOGINTRACKER.LIST"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	languageKeyPrefix="LOGINTRACKER"
	addVisible="false"
	entityClass="<%= LoginTracker.class.getName() %>"
	searchColumns="table.LOGINTRACKER.USERID,
					table.LOGINTRACKER.HOST,
					table.LOGINTRACKER.STATUS,
					[d]table.LOGINTRACKER.EVENTDATE"
	hiddenColumnsIndex="0,5,6,7"
	defaultDate="0" dataColumnToAddDefaultDateSearch="table.LOGINTRACKER.EVENTDATE"
	aaSorting="[[ 4, 'desc' ]]"
	sortedColumnIndex="0,1,2,3,4">
	<searchColumnCriterias columnName="table.LOGINTRACKER.STATUS">
		eq=Is,ne=Is Not
	</searchColumnCriterias>
	<searchColumnValues columnName="table.LOGINTRACKER.STATUS">
            =All,1=Login,2=Logout,4=FailedLogin[Password Incorrect],5=FailedLogin[Max Concurrent User Sesscion Exceeded]
	</searchColumnValues>
	<searchColumnCriterias columnName="table.LOGINTRACKER.HOST">
            [hidden]eq=Equals
    </searchColumnCriterias>
	<fnrender columnIndex="3">
		return getLoginEvent(row['STATUS']) ;
	</fnrender>
	
</alepo-datatable:datatable>
</div>
<style>

#LOGINTRACKER_USERID,#LOGINTRACKER_STATUS,#LOGINTRACKER_HOST{
	max-width: 80px;
    min-width: 80px;
    width: 80px;
}
</style>
