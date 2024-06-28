<%@ include file="../init.jsp"%>
<%
    String requestFrom=ParamUtil.getString(request, "openfrom"); 
	String pushVariables="";
	
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	StringBuffer affiliates= new StringBuffer("(");
%>
<script type="text/javascript">
var requestFrom="";	
function selectAffiliate(affiliateIndex, affiliateName)
{
	checkAllRev(affiliateName);
	
}

function returnJavascript()
{
	var affiliates = "";
	if(requestFrom==="searchFilter")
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
		parent.window.setAffiliateSearchFor(affiliates);
		closePopup('affiliatesPopup');
	}
}

jQuery(document).ready(function() {
	 requestFrom="<%=requestFrom%>";
});

</script>

<div class="container-fluid">
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
	   checkbox,
	   table.affiliates.affiliateIndex,
	   table.affiliates.affiliateName"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="TROUBLETICKET_AFFILIATES.LIST" 
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1" addVisible="false" deleteVisible="false">
	
	<fnrender columnIndex="0"> 
		var checkBox = '<input type="checkbox" name="addItems" value="'+ row['affiliateIndex'] +'='+ row['affiliateName'] + '" onClick="checkAllRev(this);" />';
		return checkBox;
	</fnrender>
</alepo-datatable:datatable>
<div class="actions">
	<button id="save-button" type="submit" class="float-right" onClick="returnJavascript();">
	 <i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message:key="SAVE"/>
	</button>
	<button id="cancel-button" type="button" class="float-right" onClick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CLOSE"/>
	</button>
</div>
</div>