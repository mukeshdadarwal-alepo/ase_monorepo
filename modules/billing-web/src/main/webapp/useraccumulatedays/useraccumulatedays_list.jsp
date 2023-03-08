<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import= "com.liferay.portal.kernel.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import= "com.alepo.se.crm.billing.model.UserAccumulateDays"/>
<%@page import="org.apache.commons.lang.StringUtils"%>

<alepo-core:help name="validityAdjustment-guide"/>

<%
long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement5231");
String userId = "";
String bankName="";
if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")){
    userId = request.getParameter("userId");}

if (request.getParameter("bankName") != null && !request.getParameter("bankName").equals("")){
    bankName = request.getParameter("bankName");}

    
%>



<script type="text/javascript">
	function renderURL(userId, userIndex) 
	{ 
	       <%
	        String pName = "customerview_WAR_subscribermanagement5231";
            PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
            pUsersURL.setWindowState(WindowState.NORMAL);
            pUsersURL.setParameter("struts_action", "/ase/customerview_action");
            pUsersURL.setParameter("CMD", "view");
            String currentTime = String.valueOf(System.currentTimeMillis());
           %>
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
	
	function renderDate(Date) {
	return Date;
	}
	
	function pushfunction(searchFormId,aoData)
	{
		var userId="<%=userId%>";
		var bankName="<%=bankName%>";
		if(userId != '' && bankName != ''){
			aoData.push({ 'name':'appFilter','value':'table.USERS.USERID:'+userId + ',table.USERACCUMULATEDAYS.BANKNAME:'+bankName});
			
		}
	}
	function excludeReset()
	{
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.USERS.USERID]').val('<%=userId%>');    
			oTableUserAccumulate.fnDraw(true);
		<%}%>
	}
	jQuery(document).ready(function() {
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.USERS.USERID]').val('<%=userId%>');
			$('[name=table.USERS.USERID]').attr('readonly', 'readonly');				
		<%}%>		
	});
</script>

<alepo-datatable:datatable tableIdentifier="oTableUserAccumulate" datatableColumns="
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
	hidddenColumnsIndex="0,5,6,7,9,10,11,12" 
	addVisible="false" 
	defaultDate="1"
	beforecallbackfunction="pushfunction" 
	dataColumnToAddDefaultDateSerach="table.USERACCUMULATEDAYS.ADJUSTEDONDATE">

    <searchColumnCriterias columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
    </searchColumnCriterias>
    
    <searchColumnValues columnName="table.USERACCUMULATEDAYS.TRANSACTIONTYPE">
        =All,1=Credit,2=Debit
    </searchColumnValues>

    <fnrender columnIndex="1">
        return renderURL(oObj.aData[1],oObj.aData[12]) ;
    </fnrender>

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



<style type="text/css">
	select[name="table.USERACCUMULATEDAYS.TRANSACTIONTYPE"] {
		max-width:245px;
		min-width:223px;
		width:222px;
	}
	
	
	select {	
		width:60px;
	}
	

</style>