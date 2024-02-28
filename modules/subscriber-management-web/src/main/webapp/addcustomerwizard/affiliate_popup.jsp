<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper" %>

<%
	Map<String, String> PartnerTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerType");
%>

<script type="text/javascript">
	function setUser( userIndex, userName )
	{
	    parent.document.getElementById('affiliateName').value =userName;
		$('.cancel-button-userpopu').click();
	}
</script>

<div class="container-fluid">
<alepo-datatable:datatable tableIdentifier="oTableAffiliateUsers"
	datatableColumns="
		 table.affiliates.AFFILIATEINDEX,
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
    hidddenColumnsIndex="0"
    aaSorting="[[ 1, 'asc' ]]"
	addVisible="false"
	sAjaxSource="<%=cleanResourceURL.toString() %>">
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
<input type="button" id='cancel-button' class="float-right cancel-button-userpopu" value="<liferay-ui:message key="CANCEL"/>" onClick="closePopup('affiliateListPopup');">
</div>