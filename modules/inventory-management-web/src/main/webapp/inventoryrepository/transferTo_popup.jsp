
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>

<%
			Log logger = LogFactoryUtil.getLog("transferTo.jsp");
			String eleSelector=ParamUtil.getString(request, "affiliateELE");
			String affiliateIndex=ParamUtil.getString(request, "affIndex");
			boolean allowoutsideHierarchy=GetterUtil.getBoolean(ParamUtil.getString(request, "allowoutsideHierarchy"));
			boolean allowExternalToInternalTransfers=GetterUtil.getBoolean(ParamUtil.getString(request, "allowExternalToInternalTransfers"));
			boolean allowTransfersUpwardsInHierarchy=GetterUtil.getBoolean(ParamUtil.getString(request, "allowTransfersUpwardsInHierarchy"));
			String rootParent;
			String webId = company.getWebId();
			if (webId != null) {
			    StringBuilder builder = new StringBuilder();
			    int dotIndex = webId.indexOf('.');
			    if (dotIndex > 0) {
			        builder.append(webId, 0, dotIndex);
			    } else {
			        builder.append(webId);
			    }
			    builder.append("ISP");
			    rootParent = builder.toString();
			} else {
				rootParent = "rootISP";
			}
			StringJoiner appFilter = new StringJoiner(",");
			appFilter.add("table.affiliates.affiliateName:" + rootParent);
			appFilter.add("table.affiliates.ACCOUNTSTATUS:0:OR");

        if(!"0".equals(affiliateIndex))
		{
        	int type = AffiliatesLocalServiceUtil.getAffiliates(GetterUtil.getLong(affiliateIndex)).getPartnerType();
			StringJoiner partnerTypeFilter = new StringJoiner(",");
			if (!allowExternalToInternalTransfers && type == 3) {
				partnerTypeFilter.add("table.affiliates.PARTNERTYPE:3:=");
			}
			appFilter.add("table.affiliates.affiliateIndex:"+affiliateIndex+":<>");
			String className = "com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator";
			if (allowoutsideHierarchy && allowTransfersUpwardsInHierarchy && !allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchParentChildSiblings@" + affiliateIndex + ":customFilter$in");			}
			// Condition 3: OH=1 UH=0 EI=1
			else if (allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy && allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchChildAndSiblings@" + affiliateIndex + "&false:customFilter$in");
			}
			// Condition 4: OH=0 UH=1 EI=1
			else if (!allowoutsideHierarchy && allowTransfersUpwardsInHierarchy && allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchAllParentChildAffiliates@" + affiliateIndex + ":customFilter$in");
			}
			// Condition 5: OH=1 UH=0 EI=0
			else if (allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy && !allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchChildAndSiblings@" + affiliateIndex + "&false:customFilter$in");
			}
			// Condition 6: OH=0 UH=1 EI=0
			else if (!allowoutsideHierarchy && allowTransfersUpwardsInHierarchy && !allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchAllParentChildAffiliates@" + affiliateIndex + ":customFilter$in");
			}
			// Condition 7: OH=0 UH=0 EI=1
			else if (!allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy && allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@extractChilds@" + affiliateIndex + ":customFilter$in");
			}
			// Condition 8: OH=0 UH=0 EI=0
			else if (!allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy && !allowExternalToInternalTransfers) {
				appFilter.add("table.affiliates.affiliateIndex:" + className + "@extractChilds@" + affiliateIndex + ":customFilter$in");
			}
			if (partnerTypeFilter.length() > 0) {
				appFilter.add(partnerTypeFilter.toString());
			}
		}

		String affiliateQuery = SqlQueriesUtil.getInstance().getQuery("INVENTORY.AFFILIATES.SELECT_DYNAMIC");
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