<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.AirtimeTransferHistory"/>
<jsp:directive.page  import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.Arrays"/>
<%@page import="com.alepo.product.ase.model.SystemConfigurations"%>	
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<alepo-core:help name="airtimeTransferHistory-guide"/>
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
	
	PortletURL affListURL = renderResponse.createRenderURL();
	affListURL.setParameter("struts_action", "/ase/affiliates_view");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);	
	affListURL.setParameter("affiliateDisplayELE", "#transferFromAffiliates");
	
	PortletURL affListURL2 = renderResponse.createRenderURL();
	affListURL2.setParameter("struts_action", "/ase/affiliates_view");
	affListURL2.setParameter("CMD", "affiliateList");	
	affListURL2.setWindowState(LiferayWindowState.POP_UP);	
	affListURL2.setParameter("affiliateDisplayELE", "#transferTo");
	
	ResourceURL generateAirTimeInvoice = renderResponse.createResourceURL();
	generateAirTimeInvoice.setParameter("CMD", "generateAirtimeInvoice");
	generateAirTimeInvoice.setParameter("struts_action", "/ase/affiliates_view");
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
	hidddenColumnsIndex="0" 
	addVisible="false" 
	aaSorting="[[ 12, \"asc\" ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSerach="table.AirtimeTransferHistory.transactionDate"
	deleteVisible="false" showUpdateLink="false">
	<fnrender columnIndex="1">
		if(oObj.aData[1] == '0')
		{
			return 'Airtime (B-B)';
		}
		else if(oObj.aData[1] == '1')
		{
			return 'Airtime (B-C)';
		}
		else if(oObj.aData[1] == '2')
		{
			return 'Commission'
		}
	</fnrender>
  <fnrender columnIndex="4">
        return '<%=currencySymbol%>' + ' ' + oObj.aData[4];
  </fnrender>
  <fnrender columnIndex="5">
        return '<%=currencySymbol%>' + ' ' + oObj.aData[5];
  </fnrender>
  <fnrender columnIndex="14">
    return "<a href='javascript:;;' onclick=openAirTimePopUp('"+oObj.aData[0]+"');><liferay-ui:message key="VIEW_DOWNLOAD" /></a>";
  </fnrender>
  
  <fnrender columnIndex="6">	

    <%for(String role : allowedRoles){%>	

 	

		if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	

   return oObj.aData[6];	

   }	

   <%}%>	

    <%for(String role : allowedRoles){%>	

   if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	

   return oObj.aData[6] = "N.A.";	

   }	

    <%}%>	

    if(oObj.aData[3] === '<%=affiliateName%>' )	

		{	

			return oObj.aData[6] = "N.A.";	

		}	

      else if(oObj.aData[2] === '<%=affiliateName%>')	

   {	

     return oObj.aData[6];	

   }	

 	

	</fnrender>	

	<fnrender columnIndex="7">	

    <%for(String role : allowedRoles){%>	

   		

		if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	

   return oObj.aData[7];	

   }	

   	

   <%}%>	

   	

       <%for(String role : allowedRoles){%>	

   if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	

   return oObj.aData[7] = "N.A.";	

   }	

    <%}%>	

    	

    if(oObj.aData[3] === '<%=affiliateName%>')	

		{	

			return oObj.aData[7] = "N.A.";	

		}	

      else if(oObj.aData[2] === '<%=affiliateName%>')	

   {	

     return oObj.aData[7];	

   } 	

   	

  	

	</fnrender>	

	<fnrender columnIndex="8">	

    <%for(String role : allowedRoles){%>	

   		

		if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	

   return oObj.aData[8];	

  	

   }	

   <%}%>	

   	

       <%for(String role : allowedRoles){%>	

   if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	

   return oObj.aData[8] = "N.A.";	

   }	

    <%}%>	

    if(oObj.aData[2] == '<%=affiliateName%>')	

		{	

			return oObj.aData[8] = "N.A.";	

		}	

   else if(oObj.aData[3] == '<%=affiliateName%>')	

   {	

     return oObj.aData[8];	

   } 	

   	

	</fnrender>	

	<fnrender columnIndex="9">	

    <%for(String role : allowedRoles){%>	

   		

		if("<%=rbaUtility.hasRole(role, user.getUserId())%>" !== "false" ){	

   return oObj.aData[9];	

  	

   }	

   <%}%>	

   	

       <%for(String role : allowedRoles){%>	

   if("<%=rbaUtility.hasRole(role, user.getUserId())%>" === "false"){	

   return oObj.aData[6] = "N.A.";	

   }	

    <%}%>	

    	

    if(oObj.aData[2] == '<%=affiliateName%>')	

		{	

			return oObj.aData[9] = "N.A.";	

		}	

      else if(oObj.aData[3] == '<%=affiliateName%>')	

   {	

     return oObj.aData[9];	

   } 	

 	

	</fnrender>

  
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transfertype">
		<select id="transfertypeCheck"  style="display:none;">
					 <option value="in">In</option>
				</select>
		<select class="search" multiple="multiple" name="table.AirtimeTransferHistory.transfertype" searchcondition="transfertypeCheck" style="max-width:256px;width:150px;">
			<option value="0">Airtime (B-B)</option>
			<option value="2">Commission</option>
		</select>		
	</searchFieldHTML>
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transferFrom">
		<select id="transferFromAffiliateCheck" style="display:none;">
			<option value="in">In</option>
		</select>
		 <input class="search" readonly="readonly" id="transferFromAffiliates" type="text" value="" name="table.StockTransferNotes.TRANSFERFROM"   searchcondition="transferFromAffiliateCheck" />
		<input id="affiliate-TRANSFERFROM-search" class="search-button" type="button" value="&nbsp;" onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');"/>	
	</searchFieldHTML>
	<searchFieldHTML columnName="table.AirtimeTransferHistory.transferTo">
		<select id="transferToAffiliate"  style="display:none;">
					 <option value="in">In</option>
		</select>
		<input class="search" readonly="readonly" id="transferTo" type="text" value="" searchcondition="transferToAffiliate" name="table.StockTransferNotes.TRANSFERTO"/>		
		<input id="affiliate-TRANSFERTO-search" class="search-button" type="button" value="&nbsp;" onclick="javascript:modalPopup('Select Affiliate','<%=affListURL2%>');"/>		
	</searchFieldHTML>
</alepo-datatable:datatable>

<script type="text/javascript">
function openAirTimePopUp(historyIndex){
	window.open('<%=generateAirTimeInvoice%>&historyIndex='+historyIndex);
}

jQuery(document).ready(function(){
		$("select[name=table.AirtimeTransferHistory.transfertype]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
   });
</script>

<jsp:include page="airtimeReversals_list.jsp" />