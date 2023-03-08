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

<%
	String billIndex = (String) request.getParameter("billIndex");
%>
<script type="text/javascript">
</script>
<alepo-datatable:datatable tableIdentifier="oTablePaymetAllocation" 
		datatableColumns="
			table.pa.PaymentallocationIndex,
			table.pa.billindex@InvoiceNumber,
			table.pa.PaymentIndex@PaymentId,
			[cf]table.pa.AllocatedAmount@AllocatedAmount,
			table.pa.Paymentdate@PaymentDate,
			table.pa.AdjustedGLCode@GLCode" 
		searchColumns="" 
		queryId="PAYMENTALLOCATION.LIST" 
		languageKeyPrefix="PAYMENTALLOCATION" 
		entityClass="<%=PaymentAllocation.class.getName() %>" 
		hidddenColumnsIndex="0,5" 
		addVisible="false" 
		defaultDate="1" 
		dataColumnToAddDefaultDateSerach="">
    <fnServerDataAdditionalJS>
		{ 'name': 'appFilter', 'value': 'table.pa.billindex:' + <%=billIndex%>},	
	</fnServerDataAdditionalJS>
</alepo-datatable:datatable>