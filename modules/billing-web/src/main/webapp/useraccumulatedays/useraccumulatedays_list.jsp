<jsp:directive.include file="../init.jsp" />

<%
String userId = "";
String bankName="";
if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")){
    userId = request.getParameter("userId");}

if (request.getParameter("bankName") != null && !request.getParameter("bankName").equals("")){
    bankName = request.getParameter("bankName");}

String pName = "customerview_WAR_subscribermanagement";
Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/360view");
PortletURL pUsersURL = PortletURLFactoryUtil.create(request, "customerview_WAR_subscribermanagement", layout1.getPlid(), PortletRequest.RENDER_PHASE);
pUsersURL.setWindowState(WindowState.NORMAL);
pUsersURL.setParameter("mvcPath", "/bankcrdbview/bankcrdbview_view.jsp");
pUsersURL.setParameter("CMD", "view");
String currentTime = String.valueOf(System.currentTimeMillis());
    
%>

<script type="text/javascript">
	function renderURL(userId, userIndex) 
	{ 
	var url = '<%=pUsersURL%>' + '&userIndex=' + userIndex + '&_' + '<%=pName%>' + '_recId=' + userIndex + '&userId=' + userId + '&refreshTime=<%=currentTime%>';
	return '<a href="' + url + '">' + userId + '</a>'
	}
	
	function renderType(type) {
	if (type == 1)
	    return "credit";
	else
	    return "debit";
	}
	
	function renderMinute(Seconds) {
	return Seconds / 60;
	}
	
	function pushfunction(formId, data)
	{
		var userId="<%=userId%>";
		var bankName="<%=bankName%>";
		if(userId != '' && bankName != ''){
			data['appFilter']="table.USERS.USERID:"+ userId + ",table.USERACCUMULATEDAYS.BANKNAME:" + bankName;
		}
	}
	jQuery(document).ready(function() {
		//<!--TODO:REPLACE-START-->
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.USERS.USERID]').val('<%=userId%>');
			$('[name=table.USERS.USERID]').attr('readonly', 'readonly');				
		<%}%>		
		//<!--TODO:REPLACE-END-->
	});
</script>

<alepo-datatable:datatable tableIdentifier="oTableUserAccumulate" 
datatableColumns="
		table.USERACCUMULATEDAYS.ACCUMULATEDAYSINDEX,
		table.Users.USERID,
		[d]table.USERACCUMULATEDAYS.ADJUSTEDONDATE,
		table.USERACCUMULATEDAYS.TRANSACTIONTYPE,
		table.USERACCUMULATEDAYS.BANKNAME,
		table.SYSTEMCONFIGURATIONS.CONFIGVALUE,
		table.USERACCUMULATEDAYS.DAYS,
		table.USERACCUMULATEDAYS.MONTHS,
		table.USERACCUMULATEDAYS.MINUTES,
		table.USERACCUMULATEDAYS.ADMINUSER,
		table.USERDETAILS.FIRSTNAME,
		table.USERDETAILS.LASTNAME,
		table.Users.USERINDEX" 
	searchColumns="
		table.USERS.USERID=userId,
		table.USERACCUMULATEDAYS.TRANSACTIONTYPE,
		[d]table.USERACCUMULATEDAYS.ADJUSTEDONDATE,
		table.USERACCUMULATEDAYS.BANKNAME=bankName" 
	queryId="USERACCUMULATE.LIST" 
	languageKeyPrefix="USERACCUMULATEDAYS" 
	entityClass="<%= UserAccumulateDays.class.getName()  %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,5,6,7,9,10,11,12" 
	addVisible="false" 
	defaultDate="1"
	sortedColumnIndex="1"
    aaSorting="[[1,'asc']]"
	beforecallbackfunction="pushfunction" 
	dataColumnToAddDefaultDateSerach="table.USERACCUMULATEDAYS.ADJUSTEDONDATE">

    <searchColumnCriterias columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
    </searchColumnCriterias>
    
    <searchColumnValues columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
        =All,1=Credit,2=Debit
    </searchColumnValues>

    <fnrender columnIndex="1">
        return renderURL(row['USERID'],row['MINUTES']) ;
    </fnrender>

    <fnrender columnIndex="2">
        return toDateTimeFormat(row['ADJUSTEDONDATE']);
    </fnrender>

    <fnrender columnIndex="3">
        return renderType(row['TRANSACTIONTYPE']) ;
    </fnrender>

</alepo-datatable:datatable>