<%@ include file="../init.jsp"%>
<jsp:include page="/js/banktypes.js.jsp"></jsp:include>

<script type="text/javascript">

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableParentSessions-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableParentSessions.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			var sessionId = row.data()['sessionId'];
			sessionId.replace(/-COL-/g,";").replace(/-FCOL-/g,":").replace(/-PIPE-/g,"|").replace(/-DOT-/g,".");
			row.child(getTable(sessionId)).show();
			tr.addClass('shown');
			
			//render inner table
			oTableChildSessions = jQuery('#alepo-sessions-table-'+sessionId+'').DataTable({
		        'processing': true,
		        'serverSide': true,
		        'pagingType': 'simple',
		        'dom': '<"alptabletop">r<"alptablewrapper"t><"alptablebottom">',
		        'autoWidth': false,
		        'order': [
		            [0, "asc"]
		        ],
		        'sTaglibTable': 'true',
		        'ajax': {
		        	'url': '<%=resourceURL.toString() %>',
		            'type': 'POST',
		            'data': function(data, callback) {
		                data['processorType'] = '<%=DataTableAjaxProcessor.class.getName()%>';
		                data['queryId'] = 'childsessions.list';
		                data['appFilter']="table.sessions.parentsessionid:"+ sessionId; 
		                return data;
		            }
		        },
		        'columns': [{
		            'data': 'sessionId',
		            'name': 'table.sessions.sessionId',
		            'title': 'SESSIONID',
		            'orderable': false
		        }, {
		            'data': 'originHost',
		            'name': 'table.sessions.originHost',
		            'title': 'ORIGINHOST',
		            'orderable': false
		        }, {
		            'data': 'originHost',
		            'name': 'table.sessions.destinationHost',
		            'title': 'DESTINATIONHOST',
		            'orderable': false
		        }, {
		            'data': 'originRealm',
		            'name': 'table.sessions.originRealm',
		            'title': 'ORIGINREALM',
		            'orderable': false
		        }, {
		            'data': 'framedIpAddress',
		            'name': '[ip]table.sessions.framedIpAddress',
		            'title': 'FRAMEDIPADDRESS',
		            'orderable': false
		        }, {
		            'data': 'startDateTime',
		            'name': '[d]table.sessions.startDateTime',
		            'title': 'STARTDATETIME',
					'render': function(data, type, row) {
		                return toDateTimeFormat(row['startDateTime']);
		            },
		            'orderable': false
		        }, {
		            'data': 'lastUpdateTime',
		            'name': '[d]table.sessions.lastUpdateTime',
		            'title': 'LASTUPDATETIME',
					'render': function(data, type, row) {
		                return toDateTimeFormat(row['lastUpdateTime']);
		            },
		            'orderable': false
		        }, {
		            'data': 'policyName',
		            'name': 'table.sessions.policyName',
		            'title': 'POLICYNAME',
		            'orderable': false
		        }, {
		            'data': 'SUBSCRIBERID',
		            'name': 'table.subscriptions.SUBSCRIBERID',
		            'title': 'SUBSCRIBERID',
		            'orderable': false
		        }, {
		            'data': 'destinationRealm',
		            'name': 'table.sessions.destinationRealm',
		            'title': 'DESTINATIONREALM',
		            'orderable': false
		        }, {
		            'data': 'connectFee',
		            'name': 'table.sessions.connectFee',
		            'title': 'CONNECTFEE',
		            'orderable': false
		        }, {
		            'data': 'LASTQUOTAALLOCATED',
		            'name': 'table.sessions.LASTQUOTAALLOCATED',
		            'title': 'LASTQUOTAALLOCATED',
		            'orderable': false,
		            'visible': false
		        }, {
		            'data': 'QUOTAALLOCATED',
		            'name': 'table.sessions.QUOTAALLOCATED',
		            'title': 'QUOTAALLOCATED',
		            'orderable': false,
		            'visible': false
		        }, {
		            'data': 'LASTQUOTAALLOCATEDFROMBANKS',
		            'name': 'table.sessions.LASTQUOTAALLOCATEDFROMBANKS',
		            'title': 'LASTQUOTAALLOCATEDFROMBANKS',
					'render': function(data, type, row) {
		                return showBanksDeducted(row['LASTQUOTAALLOCATEDFROMBANKS']);
		            },
		            'orderable': false
		        }, {
		            'data': 'BANKDEDUCTED',
		            'name': 'table.sessions.BANKDEDUCTED',
		            'title': 'BANKDEDUCTED',
					'render': function(data, type, row) {
		                return showBanksDeducted(row['BANKDEDUCTED']);
		            },
		            'orderable': false
		        }, {
		            'data': 'sharedbankdeducted',
		            'name': 'table.sessions.sharedbankdeducted',
		            'title': 'SHARED_BANK_DECUCTED',
					'render': function(data, type, row) {
		                return showBanksDeducted(row['sharedbankdeducted']);
		            },
		            'orderable': false
		        }, {
		            'data': 'SESSIONSTATUS',
		            'name': 'table.sessions.SESSIONSTATUS',
		            'title': 'SESSIONSTATUS',
		            'orderable': false
		        }],
		    });
			
		}
	});
	
});

	function getTable(parentsessionid)
	{	
		//var sessionid = "'" + decodeURIComponent(parentsessionid) + "'";		
	  	var str ="";
	  	str = str+"<table id='alepo-sessions-table-"+parentsessionid+"' class='display' >";
	  	str = str+"<thead>";
	  	str = str+"<tr class='portlet-section-header results-header'>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SESSIONID' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='ORIGINHOST' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='DESTINATIONHOST' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='ORIGINREALM' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='FRAMEDIPADDRESS' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='STARTDATETIME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LASTUPDATETIME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='POLICYNAME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SUBSCRIBERID' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='DESTINATIONREALM' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='CONNECTFEE' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LASTQUOTAALLOCATED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='QUOTAALLOCATED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LASTQUOTAALLOCATEDFROMBANKS' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='BANKDEDUCTED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SHARED_BANK_DECUCTED' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='SESSIONSTATUS' />";
		str = str+"</th>";
		str = str+"</tr>";
		str = str+"</thead>";
		str = str+"<tbody>";
		str = str+"<tr class='odd'>";
		str = str+"<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
		str = str+"</tr>";
		str = str+"</tbody>";
		str = str+"</table>";
		return str;
	}
	
</script>
	

<alepo-datatable:datatable tableIdentifier="oTableParentSessions"	
	datatableColumns="
		checkbox,
		table.sessions.sessionId,
		table.sessions.parentsessionid,
		table.users.userId,
		table.sessions.originHost,
		table.sessions.destinationHost,
		table.sessions.originRealm,
		[ip]table.sessions.framedIpAddress,
		[d]table.sessions.startDateTime,
		[d]table.sessions.lastUpdateTime,
		table.sessions.policyName,
		table.sessions.destinationRealm,
		table.sessions.connectFee,
		table.sessions.LASTQUOTAALLOCATED,
		table.sessions.QUOTAALLOCATED,
		table.sessions.LASTQUOTAALLOCATEDFROMBANKS,
		table.sessions.BANKDEDUCTED,
		table.sessions.sharedbankdeducted,
		table.sessions.SESSIONSTATUS,
		table.sessions.CUSTOMFIELD2,
		table.sessions.CUSTOMFIELD1,
		null"
	searchColumns="
		table.users.userId,
		table.sessions.sessionId,
		table.sessions.originHost,
		table.sessions.destinationHost,
		table.sessions.originRealm,
		table.sessions.destinationRealm,
		[ip]table.sessions.framedIpAddress,
		[d]table.sessions.startDateTime,
		[d]table.sessions.lastUpdateTime"
	queryId="parentsessions.list" 	
	languageKeyPrefix="SESSIONS"
	entityClass="<%=Sessions.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	usePostMethod="true"
	deleteCMD="deleteOnlineSession"
	hidddenColumnsIndex="2,12,13,14,15.16,17,19,20" 
	sortedColumnIndex="4,8,9"
	deleteKeyColumnIndex="1"
	defaultDate="0"
	dataColumnToAddDefaultDateSearch="table.sessions.startDateTime"
	aaSorting="[[ 1, 'desc' ]]"
	addVisible="false"
	deleteVisible="true" showUpdateLink="false">	
	
	<searchColumnCriterias columnName="table.users.userId">
        eq=Is
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.sessions.sessionId">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.sessions.originHost">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.sessions.destinationHost">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.sessions.destinationRealm">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.sessions.originRealm">
        eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.sessions.framedIpAddress">
        eq=Is
	</searchColumnCriterias>
	
	
	<fnrender columnIndex="8"> 
		return toDateTimeFormat(row['startDateTime']);
	</fnrender>
	
	<fnrender columnIndex="9"> 
		return toDateTimeFormat(row['lastUpdateTime']);
	</fnrender>
	
</alepo-datatable:datatable>