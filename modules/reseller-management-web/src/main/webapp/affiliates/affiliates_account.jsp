<%@include file="../init.jsp"%>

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
	renderURL.setParameter("mvcPath", "/ase/affiliates_view");
	//
	PortletURL	renderEdit = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderEdit.setWindowState(LiferayWindowState.NORMAL);
	renderEdit.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
	renderEdit.setParameter("CMD", "form");
	
	PortletURL	updateHierarchyRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateHierarchyRenderURL.setWindowState(LiferayWindowState.NORMAL);
	updateHierarchyRenderURL.setParameter("mvcPath", "/affiliates/update_hierarchy.jsp");
	updateHierarchyRenderURL.setParameter("CMD", "update");
	updateHierarchyRenderURL.setParameter("affiliateIndex", String.valueOf(recordId));
	
	PortletURL	airTimeTransferRenderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	airTimeTransferRenderURL.setWindowState(LiferayWindowState.NORMAL);
	airTimeTransferRenderURL.setParameter("mvcPath", "/affiliates/airTime_transfer.jsp");
	airTimeTransferRenderURL.setParameter("CMD", "airTimeTransfer");
	airTimeTransferRenderURL.setParameter("affiliateIndex", String.valueOf(recordId));
	
	PortletURL	bulkTransfer = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	bulkTransfer.setWindowState(LiferayWindowState.NORMAL);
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
	 	
	 	bankTableRenderURL = PortletURLFactoryUtil.create(httpRequest ,"customerview_WAR_subscribermanagement", plidVal ,PortletRequest.RENDER_PHASE);
	 	bankTableRenderURL.setParameter("mvcPath", "/ase/openPageOn360Action");//TODO : Check for path
	 	bankTableRenderURL.setParameter("CMD", "subscriptionBanksForAffiliate"); 
	 	bankTableRenderURL.setWindowState(LiferayWindowState.NORMAL);
	 	bankTableRenderURL.setParameter("recId", String.valueOf(affiliates.getUserIndex()));
		walletBalance =BankInstancesLocalServiceUtil.getWalletBalance(affiliates.getUserIndex());

		updateAccountStatusRenderURL.setWindowState(LiferayWindowState.NORMAL);
		updateAccountStatusRenderURL.setParameter("mvcPath", "/affiliates/update_AccountStatus.jsp");
		updateAccountStatusRenderURL.setParameter("CMD", "updateAccountStatus");
		updateAccountStatusRenderURL.setParameter("affiliateName", affiliates.getAffiliateName());
		
		serviceProviderNameFlag = PropsUtil.get("ServiceProviderName").equalsIgnoreCase(affiliates.getAffiliateName());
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
			billingPolicyName=BillingPolicyLocalServiceUtil.getBillingPolicy(subscriber.getBillingPolicyIndex()).getBillingPolicyName();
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
	
	String ispName=PropsUtil.get("ServiceProviderName");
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
	parentAffiliateRenderURL.setParameter("affiliateELE", "#alepo-affiliates-fm input[name=parentAffiliateName]");
	parentAffiliateRenderURL.setParameter("affiliateIndex",String.valueOf(recordId));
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
			$('#affiliateName').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>Field is required</label>');
			ret = false;		
		}
		if (!/^\S*$/.test(affName)) 
		{
			$('#affiliateName').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>No Spaces Allowed</label>');	
			ret = false;
		}
		if($('#partnerType').val() == "" ){
			$('#partnerType').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>Field is required</label>');
			ret = false;		
		}
		if($('#phone').val() == "" ){			
			$('#phone').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>Field is required</label>');
			ret = false;		
		}
		if($('#country').val() == 0  ){
			$('#country').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>Field is required</label>');
			ret = false;		
		}		
		if($('#state').val() == 0){
			$('#state').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>Field is required</label>');
			ret = false;
		}
		if($('#email').val() == ""){
			$('#email').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>Field is required</label>');
			ret = false;
		}
  		return ret;
  	}

	function checkPhoneNumbers()
	{	
  		var phone = document.getElementById('phone').value;
  		if (phone != "" && !isValidPhone('Phone', phone)) {
	  		return false;
  		}
  		return true;
	}

	function isValidPhone(element,phonenumber){
		 if (phonenumber != "" && phonenumber.length > 5 && phonenumber.length < 17 ){
			  var validCharacters = "+-1234567890"
			  for (i = 0; i < phonenumber.length; i++){   
					var c = phonenumber.charAt(i);
					if (validCharacters.indexOf(c) < 0){
					var errorMsg = "Only Numbers, +, - allowed in " + element;
					$('#phone').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>'+errorMsg+'</label>');	
					return false;
					}
			 }
			  return true;
			 }else{
					var errorMsg = "Invalid Length for "+element +" (Must be between 6 and 16 Digits)";
					$('#phone').after('<label generated="true" class="error manualCheck errorFields" style="display: inline;"><br>'+errorMsg+'</label>');	
					return false;
				}				
		 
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
	
	
	jQuery(function() {
		new Liferay.DynamicSelect([ {
			
			select : "country",
			selectId : "countryId",
			selectDesc : "name",
			selectVal :  "<%=affiliates.getCountry()%>",
			selectData : Liferay.Address.getCountries
		}, {
			select : "state",
			selectId : "regionId",
			selectDesc : "name",
			selectVal : "<%=affiliates.getState() %>",
			selectData : Liferay.Address.getRegions
		} ]);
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
				$("#affiliateName").attr('readonly','readonly');
				makeAjaxSubmit('alepo-affiliates-fm', false, false);
				displayPage('<%=bankTableRenderURL%>');
		<%	} else { %>
				makeAjaxSubmit('alepo-affiliates-fm', false, true);
		<%	}	%>
		
<%-- 		<%if(ispAffiliate==null){%> --%>
<%-- 			 $('#affiliateName').val('<%=ispName%>'); --%>
 			 $('#affiliateName').attr('readonly','readonly');
<%-- 	    <%}%> --%>
		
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
</script>

    <form id="alepo-affiliates-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
        <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=affiliates.getUserIndex() %>"/>
        <alepo-core:div class="taglib-search-iterator row px-4">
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
                <alepo-core:div class="row" dependson="address" rowspan="2" >
                    <label><alepo-core:message key="ADDRESS" /></label>
                </alepo-core:div>
                <alepo-core:div class="row" dependson="address"  rowspan="2">
                    <alepo-core:textarea name="address" class="" ><%=affiliates.getAddress() %></alepo-core:textarea>
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="col-md-6 pb-2">            
                <alepo-core:div class="row">
                    <label><alepo-core:message key="PARENT_AFFILIATE"  dependson="parentAffiliateIndex"/></label>
                </alepo-core:div>
                <alepo-core:div class="row" dependson="parentAffiliateIndex" >
                    <%if(affiliates.getAffiliateIndex()==0){ %>
                    <%if(affiliateH == null){%>
                        <input type="text"  name="parentAffiliateName" class="width80 mr-3" >                        
                    <%}else{ %>
                    <input type="text"  name="parentAffiliateName" value="<%=affiliateH.getAffiliateName()%>" >                        
                    <%}%>
                    <button id="parent-affiliate-assign" class="btn btn-outline-primary" value="&nbsp;"
                    onclick="javascript:modalPopup('Select Parent','<%=parentAffiliateRenderURL%>',700,800);">
											<i class="fa-solid fa-magnifying-glass"></i>
										</button>
                    <%}else{ if(affiliateHierarchy.getParentAffiliateIndex()==0 ){%>
                        <span> </span> 
                    <%}else{%>
                        <span><%=AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex()).getAffiliateName()  %> </span>
                        
                    <%} if(affiliates.getAffiliateIndex() != loggedInAffiliateIndex){ %>
                    <span>
                        <a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="UPDATEHIERARCHY"/>', '<%=updateHierarchyRenderURL %>');  return false;">
                                <alepo-core:message key="UPDATEHIERARCHY"/>
                                </a> 
                    </span>
                    <%}}%>
                </alepo-core:div>
            </alepo-core:div>
            
            <% if (recordId != 0L )  { %>
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="affiliates_accountStatus" /></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <span class="<%=accountStatus%>" ><%=accountStatus %></span>
                    <% if(loggedInAffiliateIndex <= 0 && !serviceProviderNameFlag
                     ){%>
                    <a href="javascript: ;;"  style="color:#0080C0"  onClick="modalPopup('<liferay-ui:message key="UPDATEAFFILIATESTATUS"/>', '<%=updateAccountStatusRenderURL %>');  return false;">
                        <div  class="edit-icon" id="block1_edit_accountStatus"></div>
                    </a>                            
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
                    </alepo-core:select>
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="col-md-6 pb-2" >
                <alepo-core:div class="row"  dependson="phone">
                    <label><alepo-core:message key="PHONE" dependson="phone"  /></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  name="phone" id="phone" maxlength="14" class="digits"  value="<%=affiliates.getPhone() %>"/>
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
    
                <% if (recordId != 0L) { %>
                <alepo-core:div class="row">
                    <label><alepo-core:message key="assign_Ticket_On_Escalation_To" /></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:select name="assignTicketOnEscalationTo"  id="assignTicketOnEscalationTo" >
                        <option value="0"></option>
                        <%for (Map.Entry<Long, String> entry : activeScreenNamesMap.entrySet()) { %>
                        <option <%=(affiliates.getAssignTicketOnEscalationTo()==entry.getKey()) ? "selected" : ""%> value="<%=entry.getKey()%>"><%=entry.getValue()%></option>
                        <%}%>
                    </alepo-core:select>
                </alepo-core:div>
                <%}%>
        
            </alepo-core:div>
            
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <label><alepo-core:message key="NO_OF_CHILDS_ALLOWED"  dependson="noOfChildAllowed"/></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <alepo-core:input  id="noOfChildAllowed" name="noOfChildAllowed" class="digits" value="<%=affiliateHierarchy.getNoOfChildAllowed() %>"/> 
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="col-md-12 pb-2">
                <alepo-core:div class="row"><a class="alepo-card-header generic-text-color" href="javascript: return false;"><legend><label><alepo-core:message key="AFFILIATE_DETAILS_ACCOUNT_DETAILS" /></label></legend></a></alepo-core:div>
            </alepo-core:div>
            
            <%  if (recordId != 0L){
                if (isAssociateAffiliateWithPlan){%>
                <alepo-core:div class="col-md-6 pb-2" >
                    <alepo-core:div class="row" dependson="billingPolicyIndex">
                        <label><alepo-core:message key="AFFILIATE_DETAILS_ASSOCIATE_ACCOUNT"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="billingPolicyIndex">
                        <%=billingPolicyName%>            
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="productName">
                        <label><alepo-core:message key="PRODUCT_NAME"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="productName">
                        <%=planName %>
                    </alepo-core:div>
                </alepo-core:div>
                <% }%>
            <% }else{%>
                    <jsp:include page="/wizard/product_details.jsp" />                    
            <% }%>
            <alepo-core:div class="col-md-6 pb-2"> <alepo-core:div class="row">&nbsp;</alepo-core:div> </alepo-core:div>
        </alepo-core:div>
   	</form>
	<form>
			<alepo-core:div class="alepo-card-body">
				<%  if (recordId != 0L){%>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row">
							<label><alepo-core:message key="CREDITTRANSFER_PAYMENT_BALANCE" /></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<%=currencySymbol%><alepo-core:span id="afftotalBalance" currencyFormat="true" > <%=userPaymentBalance%></alepo-core:span>&nbsp;
							
							<!--- SER-6878--->
							<% if(loggedInAffiliateId != affiliates.getAffiliateName() )
							{%>
							<alepo-core:span dependson="PostPayment">
							<a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="POSTPAYMENTS"/>', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidVal%>" portletName="customerview_WAR_subscribermanagement5231">
							<liferay-portlet:param name="mvcPath" value="/ase/postpayment_action" />
							<liferay-portlet:param name="recId" value="<%=String.valueOf(subscriber.getSubscriberIndex())%>"/>
							<liferay-portlet:param name="CMD" value="form"/>
							<liferay-portlet:param name="userId" value='<%=subscriber.getSubscriberId()%>'/>
							<liferay-portlet:param name="userType" value="1"/>
							<liferay-portlet:param name="isAffiliate" value="true"/>
							<liferay-portlet:param name="associateAffiliateWithPlan" value='<%=associateAffiliateWithPlan%>'/>
							</liferay-portlet:renderURL >');  return false;">
							<alepo-core:message key="POSTPAYMENTS"/>
							</a> 
							</alepo-core:span>
							<%}%>
						
						</alepo-core:div>
						<%if (isAssociateAffiliateWithPlan){%>
							<alepo-core:div class="row">
								<label><alepo-core:message key="Service" /></label>
							</alepo-core:div>
						
							<alepo-core:div class="row">
								<%=serviceName%>
							</alepo-core:div>
							<%}%>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="ALLOCATED_CREDIT_LIMIT" /></label>
							</alepo-core:div>
						
							<alepo-core:div class="row">
								
								<%=currencySymbol%><alepo-core:span  id="affMaxl" currencyFormat="true" ><%=allocatedCreditLimit%> </alepo-core:span>
							</alepo-core:div>
							<%if (isAssociateAffiliateWithPlan){%>
							<alepo-core:div class="row">
									<label><alepo-core:message key="Service Option" /></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<%=ServiceOptionName%>
							</alepo-core:div>
							<%}%>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-6 pb-2">									
							<alepo-core:div class="row">
								<label><alepo-core:message key="REMAINING_CREDIT_LIMIT" /></label>
							</alepo-core:div>					
							<alepo-core:div class="row">
								<%=currencySymbol%>
								<alepo-core:span id="affMaxR"  currencyFormat="true" ><%=remainingCreditLimit%></alepo-core:span>
																						
							</alepo-core:div>
							<%--Added following changes for JIRA SER-7596 --%>
							<%	if (!(loggedInAffiliatePartnerType == 3 && loggedInAffiliateId!=null &&  !loggedInAffiliateId.equals(affiliates.getAffiliateName()) )) 
						{ %>
								<alepo-core:div class="row">
									<label><alepo-core:message key="AIRTIME_Wallet" /></label>
								</alepo-core:div>
									<alepo-core:div class="row" colspan="3">
										<a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="AIRTIME_TRANSFER"/>', '<%=airTimeTransferRenderURL %>');  return false;">
												<alepo-core:message key="AIRTIME_TRANSFER"/>
										</a> / <a href="javascript: ;;" onClick="modalPopup('<liferay-ui:message key="WALLET_BULK_TRANSFER"/>', '<%=bulkTransfer %>');  return false;">
												<alepo-core:message key="WALLET_BULK_TRANSFER"/>
										</a> 
									</alepo-core:div>
								<% } %>
						</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row" colspan="4"><hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="AFFILIATE_AIRTIME_ALLOWANCES" /></label></a></alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="bankChart">
							<alepo-core:div class="row" colspan="4">
								<div id="content-panel"></div>
							</alepo-core:div>
						</alepo-core:div>
				<%	} %>
			</alepo-core:div>
	</form>
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
				<%	if (recordId == 0L ) 
					{ %>
					<% if(affiliateH == null || (affiliateH != null && affiliateH.getNoOfChildAllowed()>0)){%>
						<alepo-core:submit  id="save-button" class="submitbutton" languageKey="SAVE"  onclick="return chkFields();" dependson="save"/>
					<%}%>
				<%	} 
					else 
					{ %>
							<input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliates.getAffiliateIndex() %>" />
					 		<input type="hidden" name="<portlet:namespace/>firstName" class="firstName"/>
							<input type="hidden" name="<portlet:namespace/>lastName" class="lastName" />
							<alepo-core:submit  id="update-button" class="submitbutton" languageKey="UPDATE"  onclick="return chkFields();" dependson="update"/> 
				<%	}	%>
					<input id="reset-button" type="reset" value="<alepo-core:message key="RESET" />">
					<alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Close()"  />
	</alepo-core:div>
	
	