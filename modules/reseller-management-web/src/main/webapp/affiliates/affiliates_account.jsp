<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="com.liferay.portal.kernel.model.Country"%>
<%@page import="com.liferay.portal.kernel.model.Region"%>
<%@page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.service.RegionServiceUtil"%>
<%@page import="java.util.ArrayList"%>
<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.model.Company"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>

<%
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	Affiliates affiliates = AffiliatesLocalServiceUtil.createAffiliates(0L);
	Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
	double walletBalance = 0d;
	AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.createAffiliateHierarchy(0L);
	PortletURL bankTableRenderURL =null;
	String billingPolicyName="";
	String planName="";
	String serviceName="";
	String ServiceOptionName="";
	String currencySymbol = "";
	String accountStatus="";
	double userPaymentBalance = 0d;
	double allocatedCreditLimit = 0d;
	double remainingCreditLimit = 0d;
	Boolean serviceProviderNameFlag = false;
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "Message.properties");
	currencySymbol = constantsMap.get("currencySymbol");
	Map<String, String> partnerTypes = ConfUtil.getInstance().getKeyValues("[PartnerType]", "Message.properties");
	Set<String> partnerKeySet = partnerTypes.keySet();
	Map<String, String> partnerSubTypes = ConfUtil.getInstance().getKeyValues("[PartnerSubType]", "Message.properties");
	
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
	
	
	Map<String, String[]> resultValuesCustomer = new HashMap<String, String[]>();
	Map<Long, String> activeScreenNamesMap = new HashMap<Long, String>();
		
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
	long plidVal1 = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewinvoice_WAR_billing");
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
 	
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
	//
	renderURL.setParameter("mvcPath", "/affiliates/view.jsp");
	//
	PortletURL	renderEdit = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderEdit.setWindowState(LiferayWindowState.NORMAL);
	renderEdit.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
	renderEdit.setParameter("CMD", "form");
	
	PortletURL	updateHierarchyRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateHierarchyRenderURL.setWindowState(LiferayWindowState.POP_UP);
	updateHierarchyRenderURL.setParameter("mvcPath", "/affiliates/update_hierarchy.jsp");
	updateHierarchyRenderURL.setParameter("CMD", "update");
	updateHierarchyRenderURL.setParameter("affiliateIndex", String.valueOf(recordId));
	
	PortletURL	airTimeTransferRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	airTimeTransferRenderURL.setWindowState(LiferayWindowState.POP_UP);
	airTimeTransferRenderURL.setParameter("mvcPath", "/affiliates/airTime_transfer.jsp");
	airTimeTransferRenderURL.setParameter("CMD", "airTimeTransfer");
	airTimeTransferRenderURL.setParameter("affiliateIndex", String.valueOf(recordId));
	
	PortletURL	bulkTransfer = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	bulkTransfer.setWindowState(LiferayWindowState.POP_UP);
	bulkTransfer.setParameter("mvcPath", "/affiliates/airTime_bulkTransfer.jsp");
	bulkTransfer.setParameter("CMD", "bulkTransfer");
	bulkTransfer.setParameter("affiliateIndex", String.valueOf(recordId));
	
	
	
	PortletURL	updateAccountStatusRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	if(recordId == 0L){
		actionURL.setParameter("CMD", "addAffiliate");
		actionURL.setParameter("generatePrimaryKey", "true");
		affiliates = AffiliatesLocalServiceUtil.createAffiliates(recordId);
		affiliateHierarchy.setAffiliateIndex(0L);
		affiliateHierarchy.setParentAffiliateIndex(0L);
		affiliateHierarchy.setNoOfChildAllowed(9999999);
		
	}else{
	 	actionURL.setParameter("CMD", "updateAffiliates");	
	 	affiliates = AffiliatesLocalServiceUtil.getAffiliates(recordId);
	 	affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliates.getAffiliateIndex());
	 	subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(String.valueOf(affiliates.getUserIndex())));

	 	bankTableRenderURL = PortletURLFactoryUtil.create(request ,"customerview_WAR_subscribermanagement", plidVal ,PortletRequest.RENDER_PHASE);
	 	bankTableRenderURL.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/subscriptionBanksForAffiliate.jsp");
	 	bankTableRenderURL.setParameter("CMD", "subscriptionBanksForAffiliate");
	 	bankTableRenderURL.setWindowState(LiferayWindowState.POP_UP);
	 	bankTableRenderURL.setParameter("recId", String.valueOf(affiliates.getUserIndex()));
		walletBalance =BankInstancesLocalServiceUtil.getWalletBalance(affiliates.getUserIndex());

		updateAccountStatusRenderURL.setWindowState(LiferayWindowState.POP_UP);
		updateAccountStatusRenderURL.setParameter("mvcPath", "/affiliates/update_AccountStatus.jsp");
		updateAccountStatusRenderURL.setParameter("CMD", "updateAccountStatus");
		updateAccountStatusRenderURL.setParameter("affiliateName", affiliates.getAffiliateName());

		// Multi-tenant: Construct ISP affiliate name from webId instead of portal-ext.properties
		// Note: 'company' variable is already available from <liferay-theme:defineObjects />
		String webId = company.getWebId();
		String serviceProviderName;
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
		serviceProviderNameFlag = serviceProviderName.equalsIgnoreCase(affiliates.getAffiliateName());
		activeScreenNamesMap = AffiliatesLocalServiceUtil.fetchActiveSystemUsersByAffiliateIndex(affiliates.getAffiliateIndex());
	}
	
	if (isAssociateAffiliateWithPlan)
	{
		userPaymentBalance = subscriber.getUserPaymentBalance();
		allocatedCreditLimit = subscriber.getMaxDebt(); 
	}
	else
	{
		userPaymentBalance = affiliates.getUserPaymentBalance();
		allocatedCreditLimit = affiliates.getCreditLimit();
	}
	remainingCreditLimit = userPaymentBalance>0 ? allocatedCreditLimit : Double.sum(userPaymentBalance, allocatedCreditLimit);
	
	AffiliateState[] values = AffiliateState.values();
	for (AffiliateState affiliateStatus : values)
    {
		if(affiliateStatus.getIntValue() == affiliates.getAccountStatus())
		{
			accountStatus = affiliateStatus.toString();
			break;
		}
	}
	
	List<AffiliateHierarchy> list = null;
	
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	String loggedInAffiliateId = "";
	int loggedInAffiliatePartnerType = 0;
	if(loggedInAffiliateIndex >0){
	
		loggedInAffiliateId = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex).getAffiliateName();
		loggedInAffiliatePartnerType = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex).getPartnerType();
	}
	AffiliateHierarchy affiliateH = null;
	if(recordId == 0L){
		if (loggedInAffiliateIndex > 0) {			
			affiliateH = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(loggedInAffiliateIndex);		
		}		
	}
	try{
		if (isAssociateAffiliateWithPlan)
		{
			billingPolicyName=BillingPolicyLocalServiceUtil.getBillingPolicyName(subscriber.getBillingPolicyIndex());
			planName=PlanLocalServiceUtil.getPlanName(subscriber.getProductIndex());
			List<ServicesTransactions> transactionList =ServicesTransactionsLocalServiceUtil.getServiceTransactionsBySubscriberIndex(subscriber.getSubscriberIndex());
		if(transactionList!=null && !transactionList.isEmpty())
		{
			serviceName=transactionList.get(0).fetchService().getServiceName();
			ServiceOptionName=transactionList.get(0).fetchServiceOption().getServiceOptionName();
		}
		}
	}catch(Exception e){

	}

	// Multi-tenant: Construct ISP affiliate name from webId instead of portal-ext.properties
	// Note: 'company' variable is already available from <liferay-theme:defineObjects />
	String ispName;
	String tenantWebId = company.getWebId();
	if (tenantWebId != null) {
		StringBuilder builder = new StringBuilder();
		int dotIndex = tenantWebId.indexOf('.');
		if (dotIndex > 0) {
			builder.append(tenantWebId, 0, dotIndex);
		} else {
			builder.append(tenantWebId);
		}
		builder.append("ISP");
		ispName = builder.toString();
	} else {
		ispName = "rootISP";
	}
	Affiliates ispAffiliate = AffiliatesLocalServiceUtil.getAffiliates(ispName);
	
	boolean haveSystemUsers = false;
	if(recordId != 0L){
	String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("systemaffiliateusers.count");
	sqlRoleQuery = sqlRoleQuery.replace("@affiliateIndex@",String.valueOf(recordId));
	 List<String> systemUserList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, null);
     	 haveSystemUsers = systemUserList.size() >0 ? true:false;
	}
	
	PortletURL	parentAffiliateRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	parentAffiliateRenderURL.setWindowState(LiferayWindowState.POP_UP);
	parentAffiliateRenderURL.setParameter("mvcPath", "/affiliates/popups/parentAffiliate_popup.jsp");
	parentAffiliateRenderURL.setParameter("CMD", "parentAffiliate");
	parentAffiliateRenderURL.setParameter("affiliateELE", "#parentAffiliateName");
	parentAffiliateRenderURL.setParameter("affiliateIndex",String.valueOf(recordId));
	
	// Set the company context for the entire page
	long currentCompanyId = themeDisplay.getCompanyId();
	CompanyThreadLocal.setCompanyId(currentCompanyId);
	
	// Fetch countries for the current company
	List<Country> countries = CountryLocalServiceUtil.getCompanyCountries(currentCompanyId, true);
	
	// Fetch regions for the selected country if editing
	List<Region> regions = new ArrayList<Region>();
	if(recordId != 0L && affiliates.getCountry() > 0) {
		regions = RegionServiceUtil.getRegions(affiliates.getCountry(), true);
	}
%>

<script type="text/javascript">

		
	function chkFields()
  	{
  		var ret = true;
  		if(ret == true && !checkPhoneNumbers()){
  			ret = false;
  		}

		if($('#affiliateName').val() != "") {
			var affiliateName = $('#affiliateName').val();

			$('.firstName').val(affiliateName);
			$('.lastName').val(affiliateName);

			ret = true;
		}
	
		$("label").remove(".errorFields");
		
		var affName = document.getElementById('affiliateName').value;
		if(affName == "" ){
			$('#affiliateName').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">This field is required.</label>');
			ret = false;		
		}
		if (!/^\S*$/.test(affName)) 
		{
			$('#affiliateName').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">No Spaces Allowed</label>');	
			ret = false;
		}
		if($('#partnerType').val() == "" ){
			$('#partnerType').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">This field is required.</label>');
			ret = false;		
		}
		if($('#phone').val() == "" ){			
			$('#phone').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">This field is required.</label>');
			ret = false;		
		}
		if($('#country').val() == 0  ){
			$('#country').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">This field is required.</label>');
			ret = false;		
		}		
		if($('#state').val() == 0){
			$('#state').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">This field is required.</label>');
			ret = false;
		}
		if($('#email').val() == ""){
			$('#email').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;">This field is required.</label>');
			ret = false;
		}
  		return ret;
  	}

	function checkPhoneNumbers() {
		return true;
	}

	function onSuccessExecute(data)
	{
		
		var statusCode = data.statusCode;
		var strFy = JSON.stringify(data.entity);
		var jsonObject= JSON.parse(strFy);
      	if(statusCode  == '0') {
			$.each(jsonObject, function(key, value){
		  		if(key == "AffiliateIndex") {
					window.location='<%=renderEdit%>&recId='+value;
		  			return false;
				}
			});
		}
	}
	
	
	// Handle country change to load regions and update phone formatter
	jQuery(function() {
		// Handle country change
		$('#country').on('change', function() {
			var countryId = $(this).val();
			var stateSelect = $('#state');

			// Clear state dropdown
			stateSelect.empty().append('<option value="">-- Select --</option>');

			if (countryId && countryId !== "") {
				// First, get the country details to update phone formatter
				Liferay.Service(
					'/country/get-country',
					{
						countryId: parseInt(countryId)
					},
					function(country) {
						if (country && country.a2) {
							// Update global tenant country ISO for phone formatter
							window.tenantCountryISO = country.a2;
							$('#tenantCountryISO').val(country.a2);
							$('meta[name="tenant-country-iso"]').attr('content', country.a2);

							console.log('Phone formatter country changed to: ' + country.a2);

							// Reinitialize phone formatter on all phone fields
							$('.phone-format').each(function() {
								$(this).removeData('phone-formatter-initialized');
								$(this).removeData('phone-config');
							});

							// Reinitialize phone formatter
							if (typeof PhoneFormatter !== 'undefined' && PhoneFormatter.init) {
								PhoneFormatter.init('.phone-format');
							}
						}
					}
				);

				// Then load regions for the selected country
				Liferay.Service(
					'/region/get-regions',
					{
						countryId: parseInt(countryId)
					},
					function(regions) {
						if (regions && regions.length > 0) {
							$.each(regions, function(index, region) {
								if (region.active) {
									stateSelect.append(
										'<option value="' + region.regionId + '">' +
										region.name + '</option>'
									);
								}
							});
						}
					}
				);
			}
		});
	});	
	
	
</script>

<script type="text/javascript">	
    var partnerSubTypes = new Array();
		<%for(Map.Entry<String,String> entry:partnerSubTypes.entrySet()){%>	   
	   partnerSubTypes['<%=entry.getKey()%>'] = '<%=entry.getValue()%>';
	<%}%>
	
	jQuery(document).ready(function() 
	{			
		<% 	if(recordId != 0L) {	%>
				var recId = '<%=recordId%>';
				$("#affiliateName").prop("readonly", true);
				makeAjaxSubmit('alepo-affiliates-fm', false, false);
				displayPage('<%=bankTableRenderURL%>');
		<%	} else { %>
				makeAjaxSubmit('alepo-affiliates-fm', false, true);
		<%	}	%>
		
		<%if(ispAffiliate==null){%>
			 $('#affiliateName').val('<%=ispName%>');
			 $('#affiliateName').prop("readonly", true);
	    <%}%>
		
			 $("#partnerType").change(function(){
				 populateSubtypes("");
		    }); 
		
		populateSubtypes('<%=affiliates.getPartnerSubType()%>');
         
    });
	
	function Close(){
		location.href='<%=renderURL.toString()%>';
	}
	
	function populateSubtypes(subtype)
	{
		$("#partnerSubType").html("");
		$("#partnerSubType").append(new Option("--Select--","skipValidation"));
		var partnerType = $("#partnerType").val(); 
		if(partnerType){
			var subtypes = partnerSubTypes[partnerType].split(",");		
			for (var i = 0; i < subtypes.length; i++) 	
			{   
		         if(subtype == subtypes[i]){
					$("#partnerSubType").append(new Option(subtypes[i], subtypes[i],true,true));
				 }
				 else
				 {
					$("#partnerSubType").append(new Option(subtypes[i], subtypes[i]));
				 }
			 }
		 }
	}
	
	function setDefaultValue(value,eleID){
		jQuery('#'+eleID).val(value);
	}
</script>
<%
PortletURL postPaymentURL= PortletURLFactoryUtil.create(request ,"customerview_WAR_subscribermanagement", plidVal ,PortletRequest.RENDER_PHASE);
postPaymentURL.setParameter("mvcPath", "/postpayment/postpayment_form.jsp");
postPaymentURL.setParameter("CMD", "form"); 
postPaymentURL.setWindowState(LiferayWindowState.POP_UP);
postPaymentURL.setParameter("recId", String.valueOf(subscriber.getSubscriberIndex()));
postPaymentURL.setParameter("userId",subscriber.getSubscriberId());
postPaymentURL.setParameter("userType","1");
postPaymentURL.setParameter("isAffiliate","true");
postPaymentURL.setParameter("associateAffiliateWithPlan",associateAffiliateWithPlan);

%>
<div class="card">
  <form id="alepo-affiliates-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
    <h4 class="alepo-card-header generic-text-color">
            <alepo-core:message key="AFFILIATES_INFORMATION"/>
    </h4>
    <div class="alepo-card-body border-bottom card-border-color">
    	<% if(recordId != 0L){%>
        	<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=affiliates.getUserIndex() %>"/>
        <%}%>
        <alepo-core:div class="taglib-search-iterator pt-2 row px-4">
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="AFFILIATE_NAME"  dependson="affiliateName"/></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  id="affiliateName" name="affiliateName" class=""  value="<%=affiliates.getAffiliateName() %>"/>
                    <div id="AffiliateNameViewer"></div>
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row" dependson="address">
                    <label><alepo-core:message key="ADDRESS" /></label>
                </alepo-core:div>
                <alepo-core:div class="row" dependson="address">
                    <alepo-core:textarea name="address" class="" ><%=affiliates.getAddress() %></alepo-core:textarea>
                </alepo-core:div>
            </alepo-core:div>

			<%if(affiliates.getAffiliateIndex()==0){ %>
			<alepo-core:div class="col-md-6">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="PARENT_AFFILIATE"  dependson="parentAffiliateIndex"/></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                <div class="search-input-container">
                    <%if(affiliateH == null){%>
                        <input type="text"  name="parentAffiliateName"  id="parentAffiliateName">
                    <%}else{ %>
                    <input type="text"  name="parentAffiliateName" id="parentAffiliateName" value="<%=affiliateH.getAffiliateName()%>" readonly>
                    <%}%>
                    <button id="parent-affiliate-assign" type="button" class="search-icon-button" value="&nbsp;"
                    onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_PARENT_AFFILIATE"/>','<%=parentAffiliateRenderURL%>',800,750);">
					<i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
			    </div>
                </alepo-core:div>
            </alepo-core:div>
			<%}else{%>
			<alepo-core:div class="col-md-6 pb-4 pt-2">
                <alepo-core:div class="row" dependson="parentAffiliateIndex">
					<label><alepo-core:message key="PARENT_AFFILIATE"  dependson="parentAffiliateIndex"/></label>
					<%if(affiliateHierarchy.getParentAffiliateIndex()==0 ){%>
                        <span> </span>
                    <%}else{%>
                        <span style="margin-left:3%"><%=AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex()).getAffiliateName()  %> </span>

                    <%} if(affiliates.getAffiliateIndex() != loggedInAffiliateIndex){ %>
						&nbsp;&nbsp;
	                    <span>
	                        <a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="UPDATEHIERARCHY"/>', '<%=updateHierarchyRenderURL %>',550,320);  return false;">
	                                <alepo-core:message key="UPDATEHIERARCHY"/>
	                                </a>
	                    </span>
                    <%}%>
                </alepo-core:div>
            </alepo-core:div>
			<%}%>

            <% if (recordId != 0L )  { %>
            <alepo-core:div class="col-md-6 pb-4 pt-2">
	           <alepo-core:div class="row">
	                    <label><alepo-core:message key="affiliates_accountStatus" /></label>
	                    <span class="<%=accountStatus%>" style="margin-left:3%"><%=accountStatus %></span>
	                    <% if(loggedInAffiliateIndex <= 0 && !serviceProviderNameFlag
	                     ){%>
						 &nbsp;
						<i class="fa-solid fa-pen-to-square" id="affiliates_accountStatus" onclick="javascript:modalPopup('<liferay-ui:message key="UPDATEAFFILIATESTATUS"/>','<%=updateAccountStatusRenderURL%>',500,290);"></i>
	                    <% }%>
               </alepo-core:div>
           	 </alepo-core:div>
            <%}%>

            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="PARTNER_TYPE"  dependson="partnerType"/></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:select name="partnerType"  id="partnerType" class="" >
                    <%if(recordId == 0L || !haveSystemUsers){%>
                        <option value="">--Select--</option>
                    <%for (Iterator<String> iterator = partnerKeySet.iterator(); iterator.hasNext();)
                        {
                            String key = iterator.next();
                    %>
                            <option <%=(affiliates.getPartnerType()+"").equals(key) ? "selected" : ""%> value="<%=key%>"><%=partnerTypes.get(key)%></option>
                    <%   }   %>
                    <%} else if(recordId != 0L){%>
                        <option value="<%=affiliates.getPartnerType()%>"><%=partnerTypes.get(affiliates.getPartnerType()+"")%></option>
                <%}%>
                    </alepo-core:select>
                </alepo-core:div>
             </alepo-core:div>

             <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row" dependson="zip">
                    <label><alepo-core:message key="ZIP_CODE" /></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  name="zip" class="digits" value="<%=GetterUtil.getString(affiliates.getZip())%>" />
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row" >
                   <alepo-core:span dependson="partnerSubType">
                   <label><alepo-core:message key="PARTNER_SUB_TYPE"  /></label>
                   </alepo-core:span>
               </alepo-core:div>
                <alepo-core:div class="row" >
                    <alepo-core:select name="partnerSubType"  id="partnerSubType" dependson="partnerSubType" >
                    </alepo-core:select>
                </alepo-core:div>
              </alepo-core:div>
              <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row"  >
                    <label><alepo-core:message key="COUNTRY" dependson="country"/></label>
                </alepo-core:div>
                <alepo-core:div class="row"  >
                    <alepo-core:select name="country"  id="country" class="" >
                        <option value="">-- Select --</option>
                        <% for (Country country : countries) { %>
                            <option value="<%= country.getCountryId() %>" <%= affiliates.getCountry() == country.getCountryId() ? "selected" : "" %>>
                                <%= country.getName(locale) %>
                            </option>
                        <% } %>
                    </alepo-core:select>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2" dependson="email">
                <alepo-core:div class="row" >
                    <label><alepo-core:message key="EMAIL" dependson="email"/><font color="red">*</font></label>
                </alepo-core:div>
                <alepo-core:div class="row" >
                    <alepo-core:input id="email" name="email" class="email" value="<%=affiliates.getEmail() %>"/>
                </alepo-core:div>
             </alepo-core:div>
             <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="STATE" dependson="state"/></label>
                </alepo-core:div>
                <alepo-core:div class="row" >
                    <alepo-core:select name="state"  id="state" class="" >
                        <option value="">-- Select --</option>
                        <% 
                        // Convert stored state (regionId as String) to Long for comparison
                        Long storedStateId = 0L;
                        try {
                            if(affiliates.getState() != null && !affiliates.getState().isEmpty()) {
                                storedStateId = Long.parseLong(affiliates.getState());
                            }
                        } catch(NumberFormatException e) {
                            // State might be stored as name, handle gracefully
                            storedStateId = 0L;
                        }
                        
                        for (Region region : regions) { 
                            if(region.isActive()) {
                        %>
                            <option value="<%= region.getRegionId() %>" <%= storedStateId == region.getRegionId() ? "selected" : "" %>>
                                <%= region.getName() %>
                            </option>
                        <% 
                            }
                        } 
                        %>
                    </alepo-core:select>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2" >
                <alepo-core:div class="row"  dependson="phone">
                    <label><alepo-core:message key="PHONE" dependson="phone"  /></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  name="phone" id="phone" maxlength="14" class="phoneTenant phone-format"  value="<%=affiliates.getPhone() %>"/>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row" dependson="city">
                    <label><alepo-core:message key="CITY" /></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  name="city" class="" value="<%=affiliates.getCity() %>"/>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2" >
                <alepo-core:div class="row">
                    <label><alepo-core:message key="AFFILIATE_COMMISSION"  dependson="affiliateCommission"/>&nbsp;(%)</label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  name="affiliateCommission" max="100" min="0" class="number" value="<%=affiliates.getAffiliateCommission() %>"/>
                </alepo-core:div>
			</alepo-core:div>

                <% if (recordId != 0L) { %>
				<alepo-core:div class="col-md-6 pb-2" >
                  <alepo-core:div class="row" dependson="assignTicketOnEscalationTo">
                    <label><alepo-core:message key="assign_Ticket_On_Escalation_To" /></label>
                  </alepo-core:div>
                  <alepo-core:div class="row" dependson="assignTicketOnEscalationTo">
                    <alepo-core:select name="assignTicketOnEscalationTo"  id="assignTicketOnEscalationTo" >
                        <option value="0"></option>
                        <%for (Map.Entry<Long, String> entry : activeScreenNamesMap.entrySet()) { %>
                        <option <%=(affiliates.getAssignTicketOnEscalationTo()==entry.getKey()) ? "selected" : ""%> value="<%=entry.getKey()%>"><%=entry.getValue()%></option>
                        <%}%>
                    </alepo-core:select>
				  </alepo-core:div>
				</alepo-core:div>
                <%}%>

            <alepo-core:div class="col-md-6 pb-4">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="NO_OF_CHILDS_ALLOWED"  dependson="noOfChildAllowed"/></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  id="noOfChildAllowed" name="noOfChildAllowed" class="digits" value="<%=affiliateHierarchy.getNoOfChildAllowed() %>"/>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-12 px-0">
               <div class="row">
               <hr class="line-seperator"><a class="seperator"  href="javascript: return false;"><label><liferay-ui:message key="AFFILIATE_DETAILS_ACCOUNT_DETAILS"/></label></a>
               </div>
			   <alepo-core:div class="row">
                  <%  if (recordId != 0L){
                     if (isAssociateAffiliateWithPlan){%>
                  <alepo-core:div class="col-md-6 pb-2" >
                     <alepo-core:div class="row ml-1" dependson="billingPolicyIndex">
                        <label style="width:40%"><alepo-core:message key="AFFILIATE_DETAILS_ASSOCIATE_ACCOUNT"/></label>
                        <%=billingPolicyName%>
                     </alepo-core:div>
                  </alepo-core:div>
                  <alepo-core:div class="col-md-6 pb-2" >
                     <alepo-core:div class="row" dependson="productName">
                        <label style="width:40%"><alepo-core:message key="PRODUCT_NAME"/></label>
                        <%=planName %>
                     </alepo-core:div>
                  </alepo-core:div>
                  <% }%>
                  <% }else{%>
                  <alepo-core:div class="col-md-12 pb-2">
                     <jsp:include page="/wizard/product_details.jsp" />
                  </alepo-core:div>
                  <% }%>
         <%  if (recordId != 0L){%>
		 <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row ml-1">
                    <label style="width:40%"><alepo-core:message key="CREDITTRANSFER_PAYMENT_BALANCE" /></label>
					<%=currencySymbol%><alepo-core:span id="afftotalBalance" currencyFormat="true" > <%=userPaymentBalance%></alepo-core:span>&nbsp;

               <%if(affiliates.getAffiliateIndex() != loggedInAffiliateIndex){%>
               <alepo-core:span class="pl-2" dependson="PostPayment">
                  <a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="ACCOUNT_ADJUSTMENT"/>', '<%=postPaymentURL %>',500,600);  return false;"><alepo-core:message key="ACCOUNT_ADJUSTMENT"/></a>
               </alepo-core:span>
               <%}%>

      </alepo-core:div>
            </alepo-core:div>
			<%if (isAssociateAffiliateWithPlan){%>
			<alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label style="width:40%"><alepo-core:message key="Service" /></label>
                    <%=serviceName%>
                </alepo-core:div>
            </alepo-core:div>
			<%}%>

			<alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row ml-1">
                    <label style="width:40%"><alepo-core:message key="ALLOCATED_CREDIT_LIMIT" /></label>
                    <%=currencySymbol%><alepo-core:span  id="affMaxl" currencyFormat="true" ><%=allocatedCreditLimit%> </alepo-core:span>
                </alepo-core:div>
            </alepo-core:div>
			<%if (isAssociateAffiliateWithPlan){%>
			<alepo-core:div class="col-md-6">
                <alepo-core:div class="row">
                    <label style="width:40%"><alepo-core:message key="Service Option" /></label>
                    <%=ServiceOptionName%>
                </alepo-core:div>
            </alepo-core:div>
			<%}%>

			<alepo-core:div class="col-md-6 pb-4">
                <alepo-core:div class="row ml-1">
                    <label style="width:40%"><alepo-core:message key="REMAINING_CREDIT_LIMIT" /></label>
                    <%=currencySymbol%><alepo-core:span id="affMaxR"  currencyFormat="true" ><%=remainingCreditLimit%></alepo-core:span>
                </alepo-core:div>
            </alepo-core:div>
			<%--Added following changes for JIRA SER-7596 --%>
            <%	if (!(loggedInAffiliatePartnerType == 3 && loggedInAffiliateId!=null &&  !loggedInAffiliateId.equals(affiliates.getAffiliateName()) ))
               { %>
			<alepo-core:div class="col-md-6 pb-4">
                <alepo-core:div class="row">
                    <label style="width:40%"><alepo-core:message key="AIRTIME_Wallet" /></label>
                   <a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="AIRTIME_TRANSFER"/>', '<%=airTimeTransferRenderURL %>',550,460,'airtimeTransferPopup');  return false;"><alepo-core:message key="AIRTIME_TRANSFER"/></a>
				   / <a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="WALLET_BULK_TRANSFER"/>', '<%=bulkTransfer %>',700,480);  return false;"><alepo-core:message key="WALLET_BULK_TRANSFER"/></a>
				</alepo-core:div>
            </alepo-core:div>
			<% } %>
			<alepo-core:div class="col-md-12 px-0" dependson="bankChart">
                <div id="content-panel"></div>
            </alepo-core:div>
			<%	} %>
			</alepo-core:div>
			</div>
		 </alepo-core:div>
		 </alepo-core:div>
      <alepo-core:div class="actions alepo-card-footer mx-2">
         <%	if (recordId == 0L ) 
            { %>
         <% if(affiliateH == null || (affiliateH != null && affiliateH.getNoOfChildAllowed()>0) && isShowable("save")){%>
         <alepo-core:submit  id="save-button" class="submitbutton" languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return chkFields();" dependson="save"/>
         <%}%>
         <%	} 
            else 
            { %>
         <input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliates.getAffiliateIndex() %>" />
         <input type="hidden" name="<portlet:namespace/>firstName" class="firstName"/>
         <input type="hidden" name="<portlet:namespace/>lastName" class="lastName" />
         <% if(isShowable("update")){ %>
         	<alepo-core:submit  id="update-button" class="submitbutton" iconClass="fa-solid fa-floppy-disk btn-icon"  languageKey="UPDATE"  onclick="return chkFields();" dependson="update"/>
         	<%} %>
         <%	}	%>
		 <button id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><alepo-core:message key="RESET" />
		  </button>
         <alepo-core:button id="cancel-button" class="back-button" iconClass="fa-solid fa-xmark btn-outline-icon" languageKey="CANCEL_BUTTON" onclick="Close()"  />
      </alepo-core:div>
   </form>
</div>