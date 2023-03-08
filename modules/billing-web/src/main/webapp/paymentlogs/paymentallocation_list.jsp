<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>

<jsp:directive.page import="com.alepo.se.administrator.conf.ConfUtil"/>
<jsp:directive.page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.alepo.se.crm.billing.model.PaymentAllocation"/>
<jsp:directive.page import="com.alepo.se.workflow.helper.datatable.SearchCriteriasHelper" />

<%
	String paymentIndex = (String) request.getParameter("paymentIndex");
%>
<script type="text/javascript">
</script>
<alepo-datatable:datatable tableIdentifier="oTablePaymetAllocation" 
		datatableColumns="
			table.p.paymentnumber@PaymentNumber,
			[cf]table.p.amount,
			table.bl.billindex@InvoiceNumber,
			[cf]table.bl.total@InvoiceAmount,
			[cf]table.pa.allocatedamount@AllocatedAmount,
			[cf]table.bl.UNPAIDAMOUNT@UnpaidAmount" 
		searchColumns="" 
		queryId="ALLOCATEDPAYMENTS.LIST" 
		languageKeyPrefix="ALLOCATEDPAYMENTS" 
		entityClass="<%=PaymentAllocation.class.getName() %>" 
		hidddenColumnsIndex="" 
		aaSorting="[[ 2, 'desc' ]]"
		addVisible="false" 
		defaultDate="1" 
		dataColumnToAddDefaultDateSerach="">
    <fnServerDataAdditionalJS>
		{ 'name': 'appFilter', 'value': 'table.p.paymentnumber:' + <%=paymentIndex%>},	
	</fnServerDataAdditionalJS>
</alepo-datatable:datatable>