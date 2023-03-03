<%@page import="com.alepo.product.ase.model.BankInstances"%>
<%@include file="../banktypes/banktypes.js.jsp" %>

<%
    
	String subscriptionId = request.getParameter("recId");
%>
	
<script type="text/javascript">
	
	function getSmallUnitToBigUnit(categoryKey, value) {

		var convertedValue = 0;
		var categoryValue = getCategoryValue(categoryKey); 
		convertedValue = convertSmallUnitToBigUnit(categoryValue, value);
		return convertedValue + categoryUnitType(categoryValue);
	}
	
	
	function pushfunction(searchFormId,aoData){
		   aoData.push({ 'name':'appFilter','value':'table.abs(bi.SUBSCRIPTIONINDEX):'+'<%=subscriptionId%>'});
}

	
</script>

<alepo-datatable:datatable tableIdentifier="oTableSubscriptionsBankInstance"
	datatableColumns="table.bi.bankInstanceIndex,
	table.bt.bankName,
	table.bt.bankCategory,
	table.bi.balance,
	table.bi.accumulatedUsage,
	[d]table.bi.validityDate,
	table.bt.isSharedBank"
	queryId="SUBSCRIPTIONSBANKINSTANCES.LIST"
	entityClass="<%=BankInstances.class.getName()%>"
	addVisible="false"
	languageKeyPrefix=""
	beforecallbackfunction="pushfunction"
	hidddenColumnsIndex="0,2">
	<fnrender columnIndex="3">
	     if((oObj.aData[3] != null) && (oObj.aData[3] != "")){
				return getSmallUnitToBigUnit(oObj.aData[2], parseFloat(oObj.aData[3]));}
		else{
			return "";} 
	
	</fnrender>
    <fnrender columnIndex="4">
	     if((oObj.aData[4] != null) && (oObj.aData[4] != "")){
				return getSmallUnitToBigUnit(oObj.aData[2], parseFloat(oObj.aData[4]));}
			else{
			   return "";}
	</fnrender>
	  <fnrender columnIndex="6">
	  
	     if(oObj.aData[6] == 1) {
				return '<img src="<%=ctxPath%>/html/images/group.png" />';
		 } else {
		   	return 'no';
		}
	  </fnrender>
		
	
	
</alepo-datatable:datatable>