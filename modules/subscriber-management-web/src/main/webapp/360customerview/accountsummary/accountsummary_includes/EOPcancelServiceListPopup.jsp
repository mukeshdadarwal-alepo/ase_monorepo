<%@ include file="../../../init.jsp"%>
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
     function returnOneMenu(oObj){
        var actionString = '';
        actionString = '<a href="javascript:void(0)" id="revoke	-'+oObj['ServiceName']+'" onclick="addParametersToUpdateLink(\''+oObj["ServiceName"]+'\',\''+oObj["ServiceOptionName"]+'\',\''+oObj["serviceTransactionIndex"]+'\');">Revoke</a>';
        return actionString;
    }

    function addParametersToUpdateLink(serviceName,serviceOptionName,stIndex)
    {
        var url='<%=cancelserviceEopURL%>';
        url += '&serviceName=' + encodeURIComponent(serviceName);
        url += '&serviceOptionName=' + encodeURIComponent(serviceOptionName);
        url += '&serviceTransactionIndex='+ stIndex;
        modalPopup('<liferay-ui:message key="REVOKE_CANCEL_SERVICE_EOP"/>',url,"500","300");
        return url;
    }
    
    function getUserIndex(formId, data){
    	var userIndex=<%=userIndex%>;
		data['appFilter']="table.switchproductconfigeop.UserIndex:" + userIndex;
	}
	
    function onSuccessExecute(data){
        oTableCancelServiceEOP.draw(true);
        $('#reload-account-summary').click();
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
		return returnOneMenu(row);
	</fnrender>
</alepo-datatable:datatable>