<jsp:directive.page isELIgnored="false" />
<jsp:directive.page	import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />

<%
	actionURL.setParameter("struts_action", "/ase/transferredinvoices_action");
%>

<alepo-datatable:datatable tableIdentifier="oTableManualBilling" 
		datatableColumns="
         table.ManualBilling.Info2,
         table.ManualBilling.Info1,
         table.Users.USERID,
         [d]table.ManualBilling.CreateDate,
         table.ManualBilling.Charge
        " 
		searchColumns="
				table.ManualBilling.Info1,
				table.Users.USERID,
        [d]table.ManualBilling.CreateDate
        "
		queryId="transferredinvoices.list" 
    entityClass="" 
    hidddenColumnsIndex=""
		deleteVisible="false" 
		addVisible="false"
		languageKeyPrefix="TRANSFERREDINVOICES"
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		aaSorting="[[ 3, \'desc\' ]]"
    dataColumnToAddDefaultDateSerach="table.ManualBilling.CreateDate">  
  
</alepo-datatable:datatable> 