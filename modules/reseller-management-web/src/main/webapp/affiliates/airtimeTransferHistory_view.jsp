



<%@ include file="../init.jsp"%>


	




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
	generateAirTimeInvoice.setParameter("mvcPath", "/ase/affiliates_view");//TODO : No mvcpath present in tiles def file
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
YOUR_PLACEHOLDER_VALUE

<script type="text/javascript">
function openAirTimePopUp(historyIndex){
	window.open('<%=generateAirTimeInvoice%>&historyIndex='+historyIndex);
}

jQuery(document).ready(function(){
		$("select[name=table.AirtimeTransferHistory.transfertype]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
   });
</script>

<jsp:include page="airtimeReversals_list.jsp" />