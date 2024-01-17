
<%@ include file="../init.jsp"%>
<%
    String requestFrom=ParamUtil.getString(request, "openfrom"); 
	String pushVariables="";
	
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	StringBuffer affiliates= new StringBuffer("(");
	if (loggedInAffiliateIndex > 0) {
		
	  }
	  
	
%>
<script type="text/javascript">
var requestFrom="";	
function selectAffiliate(affiliateIndex, affiliateName)
{
	console.log("selectAffiliate  requestFrom",requestFrom)
	checkAllRev(affiliateName);
	
}

function returnJavascript()
{
	var affiliates = "";
	console.log("returnJavascript requestFrom",requestFrom)
	if(requestFrom==="serachFilter")
	{
		var items = document.getElementsByName("addItems");
		for (i = 0; i < items.length; i++)
		{
			if(items[i].checked)
		    {
		      	var src = items[i].value;
		      	affiliates = affiliates + src + ",";
		    }
		}
		affiliates = affiliates.slice(0, -1);
		setAffiliateSearchFor(affiliates);
	}
	$('.ui-dialog-titlebar-close').click();
}

jQuery(document).ready(function() {
	 requestFrom="<%=requestFrom%>";
	    <%		   
		  if (loggedInAffiliateIndex > 0) {
				 
		  }
		%>
});

</script>
         <alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
	   checkbox,
	   table.affiliates.affiliateIndex,
	   table.affiliates.affiliateName"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="TROUBLETICKET_AFFILIATES.LIST" 
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	hidddenColumnsIndex="1" addVisible="false" deleteVisible="false">
	
	<fnrender columnIndex="3"> 
		var checkBox = '<input type="checkbox" name="addItems" value="'+ row['affiliateIndex'] +'='+ row['affiliateName'] + '" onClick="checkAllRev(this);" />';
		return checkBox;
	</fnrender>
</alepo-datatable:datatable>
<div class="actions">
	<input id="save-button" type="submit"  value="Save" onClick="returnJavascript();"></input>
	<input id="cancel-button" type="button" value="Close" 	onClick="Liferay.Popup.close(this);"></input>
</div>