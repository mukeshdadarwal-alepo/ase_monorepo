<%@ include file="../init.jsp"%>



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
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hiddenColumnsIndex="0"
	addVisible="false"
	
>
	<searchColumnCriterias columnName="table.affiliates.PARTNERTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.affiliates.PARTNERTYPE">
			  <%=SearchCriteriasHelper.getCriteriaByMap(PartnerTypeMap, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="1"> 
       return "<a href=\"javascript:;;\" onclick=\"setUser(\'"+ row['AFFILIATEINDEX'] + "\',\'" + row['AFFILIATENAME'] +"\');\">" + row['AFFILIATENAME'] + "</a>"; 
    </fnrender>	
    <fnrender columnIndex="2">
		if(row['PARTNERTYPE']==1){
			return "Internal Affiliate";
		}else if(row['PARTNERTYPE']==3){
			return "External Affiliate";
		}
	</fnrender>
</alepo-datatable:datatable>
<button type="button" id='cancel-button' class="cancel-button-userpopu" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
</button>
	