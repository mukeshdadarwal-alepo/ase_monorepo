<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page import="com.alepo.product.ase.model.PaymentPromotionPolicy"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="java.util.Set"/>
<%
	Map<String, String> paymentMethodMap = ConfUtil.getInstance().getKeyValues("paymentmethods", "admin.conf");
	paymentMethodMap.remove("10");
	renderURL.setParameter("struts_action","/ase/paymentpromotion_action");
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
	showUpdateLink="true"
	hidddenColumnsIndex="0"
	addUpdateWithPopup="false">
	
	 <fnrender columnIndex="1">
 		return returnRenderURL(oObj.aData[1],oObj.aData[0]);
    </fnrender>

    <fnrender columnIndex="5">
     	if(oObj.aData[5] == 1)
     	{
     		return "Cashback";
     	}
     	else if(oObj.aData[5] == 2)
     	{
     		return "Reward Points";
     	}
    </fnrender>
</alepo-datatable:datatable> 