<jsp:directive.include file="../../../init.jsp" />
<%
    String userIndex = (String) request.getParameter("recId");
    
	PortletURL cancelserviceEopURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    cancelserviceEopURL.setWindowState(LiferayWindowState.POP_UP);
	cancelserviceEopURL.setParameter("subscriberIndex",userIndex);
	cancelserviceEopURL.setParameter("mvcPath","/managedaddonservices/revokeCancelServiceEOP.jsp");
	cancelserviceEopURL.setParameter("CMD","revokeCancelServiceEOP");
%>
<style>
    legend
    {
     display:none;
    }
</style>
<script type="text/javascript">
     function returnMenu(row){
    	 console.log('row value:',row);
        var actionString = '';
        actionString = '<a href="javascript:void(0)" id="revoke	-'+row['ServiceName']+'" onclick="addParametersToUpdateLink(\''+row['ServiceName']+'\',\''+row['serviceOptionName']+'\',\''+row['ServiceTransactionIndex']+'\');">Revoke</a>';
        return actionString;
    }

    function addParametersToUpdateLink(serviceName,serviceOptionName,stIndex)
    {
        var url='<%=cancelserviceEopURL%>';
        url += '&serviceName=' + encodeURIComponent(serviceName);
        url += '&serviceOptionName=' + encodeURIComponent(serviceOptionName);
        url += '&serviceTransactionIndex='+ stIndex;
        popup('<liferay-ui:message key="REVOKE_CANCEL_SERVICE_EOP"/>',url,"500","400");
        return url;
    }
    
    function getUserIndex(formId, data){
    	var userIndex=<%=userIndex%>;
		data['appFilter']="table.switchproductconfigeop.UserIndex:" + userIndex;
	}

</script>
<alepo-datatable:datatable tableIdentifier="oTableCancelServiceEOP" 
    datatableColumns="
        table.services.ServiceIndex,
        table.services.ServiceName,
        table.serviceoptions.ServiceOptionIndex,
        table.serviceoptions.ServiceOptionName,
        table.switchproductconfigeop.UserIndex,
        table.switchproductconfigeop.operationType,
        table.plans.planName,
        table.switchproductconfigeop.createDate,
        table.switchproductconfigeop.effectiveDate,
        table.switchproductconfigeopdetails.serviceTransactionIndex,
        test@Action"
    languageKeyPrefix=""
    aaSorting="[[ 1, 'desc' ]]"
    queryId="EOPPENDINGCANCELSERVICES.QUERY"
    entityClass="<%=Services.class.getName()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
   	sAjaxSource="<%=cleanResourceURL.toString() %>"
	usePostMethod="true"
    hiddenColumnsIndex="0,2,4,5,9"
    addVisible="false"
    beforecallbackfunction="getUserIndex"
    deleteVisible="false">
    <fnrender columnIndex="7">
		return toDateTimeFormat(row['createDate']);
	</fnrender>
	<fnrender columnIndex="8"> 
		return toDateTimeFormat(row['effectiveDate']);
    </fnrender>	
    <fnrender columnIndex="10"> 
		return returnMenu(row);
	</fnrender>
</alepo-datatable:datatable>