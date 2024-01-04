<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />
<%
	Map<String, String> PartnerTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerType");
%>

<script type="text/javascript">
	function setUser( userIndex, userName )
	{	
		jQuery("#searchInventoryRepository #affiliateName").val(userName);
		$('.cancel-button-userpopu').click();	
	}
	
</script>
<alepo-datatable:datatable tableIdentifier="oTableAffiliateUsers"
 datatableColumns=
 "table.affiliates.AFFILIATEINDEX,
  table.affiliates.AFFILIATENAME,
  table.affiliates.PARTNERTYPE"
  searchColumns="
  table.affiliates.AFFILIATENAME,
  table.affiliates.PARTNERTYPE"
  
   queryId="AFFILIATEPOPUP.QUERY"
    deleteVisible="false"
    languageKeyPrefix="AFFILIATES"
    entityClass="<%=Subscriber.class.getName()%>"
    hidddenColumnsIndex="0"
	addVisible="false"
	
>
	<searchColumnCriterias columnName="table.affiliates.PARTNERTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.affiliates.PARTNERTYPE">
			  <%=SearchCriteriasHelper.getCriteriaByMap(PartnerTypeMap, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="1"> 
       return "<a href=\"javascript:;;\" onclick=\"setUser(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[1] + "</a>"; 
    </fnrender>	
    <fnrender columnIndex="2">
		if(oObj.aData[2]==1){
			return "Internal Affiliate";
		}else if(oObj.aData[2]==3){
			return "External Affiliate";
		}
	</fnrender>
</alepo-datatable:datatable>	
<input type="button" id='cancel-button' class="cancel-button-userpopu" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
	
