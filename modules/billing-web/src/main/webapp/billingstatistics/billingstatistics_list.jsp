

<jsp:directive.include file="../init.jsp" />


<%
	actionURL.setParameter("mvcPath", "/ase/billingstatistics_action");
	actionURL.setParameter("ENTITY",BillingStatistics.class.getName());
	renderURL.setParameter("mvcPath", "/ase/billingstatistics_action");
	renderURL.setParameter("recId", "replaceRecId");
%>

<script type="text/javascript">
	
	function returnRenderURL(recId){
		var renderURL='<%=renderURL%>';
		renderURL = renderURL.replace('replaceRecId', recId);
		return renderURL;
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTableBillingStatistics" 
		datatableColumns="
        table.billingstatistics.billingstatisticsindex,
        table.billingstatistics.actiondate,
				table.billingstatistics.starttime,
				table.billingstatistics.endtime,
				table.billingstatistics.status,
        table.billingstatistics.totalnoofuserspicked,
        table.billingstatistics.totalnoofusersprocessed,
        table.billingstatistics.noofusersfailed,
        table.billingstatistics.noofusersbilledsuccessfully,
        table.billingstatistics.noofinvoices,
        table.billingstatistics.duration" 
		searchColumns="
				[d]table.billingstatistics.actiondate,
        table.billingstatistics.status"
     
		queryId="BillingStatistics.list" 
		entityClass="<%=BillingStatistics.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
    hidddenColumnsIndex="0"
		deleteVisible="false" 
		addVisible="false"	
		languageKeyPrefix="BILLINGSTATISTICS"
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		aaSorting="[[ 1, 'asc' ]]" 		>
   
   	<searchColumnCriterias columnName="table.billingstatistics.status">
    </searchColumnCriterias>
	
		<searchColumnValues columnName="table.billingstatistics.status">
        =Select Options,Success=Success,Failure=Failure
    </searchColumnValues>
      
</alepo-datatable:datatable> 