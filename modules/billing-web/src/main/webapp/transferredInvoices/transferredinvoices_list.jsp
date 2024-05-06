<jsp:directive.include file="../init.jsp" />

<%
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
	$("[name='table.users.userId']").val('<%=userId%>'); 
	$("[name='table.users.userId']").prop('readonly', 'true');
		
	$('#USERS_USERID').prop('disabled', 'true');
}
		
function pushfunction(formId, data)
{
	var userId="<%=userId%>";
	if(userId != '')
	{
		data['appFilter']="table.users.userid:" + userId;
	}
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableManualBilling" 
		datatableColumns="
         table.ManualBilling.Info2,
         table.ManualBilling.Info1,
         table.users.userId,
         [d]table.ManualBilling.CreateDate,
         table.ManualBilling.Charge" 
		searchColumns="
		table.ManualBilling.Info1,
		table.users.userId,
        [d]table.ManualBilling.CreateDate"
        beforecallbackfunction="pushfunction"
        queryId="transferredinvoices.list" 
		entityClass=""
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>" 
		deleteVisible="false" 
		addVisible="false"
		languageKeyPrefix="TRANSFERREDINVOICES"
		showUpdateLink="false" 
		aaSorting="[[ 3, 'desc' ]]"
    	dataColumnToAddDefaultDateSearch="table.ManualBilling.CreateDate">  
  
</alepo-datatable:datatable> 