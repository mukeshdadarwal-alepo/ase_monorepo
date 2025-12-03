
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>

<%
    String eleSelector=ParamUtil.getString(request, "affiliateELE");
	String eleDisplaySelector=ParamUtil.getString(request, "affiliateELEdisplay");
    String affiliateQuery = SqlQueriesUtil.getInstance().getQuery("INVENTORY.AFFILIATES.SELECT_DYNAMIC");	
	Map<String, String> PartnerTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerType");
%>

<script type="text/javascript">
var eleSelector= ""	;
var eleDisplaySelector= ""	;
function returnJavascript(affiliateIndex, affiliateName)
{	
    parent.window.$(eleSelector).val(affiliateIndex);
	parent.window.$(eleDisplaySelector).val(affiliateName);
    closePopup('affiliatesPopup');
}


jQuery(document).ready(function() {
	 eleSelector="<%=eleSelector%>";
	 eleDisplaySelector="<%=eleDisplaySelector%>";	
});

</script>
         <alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
	   table.affiliates.affiliateIndex,
	   table.affiliates.affiliateName,
	   table.affiliates.PARTNERTYPE"
	searchColumns="
		table.affiliates.affiliateName,
		table.affiliates.PARTNERTYPE"
	queryId="<%=affiliateQuery%>" 	
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="0" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ row['affiliateIndex'] + "\',\'" + row['affiliateName'] +"\');\">" + row['affiliateName'] + "</a>";
	</fnrender>
	<searchColumnCriterias columnName="table.affiliates.PARTNERTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.affiliates.PARTNERTYPE">
			  <%=SearchCriteriasHelper.getCriteriaByMap(PartnerTypeMap, true) %>				
	</searchColumnValues>
	<fnrender columnIndex="2">
		if(row['PARTNERTYPE']==1){
			return "Internal Affiliate";
		}else if(row['PARTNERTYPE']==3){
			return "External Affiliate";
		}
	</fnrender>
</alepo-datatable:datatable>