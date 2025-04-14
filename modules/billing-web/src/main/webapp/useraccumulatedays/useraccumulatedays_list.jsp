<%@ include file="../init.jsp" %>

<%
String userId = "";
String bankName="";
if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")){
    userId = request.getParameter("userId");}

if (request.getParameter("bankName") != null && !request.getParameter("bankName").equals("")){
    bankName = request.getParameter("bankName");}

long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
String pName = "customerview_WAR_subscribermanagement";
PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
pUsersURL.setWindowState(WindowState.NORMAL);
pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
pUsersURL.setParameter("CMD", "view");
String currentTime = String.valueOf(System.currentTimeMillis());    
%>

<script type="text/javascript" src="<%=ctxPath%>/js/base64Utils.js?t=<%=currentTime%>">
</script>
<script type="text/javascript">
	function renderURL(userId, userIndex) 
	{ 
		var encodedUserIndex = base64EncodeUTF8(userIndex);
		var encodedUserId = base64EncodeUTF8(userId);
		var url = '<%=pUsersURL%>' +
					'&userIndex=' +  encodedUserIndex +
					'&_' + '<%=pName%>' +
					'_recId=' + encodedUserIndex +
					'&userId=' + encodedUserId +
					'&refreshTime=<%=currentTime%>';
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
		<%if(StringUtils.isNotEmpty(userId)){%>
			$("[name='table.users.userId']").val('<%=userId%>'); 
			$("[for='table.users.userId']").parent().css("display", "none");
			$('#USERS_USERID').prop('disabled', 'true');
		<%}%>		
	});
</script>

<alepo-datatable:datatable tableIdentifier="oTableUserAccumulate" 
datatableColumns="
		table.USERACCUMULATEDAYS.ACCUMULATEDAYSINDEX,
		table.users.userId,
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
		table.USERS.USERINDEX" 
	searchColumns="
		table.users.userId,
		table.USERACCUMULATEDAYS.TRANSACTIONTYPE,
		[d]table.USERACCUMULATEDAYS.ADJUSTEDONDATE,
		table.USERACCUMULATEDAYS.BANKNAME=bankName" 
	queryId="USERACCUMULATE.LIST" 
	languageKeyPrefix="USERACCUMULATEDAYS" 
	entityClass="<%= UserAccumulateDays.class.getName()  %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="0,5,6,7,9,10,11,12" 
	addVisible="false" 
	defaultDate="1"
	sortedColumnIndex="1"
    aaSorting="[[1,'asc']]"
	beforecallbackfunction="pushfunction" 
	dataColumnToAddDefaultDateSearch="table.USERACCUMULATEDAYS.ADJUSTEDONDATE">

    <searchColumnCriterias columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
    </searchColumnCriterias>
    
    <searchColumnValues columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
        =All,1=Credit,2=Debit
    </searchColumnValues>

    <fnrender columnIndex="1">
        return renderURL(row['userId'],row['USERINDEX']) ;
    </fnrender>

    <fnrender columnIndex="2">
        return toDateTimeFormat(row['ADJUSTEDONDATE']);
    </fnrender>

    <fnrender columnIndex="3">
        return renderType(row['TRANSACTIONTYPE']) ;
    </fnrender>

</alepo-datatable:datatable>