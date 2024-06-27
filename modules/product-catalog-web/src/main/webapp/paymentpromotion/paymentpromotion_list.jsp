
<jsp:directive.include file="../init.jsp"/>

<jsp:directive.page import="java.util.Map.Entry"/>


<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="java.util.Set"/>




<%
	Map<String, String> paymentMethodMap = ConfUtil.getInstance().getKeyValues("paymentmethods", "admin.conf");
	paymentMethodMap.remove("10");
	renderURL.setParameter("mvcPath","/paymentpromotion/paymentpromotion_form.jsp");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("recId", "RECORD_ID");
	renderURL.setParameter("ENTITY",BillingPolicy.class.getName());
	
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL2.setParameter("CMD", "addPaymentPromotion");
	renderURL2.setParameter("ENTITY", BillingPolicy.class.getName());
	renderURL2.setParameter("mvcPath","/paymentpromotion/paymentpromotion_form.jsp");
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
		checkbox,
		table.paymentPromotionPolicy.promotionIndex,
		table.paymentPromotionPolicy.paymentMethod,
		table.paymentPromotionPolicy.description,
		[d]table.paymentPromotionPolicy.availableFrom,
		[d]table.paymentPromotionPolicy.availableUpto,
		table.paymentPromotionPolicy.promotionType"
	queryId="paymentPromotion.list"
	deleteVisible="true" 
	usePostMethod="true"
	deleteCMD="deletePaymentPromotionPolicy" 	
	languageKeyPrefix="PaymentPromotionPolicy"
	addVisible="false" 
	entityClass="<%= PaymentPromotionPolicy.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	updateMvcPath="/paymentpromotion/paymentpromotion_form.jsp"
	showUpdateLink="true"
	linkColumnIndex="2"
	deleteKeyColumnIndex="1"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="1"
	addUpdateWithPopup="false">
	
	 <fnrender columnIndex="2">
	 
 		return returnRenderURL(row['paymentMethod'],row['promotionIndex']);
    </fnrender>

    <fnrender columnIndex="6">
     	if(row['promotionType'] == 1)
     	{
     		return "Cashback";
     	}
     	else if(row['promotionType']  == 2)
     	{
     		return "Reward Points";
     	}
    </fnrender>
    <actionHTML>
        <button type="button" id="add-button" class="float-right" onclick="location.href='<%=renderURL2.toString()%>'">
          <i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="PaymentPromotionPolicy_ADD"/>
        </button>
    </actionHTML>
</alepo-datatable:datatable> 