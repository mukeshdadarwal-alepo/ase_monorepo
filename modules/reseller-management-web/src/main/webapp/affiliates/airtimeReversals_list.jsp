



<%@ include file="../init.jsp"%>





<%
	String pushVariables="appFilter=1:1";
	long affiliateIndex = GetterUtil.getLong(request.getParameter("affiliateIndex"), 0);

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
	if(affiliateIndex ==0)
		affiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
     
	if(affiliateIndex > 0)
	{
		Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
		pushVariables+=",table.airtimereversals.creditedTo:"+affiliate.getUserIndex();
		isFilterAllowed = true;
	}

	ResourceURL generateAirTimeReverseInvoice = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	generateAirTimeReverseInvoice.setParameter("CMD", "generateAirtimeReverseInvoice");
	generateAirTimeReverseInvoice.setParameter("generateOperation", "generateAirtimeReverseInvoice");
	generateAirTimeReverseInvoice.setParameter("downloadRequest", "downloadRequest");
	generateAirTimeReverseInvoice.setParameter("fileName", "fileName");
	generateAirTimeReverseInvoice.setParameter("responseAttribute", "pdfFile");

    Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
	String searchColumns="[d]table.airtimereversals.TRANSACTIONDATE";
    Map<String,String>  affiliateMap=new LinkedHashMap<String,String>();
	 if(!isFilterAllowed) {
			affiliateMap.put(serviceProviderName, serviceProviderName);	
      searchColumns+=",table.affiliates.AFFILIATENAME,"; 	
	}	
%>

<script type="text/javascript">
function downloadReciept(airtimeReversalIndex){
		window.open('<%=generateAirTimeReverseInvoice%>&airtimeReversalIndex='+airtimeReversalIndex);
		return false;
    }
    
</script>

 <alepo-datatable:datatable tableIdentifier="oTableAirtimeReversalTransferHistory"	
	datatableColumns="
  table.airtimereversals.AIRTIMEREVERSALINDEX,
  table.affiliates.AFFILIATENAME,
  table.users.userId,
  table.dispatchorderdetail.ITEMTOTAL,
  [d]table.airtimereversals.TRANSACTIONDATE,
  table.airtimereversals.REMARK,
  Download
  "
	searchColumns="<%=searchColumns%>"
	queryId="reversalairtimedetails.list" 
	pushVariables="<%=pushVariables%>"	
	languageKeyPrefix="AirtimeReversals"
	entityClass="<%=AirtimeReversals.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addVisible="false" 
	aaSorting="[[ 4, \"desc\" ]]"
	deleteVisible="false" 
	showUpdateLink="false">
  <fnrender columnIndex="3">
        return '<%=currencySymbol%>' + ' ' + row['ITEMTOTAL'];
  </fnrender>
  <fnrender columnIndex="6"> 
			return '<a href="javascript: ;;"  onclick="downloadReciept(\''+ row['AIRTIMEREVERSALINDEX'] + '\');" > Download </a>';
	</fnrender>
</alepo-datatable:datatable>






  