<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../../init.jsp"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%
			Log logger = LogFactoryUtil.getLog("parentAffiliate_popup.jsp");			
			long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
			String eleSelector=ParamUtil.getString(request, "affiliateELE");
			String affiliateIndex=ParamUtil.getString(request, "affiliateIndex");
			String requestFrom = ParamUtil.getString(request, "requestFrom");
			
			String pushVariables ="";
			StringJoiner appFilter = new StringJoiner(",");			   
			
			if(requestFrom !=  null && requestFrom.equals("updateHierarchy"))
            {
			    if (loggedInAffiliateIndex > 0)
	    	    {	     
			       appFilter.add("table.affiliates.affiliateIndex:com.alepo.product.ase.processor.AffiliateHierarchyCollaborator@removeAffDataAndExtractChilds@"+loggedInAffiliateIndex+"&"+affiliateIndex+":customFilter$in");
				}
				else
				{
					appFilter.add("table.affiliates.affiliateIndex:com.alepo.product.ase.processor.AffiliateHierarchyCollaborator@extractChilds@"+affiliateIndex+":customFilter$not in");
				}
				pushVariables ="appFilter="+appFilter;			
			} 
			else if (loggedInAffiliateIndex > 0)
	    	{						
			   appFilter.add("table.affiliates.affiliateIndex:com.alepo.product.ase.processor.AffiliateHierarchyCollaborator@extractChilds@"+loggedInAffiliateIndex+":customFilter$in");
			   pushVariables ="appFilter="+appFilter;			
		    }						
			String affiliateQuery = "select SELECT_CLAUSE from affiliates join affiliatehierarchy affiliatehierarchy on affiliatehierarchy.affiliateIndex= affiliates.affiliateIndex where affiliates.accountstatus=0 and  affiliatehierarchy.noofchildallowed > 0 and WHERE_CLAUSE" ;	
						
%>
<script type="text/javascript">
var eleSelector= ""	;
function returnJavascript(affiliateName)
{	
    $(eleSelector).val(affiliateName);
	$('#parentAffiliate-cancel-button').click();
}
	
	jQuery(document).ready(function() {         
		eleSelector="<%=eleSelector%>";					
	});	

</script>

<alepo-datatable:datatable tableIdentifier="oTableParentAffiliate"
	datatableColumns="	   	   
	   table.affiliates.affiliateName@Name,
	   table.affiliates.partnerType@Type,
	   table.affiliates.affiliateIndex"
	searchColumns="
		table.affiliates.affiliateName@Name"
	queryId="<%=affiliateQuery%>" 	
	languageKeyPrefix="parentAffiliate"
	entityClass="<%=Affiliates.class.getName()%>" 
	pushVariables="<%=pushVariables%>"
	aaSorting="[[ 2, \"asc\" ]]"
	hidddenColumnsIndex="2" 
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
		<input id="parentAffiliate-cancel-button" type="hidden" value="Close" 	onClick="Liferay.Popup.close(this);"></input>
	</div>