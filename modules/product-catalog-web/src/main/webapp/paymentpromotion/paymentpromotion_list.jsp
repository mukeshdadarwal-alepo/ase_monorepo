
<jsp:directive.include file="../init.jsp"/>









<%
	Map<String, String> paymentMethodMap = ConfUtil.getInstance().getKeyValues("paymentmethods", "admin.conf");
	paymentMethodMap.remove("10");
	renderURL.setParameter("mvcPath","/ase/paymentpromotion_action");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("recId", "RECORD_ID");
%>
<script type="text/javascript">
var jsPaymentMethodMap = new Map();
<%
Set<Entry<String, String>> entrySet = paymentMethodMap.entrySet();
for(Entry<String, String> entry:entrySet ){
%>
	jsPaymentMethodMap.set('<%=entry.getKey()%>','<%=entry.getValue() %>');
<%}%>

function returnRenderURL(paymentMethod, promotionIndex)
{
	var url='<%=renderURL%>';
	return '<a href="' + url.replace("RECORD_ID",promotionIndex) + '">' + jsPaymentMethodMap.get(paymentMethod) + '</a>'
}
</script>
<alepo-datatable:datatable tableIdentifier="PaymentPromotionPolicy"	
	datatableColumns="
		table.paymentPromotionPolicy.promotionIndex,
		table.paymentPromotionPolicy.paymentMethod,
		table.paymentPromotionPolicy.Description,
		[d]table.paymentPromotionPolicy.availableFrom,
		[d]table.paymentPromotionPolicy.availableUpto,
		table.paymentPromotionPolicy.promotionType,
		checkbox"
	queryId="paymentPromotion.list"
	deleteVisible="true" 
	deleteCMD="deletePaymentPromotionPolicy" 	
	languageKeyPrefix="PaymentPromotionPolicy"
	addVisible="true" 
	entityClass="<%= PaymentPromotionPolicy.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	showUpdateLink="true"
	hidddenColumnsIndex="0"
	addUpdateWithPopup="false">
	
	 <fnrender columnIndex="1">
 		return returnRenderURL(row[1],row[0]);
    </fnrender>

    <fnrender columnIndex="5">
     	if(row[5] == 1)
     	{
     		return "Cashback";
     	}
     	else if(row[5] == 2)
     	{
     		return "Reward Points";
     	}
    </fnrender>
</alepo-datatable:datatable> 