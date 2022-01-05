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
		sOut += '<td width="5%" ><label><liferay-ui:message key="FIRST_NAME" /></label></td><td >' + aData[7] + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';			
		sOut += '<td width="5%" ><label><liferay-ui:message key="LAST_NAME" /></label></td><td >' + aData[8] + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="CUSTOMER_DETAILS_COMMENTS" /></label></td><td >' + aData[6] + '</td>';
		sOut += '</tr>';				
		sOut += '</table>';
		return sOut;
	}
	

	function loginTrackerDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/o/wintersky-theme/images/ase/plus.png";
		    oTableLoginTrackers.fnClose( nTr );
		}
		else
		{
		   /* Open this row */
		   id.src = "/o/wintersky-theme/images/ase/minus.png";
		   var aData = oTableLoginTrackers.fnGetData( nTr );
		   oTableLoginTrackers.fnOpen( nTr, fnFormatLoginTrackersDetails(aData), 'details');
		}
	}
</script>
<div class="container-fluid container-fluid-max-xl">
<alepo-datatable:datatable tableIdentifier="oTableLoginTrackers"
	datatableColumns="
		Details,
		table.LOGINTRACKER.LOGINTRACKERINDEX,
		table.LOGINTRACKER.USERID,
		table.LOGINTRACKER.HOST,
		table.LOGINTRACKER.STATUS,
		[d]table.LOGINTRACKER.EVENTDATE,
		table.LOGINTRACKER.COMMENTS,
		table.B.FIRSTNAME,
		table.B.LASTNAME"
	queryId="LOGINTRACKER.LIST"
	languageKeyPrefix="LOGINTRACKER"
	addVisible="false"
	entityClass="<%= LoginTracker.class.getName() %>"
	searchColumns="table.LOGINTRACKER.USERID,
					table.LOGINTRACKER.HOST,
					table.LOGINTRACKER.STATUS,
					[d]table.LOGINTRACKER.EVENTDATE"
	hidddenColumnsIndex="1,6,7,8"
	defaultDate="1" dataColumnToAddDefaultDateSerach="table.LOGINTRACKER.EVENTDATE"
	aaSorting="[[ 5, 'desc' ]]">
	<searchColumnCriterias columnName="table.LOGINTRACKER.STATUS">
		eq=Is,ne=Is Not
	</searchColumnCriterias>
	<searchColumnValues columnName="table.LOGINTRACKER.STATUS">
            =All,1=Login,2=Logout,4=FailedLogin[Password Incorrect],5=FailedLogin[Max Concurrent User Sesscion Exceeded]
	</searchColumnValues>
	<fnrender columnIndex="0">
		return '<img class="expand" src="/o/wintersky-theme/images/ase/plus.png" onclick="loginTrackerDetails(this)">';
	</fnrender>
	<fnrender columnIndex="4">
		return getLoginEvent(oObj.aData[4]) ;
	</fnrender>
	
</alepo-datatable:datatable>
</div>
<style>
[name="table.LOGINTRACKER.STATUS"]{
	width: 175px;
	min-width: 175px;
	max-width: 175px;
}
#LOGINTRACKER_USERID,#LOGINTRACKER_STATUS,#LOGINTRACKER_HOST{
	max-width: 80px;
    min-width: 80px;
    width: 80px;
}
input[name="table.LOGINTRACKER.USERID"]{
	max-width:165px;
	width:165px;
}
</style>
