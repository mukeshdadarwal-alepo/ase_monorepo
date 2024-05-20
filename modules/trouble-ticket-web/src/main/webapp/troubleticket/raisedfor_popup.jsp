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
		childAffiliateSet.add(loggedInAffiliateIndex);
		AffiliateHierarchyLocalServiceUtil.getChildAffiliate(loggedInAffiliateIndex,childAffiliateSet);
		for(Long child:childAffiliateSet){
		    affiliates.append(child+"@");
		}
		affiliates.deleteCharAt(affiliates.length()-1);
		affiliates.append(")");
	  }
%>
<script type="text/javascript">
var requestFrom="";	
function returnJavascript(userindex, userid,affiliateIndex)
{
	 if(affiliateIndex==""){
		 parent.setCustomerFilter(userindex,userid)
	 }else{
		 parent.setAffiliateFilter(affiliateIndex,userid)
	 }
	 closePopup('raisedPopup');
}
jQuery(document).ready(function() {
	 requestFrom="<%=requestFrom%>";
	    <%
		  if (loggedInAffiliateIndex > 0) {
			 String condtion1="table.userdetails.affiliateIndex:" + loggedInAffiliateIndex;
			 pushVariables += "appFilter=table.affiliates.affiliateIndex:"+affiliates+":in,"+condtion1+":or";
		  }
		%>
});
</script>
<div class="container-fluid">
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
	   table.users.userIndex,
	   table.users.userId,
	   table.affiliates.affiliateIndex"
	searchColumns="
		table.users.userId"
	queryId="TROUBLETICKET_RAISEDFOR.LIST" 
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="USERS"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,2" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ row['userIndex'] + "\',\'" + row['userId'] +"\',\'" + row['affiliateIndex'] +"\');\">" + "<i class=\"fa-solid fa-pen pr-1\"></i>" +  row['userId'] + "</a>";
	</fnrender>
</alepo-datatable:datatable>
</div>