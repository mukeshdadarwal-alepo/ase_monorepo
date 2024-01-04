<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../init.jsp"%>
<%
    String eleSelector=ParamUtil.getString(request, "affiliateELE");
    String affiliateQuery = "select SELECT_CLAUSE from affiliates where  WHERE_CLAUSE" ;	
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
	hidddenColumnsIndex="0" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[1] + "</a>";
	</fnrender>
</alepo-datatable:datatable>