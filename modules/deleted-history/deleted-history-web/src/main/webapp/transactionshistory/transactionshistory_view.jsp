<%@page import="java.text.DecimalFormat"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@ include file="../init.jsp" %>


<alepo-datatable:datatable tableIdentifier="oTableFinancialTransactions"	
	datatableColumns="
	table.financialtransactions.reference,
		table.financialtransactions.HISTORYDATE,
		table.usershistory.userid,
		table.operationsevent.COMMANDNAME,
		table.financialtransactions.TransType,
		table.financialtransactions.userIndex,
		table.financialtransactions.Total,
		table.financialtransactions.Balance"
	searchColumns="
		table.usershistory.userid,
	    table.financialtransactions.TransType,
		[d]table.financialtransactions.HISTORYDATE"
	queryId="ASE.FINANCIALTRANSACTIONS.HISTORY.LIST"
	languageKeyPrefix="FINANCIALTRANSACTIONS"
	entityClass="<%=FinancialTransactions.class.getName()%>"
	hidddenColumnsIndex="5"
	addVisible="false"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">

	<searchColumnCriterias columnName="table.financialtransactions.TransType">
    </searchColumnCriterias>
	
		<searchColumnValues columnName="table.financialtransactions.TransType">
        =All,2=Credit,1=Debit
    </searchColumnValues>
    
    <fnrender columnIndex="4">
     	if(oObj.aData[4] == 1){
     		return "Debit";
     	}else{
     		return "Credit";
     	}
    </fnrender>
	

	
	
	
</alepo-datatable:datatable>

<script>
	jQuery(document).ready(function(){
		<% if(request.getParameter("userId")!=null){ %>
			jQuery("[name='table.usershistory.userid']").val("<%=request.getParameter("userId")%>");
			jQuery("#oTableFinancialTransactions-search .search-button").click();
			jQuery("[name='table.usershistory.userid']").attr("readonly","readonly");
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
