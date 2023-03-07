<jsp:directive. include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.BillingAllowancePromotion"/>
<alepo-core:help name="billingPromotionHistory-guide"/>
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
	hidddenColumnsIndex="0"  
	addVisible="false" 
	deleteVisible="false">
	
	<fnrender columnIndex="3">
	 if(oObj.aData[3]=='0'){
	   return 'Promotion Not applied'
	 }else{
	   return 'Promotion applied'
	 }
	</fnrender>
	<searchColumnValues columnName="table.billingAllowancePromotion.PROMOTIONAPPLIED">
        =All,1=Promotion applied,0=Promotion Not applied
    </searchColumnValues>
</alepo-datatable:datatable>

<style type="text/css">
	select[name="table.billingAllowancePromotion.PROMOTIONAPPLIED"] {
		max-width:245px;
		min-width:158px;
		width:158px;
	}
	
	
	select {	
		width:60px;
	}
	
</style>