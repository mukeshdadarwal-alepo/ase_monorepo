<jsp:directive.page isELIgnored="false" />
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.page import="org.apache.commons.lang.StringUtils" />
<jsp:directive.include file="../init.jsp" />

<%
	actionURL.setParameter("struts_action", "/ase/transferredinvoices_action");

	boolean isFrom360 = GetterUtil.getBoolean(request.getParameter("from360"), false);
	String userId = "";
	if(isFrom360)
	{
		userId = (String) request.getParameter("userId");
	}
%>

<script type="text/javascript">

jQuery(document).ready(function()
{
	<%if(StringUtils.isNotEmpty(userId))
	{%>
		setDefaultDataFor360();
	<%}%>
});
   
$('.reset-button').click(function()
{
	<%if(StringUtils.isNotEmpty(userId))
	{%>
		setDefaultDataFor360();
	<%}%>
});
   
function setDefaultDataFor360()
{
	$('[name=table.Users.USERID]').val('<%=userId%>'); 
	$('[name=table.Users.USERID]').attr('readonly', 'readonly');
		
	$('#USERS_USERID').attr('disabled', 'disabled');
}
		
function pushfunction(searchFormId,aoData)
{
	var userId="<%=userId%>";
	if(userId != '')
	{
		aoData.push({ 'name':'appFilter','value':'table.users.userid:'+userId});
	}
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableManualBilling" 
		datatableColumns="
         table.ManualBilling.Info2,
         table.ManualBilling.Info1,
         table.Users.USERID,
         [d]table.ManualBilling.CreateDate,
         table.ManualBilling.Charge
        " 
		searchColumns="
				table.ManualBilling.Info1,
				table.Users.USERID,
        [d]table.ManualBilling.CreateDate
        "
        beforecallbackfunction="pushfunction"
        queryId="transferredinvoices.list" 
    entityClass="" 
    hidddenColumnsIndex=""
		deleteVisible="false" 
		addVisible="false"
		languageKeyPrefix="TRANSFERREDINVOICES"
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		aaSorting="[[ 3, \'desc\' ]]"
    dataColumnToAddDefaultDateSerach="table.ManualBilling.CreateDate">  
  
</alepo-datatable:datatable> 