<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../init.jsp"%>
<%
    String requestFrom=ParamUtil.getString(request, "openfrom"); 
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	
%>
<script type="text/javascript">
var requestFrom="";	
function returnJavascript(userId, screenName)
{
	console.log("var requestFrom",requestFrom)
	if(requestFrom==="serachFilter"){
		setSystemUser(userId,screenName);
	}
	$('.ui-dialog-titlebar-close').click();
}


jQuery(document).ready(function() {
	 requestFrom="<%=requestFrom%>";
	    <%
			if (loggedInAffiliateIndex > 0) {
				pushVariables = "appFilter=table.ROLE_.SUBTYPE:System Admin,table.SYSTEMUSEREXTENDED.AFFILIATEINDEX:"+loggedInAffiliateIndex+":or";
            }
		%>
		
});

</script>
<alepo-datatable:datatable tableIdentifier="oTableSystemUsers"
	datatableColumns="
	   table.user_.USERID, 
	   table.user_.SCREENNAME,
	   table.USERGROUP.NAME"
	searchColumns="
		table.user_.SCREENNAME,
		table.USERGROUP.NAME"
	queryId="TROUBLETICKET_SYSTEMUSERS.LIST" 
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="SYSTEMUSERS"
	entityClass="<%=Affiliates.class.getName()%>" 
	hidddenColumnsIndex="0,2" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[1] + "</a>";
	</fnrender>
</alepo-datatable:datatable>