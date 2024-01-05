<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../../init.jsp" />
<jsp:directive.page import= "com.alepo.product.ase.model.UserAccumulateDays"/>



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
	hidddenColumnsIndex="0,6,7,9,10" 
	addVisible="false" 
	defaultDate="1"
	beforecallbackfunction="pushfunction" 
	dataColumnToAddDefaultDateSerach="table.USERACCUMULATEDAYS.ADJUSTEDONDATE">

    <searchColumnCriterias columnName="table.USERACCUMULATEDAYS.TYPE">
    </searchColumnCriterias>

    <searchColumnValues columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
        =All,1=Credit,2=Debit
    </searchColumnValues>


    <fnrender columnIndex="2">
        return toDateTimeFormat(oObj.aData[2]);
    </fnrender>

    <fnrender columnIndex="3">
        return renderType(oObj.aData[3]) ;
    </fnrender>

    <fnrender columnIndex="7">
        return renderMinute(oObj.aData[6]) ;
    </fnrender>

</alepo-datatable:datatable>



