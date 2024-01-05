<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../init.jsp"%>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />
<%
    String eleSelector=ParamUtil.getString(request, "affiliateELE");
    String eleDisplaySelector=ParamUtil.getString(request, "affiliateELEdisplay");
    String affiliateQuery = "select SELECT_CLAUSE from affiliates where  WHERE_CLAUSE" ;	
	Map<String, String> PartnerTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerType");
%>

<script type="text/javascript">
var eleSelector= ""	;
var eleDisplaySelector= ""	;
function returnJavascript(affiliateIndex, affiliateName)
{	
    $(eleSelector).val(affiliateIndex);
    $(eleDisplaySelector).val(affiliateName);
	$('.ui-dialog-titlebar-close').click();
}


jQuery(document).ready(function() {
	 eleSelector="<%=eleSelector%>";	
	 eleDisplaySelector="<%=eleDisplaySelector%>";	
	console.log(eleSelector);	 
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
	hidddenColumnsIndex="0" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[1] + "</a>";
	</fnrender>
	<searchColumnCriterias columnName="table.affiliates.PARTNERTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.affiliates.PARTNERTYPE">
			  <%=SearchCriteriasHelper.getCriteriaByMap(PartnerTypeMap, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="2">
		if(oObj.aData[2]==1){
			return "Internal Affiliate";
		}else if(oObj.aData[2]==3){
			return "External Affiliate";
		}
	</fnrender>
</alepo-datatable:datatable>