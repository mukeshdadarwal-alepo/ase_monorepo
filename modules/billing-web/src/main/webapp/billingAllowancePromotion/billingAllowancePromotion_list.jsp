<jsp:directive. include file="../init.jsp" />



<alepo-datatable:datatable tableIdentifier="oTableBillingLogs"	
	datatableColumns="
		table.billingAllowancePromotion.promotionIndex,
		table.users.userId,
		table.billingAllowancePromotion.offerId,
		table.billingAllowancePromotion.PROMOTIONAPPLIED,
		[d]table.billingAllowancePromotion.promotionDate,
		[d]table.billingAllowancePromotion.PROMOTIONAPPLIEDDATE,
		table.billingAllowancePromotion.RETRYCOUNT"
	searchColumns="table.users.userId,
	table.billingAllowancePromotion.PROMOTIONAPPLIED,
	[d]table.billingAllowancePromotion.PROMOTIONAPPLIEDDATE"	
	
	queryId="billingAllowancePromotion.list" 	
	languageKeyPrefix="BILLINGALLOWANCEPROMOTION"
	entityClass="<%=BillingAllowancePromotion.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0"  
	addVisible="false" 
	deleteVisible="false"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	
	<fnrender columnIndex="3">
	 if(row['PROMOTIONAPPLIED']=='0'){
	   return 'Promotion Not applied'
	 }else{
	   return 'Promotion applied'
	 }
	</fnrender>
	<searchColumnValues columnName="table.billingAllowancePromotion.PROMOTIONAPPLIED">
        =All,1=Promotion applied,0=Promotion Not applied
    </searchColumnValues>
</alepo-datatable:datatable>