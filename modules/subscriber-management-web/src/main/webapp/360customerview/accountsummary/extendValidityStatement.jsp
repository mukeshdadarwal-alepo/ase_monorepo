
<jsp:directive.include file="../../init.jsp" />




<%
String userId = "";
if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")){
    userId = request.getParameter("userId");}
%>



<script type="text/javascript">
	function renderType(type) {
	if (type == 1)
	    return "credit";
	else
	    return "debit";
	}
	
	function renderMinute(Seconds) {
	return Seconds / 60;
	}
	
	function renderDate(Date) {
	return Date;
	}
	
	function pushfunction(searchFormId,aoData)
	{
		var userId="<%=userId%>";
		if(userId != ''){
			aoData.push({ 'name':'appFilter','value':'table.USERS.USERID:'+userId });
			
		}
	}
</script>

         <alepo-datatable:datatable tableIdentifier="oTableUserAccumulate" datatableColumns="
		table.USERACCUMULATEDAYS.ACCUMULATEDAYSINDEX,
		table.Users.USERID,
		[d]table.USERACCUMULATEDAYS.ADJUSTEDONDATE,
		table.USERACCUMULATEDAYS.TRANSACTIONTYPE,
		table.USERACCUMULATEDAYS.SERVICEINDICES,
		table.USERACCUMULATEDAYS.SERVICEIDENTIFIER,
		table.USERACCUMULATEDAYS.DAYS,
		table.USERACCUMULATEDAYS.MONTHS,
		table.USERACCUMULATEDAYS.MINUTES,
		table.USERACCUMULATEDAYS.ADMINUSER,
		table.USERDETAILS.FIRSTNAME,
		table.USERDETAILS.LASTNAME" 
	searchColumns="
		table.USERS.USERID=userId,
		table.USERACCUMULATEDAYS.TRANSACTIONTYPE,
		[d]table.USERACCUMULATEDAYS.ADJUSTEDONDATE"

 		queryId="USERACCUMULATEWITHOUTBANK.LIST"

	languageKeyPrefix="USERACCUMULATEDAYS" 
	entityClass="<%= UserAccumulateDays.class.getName()  %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,6,7,9,10" 
	addVisible="false" 
	defaultDate="1"
	beforecallbackfunction="pushfunction" 
	dataColumnToAddDefaultDateSerach="table.USERACCUMULATEDAYS.ADJUSTEDONDATE"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">

    <searchColumnCriterias columnName="table.USERACCUMULATEDAYS.TYPE">
    </searchColumnCriterias>

    <searchColumnValues columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
        =All,1=Credit,2=Debit
    </searchColumnValues>


    <fnrender columnIndex="2">
        return toDateTimeFormat(row['ADJUSTEDONDATE']);
    </fnrender>

    <fnrender columnIndex="3">
        return renderType(row['TRANSACTIONTYPE']) ;
    </fnrender>

    <fnrender columnIndex="7">
        return renderMinute(row['DAYS']) ;
    </fnrender>

</alepo-datatable:datatable>
