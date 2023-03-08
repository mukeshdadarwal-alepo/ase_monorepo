<%@page import="java.text.DecimalFormat"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>

<alepo-datatable:datatable tableIdentifier="oTableFinancialTransactions"	
	datatableColumns="
	table.financialtransactions.reference,
		table.financialtransactions.CREATEDATE,
		table.users.userid,
		table.operationsevent.COMMANDNAME,
		table.financialtransactions.REMARK,
		table.financialtransactions.TransType,
		table.financialtransactions.userIndex,
		[cf]table.financialtransactions.Total,
		[cf]table.financialtransactions.Balance"
	searchColumns="
		table.users.userid,
	    table.financialtransactions.TransType,
		[d]table.financialtransactions.CreateDate"
	queryId="ASE.FINANCIALTRANSACTIONS.LIST"
	languageKeyPrefix="FINANCIALTRANSACTIONS"
	entityClass="<%=FinancialTransactions.class.getName()%>"
	hidddenColumnsIndex="0,6"
	addVisible="false"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">

	<searchColumnCriterias columnName="table.financialtransactions.TransType">
    </searchColumnCriterias>
	
	<searchColumnValues columnName="table.financialtransactions.TransType">
        =All,2=Credit,1=Debit
    </searchColumnValues>
    
    <fnrender columnIndex="5">
     	if(oObj.aData[5] == 1){
     		return "Debit";
     	}else{
     		return "Credit";
     	}
    </fnrender>

</alepo-datatable:datatable>

<script>
	jQuery(document).ready(function(){
		<% if(request.getParameter("userId")!=null){ %>
			jQuery("[name='table.users.userid']").val("<%=request.getParameter("userId")%>");
			jQuery("#oTableFinancialTransactions-search .search-button").click();
			jQuery("[name='table.users.userid']").attr("readonly","readonly");
		<% }%>
		
	});
</script>

<style type="text/css">
	select[name="table.financialtransactions.TransType"] {
		max-width:245px;
		min-width:223px;
		width:222px;
	}
	
	select {
		width:60px;
	}
</style>