
<%@ include file="../../init.jsp"%>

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
			       appFilter.add("table.affiliates.affiliateIndex:com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator@removeAffDataAndExtractChilds@"+loggedInAffiliateIndex+"&"+affiliateIndex+":customFilter$in");
				}
				else
				{
					appFilter.add("table.affiliates.affiliateIndex:com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator@extractChilds@"+affiliateIndex+":customFilter$not in");
				}
				pushVariables ="appFilter="+appFilter;			
			} 
			else if (loggedInAffiliateIndex > 0)
	    	{						
			   appFilter.add("table.affiliates.affiliateIndex:com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator@extractChilds@"+loggedInAffiliateIndex+":customFilter$in");
			   pushVariables ="appFilter="+appFilter;			
		    }						
			String affiliateQuery = "select SELECT_CLAUSE from affiliates join affiliatehierarchy affiliatehierarchy on affiliatehierarchy.affiliateIndex= affiliates.affiliateIndex and  affiliatehierarchy.companyId=affiliates.companyId where affiliates.companyId=${CompanyId} and affiliates.accountstatus=0 and  affiliatehierarchy.noofchildallowed > 0 and WHERE_CLAUSE" ;	
						
%>
<script type="text/javascript">
	var eleSelector= ""	;
	function returnJavascript(affiliateName)
	{	
		 if(parent.hasOwnProperty("1"))
		{	
			parent.window[0].jQuery("#alepo-hierarchy-fm #parentAffiliateName").val(affiliateName);
			return $('#parentAffiliate-cancel-button').click();
		}
		else if(parent.hasOwnProperty("0"))
		{
			parent.document.getElementById(eleSelector.substring(1)).value = affiliateName;
			return $('#parentAffiliate-cancel-button').click();
		}	
	    
		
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
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	pushVariables="<%=pushVariables%>"
	aaSorting="[[ 2, \"asc\" ]]"
	hiddenColumnsIndex="2" 
	 addVisible="false" >
	<fnrender columnIndex="0"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ row['affiliateName@Name'] + "\');\">" + row['affiliateName@Name'] + "</a>";
	</fnrender>
	
	<fnrender columnIndex="1">
		if(row['partnerType@Type']==1){
			return "Internal";
		}else if(row['partnerType@Type']==3){
			return "External";
		}
	</fnrender>
</alepo-datatable:datatable>
	<div class="actions">			
		<input id="parentAffiliate-cancel-button" type="hidden" value="Close" 	onClick="Liferay.Popup.close(this);"></input>
	</div>