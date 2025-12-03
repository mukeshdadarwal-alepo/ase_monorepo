
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>
<%
    String eleSelector=ParamUtil.getString(request, "affiliateELE");
    String affiliateQuery = SqlQueriesUtil.getInstance().getQuery("INVENTORY.AFFILIATES.SELECT_DYNAMIC");	
%>
<script type="text/javascript">
var eleSelector= ""	;
function returnJavascript(affiliateIndex, affiliateName)
{	
    $(eleSelector).val(affiliateName);
	$('.ui-dialog-titlebar-close').click();
}


jQuery(document).ready(function() {
	 eleSelector="<%=eleSelector%>";	
	console.log(eleSelector);	 
});

</script>
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
	   table.affiliates.affiliateIndex,
	   table.affiliates.affiliateName@Warehouse"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="<%=affiliateQuery%>" 	
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	hiddenColumnsIndex="0" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ row['affiliateIndex'] + "\',\'" + row['affiliateName'] +"\');\">" + row['affiliateName'] + "</a>";
	</fnrender>
</alepo-datatable:datatable>