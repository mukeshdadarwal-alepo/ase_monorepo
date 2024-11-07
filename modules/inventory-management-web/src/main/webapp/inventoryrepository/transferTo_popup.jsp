
<%@ include file="../init.jsp"%>

<%
			Log logger = LogFactoryUtil.getLog("transferTo.jsp");
			String eleSelector=ParamUtil.getString(request, "affiliateELE");
			String affiliateIndex=ParamUtil.getString(request, "affIndex");
			boolean allowoutsideHierarchy=GetterUtil.getBoolean(ParamUtil.getString(request, "allowoutsideHierarchy"));
			boolean allowExternalToInternalTransfers=GetterUtil.getBoolean(ParamUtil.getString(request, "allowExternalToInternalTransfers"));
			boolean allowTransfersUpwardsInHierarchy=GetterUtil.getBoolean(ParamUtil.getString(request, "allowTransfersUpwardsInHierarchy"));
			String rootParent=PropsUtil.get("ServiceProviderName");
			StringJoiner appFilter = new StringJoiner(",");
			appFilter.add("table.affiliates.ACCOUNTSTATUS:0");
        if(!"0".equals(affiliateIndex))
		{			
			appFilter.add("table.affiliates.affiliateIndex:"+affiliateIndex+":<>");		
			if (!allowExternalToInternalTransfers)
			{
                int type = AffiliatesLocalServiceUtil.getAffiliates(Long.parseLong(affiliateIndex)).getPartnerType();
                if (type == 3)
                {
                    appFilter.add("table.affiliates.PARTNERTYPE:3:=");
                }
			}
	
			String className = "com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator";
			if (allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy)
            {                
                appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchChildAndSiblings@"+affiliateIndex+"&false:customFilter$in");        
                
            }
            else if (!allowoutsideHierarchy && allowTransfersUpwardsInHierarchy)
            {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchAllParentAffiliates@"+affiliateIndex+":customFilter$in");
			}
            else if (!allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy)
            {
                appFilter.add("table.affiliates.affiliateIndex:" + className + "@extractChilds@"+affiliateIndex+":customFilter$in");
            }
			else if (!allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy && !allowExternalToInternalTransfers)
			{
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@extractChilds@"+affiliateIndex+":customFilter$in");
			}

		}

		appFilter.add("table.affiliates.affiliateName:" + rootParent + ":OR");
		String affiliateQuery = "select SELECT_CLAUSE from affiliates where  WHERE_CLAUSE";
		String pushVariables ="appFilter="+appFilter;
%>
<script type="text/javascript">

var eleSelector= ""	;
function returnJavascript(affiliateName)
{	
    parent.window[0].jQuery("#affiliateIndex").val(affiliateName);
	$('#transferTo-cancel-button').click();
}


jQuery(document).ready(function() {
	eleSelector="<%=eleSelector%>";
});

</script>

<alepo-datatable:datatable tableIdentifier="oTableTransferToAffiliate"
	datatableColumns="	   
	   table.affiliates.affiliateName,
	   table.affiliates.partnerType"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="affiliates.list" 	
	languageKeyPrefix="TransferToAffiliate"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	pushVariables="<%=pushVariables%>"
	 addVisible="false"
    aaSorting="[[ 1, 'desc' ]]" >
	<fnrender columnIndex="0"> 
    	return "<a href=\"javascript:;\" onclick=\"returnJavascript('" + row['affiliateName'] + "');\">" + row['affiliateName'] + "</a>";
	</fnrender>

	
	<fnrender columnIndex="1">
		if(row['partnerType']==1){
			return "Internal";
		}else if(row['partnerType']==3){
			return "External";
		}
	</fnrender>
</alepo-datatable:datatable>
	<div class="actions">			
		<button id="transferTo-cancel-button" type="hidden" class="btn btn-outline-secondary float-right" onClick="closePopup('affiliateListPopup');"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
        </button>
	</div>