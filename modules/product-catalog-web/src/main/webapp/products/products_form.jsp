<jsp:directive.include file="../init.jsp"/>

<%	
	String sd = ""; 
	String ed = "";
	String fieldsetInfo = layout.getTypeSettingsProperties().getProperty("meta-keywords_en_US");
	String mode = request.getParameter("CMD");
	String clone = request.getParameter("clone");
	boolean isFormMode = mode.equals("form") ? true : false;
	boolean isEditMode = mode.equals("edit") ? true : false;
	Map<String,String[]> result = new HashMap<String,String[]>();
	int resultCount = 0;
	Plan record = null;
	Plan autoregAccounts = PlanLocalServiceUtil.createPlan(0L);
	String tags="";
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	PortletURL clonePlan = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	long productIndex = 0L;
	ArrayList<BillingPolicy> activeBillinPolicies = BillingPolicyLocalServiceUtil.getActiveBillingPolicies();
	int availableOnDay = 254;
	List<Long> locationList= null;
	List<Long> affiliateList= null;
	long loggedInUserId = 0;
	
	autoregAccounts.setPlanIndex(0L);
	StringJoiner affiliateIndexes = new StringJoiner(",");
	StringJoiner affiliateNames = new StringJoiner(",");
	if (mode.equals("form") || mode.equals("360"))
	{
		mode = "form";
		actionURL.setParameter("CMD", "addPlan");
		actionURL.setParameter("ENTITY", Plan.class.getName());
		actionURL.setParameter("generatePrimaryKey", "true");
	}
	else if (mode.equals("edit")|| mode.equals("360edit"))
	{
		clonePlan.setParameter("mvcPath", "/products/products_clone_edit.jsp");
		clonePlan.setParameter("CMD", "clone");
		clonePlan.setWindowState(LiferayWindowState.POP_UP);
		clonePlan.setParameter("planIndexForClone", request.getParameter("planrecId"));
	
		productIndex = Long.parseLong(request.getParameter("planrecId"));
		mode = "edit";
		autoregAccounts = PlanLocalServiceUtil.getPlan(productIndex);
		request.setAttribute("autoregAccounts", autoregAccounts);
		if(clone != null)
		{
			actionURL.setParameter("CMD","clonePlan");
			actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
			actionURL.setParameter("planIndexForClone",request.getParameter("planrecId"));
		}
		else
		{
			actionURL.setParameter("CMD", "updatePlan");
		}
		actionURL.setParameter("planrecId", productIndex+"");
		renderURL.setParameter("mvcPath", "/products/products_view.jsp");
		actionURL.setParameter("ENTITY", Plan.class.getName());
		
		tags = TagsAndTokensLocalServiceUtil.getTag(productIndex,Plan.class);
		availableOnDay = autoregAccounts.getAvailableOnDays();
		locationList= LocationPlanMappingLocalServiceUtil.getLocations(productIndex);
		affiliateList=AffiliatePlanLocalServiceUtil.getAffiliates(productIndex);

		// Load business rules for this plan
		List<PlanBusinessRuleMapping> planRuleMappings = null;
		StringJoiner businessRuleIndexes = new StringJoiner(",");
		StringJoiner businessRuleNames = new StringJoiner(",");
		String ruleCombinationLogic = "ALL_MUST_PASS";
		try {
			planRuleMappings = PlanBusinessRuleMappingLocalServiceUtil.getPlanRuleMappings(productIndex);
			if (planRuleMappings != null && !planRuleMappings.isEmpty()) {
				ruleCombinationLogic = planRuleMappings.get(0).getRuleCombinationLogic();
				for (PlanBusinessRuleMapping mapping : planRuleMappings) {
					try {
						BusinessRule rule = BusinessRuleLocalServiceUtil.getBusinessRule(mapping.getBusinessRuleIndex());
						businessRuleIndexes.add(String.valueOf(rule.getBusinessRuleIndex()));
						businessRuleNames.add(rule.getRuleName());
					} catch (Exception ex) {
						// Rule might have been deleted
					}
				}
			}
		} catch (Exception e) {
			// No rules configured yet
		}		
		for(Long index :affiliateList)
		{
			if(index!=0)
			{
				affiliateIndexes.add(String.valueOf(index));
				affiliateNames.add(AffiliatesLocalServiceUtil.getAffiliates(index).getAffiliateName());	
			}			
		}
	}
	
	request.setAttribute("activeBillinPolicies", activeBillinPolicies);
	request.setAttribute("autoregAccounts", autoregAccounts);
	request.setAttribute("isFormMode", isFormMode);
	request.setAttribute("isEditMode", isEditMode);
	request.setAttribute("tags", tags);
	
	Map<String,Long> applicationRoleMap = RoleBasedAccessUtility.getInstance().getApplicationRoleMap(user.getUserId());
    
	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/products/affiliates_popup.jsp");
	affListURL.setParameter("CMD", "affiliateList");
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#checkAffiliateIndexValue");
	affListURL.setParameter("affiliateDisplayELE", "#checkAffiliateNames");

	PortletURL businessRulesListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	businessRulesListURL.setParameter("mvcPath", "/products/businessrules_popup.jsp");
	businessRulesListURL.setParameter("CMD", "businessRuleList");
	businessRulesListURL.setWindowState(LiferayWindowState.POP_UP);
	businessRulesListURL.setParameter("ruleELE", "#checkBusinessRuleIndexValue");
	businessRulesListURL.setParameter("ruleDisplayELE", "#checkBusinessRuleNames");
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		$('#alepo-products-fm-customfields .col-sm-6.pb-2').addClass('col-sm-12').removeClass('col-sm-6');
		$('#alepo-products-fm-customfields .row.px-4').removeClass('px-4');
		<%	if(clone != null) { %>
			$("#planName_to_display_on_tab").val("");
		<%	}	%>
	 	makeAjaxSubmit('alepo-products-fm', false, true); 
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		checkDaysValues('<%=availableOnDay %>');		
		datepickerDestroyandRecreate();
	});

	
	function viewAccount(url) 
	{
		var accountIndex = document.getElementById('billingPolicyIndex');
		var selectedAccountIndex = accountIndex.options[accountIndex.selectedIndex].value;
	   	url = url.replace("recId_value",selectedAccountIndex);  
	   	var w = window.open(url, '','height=1000,width=800,scrollbars=yes' ); void(''); 
	    w.focus();
	}


 	function onSuccessExecute(data)
 	{
		var PlanName = $('#planName_to_display_on_tab').val();
		$(".tabs li").show();
		$('#PlanNameup').html('Plan: '+PlanName);
		var planIndex = data.entity.PlanIndex;
		$('#planIndex').val(planIndex);
		oTablePlanServicesCost.draw(true);
	}

 	
 	function accountDetails()
 	{
		var accountIndex = document.getElementById('billingPolicyIndex');
		var selectedAccountIndex = accountIndex.options[accountIndex.selectedIndex].value;
		try
		{	
			if(selectedAccountIndex != "")
			{
				document.getElementById('accountDetailsLink').style.display='inline';
			}
			else
			{
				document.getElementById('accountDetailsLink').style.display='none';
			}
		}
		catch(err){}
	}
 	
	
 	function resetProductAddForm()
 	{
		try
		{
			document.getElementById('alepo-products-fm').reset();
			var accountIndex = document.getElementById('billingPolicyIndex');
			var selectedAccountIndex = accountIndex.options[accountIndex.selectedIndex].value;	
			document.getElementById('accountDetailsLink').style.display='none';
		}
		catch(err){}
	}
 	
 	
	function resetProductEditForm()
	{
		document.getElementById('alepo-products-fm').reset();
		groupDetails();
		accountDetails();
	}
	
	
	function check()
	{
		if(checkValidationsUpdate() )
		{
			return true;
		}
		return false;
	}
	
	
	function check1()
	{
		if(checkValidationsUpdate() )
		{
			$("#alepo-products-fm").attr("action", '<%=actionURL%>');
			return true;
		}
		return false;
	}
	
	<%	if (mode.equals("edit")) { %>
			function clone(){
				var productName=document.getElementById("planName_to_display_on_tab").value;
				var accountIndex = document.getElementById('billingPolicyIndex').value;
				return check();
			}
	<%	} %>
	
	
	function setDaysValues()
	{
		var availabilityVal = 0;
		$(".availableOnDayChK:checked").each(function(){
			availabilityVal += Math.pow(2, $(this).val());
		});
		$("#availableOnDay").val(availabilityVal);
	}
	
	
	function checkDaysValues(value)
	{
		for(i = 1; i <=7 ;i++)
		{
			if((value & Math.pow(2, i)) / Math.pow(2, i) == 1){
				$("#dayOfWeek_"+i).attr("checked","checked");
			}
		}
	}
	

	function checkValidationsUpdate()
	{
		 setDaysValues();
		 if(($('[name=<portlet:namespace/>startDate]', '#alepo-products-fm').val()!='') && ($('[name=<portlet:namespace/>endDate]', '#alepo-products-fm').val()!='')) {
		 
			var currentDate=new Date();
			var currentTime = Math.floor(currentDate.getTime()/1000);
			var startDate = Math.floor(Date.parse($('[name=<portlet:namespace/>startDate]', '#alepo-products-fm').val()).getTime()/1000);
			var endDate = Math.floor(Date.parse($('[name=<portlet:namespace/>endDate]', '#alepo-products-fm').val()).getTime()/1000);
			if(endDate <= startDate)
			{
				alert("Withdrawal Date should be greater than Activation Date.");
				return false;
			}
		}
		else
		{
			return true;
		}
		return true;
	 } 	
</script>
 <div <%	if (mode.equals("form")) { %> class="card m-3" <%}else if (mode.equals("edit")) { %>class=""<%}%>>
<form id="alepo-products-fm" name="<portlet:namespace/>fm" action="<%=actionURL %>" method="POST">
	<h4 class="alepo-card-header generic-text-color">
	<%	if (mode.equals("form")) { %>
		<alepo-core:message key="PLANS_ADD_HEADER" /></h4>
	<%}else if (mode.equals("edit")) { %>
		<alepo-core:message key="PLANS_UPDATE_HEADER" /></h4>
	<%}%>
	<alepo-core:div class="alepo-card-body">
		<alepo-core:div  class="taglib-search-iterator row px-2">
			<alepo-core:div class="col-md-5 pb-2">
				<fieldset>
					<legend><alepo-core:message key="GENERAL_INFORMATION" /></legend>
					<alepo-core:div class="taglib-search-iterator row px-4">
						<alepo-core:div dependson="planName" class="col-sm-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_PRODUCT_NAME"  dependson="planName"/></label>
							</alepo-core:div>
							<alepo-core:div  class="row">
								<alepo-core:input type="text"  maxchars="240" id='planName_to_display_on_tab' name="planName" dependson="planName" value="${autoregAccounts.planName}"> </alepo-core:input>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="description" class="col-sm-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_DESCRIPTION" dependson="description"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:textarea name="description" id="description" maxchars="720"	class="">${autoregAccounts.description}</alepo-core:textarea>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="billingPolicyIndex" class="col-sm-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_ACCOUNTINDEX" dependson="billingPolicyIndex"/></label>
							</alepo-core:div>
							<alepo-core:div class="row" dependson="billingPolicyIndex">
								<alepo-core:select name="billingPolicyIndex" id="billingPolicyIndex" onchange="accountDetails();" dependson="billingPolicyIndex">
									<option value="">None</option>
									<c:forEach items="${activeBillinPolicies}" var="billingPolicy">
										<option value="${billingPolicy.billingPolicyIndex}" <c:out value="${billingPolicy.billingPolicyIndex == autoregAccounts.billingPolicyIndex?
												'selected':''}"/>>${billingPolicy.billingPolicyName}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="active" class="col-sm-6 pb-2">
                         <alepo-core:div class="row pt-2 pl-2">
                        		<% if (mode.equals("form") || mode.equals("360")) { %>
                        			<alepo-core:check name="active" checked="true"/>
                        	    <% } else { %>
                        			<alepo-core:check name="active" checked="${autoregAccounts.active eq true}"/>
                        	    <% } %>
                        			<label><alepo-core:message key="ACTIVE"/></label>
                         </alepo-core:div>
                       </alepo-core:div>
						<alepo-core:div dependson="autoApprove" class="col-sm-6 pb-2">
								<alepo-core:div class="row pt-2">
									<alepo-core:check  id="autoApprove" dependson="autoApprove" checked="${autoregAccounts.autoApprove eq true}" name="autoApprove" /><label><alepo-core:message key="PRODUCTS_AUTO_APPROVE" /></label>
								</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="tagToken" class="col-md-12 pb-4">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PLAN_TAG" dependson="tagToken"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:textarea name="tagToken" id="tagToken">${tags}</alepo-core:textarea>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-12 pb-4">
							<alepo-core:div class="row">
								<label>Business Rules (Eligibility Criteria)</label>
							</alepo-core:div>
						<% 	if (mode.equals("form") || mode.equals("360")) { %>
								<alepo-core:div class="row">
								    <div class="search-input-container">
									<input readonly id="checkBusinessRuleNames" type="text" value="No Rules" class="col-md-12 pb-4" placeholder="No business rules configured">
										<button type="button" name="searchBusinessRule" onclick="var ruleWindow = modalPopup('Select Business Rules','<%=businessRulesListURL%>',900, 600); ruleWindow.focus();" class="search-icon-button searchBtn" ><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
										<input id="checkBusinessRuleIndexValue"  name="<portlet:namespace/>businessRules" type="hidden" value=""/>
										</div>
								</alepo-core:div>
								<alepo-core:div class="row pt-2">
									<label>Rule Combination Logic:</label>
									<select name="<portlet:namespace/>ruleCombinationLogic" id="ruleCombinationLogic" class="form-control" style="width: auto; margin-left: 10px;">
										<option value="ALL_MUST_PASS" selected>All Rules Must Pass (AND)</option>
										<option value="ANY_CAN_PASS">Any Rule Can Pass (OR)</option>
									</select>
								</alepo-core:div>
						<%	} else { %>
								<alepo-core:div class="row">
								<div class="search-input-container">
								<%	if(businessRuleIndexes.length() == 0) { %>
										<input readonly id="checkBusinessRuleNames" type="text" value="No Rules" class="col-md-12 pb-4" placeholder="No business rules configured">
										    <button type="button" name="searchBusinessRule" onclick="var ruleWindow = modalPopup('Select Business Rules','<%=businessRulesListURL%>',900, 600); ruleWindow.focus();" class=" search-icon-button  searchBtn"><i class="fa-solid fa-magnifying-glass"></i></button>
										<input id="checkBusinessRuleIndexValue"  name="<portlet:namespace/>businessRules" type="hidden" value=""/>
								<%}
								 else { %>
								 <input readonly id="checkBusinessRuleNames" type="text" value="<%=businessRuleNames.toString()%>" class="col-md-12 pb-4">
										<button type="button" name="searchBusinessRule" onclick="var ruleWindow = modalPopup('Select Business Rules','<%=businessRulesListURL%>',900, 600); ruleWindow.focus();" class="search-icon-button  searchBtn"><i class="fa-solid fa-magnifying-glass"></i></button>
										<input id="checkBusinessRuleIndexValue"  name="<portlet:namespace/>businessRules" type="hidden" value="<%=businessRuleIndexes.toString()%>"/>
								<% }
							    %>
								</div>
								</alepo-core:div>
								<alepo-core:div class="row pt-2">
									<label>Rule Combination Logic:</label>
									<select name="<portlet:namespace/>ruleCombinationLogic" id="ruleCombinationLogic" class="form-control" style="width: auto; margin-left: 10px;">
										<option value="ALL_MUST_PASS" <%= "ALL_MUST_PASS".equals(ruleCombinationLogic) ? "selected" : "" %>>All Rules Must Pass (AND)</option>
										<option value="ANY_CAN_PASS" <%= "ANY_CAN_PASS".equals(ruleCombinationLogic) ? "selected" : "" %>>Any Rule Can Pass (OR)</option>
									</select>
								</alepo-core:div>
						<%	} %>
						</alepo-core:div>
						<alepo-core:div dependson="productAffiliates" class="col-md-12 pb-4">
							<alepo-core:div dependson="productAffiliates" class="row">
								<label><alepo-core:message key="ALLOWED_AFFILIATES"/></label>
							</alepo-core:div>
						<% 	if (mode.equals("form") || mode.equals("360")) { %>
								<alepo-core:div dependson="productAffiliates" class="row">
								    <div class="search-input-container">
									<input readonly id="checkAffiliateNames" type="text" value="All" class="col-md-12 pb-4">
										<button type="button" name="searchAffiliate" onclick="var acWindow = modalPopup('Select Affiliate','<%=affListURL%>',800, 600); acWindow.focus();" class="search-icon-button searchBtn" ><i class="fa-solid fa-magnifying-glass gray-icon"></i></button>
										<input id="checkAffiliateIndexValue"  name="<portlet:namespace/>productAffiliates" type="hidden" value="All"/>
										</div>
								</alepo-core:div>
						<%	} else { %>
								<alepo-core:div dependson="productAffiliates" class="row">
								<div class="search-input-container">
								<%	if(affiliateList.size() == 1 && affiliateList.get(0) == 0) { %>
										<input readonly id="checkAffiliateNames" type="text" value="All" class="col-md-12 pb-4">
										    <button type="button" name="searchAffiliate" onclick="var acWindow = modalPopup('Select Affiliate','<%=affListURL%>',800, 600); acWindow.focus();" class=" search-icon-button  searchBtn"><i class="fa-solid fa-magnifying-glass"></i></button>
										<input id="checkAffiliateIndexValue"  name="<portlet:namespace/>productAffiliates" type="hidden" value="All"/>														
								<%}
								 else { %>
								 <input readonly id="checkAffiliateNames" type="text" value="<%=affiliateNames%>" class="col-md-12 pb-4">
										<button type="button" name="searchAffiliate" onclick="var acWindow = modalPopup('Select Affiliate','<%=affListURL%>',800, 600); acWindow.focus();" class="search-icon-button  searchBtn"><i class="fa-solid fa-magnifying-glass"></i></button>
										<input id="checkAffiliateIndexValue"  name="<portlet:namespace/>productAffiliates" type="hidden" value="<%=affiliateIndexes%>"/>					
								<% }
							    %>
								</div>
								</alepo-core:div>
						<%	} %>			
						</alepo-core:div>
						<alepo-core:div dependson="allowedRoles" class="col-md-12 pb-4">
							<alepo-core:div dependson="allowedRoles" class="row">
								<label><liferay-ui:message key="ALLOWED_ROLES" /></label>
							</alepo-core:div>
							<alepo-core:div dependson="allowedRoles" class="row">
							<alepo-core:select name="allowedRoles"  multiple="multiple" class="">
							<%	Set<String> preSelectedRoles = new HashSet();
								for(Map.Entry<String,Long> entry : applicationRoleMap.entrySet()) 
								{
									if(autoregAccounts.getAllowedRoles()!=null){
										preSelectedRoles = new HashSet<String>(Arrays.asList(autoregAccounts.getAllowedRoles().split(",")));
									}
							%>
									<option value="<%=entry.getKey() %>" <%=preSelectedRoles.contains(entry.getKey())?"selected='selected'":"" %>> <%=entry.getKey() %> </option>
							<% 	} %>
								</alepo-core:select>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</fieldset>
			</alepo-core:div>	
			<alepo-core:div class="col-md-7 pb-2">
				<fieldset>
					<legend><alepo-core:message key="PURCHASE_CUSTOM_OPTION" /></legend>
					<alepo-core:div class="row px-4">
				<%	if(autoregAccounts.getStartDate() != null) {
						sd =TimeZoneHelper.convertDateToTenantPreferredTimeZone(autoregAccounts.getStartDate());
					}
					if(autoregAccounts.getEndDate() != null) {
						ed = TimeZoneHelper.convertDateToTenantPreferredTimeZone(autoregAccounts.getEndDate());
					}	%>
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_AVAILABLE_DATES"/></label>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="startDate" class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_START_DATE"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" name="startDate" readonly="readonly"  id="startDate"  class="dateTime notPastDate" value="<%=sd%>"></alepo-core:input>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="endDate" class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_END_DATE"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" name="endDate"  readonly="readonly" id="endDate"  class="dateTime notPastDate" value="<%=ed%>"></alepo-core:input>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
					<br/>
					<alepo-core:div dependson="availableOnDay" class="taglib-search-iterator row px-4">
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div dependson="availableOnDay" class="row">
								<label><alepo-core:message key="RESTRICT_AVAIBILITY_TO"/></label>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div dependson="availableOnDay" class="daysLabel col-md-12 pb-2">
							<alepo-core:div colspan="2" class="row">
						<% 	for(int i = 1; i <= 7; i++) { %>
								<label class="daysLabel"><%=LanguageUtil.get(CommonUtils.getUserLocale(), "PRODUCT_DAY_"+i) %>&nbsp;&nbsp;<input type="checkbox" id="dayOfWeek_<%=i %>" class="availableOnDayChK" value="<%=i%>"/>&nbsp;&nbsp;&nbsp;&nbsp;</label>
						<%	}	 %>
								<input type="hidden" id="availableOnDay" value="<%=availableOnDay %>" name="<portlet:namespace/>availableOnDays" />
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div id="alepo-products-fm-lowerpart" >
					<alepo-core:div class="taglib-search-iterator row px-4 pb-2"  >
						<alepo-core:div class="col-md-12 pb-4">
							<alepo-core:div id="alepo-products-fm-customfields">								
								<customfields:customfields entity="Plan" recordId="<%=String.valueOf(autoregAccounts.getPlanIndex())%>" />
							</alepo-core:div>
						</alepo-core:div> 
					</alepo-core:div>
					</alepo-core:div>
				</fieldset>
			</alepo-core:div>
		</alepo-core:div>
		<input type="hidden" id='planIndex' name="planIndex" value="<%=autoregAccounts.getPlanIndex()%>"/>
		</alepo-core:div>
		<alepo-core:div class="actions alepo-card-footer mx-2">
	<%	if (mode.equals("form")) { %>
		<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return check();" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
			<button type="button" id="reset-button" onclick="resetProductAddForm();">
                <i class="fa fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
            </button>
			<!--this is to add the back button for serviceoption360 this onclick function defination is writtern on servicecost_plan_include_form.jsp-->
		<%	if (request.getParameter("openingthrough360") != null) { %>
				<button type="button" id="cancel-button" class="backOnReload" onclick="bindBackButton();">
                    <i class="fa fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL" />
                </button>
		<%	} else { %>
				<button type="button" id="cancel-button" onclick="location.href='<%=renderURL.toString()%>'">
                    <i class="fa fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL" />
                </button>
		<%	} 
		}
		else if (mode.equals("edit")) 
		{ 
	    	if(request.getParameter("clone") != null) { %>
				<button type="submit" id="clone-button" class="btn btn-primary" onclick="return clone();">
                    <i class="fa-solid fa-clone btn-icon"></i> <alepo-core:message key="CLONE" />
                </button>
				<button type="button" id="cancel-button" onclick="location.href='<%=renderURL2.toString()%>'">
                    <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL" />
                </button>
	<%		} else { %>
		        <alepo-core:submit id="update-button" languageKey="UPDATE" onclick="return check1();" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
				<button type="button" id="clone-button" class="save-button" onclick="return modalPopup('<liferay-ui:message key="CLONE" />', '<%=clonePlan%>', 440, 230);">
                    <i class="fa-solid fa-clone btn-icon"></i> <alepo-core:message key="CLONE" />
                </button>
		
			<!--this is to add the back button for serviceoption360-->
			<%	if (request.getParameter("openingthrough360") != null) { %>
					<button type="button" id="cancel-button" class="backOnReload">
                        <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL" />
                    </button>
			<%	} else { %>
					<button type="button" id="cancel-button" onclick="location.href='<%=renderURL2.toString()%>'">
                        <i class="fa-solid fa-xmark btn-outline-"></i> <alepo-core:message key="CANCEL" />
                    </button>
	<%			}
			}
	    }	%>
		</alepo-core:div>
</form>
</div>
<style type="text/css">
	.daysLabel{
		padding-right:10px;
	}
	
	.crudform .daysLabel label {
		display: inline;
	}

	.searchBtn{
		contain:inline-size;
	}
</style>