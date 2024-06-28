<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper" %>

<%
	Map<String, String> PartnerTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerType");
	boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
%>

<script type="text/javascript">
	function setUser( userIndex, userName )
	{
		<%if(isFromCust360)
		{%>
			parent.window[0].jQuery("#affiliateName").val(userName);
		<%}
		else
		{%>
			parent.window.jQuery("#affiliateName").val(userName);
		<%}%>
		closePopup('affiliateListPopup');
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
    hiddenColumnsIndex="0"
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
<button type="button" id='cancel-button' class="float-right" onclick="closePopup('affiliateListPopup');">
<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
</button>
</div>