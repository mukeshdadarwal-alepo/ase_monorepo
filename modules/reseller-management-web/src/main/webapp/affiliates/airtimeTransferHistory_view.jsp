



<%@include file="../init.jsp"%>

<%
	String pushVariables="appFilter=1:1";
	String affiliateName = GetterUtil.getString(request.getParameter("affiliateName"));
	String serviceProviderName=PropsUtil.get("ServiceProviderName");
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
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0" 
	addVisible="false" 
	aaSorting="[[ 12, \"asc\" ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSerach="table.AirtimeTransferHistory.transactionDate"
	deleteVisible="false"
	usePostMethod="true" showUpdateLink="false">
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
  	return '<a href="javascript: ;;"  onclick="downloadReciept(\''+ row['historyIndex'] + '\');" ><liferay-ui:message key="VIEW_DOWNLOAD" /></a>';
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
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transfertype">
		<select id="transfertypeCheck" class="width80" style="display:none;">
					 <option value="in">In</option>
				</select>
		<select class="search width80" multiple="multiple" name="table.AirtimeTransferHistory.transfertype" searchcondition="transfertypeCheck" >
			<option value="0">Airtime (B-B)</option>
			<option value="2">Commission</option>
		</select>		
	</searchFieldHTML>
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transferFrom">
	<div class="input-group">
		<select id="transferFromAffiliateCheck" style="display:none;">
			<option value="in">In</option>
		</select>
		 <input class="search width-80 inp-bdr-0" readonly="readonly" id="transferFromAffiliates" type="text" value="" name="table.StockTransferNotes.TRANSFERFROM"   searchcondition="transferFromAffiliateCheck" />
		 <button id="affiliate-TRANSFERFROM-search" type="button" value="&nbsp;" onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_AFFILIATE"/>','<%=affListURL%>',700, 600);" class="btn btn-outline-primary mt-1">
				<i class="fa-solid fa-magnifying-glass"></i>
			</button>
	</div>		
	</searchFieldHTML>
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transferTo">
	<div class="input-group">
		<select id="transferToAffiliate"  style="display:none;">
					 <option value="in">In</option>
		</select>
		<input class="search width-80 inp-bdr-0" readonly="readonly" id="transferTo" type="text" value="" searchcondition="transferToAffiliate" name="table.StockTransferNotes.TRANSFERTO"/>		
		<button id="affiliate-TRANSFERTO-search" type="button" value="&nbsp;" onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_AFFILIATE"/>','<%=affListURL2%>',700, 600);" class="btn btn-outline-primary mt-1">
				<i class="fa-solid fa-magnifying-glass"></i>
			</button>
	</div>		
	</searchFieldHTML>
</alepo-datatable:datatable>

<script type="text/javascript">
function openAirTimePopUp(historyIndex){
	window.open('<%=generateAirTimeInvoice%>&historyIndex='+historyIndex);
}

jQuery(document).ready(function() {
    $("select[multiple]").multiSelect({
        oneOrMoreSelected: '*',
        showTooltip: true,
        selectableHeader: "<div class='custom-header'>Selectable items</div>",
        selectionHeader: "<div class='custom-header'>Selected items</div>"
    });
});   
</script>

<jsp:include page="airtimeReversals_list.jsp" />