<%@ include file="../init.jsp"%>
<%  


String recId = request.getParameter("recId");
String mode = request.getParameter("mode");
ServiceOptions serviceOptions=ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(recId));
String enableAutoDataTopup = GetterUtil.getString(ConfUtil.getInstance().getKeyValue("Misc", "enableAutoDataTopup", "false"));
String serviceIndex=serviceOptions.getServiceIndex()+"";
	String sd=""; 
	String ed=""; 
	if(serviceOptions.getStartDate()!=null){
		sd = AjaxHelper.formatDate(serviceOptions.getStartDate());
	}
	if(serviceOptions.getEndDate()!=null){
		ed = AjaxHelper.formatDate(serviceOptions.getEndDate());
	}              
	
	
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath","/services/services_update360.jsp");
	backURL.setParameter("CMD", "update360");
	backURL.setWindowState(LiferayWindowState.NORMAL);
	backURL.setParameter("recId", serviceIndex);
	
	PortletURL cloneServiceOption = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cloneServiceOption.setParameter("mvcPath","/serviceOptions/serviceOptionClone_form.jsp");
	cloneServiceOption.setParameter("CMD", "cloneServiceOption");
	cloneServiceOption.setWindowState(LiferayWindowState.POP_UP);
	cloneServiceOption.setParameter("recId", serviceIndex);
	cloneServiceOption.setParameter("serviceOptionIndex", String.valueOf(serviceOptions.getServiceOptionIndex()));
	
	String serviceName="";
	if(serviceIndex != null && !serviceIndex.equalsIgnoreCase("-1"))
	{ 
		 serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
		

%>
<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>

<script>

jQuery(document).ready(function() 
{	
    var obj =  document.getElementById("CurrencyIndex") ;
	var CurrencyName= obj.options[obj.selectedIndex].text;
	document.getElementById("currencySelected").value=CurrencyName;
	$('#autoTopUpId').hide();
	enableExpiryDays(false);  
    $("#cancelAllowed").change(function(){
		if($('#cancelAllowed').is(":checked")){
			$("#cancelAllowedAfterDays").removeAttr("readOnly");
		}else{
			$("#cancelAllowedAfterDays").val("0");
			$("#cancelAllowedAfterDays").attr("readOnly","readOnly");
		}
		
	});
    
	$("#validityDays,#validityHours").change(function(){		
		checkDriveAccountVisibility();
	});	
	if(<%=serviceOptions.getAutoRenew()%>==0){
		renewalPointOnExpiresAfterCycles();
	}

    <%if(mode.equals("clone")){%>
	   $("#serviceOptionName").val("");
	   
<%}%>

});

function selectCurrency(){
	var obj =  document.getElementById("CurrencyIndex") ;
	var  CurrencySymbol = obj.value; 
	var CurrencyName= obj.options[obj.selectedIndex].text;
	document.getElementById("currencySelected").value=CurrencyName;
	$('.currencyName').text(CurrencySymbol);
	console.log(CurrencySymbol);
};
function renewalPointOnAutoRenew(){
	$("#rewardPointsOnRenewal").val("<%=serviceOptions.getRewardPointsOnRenewal() %>");
	$("#rewardPointsOnRenewalTD1").show();
	$("#rewardPointsOnRenewalTD2").show();
};
function renewalPointOnExpiresAfterCycles(){
	$("#rewardPointsOnRenewal").val("0");
	$("#rewardPointsOnRenewalTD1").hide();
	$("#rewardPointsOnRenewalTD2").hide();
};

</script>
<style>
.serviceNameID
{
float: left;
white-space: normal !important;
}
</style>

<input type="hidden" name="<portlet:namespace/>serviceOptionIndex" id="serviceOptionIndex" value="<%=serviceOptions.getServiceOptionIndex() %>" />
<input type="hidden"   name="currency"  id="currencySelected" value="USD"/>
<alepo-core:div  class="taglib-search-iterator">
   <alepo-core:div class="row" >
      <alepo-core:div class="col-md-5 pb-2">
         <fieldset>
            <legend>
               <label>
                  <alepo-core:message key="GENERAL_INFORMATION" />
               </label>
            </legend>
            <alepo-core:div class="row px-3" dependson="serviceName">
               <alepo-core:div class="col-sm-6 pb-2 text">
                  <label>
                     <alepo-core:message key="SERVICES_SERVICE_NAME" dependson="serviceName"/>
                  </label>
               </alepo-core:div>
               <alepo-core:div class="col-sm-6 pb-2">
                  <input id="serviceIndex" type="hidden" name="<portlet:namespace/>serviceIndex" value="<%=serviceIndex %>" />
                  <label id="serviceNameId" class="serviceNameID"><%=serviceName %></label>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="serviceOptionName">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="SERVICES_SERVICEOPTIONNAME" dependson="serviceOptionName"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:input  class="" id="serviceOptionName" name="serviceOptionName" maxlength="50"  value="<%=serviceOptions.getServiceOptionName() %>"/>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="serviceOptionDisplayName">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="SERVICES_SERVICEOPTIONDISPLAYNAME" dependson="serviceOptionDisplayName"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:input class="" id="serviceOptionDisplayName" name="serviceOptionDisplayName" maxchars="240" value="<%=serviceOptions.getServiceOptionDisplayName() %>"/>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="description">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="DESCRIPTION" dependson="description"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:textarea name="description" class="" id="description"><%=serviceOptions.getDescription()%></alepo-core:textarea>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row pr-4 pl-2 pb-2" dependson="active">
               <%String active =(serviceOptions.isActive()) ? "true":"false"; %>
               <alepo-core:check name="active" checked="<%=active %>"/>
               <label>
                  <alepo-core:message key="ACTIVE" dependson="active"/>
               </label>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="selectCurrency">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="Currency" />
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:select id="CurrencyIndex" name="CurrencyIndex" onchange="selectCurrency()" >
                        <%
                           Map<String, String> currencyOptionList = ConfUtil.getInstance()
                           		.getKeyValues("[Supported_Currencies]", "admin.conf");
                           		String ServiceCurrency = serviceOptions.getCurrency();
                           for (Object key : currencyOptionList.keySet().toArray()) {
                           		if(key.toString().equals(ServiceCurrency)){
                           %>
                        <option  value="<%=currencyOptionList.get((String) key)%>"  selected="selected"><%=key.toString()%></option>
                        <%
                           }else{%>
                        <option  value="<%=currencyOptionList.get((String) key)%>"><%=key.toString()%></option>
                        <%
                           }}
                           %>		
                     </alepo-core:select>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="serviceAvailable">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="SERVICES_AVILABLE_TO_PURCHASE" />
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:div class="col-sm-12 pb-2">
                        <alepo-core:div class="row">
                           <label>
                              <alepo-core:message key="From"/>
                           </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                           <alepo-core:input  name="startDate" size="20" readonly="readonly" id="optionStartDate" value="<%=sd %>"  class="dateTime notPastDate"dependson="startDate"/>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                           <label>
                              <alepo-core:message key="SERVICE_END_DATE" dependson="endDate"/>
                           </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                           <alepo-core:input name="endDate" size="20" readonly="readonly" id="optionEndDate"   value="<%=ed %>" class="dateTime notPastDate"  dependson="endDate"/>
                        </alepo-core:div>
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="purchaseOption">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="serviceOptions_purchaseOption" dependson="purchaseOption" />
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <%
                        int optionId7 = serviceOptions.getPurchaseOption();
                             %>
                     <select name="<portlet:namespace/>purchaseOption" class="">
                        <%
                           Map<String, String> purchaseOptionList = ConfUtil.getInstance()
                           		.getKeyValues("[PurchaseOption]", "admin.conf");
                           for (Object key : purchaseOptionList.keySet().toArray()) {										
                           %>
                        <option <%=(optionId7) == (Integer.parseInt(key.toString()))? "selected": ""%> value="<%=key.toString()%>"><%=purchaseOptionList.get((String) key)%></option>
                        <%
                           }
                           %>	
                     </select>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="providesTokens">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
						<liferay-ui:icon-help message="Subscription Tokens" />
                        <alepo-core:message key="SERVICECOST_PROVIDES_TOKEN" dependson="providesTokens"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:textarea name="providesTokens"  id="providesTokens"><%=serviceOptions.getProvidesTokens()%></alepo-core:textarea>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="purchaseCount">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <liferay-ui:icon-help message="Maximum number of times the service can be purchased by the customer" />
                        <alepo-core:message key="serviceOptions_purchaseCount" dependson="purchaseCount"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:input name="purchaseCount" maxlength="8" id="purchaseCount" class="digits purchaseCount" value="<%=serviceOptions.getPurchaseCount()%>" />
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="requiredTokens">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <liferay-ui:icon-help message="Tokens required to purchase this service" />
                        <alepo-core:message key="serviceOptions_requiredTokens" dependson="requiredTokens"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:input  id="requiredTokens" name="requiredTokens" maxlength="50" value="<%=serviceOptions.getRequiredTokens()%>" />
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="disallowedTokens">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <liferay-ui:icon-help message="Tokens that don't work with this service" />
                        <alepo-core:message key="serviceOptions_disallowedTokens" dependson="disallowedTokens"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:input   name="disallowedTokens" id="disallowedTokens "maxlength="50" value="<%=serviceOptions.getDisallowedTokens()%>" />
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="rewardPoint">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label style="white-space: nowrap;">
                        <alepo-core:message key="REWARD_POINT" dependson="rewardPont"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:input name="rewardPoint" value="<%=serviceOptions.getRewardPoint() %>"  size="10" min="0" class="number" />
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="rewardPointsOnRenewal">
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row" id="rewardPointsOnRenewalTD1">
                     <label style="white-space: nowrap;">
                        <liferay-ui:icon-help message="To disable enter '0', if a non-zero value is entered then points equivalent to that value with be credited on service renewal" />
                        <alepo-core:message key="REWARD_POINT_ON_RENEWAL" dependson="rewardPointsOnRenewal"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row" id="rewardPointsOnRenewalTD2">
                     <alepo-core:input id="rewardPointsOnRenewal" name="rewardPointsOnRenewal" value="<%=serviceOptions.getRewardPointsOnRenewal() %>"  size="10" min="0" class="number" />
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <% if ("true".equalsIgnoreCase(enableAutoDataTopup)) { %>
            <alepo-core:div class="row px-4 pb-2" id="autoTopUpId" dependson="autoTopUp">
               <% String autoTopUp =(serviceOptions.getAutoTopUp()) ? "true":"false"; %>
               <alepo-core:div class="col-sm-12 pb-2 text">
                  <alepo-core:div class="row">
                     <label>
                        <alepo-core:message key="AUTO_TOP_UP" dependson="autoTopUp"/>
                     </label>
                  </alepo-core:div>
                  <alepo-core:div class="row">
                     <alepo-core:check name="autoTopUp" id="autoTopUp" checked="<%=autoTopUp %>"/>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <% } %>
         </fieldset>
      </alepo-core:div>
      <alepo-core:div class="col-md-7 pb-2">
         <fieldset>
            <legend>
               <label>
                  <alepo-core:message key="SERVICECOST_SERVICE_VALIDITY" />
               </label>
            </legend>
            <alepo-core:div class="row px-4" dependson="autoRenew">
               <alepo-core:div class="col-sm-3 pb-2">
                  <alepo-core:div class="row pt-2" >
                     <input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class=" autorenewRadio"  checked="checked" dependson="autoRenew" value="<%=serviceOptions.getAutoRenew() %>" <%=(Boolean.valueOf(serviceOptions.getAutoRenew()) == true) ? "checked": ""%> onchange="javascript:enableExpiryDays(); renewalPointOnAutoRenew();"/>
                     <alepo-core:div class="services-radio">
                        <b>
                           <alepo-core:message class="services-radio" key="PREPAY_CARD_AUTO_RENEW" dependson="autoRenew"/>
                        </b>
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="col-sm-9 pb-2">
                  <alepo-core:div class="row">
                     <div class="input-group col-sm-12  pb-2 mb-3">
                           <div class="input-group-prepend">
                             <span class="input-group-text input-group-left"><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></span>
                           </div>
                             <alepo-core:input id="recurringFeeCycle" size="10" name="recurringFeeCycle" class="recurringFeeCycle mx-0 prepend-left digits" value="<%=serviceOptions.getRecurringFeeCycle() %>" />
                     </div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4" dependson="expiresAfterCycles">
               <alepo-core:div class="col-sm-3 pb-2">
                  <alepo-core:div class="row pt-2" >
                     <input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class="expiresafterRadio"  value="<%=serviceOptions.getAutoRenew() %>" <%=(Boolean.valueOf(serviceOptions.getAutoRenew()) == false) ? "checked": ""%> onchange="javascript:enableExpiryDays(); renewalPointOnExpiresAfterCycles();" dependson=expiresAfterCycles/>
                     <alepo-core:div class="services-radio">
                        <b>
                           <alepo-core:message key="SERVICECOST_EXPIRES_AFTER" dependson="expiresAfterCycles"/>
                        </b>
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="col-sm-9 pb-2">
                  <alepo-core:div class="row">
                     <alepo-core:div class="input-group col-sm-12 pb-2 mb-3">
                       <div class="input-group-prepend">
                         <span class="input-group-text input-group-left"><alepo-core:message key="DAYS" /></span>
                       </div>
                       <alepo-core:input id="validityDays" size="10" name="validityDays" class="validityDays mx-0 prepend-left digits" value="<%=serviceOptions.getValidityDays() %>" />
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4" dependson="validityHours">
               <alepo-core:div class="col-sm-3 pb-2" >
                  <alepo-core:div class="services-radio pt-2">
                     <b>
                        <alepo-core:message key="OR" />
                     </b>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="col-sm-9">
                  <alepo-core:div class="row">
                     <alepo-core:div class="input-group col-sm-12 pb-2 mb-3">
                       <div class="input-group-prepend">
                         <span class="input-group-text input-group-left"><alepo-core:message key="HOURS" /></span>
                       </div>
                       <alepo-core:input id="validityHours" size="10" name="validityHours" class="validityHours mx-0 prepend-left digits" value="<%=serviceOptions.getValidityHours() %>" />
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4" dependson="expiresAfterCycles">
               <alepo-core:div class="col-sm-3 pb-2" >
                  <alepo-core:div class="services-radio pt-2">
                     <b>
                        <alepo-core:message key="OR" />
                     </b>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="col-sm-9 pb-2">
                  <alepo-core:div class="row">
                     <alepo-core:div class="input-group col-sm-12 pb-2 mb-3">
                       <div class="input-group-prepend">
                         <span class="input-group-text input-group-left"><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></span>
                       </div>
                       <alepo-core:input id="expiresAfterCycles" size="10" name="expiresAfterCycles" class="expiresAfterCycles mx-0 prepend-left digits" value="<%=serviceOptions.getExpiresAfterCycles() %>" />
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2"  dependson="perpetual">
               <alepo-core:div class="col-sm-12 pb-2">
                  <alepo-core:div class="row" >
                     <input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class="perpetualRadio"  value="<%=serviceOptions.getAutoRenew() %>" <%=(serviceOptions.isPerpetual())?"checked":"" %> onchange="javascript:enableExpiryDays(); renewalPointOnExpiresAfterCycles();" dependson="perpetual" />
                     <%String perpetual =(serviceOptions.isPerpetual()) ? "true":"false"; %>
                     <alepo-core:div class="services-radio">
                        <b>
                           <alepo-core:message key="SERVICECOST_PERPETUAL" />
                        </b>
                     </alepo-core:div>
                     <alepo-core:check  size="10" style="display:none" name="perpetual" class="perpetual" dependson="perpetual" checked="<%=perpetual%>"/>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <%String isDriveAccountValidity =(serviceOptions.isDriveAccountValidity()) ? "true":"false";
               String displayRow = isDriveAccountValidity.equals("true") ? "block":"none";
               %>
            <alepo-core:div class="row px-4 pb-2" dependson="isDriveAccountValidity" id="isDriveAccountValidityRow" style="display: <%=displayRow%>;">
               <alepo-core:div class="col-sm-12 pb-2">
                  <alepo-core:div class="row">
                     <alepo-core:check name="DriveAccountValidity" checked="<%=isDriveAccountValidity %>"/>
                     <b>
                        <alepo-core:message key="IS_DRIVE_ACCOUNT_VALIDITY"/>
                     </b>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="cancelAllowedAfterDays">
               <alepo-core:div class="col-sm-12 pb-2" >
                  <alepo-core:div class="row d-flex align-items-center">
                     <%String cancelAllowed =(serviceOptions.isCancelAllowed()) ? "true":"false"; %>
                     <alepo-core:check name="cancelAllowed" checked="<%=cancelAllowed %>"/>
                     <label>
                        <alepo-core:message key="ALLOWED_CANCEL"/>
                     </label>
                     <label>
                        <alepo-core:message key="AFTER"/>
                     </label>
                     &nbsp;
                     <div class="input-group col" >
                           <div class="input-group-prepend">
                             <span class="input-group-text input-group-left"><alepo-core:message key="DAYS" dependson="cancelAllowedAfterDays"/></span>
                           </div>
                           <alepo-core:input name="cancelAllowedAfterDays" value="<%=serviceOptions.getCancelAllowedAfterDays() %>" class="digits mx-0 prepend-left"/>
                     </div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="allowBlockingOfService">
               <alepo-core:div class="col-sm-12 pb-2">
                  <alepo-core:div class="row" >
                     <alepo-core:check name="blockAllowed" checked='<%=serviceOptions.getBlockAllowed()?"true":"false"%>'/>
                     <b>
                        <alepo-core:message key="ALLOW_BLOCKING_OF_SERVICE"/>
                     </b>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row px-4 pb-2" dependson="isupdateAllowed">
               <alepo-core:div class="col-sm-12 pb-2">
                  <alepo-core:div class="row" >
                     <alepo-core:check name="updateAllowed" checked='<%=serviceOptions.getUpdateAllowed()?"true":"false"%>'/>
                     <b>
                        <alepo-core:message key="ALLOWED_UPDATE"/>
                     </b>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
         </fieldset>
         <alepo-core:div class="row">
            <alepo-core:div class="col-md pb-2">
               <jsp:include page="/serviceOptions/prepaycards_banks.jsp"></jsp:include>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
   </alepo-core:div>
</alepo-core:div>
<alepo-core:div class="actions alepo-card-footer mx-2">
   <%if (mode.equals("clone")){%>
      <button id="general-update" class="save-button" type="submit" onclick="return OptionvalidateFields();">
          <i class="fa-solid fa-clone btn-icon"></i> <alepo-core:message key="CLONE" />
      </button>					
      <button id="cancel-button" type="button" class="cancel" dependson="cancel" onClick="location.href='<%=backURL.toString()%>'">
          <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="Cancel" />
      </button>
   <%}else{ %>
      <alepo-core:submit class="update-button" languageKey="UPDATE" onclick="return OptionvalidateFields();" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="updateServiceOptions"><alepo-core:message key="UPDATE" />
      </alepo-core:submit>
      <button id="clone-button" class="save-button" type="button" onclick="return modalPopup('<liferay-ui:message key="SERVICE_OPTION_CLONE" />','<%=cloneServiceOption%>',400,270);">
          <i class="fa-solid fa-clone  btn-icon"></i> <alepo-core:message key="CLONE" />
      </button>	
      <button id="cancel-button" type="button" class="cancel" dependson="cancel" onClick="location.href='<%=backURL.toString()%>'">
          <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="Cancel" />
      </button>
   <%} %>
</alepo-core:div>