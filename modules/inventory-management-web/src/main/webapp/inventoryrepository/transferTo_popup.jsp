<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%
			Log logger = LogFactoryUtil.getLog("transferTo.jsp");
			String eleSelector=ParamUtil.getString(request, "affiliateELE");
			String affiliateIndex=ParamUtil.getString(request, "affIndex");
			boolean allowoutsideHierarchy=GetterUtil.getBoolean(ParamUtil.getString(request, "allowoutsideHierarchy"));
			boolean allowExternalToInternalTransfers=GetterUtil.getBoolean(ParamUtil.getString(request, "allowExternalToInternalTransfers"));
			boolean allowTransfersUpwardsInHierarchy=GetterUtil.getBoolean(ParamUtil.getString(request, "allowTransfersUpwardsInHierarchy"));
			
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
	
			String className = "com.alepo.product.ase.processor.AffiliateHierarchyCollaborator";
			if (allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy)
            {                
                appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchChildAndSiblings@"+affiliateIndex+"&false:customFilter$in");        
                
            }
            else if (!allowoutsideHierarchy && allowTransfersUpwardsInHierarchy)
            {                
                appFilter.add("table.affiliates.affiliateIndex:" + className +  "@fetchChildAndSiblings@"+affiliateIndex+ "&true:customFilter$not in");                
            }
            else if (!allowoutsideHierarchy && !allowTransfersUpwardsInHierarchy)
            {                
                appFilter.add("table.affiliates.affiliateIndex:" + className + "@fetchAllActiveChildsAndCoAff@"+affiliateIndex+":customFilter$in");        
            }			
		}			
			
			String affiliateQuery = "select SELECT_CLAUSE from affiliates where  WHERE_CLAUSE" ;	
			String pushVariables ="appFilter="+appFilter;			
%>
<script type="text/javascript">
var eleSelector= ""	;
function returnJavascript(affiliateName)
{	
    $(eleSelector).val(affiliateName);
	$('#transferTo-cancel-button').click();
}
	
	jQuery(document).ready(function() {         
		eleSelector="<%=eleSelector%>";					
	});	

</script>

<alepo-datatable:datatable tableIdentifier="oTableTransferToAffiliate"
	datatableColumns="	   
	   table.affiliates.affiliateName@Name,
	   table.affiliates.partnerType@Type"
	searchColumns="
		table.affiliates.affiliateName@Name"
	queryId="<%=affiliateQuery%>" 	
	languageKeyPrefix="TransferToAffiliate"
	entityClass="<%=Affiliates.class.getName()%>" 
	pushVariables="<%=pushVariables%>"
	 addVisible="false" >
	<fnrender columnIndex="0"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\');\">" + oObj.aData[0] + "</a>";
	</fnrender>
	
	<fnrender columnIndex="1">
		if(oObj.aData[1]==1){
			return "Internal";
		}else if(oObj.aData[1]==3){
			return "External";
		}
	</fnrender>
</alepo-datatable:datatable>
	<div class="actions">			
		<input id="transferTo-cancel-button" type="hidden" value="Close" 	onClick="Liferay.Popup.close(this);"></input>
	</div>