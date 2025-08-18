<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.Country"%>
<%@page import="com.liferay.portal.kernel.model.Region"%>
<%@page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.service.RegionServiceUtil"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>

<!-- Include Tenant Country Configuration -->
<%@ include file="../tenant-country-config.jsp" %>

<!-- Include Phone Formatter CSS and JavaScript -->
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/phone-formatter.css">
<script src="<%=request.getContextPath()%>/js/phone-formats-config.js"></script>
<script src="<%=request.getContextPath()%>/js/phone-formatter-generic.js"></script>
<%
	// Set the company context for the entire page
	long currentCompanyId = themeDisplay.getCompanyId();
	CompanyThreadLocal.setCompanyId(currentCompanyId);

	Map<Integer, Map<String, String[]>> productResultMap = (Map<Integer, Map<String, String[]>>) request.getAttribute("productResultMap");

	String ccHolderCountry = "";
	String ccHolderState = "";
	String selectedCountry = "";
	String selectedState = "";

	String tabsNameString = "";

	    tabsNameString = "BILLING_ADDRESS";



	    if(StringUtils.isEmpty(tabsNameString))
	    {
	    	tabsNameString = "ACCOUNT_DETAILS";
	    }
	    else
	    {
	        tabsNameString += ",ACCOUNT_DETAILS";
	    }

		boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
		boolean enableAffiliateSearch = false;
		boolean isExternalAffiliate = false;
		int loggedInAffiliateIndex = 0;
		if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)==null)
		{
			enableAffiliateSearch = true;
		}else if(isViewEnabled)
		{
			loggedInAffiliateIndex = Integer.parseInt((sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) + ""));
			isExternalAffiliate =AffiliatesLocalServiceUtil.getAffiliates((long) loggedInAffiliateIndex).getPartnerType() == 3 ? true:false;
			if(!isExternalAffiliate)
			{
				enableAffiliateSearch = true;
			}
		}



	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/subscriberdetails/affiliates_popup.jsp");
	affListURL.setParameter("CMD", "affiliateList");
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#checkAffiliateIndexValue");
	affListURL.setParameter("affiliateELEdisplay", "#checkAffiliateIndexName");

	// Fetch countries for the current company
	List<Country> countries = CountryLocalServiceUtil.getCompanyCountries(currentCompanyId, true);
%>

<script type="text/javascript">
	// Handle country change to load regions
	$(document).ready(function() {
		// Handle country change
		$('#<portlet:namespace/>country').on('change', function() {
			var countryId = $(this).val();
			var stateSelect = $('#<portlet:namespace/>state');

			// Update hidden field with country value
			$('#countryValue').val(countryId);

			// Clear state dropdown
			stateSelect.empty().append('<option value="">-- Select --</option>');
			$('#stateValue').val('');

			if (countryId && countryId !== "") {
				// Use Liferay's region service to get regions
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

		// Handle state change to update hidden field
		$('#<portlet:namespace/>state').on('change', function() {
			$('#stateValue').val($(this).val());
		});
	});

	jQuery(document).ready(function()
	{
		// function to convert bytes to Mb
		$('#input_fromUserKBBank').keyup(function()
		{
			if($('#input_fromUserKBBank').val() != "" || $('#input_fromUserKBBank').val() != null)
			{
		  		var fromUserMBBank = parseInt($('#input_fromUserKBBank').val()) * 1024 * 1024;
		  		if(isNaN(fromUserMBBank))
		  		{
			  		$('#fromUserKBBank').val("");
		  		}
		  		else
		  		{
		  			$('#fromUserKBBank').val(fromUserMBBank);
		  		}
		  	}
			else
			{
				$('#fromUserKBBank').val("");
			}
		});

		// function to convert bytes to Mb
		$('#input_toUserKBBank').keyup(function()
		{
			if($('#input_toUserKBBank').val() != "" || $('#input_toUserKBBank').val() != null)
			{
		  		var toUserMBBank = parseInt($('#input_toUserKBBank').val()) * 1024 * 1024;
		  		if(isNaN(toUserMBBank))
		  		{
		  			$('#toUserKBBank').val("");
		  		}
		  		else
		  		{
		  			$('#toUserKBBank').val(toUserMBBank);
		  		}
			}
			else
			{
		  		$('#toUserKBBank').val("");
			}
		});

		// function to convert time to hours
		$('#input_fromUserTimeBank').keyup(function()
		{
			if($('#input_fromUserTimeBank').val() != "" || $('#input_fromUserTimeBank').val() != null)
			{
		  		var hourBank = parseInt($('#input_fromUserTimeBank').val()) * 60 * 60;
		  		if(isNaN(hourBank))
		  		{
		  			$('#fromUserTimeBank').val("");
		  		}
		  		else
		  		{
		  			$('#fromUserTimeBank').val(hourBank);
		  		}
			}
			else
			{
		  		$('#fromUserTimeBank').val("");
			}
		});

		// function to convert time to hours
		$('#input_toUserTimeBank').keyup(function()
		{
			if($('#input_toUserTimeBank').val() != "" || $('#input_toUserTimeBank').val() != null)
			{
		  		var hourBank = parseInt($('#input_toUserTimeBank').val()) * 60 * 60;
		  		if(isNaN(hourBank))
		  		{
			  		$('#toUserTimeBank').val("");
			  	}
			  	else
			  	{
		  			$('#toUserTimeBank').val(hourBank);
		  		}
			}
			else
			{
		  		$('#toUserTimeBank').val("");
			}
		});
	    $("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });

	    // Initialize phone formatter for mobile search field
	    setTimeout(function() {
	    	$('#mobileSearch').phoneFormatter();
	    }, 500);

	    // Hook into the search process to use unformatted numbers
	    // Override getValue for mobile field to return unformatted value
	    var originalGetValue = $.fn.val;
	    $.fn.val = function(value) {
	    	if (arguments.length === 0 && this.attr('id') === 'mobileSearch' && this.attr('data-unformatted')) {
	    		// Return unformatted value for search
	    		return this.attr('data-unformatted');
	    	}
	    	return originalGetValue.apply(this, arguments);
	    };

	    // Alternative: intercept the search value extraction
	    $(document).on('click', '.search-button, .dataTables_filter button', function() {
	    	var $mobileField = $('#mobileSearch');
	    	if ($mobileField.length > 0 && $mobileField.attr('data-unformatted')) {
	    		// Temporarily set the actual value to unformatted for search
	    		var formatted = $mobileField.val();
	    		var unformatted = $mobileField.attr('data-unformatted');
	    		$mobileField.val(unformatted);
	    		setTimeout(function() {
	    			$mobileField.val(formatted);
	    		}, 100);
	    	}
	    });
	});
</script>

<div class="card-body">
   <div class="row">
      <!-- First Part: 3/4 of the page -->
      <div class="col-md-9">
         <div class="row">
            <alepo-core:div class="col-md-4" dependson="USERID">
               <label>
                  <liferay-ui:message key="USER_ID" />
               </label>
               <br>
               <div class="form-group search-field-group input-group ">
                  <div class="input-group-prepend">
                     <select id="userId" class="search-condition-select form-control">
                        <option value="eq">Is</option>
                        <option value="sw">StartsWith</option>
                        <option value="ew">EndsWith</option>
                        <option value="like">Contains</option>
                        <option value="ne">Not Equals</option>
                     </select>
                  </div>
                  <input class="search userId" type="text" size="16" name="table.Users.userID" searchCondition="userId">
               </div>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="MOBILE">
               <label>
                  <liferay-ui:message key="MOBILE" /> (Mobile Phone)
               </label>
               <br>
               <div class="form-group search-field-group input-group ">
                  <div class="input-group-prepend">
                     <select id="mobile" class="search-condition-select form-control">
                        <option value="eq">Is</option>
                        <option value="sw">StartsWith</option>
                        <option value="ew">EndsWith</option>
                        <option value="like">Contains</option>
                        <option value="ne">Not Equals</option>
                     </select>
                  </div>
                  <input class="search mobile phoneTenant phone-format" type="text" size="16" name="table.userDetails.mobile" searchCondition="mobile" maxlength="14" id="mobileSearch">
               </div>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="USERACTIVE">
               <label>
                  <liferay-ui:message key="USER_ACTIVE" />
               </label>
               <br>
               <select class="search" name="table.users.userActive" searchCondition="userActive" >
                  <option value="" >Both</option>
                  <option value="1" >Active</option>
                  <option value="0" >Inactive</option>
               </select>
            </alepo-core:div>
         </div>
         <div class="row">
            <alepo-core:div class="col-md-4" dependson="FIRSTNAME">
               <label>
                  <liferay-ui:message key="FIRST_NAME" />
               </label>
               <br>
               <div class="form-group search-field-group input-group ">
                  <div class="input-group-prepend">
                     <select id="firstName" class="search-condition-select form-control">
                        <option value="eq">Is</option>
                        <option value="sw">StartsWith</option>
                        <option value="ew">EndsWith</option>
                        <option value="like">Contains</option>
                        <option value="ne">Not Equals</option>
                     </select>
                  </div>
                  <input class="search firstName" type="text" size="16" name="table.userDetails.firstName" searchCondition="firstName">
               </div>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="LASTNAME">
               <label>
                  <liferay-ui:message key="LAST_NAME" />
               </label>
               <br>
               <div class="form-group search-field-group input-group ">
                  <div class="input-group-prepend">
                     <select id="lastName" class="search-condition-select form-control">
                        <option value="eq">Is</option>
                        <option value="sw">StartsWith</option>
                        <option value="ew">EndsWith</option>
                        <option value="like">Contains</option>
                        <option value="ne">Not Equals</option>
                     </select>
                  </div>
                  <input class="search lastName" type="text" size="16" name="table.userDetails.lastName" searchCondition="lastName">
               </div>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="ACCOUNTSTATUS">
               <label>
                  <liferay-ui:message key="ACCOUNT_STATUS" />
               </label>
               <br>
               <select class="search" name="table.users.accountStatus" searchCondition="accountStatus" >
                  <option value="" >All</option>
                  <option value="6" >Blocked</option>
                  <option value="8" >Freeze</option>
                  <option value="9" >Dunning</option>
                  <option value="5" >Finalized</option>
               </select>
            </alepo-core:div>
         </div>
         <div class="row">
            <alepo-core:div class="col-md-4" dependson="EMAILADDRESS">
               <label>
                  <liferay-ui:message key="EMAIL_ADDRESS" />
               </label>
               <br>
               <div class="form-group search-field-group input-group ">
                  <div class="input-group-prepend">
                     <select id="email" class="search-condition-select form-control">
                        <option value="eq">Is</option>
                        <option value="sw">StartsWith</option>
                        <option value="ew">EndsWith</option>
                        <option value="like">Contains</option>
                        <option value="ne">Not Equals</option>
                     </select>
                  </div>
                  <input class="search email" type="text" size="16" name="table.userDetails.email" searchCondition="email">
               </div>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="NATIONALIDPASSPORT">
               <label>
                  <liferay-ui:message key="NATIONALID_PASSPORT" />
               </label>
               <br>
               <div class="form-group search-field-group input-group ">
                  <div class="input-group-prepend">
                     <select id="userIdentificationNo" class="search-condition-select form-control">
                        <option value="eq">Is</option>
                        <option value="sw">StartsWith</option>
                        <option value="ew">EndsWith</option>
                        <option value="like">Contains</option>
                        <option value="ne">Not Equals</option>
                     </select>
                  </div>
                  <input type="text" name="table.userDetails.userIdentificationNo"  size="16" class="search"  searchCondition="userIdentificationNo" />
               </div>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="USEMANUALEXPIRATIONACCOUNT">
               <label>
                  <liferay-ui:message key="USE_MANUAL_EXPIRATION_ACCOUNT" />
               </label>
               <br>
               <select class="search" name="table.billingpolicies.ISPREPAID" searchCondition="useManualExpiration" >
                  <option value="" >Both</option>
                  <option value="1" >Prepaid</option>
                  <option value="0" >Postpaid</option>
               </select>
            </alepo-core:div>
         </div>
         <div class="row">
            <alepo-core:div class="col-md-4" dependson="CUSTOMERTYPE">
               <label>
                  <liferay-ui:message key="CUSTOMER_TYPE" />
               </label>
               <br>
               <select class="search" name="table.userDetails.userCategory" searchCondition="userCategory">
                  <option value="" selected="selected">All</option>
                  <%
                     Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin","", "UserCategory");
                     Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
                         while (itr.hasNext())
                         {
                             Map.Entry<String, String> e = itr.next();
                     %>
                  <option value="<%=e.getKey()%>"><%=e.getValue()%></option>
                  <%
                     }
                     %>
               </select>
            </alepo-core:div>
            <alepo-core:div class="col-md-4" dependson="SEARCHISMBR">
               <label>
                  <liferay-ui:message key="SEARCH_IS_MBR" />
               </label>
               <br>
               <select id="isMBR" class="search" name="table.userhierarchy.isroot" searchCondition="isroot" >
                  <option value="">Both</option>
                  <option value="1" >Root</option>
                  <option value="0" >Child</option>
               </select>
            </alepo-core:div>
            <% if(enableAffiliateSearch) { %>
            <alepo-core:div class="col-md-4" dependson="AFFILIATE">
               <label>
                  <liferay-ui:message key="AFFILIATE" />
               </label>
               <br>
               <div class="search-input-container w-100">
                   <input id="checkAffiliateIndexValue" type="text" class="search" name="table.userDetails.affiliateIndex" searchCondition="checkAffiliateIndex" style="display: none;"/>
                   <input id="checkAffiliateIndexName" class="search bdr-pill" type="text"/>
                   <button  id="affiliate-assign-search" type="button" name="search" class="search-icon-button"
                      onclick="modalPopup('<liferay-ui:message key="SELECT_AFFILIATE" />','<%=affListURL%>',800,600,'affiliatesPopup');"><i class="fa-solid fa-magnifying-glass  gray-icon"></i></button>
               </div>
            </alepo-core:div>
            <% } %>
         </div>
      </div>
      <div class="col-md-3">
         <div class="row">
         	 <alepo-core:div class="col-md-12" dependson="PRODUCT">
               <label>
                  <liferay-ui:message key="PRODUCT" />
               </label>
               <br>
			   <div class="form-group search-field-group input-group ">
			   <input type="hidden" id="productIndex" value="in" />
               <select class="search form-control" name="table.users.planIndex" searchCondition="productIndex" size='6' multiple="multiple">
                  <option value="" selected="selected">All</option>
                  <%
                     List<Plan> listAutoregAccounts = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
                     Map<String,String> autoregAccountsMap=new TreeMap<String,String>(String.CASE_INSENSITIVE_ORDER);
                     for(Plan autoRegAccounts :listAutoregAccounts){
                     	autoregAccountsMap.put(autoRegAccounts.getPlanName(),String.valueOf(autoRegAccounts.getPlanIndex()));
                     	}
                     	for(String str:autoregAccountsMap.keySet()){
                     		String key = str;
                     		String value = (String)autoregAccountsMap.get(key);
                     %>
                  <option value="<%=value%>"><%=str%></option>
                  <%} %>
               </select>
			   </div>
            </alepo-core:div>
         </div>
         <div class="row">
            <alepo-core:div class="col-md-12" dependson="ACCOUNTTYPE">
               <label>
                  <liferay-ui:message key="ACCOUNT_TYPE" />
               </label>
               <br>
			   <div class="form-group search-field-group input-group ">
			   <input type="hidden" id="checkAccountIndex" value="in" />
               <select class="search form-control" name="table.users.BILLINGPOLICYINDEX" size='6' searchCondition="checkAccountIndex" multiple="multiple">
                  <option value="" selected="selected">All</option>
                  <%
                     List<BillingPolicy> listAccountTypes = BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
                     for(BillingPolicy accountTypes :listAccountTypes){
                     %>
                  <option value="<%=accountTypes.getBillingPolicyIndex()%>"><%=accountTypes.getBillingPolicyName()%></option>
                  <%
                     }
                     %>
               </select>
			   </div>
            </alepo-core:div>
         </div>
      </div>
   </div>
</div>

<alepo-core:div class="taglib-search-iterator">
	<alepo-core:div class="row px-3">
		<alepo-core:div class="col-md-12 pb-2" id="alepo-liferay-tabs">

			<liferay-ui:tabs names="<%=tabsNameString %>" refresh="false">
				<liferay-ui:section>
					<alepo-core:div class="taglib-search-iterator mt-3">
						<alepo-core:div class="row">
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="COUNTRY" /></label><br/>
												<alepo-core:div class="input-group">
													<alepo-core:div class="input-group-prepend">
														<select id="country" class="customer-search-input-group d-none">
															<option value="eq">Is</option>
														</select>
													</alepo-core:div>	
													<select name="<portlet:namespace/>country" class="inp-bdr-rad" style="min-width: 50%; max-width: 100%" id="<portlet:namespace/>country">
												       <option value="">-- Select --</option>
												       <% for (Country country : countries) { %>
												           <option value="<%= country.getCountryId() %>">
												               <%= country.getName(locale) %>
												           </option>
												       <% } %>
												    </select>
													<input type="hidden" name="table.userDetails.country" id="countryValue"  size="16" class="search"  searchCondition="country" />
												</alepo-core:div>
							</alepo-core:div>

							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="STATE" /></label><br/>
												<alepo-core:div class="input-group">
													<alepo-core:div class="input-group-prepend">
														<select id="state" class="customer-search-input-group d-none">
															<option value="eq">Is</option>
														</select>
													</alepo-core:div>	
													<select id="<portlet:namespace/>state" class="inp-bdr-rad" style="min-width: 50%; max-width: 100%"  name="<portlet:namespace/>state">
														<option value="">-- Select --</option>
													</select>
													<input type="hidden" name="table.userDetails.state" id="stateValue"  size="16" class="search countryName"  searchCondition="state" />
												</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="CITY" /></label><br/>
												<alepo-core:div class="input-group">
													<alepo-core:div class="input-group-prepend">
														<select id="city"class="customer-search-input-group" >
															<option value="eq">Is</option>
															<option value="sw">StartsWith</option>
															<option value="ew">EndsWith</option>
															<option value="like">Contains</option>
														</select>
													</alepo-core:div>	
													<input class="search" type="text" name="table.userDetails.city" size="16" searchCondition="city"/>
												</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="ADVANCESEARCH_ZIP" /></label><br/>
												<alepo-core:div class="input-group">
													<alepo-core:div class="input-group-prepend">	
														<select id="zip" class="customer-search-input-group">
															<option value="eq">Is</option>
															<option value="sw">StartsWith</option>
															<option value="ew">EndsWith</option>
															<option value="like">Contains</option>
														</select>
														</alepo-core:div>
														<input class="search"  type="text" name="table.userDetails.zip" size="16" searchCondition="zip"/>
												</alepo-core:div>				
							</alepo-core:div>					
						</alepo-core:div>
					</alepo-core:div>
				</liferay-ui:section>
				
				
				<liferay-ui:section>
					<alepo-core:div class="taglib-search-iterator mt-3">
						<alepo-core:div class="row">
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="ADVANCESEARCH_CREATED_DATE"/></label>
								<br/><br/>
								<select id="fromDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.userDetails.createDate" searchCondition="fromDateCheck" size="16">
								<select id="toDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.userDetails.createDate" searchCondition="toDateCheck" size="16">
							</alepo-core:div>
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="ADVANCESEARCH_LAST_MODIFIED" /></label>
								<br/><br/>
								<select id="fromLastModifyCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.users.lastModify" searchCondition="fromLastModifyCheck" size="16">
								<select id="toLastModifyCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.users.lastModify" searchCondition="toLastModifyCheck" size="16">

							</alepo-core:div>
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="ADVANCESEARCH_START_DATE" /></label>
								<br/><br/>
								<select id="fromStartDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.users.startDate" searchCondition="fromStartDateCheck" size="16">
								<select id="toStartDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.users.startDate" searchCondition="toStartDateCheck" size="16">
							</alepo-core:div>
							<alepo-core:div class="col-md-3 pb-2">
								<label><liferay-ui:message key="ADVANCESEARCH_GRACE_EXPIRATION_DATE" /></label>
								<br/><br/>
								<select id="fromGraceExpirationDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.users.gracePeriodExpiration" searchCondition="fromGraceExpirationDateCheck" size="16">
								<select id="toGraceExpirationDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.users.gracePeriodExpiration" searchCondition="toGraceExpirationDateCheck" size="16">
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</liferay-ui:section>
				
				
				<liferay-ui:section>
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<fieldset>
									<legend > <label><liferay-ui:message key="BANK/FINANCIAL_INSTITUTION" /></label></legend>
									<alepo-core:div> 
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-3 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_BANK_NAME" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="bankNameCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input class="search"  type="text" name="table.userDetails.bankName" size="16"  searchCondition="bankNameCheck"  />
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-3 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_BANK_ACCOUNT_NAME" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="accountNameCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input class="search"  type="text" name="table.userDetails.bankAccountName" size="16" searchCondition="accountNameCheck" />
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-3 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_BANK_ACCOUNT_NUMBER" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="accountNumberCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input class="search"  type="text" name="table.userDetails.bankAccountNumber" size="16" searchCondition="accountNumberCheck" />
													</alepo-core:div>	
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-3 pb-2">
												<% Map<String, String> preferredCurrencyOptions = ConfUtil.getInstance().getKeyValues("[PreferredCurrency]","Message.properties");%>
												<label><liferay-ui:message key="PREFERRED_CURRENCY" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">					
															<select id="preferredCurrency" style="width: 110px;">
																<option value="eq">Is</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>
														<select  name="table.userDetails.preferredCurrency" style="width: 140px" class="search" searchCondition="preferredCurrency">
															<option value="">All</option>
														<%	if(null != preferredCurrencyOptions &&  preferredCurrencyOptions.size() > 0) 
															{
																for(String option : preferredCurrencyOptions.keySet()) { %>
																	<option value="<%=option %>"><%=preferredCurrencyOptions.get(option) %></option>
														<%		}
															} %>
														</select>
													</alepo-core:div>
												</alepo-core:div>		
											</alepo-core:div>
										</alepo-core:div>
									</alepo-core:div>
								</fieldset>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<fieldset>
									<legend > <label><liferay-ui:message key="CREDIT_CARD_INFORMATION" /></label></legend>
									<alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_HOLDER_NAME" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="creditcardHolderCheck" class="customer-search-input-group" >
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input class="search"  type="text" name="table.userDetails.creditHolderName" size="16" searchCondition="creditcardHolderCheck"/>
													</alepo-core:div>
												</alepo-core:div>	
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_NUMBER" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">		
															<select id="ccnCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input class="search"  type="text" name="table.userDetails.creditCardNumber" size="16" searchCondition="ccnCheck"/>
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_TYPE" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">				
															<select id="creditCardTypeCheck" style="min-width: 110px">
																<option value="eq">Is</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<select class="search select-full-width" name="table.userDetails.creditCardType" style="width: 140px" searchCondition="creditCardTypeCheck" />
															<option value="" selected="selected">All</option>
															
														</select>
													</alepo-core:div>
												</alepo-core:div>		
											</alepo-core:div>
											
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_HOLDER_ZIP" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="creditCardZipCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input class="search"  type="text" name="table.userDetails.creditHolderCityZip" size="16" searchCondition="creditCardZipCheck" />
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_HOLDER_ADDRESS" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="creditHolderAddressCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
															<input class="search"  type="text" name="table.userDetails.creditHolderAddress" size="16" searchCondition="creditHolderAddressCheck"/>
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_HOLDER_CITY" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="creditHolderCityCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>
														<input class="search"  type="text" name="table.userDetails.creditHolderCity" size="16" searchCondition="creditHolderCityCheck" />
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_HOLDER_COUNTRY" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">				
															<select id="creditHolderCountryCheck" class="customer-search-input-group" >
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input type="text" name="table.userDetails.creditHolderCountry"  size="16"	class="search"  searchCondition="creditHolderCountryCheck" stateElementName="table.userDetails.creditHolderState">
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="ADVANCESEARCH_CC_HOLDER_STATE" /></label><br/>
												<alepo-core:div class="row">
													<alepo-core:div class="row input-group">
														<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">	
															<select id="creditHolderStateCheck" class="customer-search-input-group">
																<option value="eq">Is</option>
																<option value="sw">StartsWith</option>
																<option value="ew">EndsWith</option>
																<option value="like">Contains</option>
															</select>
														</alepo-core:div>	
														<input type="text" class="search"  name="table.userDetails.creditHolderState" size="16" searchCondition="creditHolderStateCheck">
													</alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="row"> 
											<alepo-core:div class="col-md-6 pb-2">
												<label><liferay-ui:message key="EXPIRY_DATE" /></label>											
												<select id="ccExpiryCheckS" style="max-width: 120px; display: none; " >
													<option value="ge" selected="selected">Greater Than Equals</option>
												</select>
												<label><label><liferay-ui:message key="From" /></label> </label>
												<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.userDetails.creditExpiration" searchCondition="ccExpiryCheckS" size="20">
												<select id="ccExpiryCheckE" style="display: none;">
													<option value="le" selected="selected">Less Than Equals</option>
												</select>
												<label><liferay-ui:message key="To" /> </label>
												<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.userDetails.creditExpiration" searchCondition="ccExpiryCheckE" size="20">
											</alepo-core:div>
										</alepo-core:div>
									</alepo-core:div>
								</fieldset>
							</alepo-core:div>	
						</alepo-core:div>
					</alepo-core:div>	
				</liferay-ui:section>
			</liferay-ui:tabs>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>