



<%@include file="../init.jsp"%>

<%
	String pushVariables="appFilter=1:1";
	String affiliateName = GetterUtil.getString(request.getParameter("affiliateName"));

	// Multi-tenant: Construct ISP affiliate name from webId instead of portal-ext.properties
	// Note: 'company' variable is already available from <liferay-theme:defineObjects />
	String serviceProviderName;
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
		serviceProviderName = builder.toString();
	} else {
		serviceProviderName = "rootISP";
	}

	boolean isFilterAllowed=false;
	if(!affiliateName.equalsIgnoreCase(""))
	{
			pushVariables+=",table.AirtimeTransferHistory.transferFrom:"+affiliateName+",table.AirtimeTransferHistory.transferTo:"+affiliateName+":or";
			
		isFilterAllowed = true;
	}
	else if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    affiliateName=affiliate.getAffiliateName();
        pushVariables+=",table.AirtimeTransferHistory.transferFrom:"+affiliateName+",table.AirtimeTransferHistory.transferTo:"+affiliateName+":or";
	    isFilterAllowed = true;		
	}
	
	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/affiliates/popups/affiliates_popup.jsp");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);	
	affListURL.setParameter("affiliateDisplayELE", "#transferFromAffiliates");
	
	PortletURL affListURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL2.setParameter("mvcPath", "/affiliates/popups/affiliates_popup.jsp");
	affListURL2.setParameter("CMD", "affiliateList");	
	affListURL2.setWindowState(LiferayWindowState.POP_UP);	
	affListURL2.setParameter("affiliateDisplayELE", "#transferTo");
	
	ResourceURL generateAirTimeInvoice = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	generateAirTimeInvoice.setParameter("CMD", "generateAirtimeInvoice");
	generateAirTimeInvoice.setParameter("generateOperation", "generateAirtimeInvoice");
	generateAirTimeInvoice.setParameter("downloadRequest", "downloadRequest");
	generateAirTimeInvoice.setParameter("fileName", "fileName");
	generateAirTimeInvoice.setParameter("responseAttribute", "pdfFile");
    Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
	String searchColumns="[d]table.AirtimeTransferHistory.transactionDate,table.AirtimeTransferHistory.transfertype";
    Map<String,String>  affiliateMap=new LinkedHashMap<String,String>();
	 if(!isFilterAllowed) {
			affiliateMap.put(serviceProviderName, serviceProviderName);	 	
		    searchColumns+=",table.AirtimeTransferHistory.transferFrom,";
			searchColumns+="table.AirtimeTransferHistory.transferTo";
	}	
	
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();	
	List<String> allowedRoles = Arrays.asList(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "misc", "AllowedRoleToViewAffiliateBalance").split(","));


%>
<alepo-datatable:datatable tableIdentifier="oTableAirtimeTransferHistory"	
	datatableColumns="
		table.AirtimeTransferHistory.historyIndex,
	    table.AirtimeTransferHistory.transfertype,
		table.AirtimeTransferHistory.transferFrom,
		table.AirtimeTransferHistory.transferTo,
		table.AirtimeTransferHistory.balanceTransferred,
		table.AirtimeTransferHistory.transferFee,
		table.AirtimeTransferHistory.senderOldBalance,	
		table.AirtimeTransferHistory.senderNewBalance,
		table.AirtimeTransferHistory.receiverOldBalance,	
		table.AirtimeTransferHistory.receiverNewBalance,
		table.AirtimeTransaction.senderMobile,
		table.AirtimeTransaction.receiverMobile,
		[d]table.AirtimeTransferHistory.transactionDate,
		table.AirtimeTransferHistory.remark,
		download
		"
	searchColumns="<%=searchColumns%>"
	queryId="AIRTIMETRANSFERHISTORY.LIST" 
    pushVariables="<%=pushVariables%>"	
	languageKeyPrefix="AirtimeTransferHistory"
	entityClass="<%=AirtimeTransferHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="0" 
	addVisible="false" 
	aaSorting="[[ 12, \"asc\" ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSearch="table.AirtimeTransferHistory.transactionDate"
	deleteVisible="false"
	usePostMethod="true" showUpdateLink="false">
	<searchColumnValues columnName="table.AirtimeTransferHistory.transfertype">
	[multiselect]=All,0=Airtime (B-B),2=Commission
	</searchColumnValues>
	<fnrender columnIndex="1">
		if(row['transfertype'] == '0')
		{
			return 'Airtime (B-B)';
		}
		else if(row['transfertype'] == '1')
		{
			return 'Airtime (B-C)';
		}
		else if(row['transfertype'] == '2')
		{
			return 'Commission'
		}
	</fnrender>
  <fnrender columnIndex="4">
        return '<%=currencySymbol%>' + ' ' + row['balanceTransferred'];
  </fnrender>
  <fnrender columnIndex="5">
        return '<%=currencySymbol%>' + ' ' + row['transferFee'];
  </fnrender>
  <fnrender columnIndex="14">
  	return '<a href="javascript: ;;"  onclick="downloadHistoryReciept(\''+ row['historyIndex'] + '\');" ><liferay-ui:message key="VIEW_DOWNLOAD" /></a>';
  </fnrender>
  
  <fnrender columnIndex="6">	
	    <%for(String role : allowedRoles){%>	
			if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	
	   			return row['senderOldBalance'];	
		   	}	
	   <%}%>	
	
	    <%for(String role : allowedRoles){%>	
	   		if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	
	   			return row['senderOldBalance'] = "N.A.";	
	   		}	
	    <%}%>	
	
	    if(row['transferTo'] === '<%=affiliateName%>' )	
		{	
			return row['senderOldBalance'] = "N.A.";	
		}else if(row['transferFrom'] === '<%=affiliateName%>')	
	   	{	
	     	return row['senderOldBalance'];	
		}	
	</fnrender>	

	<fnrender columnIndex="7">	
	    <%for(String role : allowedRoles){%>	
			if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	
	   			return row['senderNewBalance'];	
	   		}	
	   	<%}%>
	   		
	    <%for(String role : allowedRoles){%>	
	  		 if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	
	   			return row['senderNewBalance'] = "N.A.";	
	   		}	
	    <%}%>	
	
	    if(row['transferTo'] === '<%=affiliateName%>')	
		{	
			return row['senderNewBalance'] = "N.A.";	
		}else if(row['transferFrom'] === '<%=affiliateName%>')	
	   	{	
	     	return row['senderNewBalance'];	
	   	} 	
	</fnrender>	

	<fnrender columnIndex="8">	
	    <%for(String role : allowedRoles){%>	
			if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	
	   			return row['receiverOldBalance'];	
		   }	
	    <%}%>	
	
	    <%for(String role : allowedRoles){%>	
	   		if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	
	   			return row['receiverOldBalance'] = "N.A.";	
	   		}	
	    <%}%>	
	
	    if(row['transferFrom'] == '<%=affiliateName%>')	
		{	
			return row['receiverOldBalance'] = "N.A.";	
		}else if(row['transferTo'] == '<%=affiliateName%>')	
	    {	
	     	return row['receiverOldBalance'];	
	   	} 	
	</fnrender>	

	<fnrender columnIndex="9">	
	    <%for(String role : allowedRoles){%>	
			if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	
			    return row['receiverNewBalance'];	
	   		}	
	   	<%}%>	
	
	    <%for(String role : allowedRoles){%>	
		    if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	
	   			return row['senderOldBalance'] = "N.A.";	
	   		}	
	    <%}%>	
	  	
	    if(row['transferFrom'] == '<%=affiliateName%>')	
		{	
				return row['receiverNewBalance'] = "N.A.";	
		}else if(row['transferTo'] == '<%=affiliateName%>')	
	   	{	
	     	return row['receiverNewBalance'];	
	   	} 	
	</fnrender>
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transferFrom">
	<div class="input-group">
		<select id="transferFromAffiliateCheck" style="display:none;">
			<option value="in">In</option>
		</select>
		<alepo-core:buttonsearch id="transferFromAffiliates" class="search" readOnly="readonly" buttonId="affiliate-TRANSFERFROM-search" buttonClass="" name="table.AirtimeTransferHistory.TRANSFERFROM"   searchcondition="transferFromAffiliateCheck" popuptitle="SELECT_AFFILIATE" modalurl="<%=affListURL.toString()%>" popupwidth="700" popupheight="600" popupId="affiliatesPopup" />
	</div>		
	</searchFieldHTML>
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transferTo">
	<div class="input-group">
		<select id="transferToAffiliate"  style="display:none;">
					 <option value="in">In</option>
		</select>
		<alepo-core:buttonsearch id="transferTo" class="search" readOnly="readonly" buttonId="affiliate-TRANSFERTO-search"  buttonClass="" searchcondition="transferToAffiliate" name="table.AirtimeTransferHistory.TRANSFERTO" popuptitle="SELECT_AFFILIATE" modalurl="<%=affListURL2.toString()%>" popupwidth="700" popupheight="600" popupId="affiliatesPopup" />
	</div>		
	</searchFieldHTML>
</alepo-datatable:datatable>

<script type="text/javascript">
function downloadHistoryReciept(historyIndex){
	window.open('<%=generateAirTimeInvoice%>&historyIndex='+historyIndex);
	return false;
}

function openAirTimePopUp(historyIndex){
	window.open('<%=generateAirTimeInvoice%>&historyIndex='+historyIndex);
}

jQuery(document).ready(function() {
    $("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
});
</script>

<jsp:include page="airtimeReversals_list.jsp" />