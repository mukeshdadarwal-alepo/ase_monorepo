<%@include file="../banktypes/banktypes.js.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.model.BankInstances" %>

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
	
	
	function pushfunction(formId, data){
    	data['appFilter']="table.abs(bi.SUBSCRIPTIONINDEX):"+ <%=subscriptionId%>;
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
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addVisible="false"
	languageKeyPrefix="SUBSCRIPTION_BANKS"
	beforecallbackfunction="pushfunction"
	hidddenColumnsIndex="0,2"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	
	<fnrender columnIndex="3">
	     if((row['balance'] != null) && (row['balance'] != "")){
				return getSmallUnitToBigUnit(row['bankCategory'], parseFloat(row['balance']));}
		else{
			return "";} 
	
	</fnrender>
    <fnrender columnIndex="4">
	     if((row['accumulatedUsage'] != null) && (row['accumulatedUsage'] != "")){
				return getSmallUnitToBigUnit(row['bankCategory'], parseFloat(row['accumulatedUsage']));}
			else{
			   return "";}
	</fnrender>
	  <fnrender columnIndex="6">
	     if(row['isSharedBank'] == 1) {
				return '<img src="<%=ctxPath%>/images/group.png" />';
		 } else {
		   	return 'no';
		}
	  </fnrender>
		
</alepo-datatable:datatable>