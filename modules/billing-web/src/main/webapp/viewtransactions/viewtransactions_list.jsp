<%@page import="java.text.DecimalFormat"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@ include file="../init.jsp" %>

<alepo-core:help name="transactionHistory-guide"/>
<alepo-datatable:datatable tableIdentifier="oTableBillingTransactions"	
	datatableColumns="
	    table.BillTrans.reference,
		table.BillTrans.CreateDate,
		table.usr.userid,
		table.billTranscredit,
		table.billTransdebit,
		table.BillTrans.TransType,
		table.BillTrans.userIndex,
		table.BillTrans.TransactionType@Cashback,
		[cf]table.BillTrans.Total"
	searchColumns="
		table.Usr.userid,
	    table.BillTrans.TransType,
		[d]table.BillTrans.CreateDate"
	queryId="ase.transactions.user"
	languageKeyPrefix="BILLINGTRANSACTIONS"
	entityClass="<%=BillingTransactions.class.getName()%>"
	hidddenColumnsIndex="6,8"
	addVisible="false"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<fnServerDataAdditionalJS>
  		{ "name": "ADD_NO_SELECT",   "value": "ADD_NO_SELECT"},
	</fnServerDataAdditionalJS>
	<searchColumnCriterias columnName="table.BillTrans.TransType">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.BillTrans.TransType">
        =All,2=Credit,1=Debit
    </searchColumnValues>
    
    <fnrender columnIndex="3">
    	if(oObj.aData[3] > 0){
     		return oObj.aData[3];
     	}else{
     		return "";
     	}
    </fnrender>
    
	<fnrender columnIndex="4">
     	if(oObj.aData[4] > 0){
     		return "";
     	}else{
     		return oObj.aData[4];
     	}
    </fnrender>
    
    <fnrender columnIndex="5">
     	if(oObj.aData[5] == 1){
     		return "Debit";
     	}else{
     		return "Credit";
     	}
    </fnrender>
	
	<fnrender columnIndex="7">
   		if(oObj.aData[7] == 3){
     		return "Yes";
     	}else{
     		return "";
     	}
    </fnrender>
</alepo-datatable:datatable>
<script>
	jQuery(document).ready(function(){
		<% if(request.getParameter("userId")!=null){ %>
			jQuery("[name='table.Usr.userid']").val("<%=request.getParameter("userId")%>");
			jQuery("#oTableBillingTransactions-search .search-button").click();
			jQuery("[name='table.Usr.userid']").attr("readonly","readonly");
		<% }%>
		
	});
</script>

<style type="text/css">
	select[name="table.BillTrans.TransType"] {
		max-width:245px;
		min-width:223px;
		width:222px;
	}
	
	select {
		width:60px;
	}
</style>