






<%@ include file="../../../init.jsp"%>
<%
	Log logger=LogFactoryUtil.getLog("cancelServicesListPopup.jsp");
	String userIndex = (String) request.getParameter("recId");
%>
<script type="text/javascript">
	
	function getAppFilter(formId, data)
	{
		data['appFilter']= "table.servicestransactions.userIndex:" + '<%=userIndex%>';
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTableCanceledServices"
		datatableColumns="
				table.services.ServiceName,
				table.services.ServiceDisplayName,
				table.serviceoptions.serviceOptionName,
				table.serviceoptions.serviceOptionDisplayName,
				table.plans.planname,
				table.servicestransactions.inputData1,
				table.servicestransactions.inputData2,
				table.servicesTransactions.Item,
				table.[d]servicestransactions.startdate,
				table.[d]servicestransactions.enddate" 
		queryId="cancelServices.list"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		languageKeyPrefix="CANCEL_SERVICES"
		entityClass="<%=ServicesTransactions.class.getName()%>"
		sortedColumnIndex="0,2,4,5,6,8,9" 
		hidddenColumnsIndex="1,3,7" 
		deleteVisible="false"
		addVisible="false" 
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		usePostMethod="true"
		beforecallbackfunction="getAppFilter"
		aaSorting="[[ 9, 'dsc' ]]">

		<fnrender columnIndex="8">
        	return toDateTimeFormat(row["startdate"]);
    	</fnrender>
		<fnrender columnIndex="9">
			return toDateTimeFormat(row["enddate"]);
    	</fnrender>
		<actionHTML>	
			<input  type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
					
		</actionHTML>

</alepo-datatable:datatable>