<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@page import="java.util.StringJoiner"%>
<%@ include file="../init.jsp"%>


<%
    String requestFrom=ParamUtil.getString(request, "openfrom"); 
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="";
	Set<Long> childAffiliateSet = new HashSet<Long>();
	List<Long> parentAffiliates = new ArrayList<Long>();
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	StringBuffer affiliates= new StringBuffer("(");
	if (loggedInAffiliateIndex > 0) {				
		 if(requestFrom.equalsIgnoreCase("assginedTo")){
			AffiliateHierarchyLocalServiceUtil.getAllParentHierarchyOfAffiliate(loggedInAffiliateIndex,parentAffiliates);
			for(Long parentAffiliate :parentAffiliates){
				affiliates.append(parentAffiliate+"@");
			}
				affiliates.deleteCharAt(affiliates.length()-1);
				affiliates.append(")");
		}		
	  }
	  	  
	  StringJoiner appFilter = new StringJoiner(",");			   
	
%>
<script type="text/javascript">
var requestFrom="";	
function returnJavascript(affiliateIndex, affiliateName)
{
	console.log("var requestFrom",requestFrom)
	if(requestFrom===""){
		setAffiliate(affiliateIndex , affiliateName );
	}else if(requestFrom==="serachFilter"){
		setAffiliateSearchFor(affiliateIndex , affiliateName );
	}else{
		setAssignedAffiliate(affiliateIndex , affiliateName );
	}
	$('.ui-dialog-titlebar-close').click();
}


jQuery(document).ready(function() {
	 requestFrom="<%=requestFrom%>";
	    <%		   
	    	if (loggedInAffiliateIndex > 0) {
				appFilter.add("table.affiliates.affiliateIndex:com.alepo.product.ase.processor.AffiliateHierarchyCollaborator@extractChilds@"+loggedInAffiliateIndex+":customFilter$in");
			 	pushVariables ="appFilter="+appFilter;			
				 if(requestFrom.equalsIgnoreCase("assginedTo")){
					 appFilter.add("table.affiliates.affiliateIndex:" + affiliates+":in");
					 appFilter.add("table.affiliates.ACCOUNTSTATUS:0");					
				}	
	  		}
	  		else if(requestFrom.equalsIgnoreCase("assginedTo")) {
		 		appFilter.add("table.affiliates.ACCOUNTSTATUS:0");					
				pushVariables ="appFilter="+appFilter;			
	  		}
		%>
});

</script>
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
	   table.affiliates.affiliateIndex,
	   table.affiliates.affiliateName"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="TROUBLETICKET_AFFILIATES.LIST" 
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>" 
	hidddenColumnsIndex="0" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[1] + "</a>";
	</fnrender>
</alepo-datatable:datatable>