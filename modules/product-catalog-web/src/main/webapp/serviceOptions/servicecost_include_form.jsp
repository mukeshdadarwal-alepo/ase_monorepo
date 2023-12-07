<jsp:directive.page isELIgnored="false"/>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Set"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.RatePlan"%>
<%@page import="com.alepo.product.ase.model.TieredTariffPolicy"%>
<%@page import="com.alepo.product.ase.service.TieredTariffPolicyLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="java.util.Map"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%><div class="content-tab">
<%@page import="com.alepo.product.ase.model.impl.ServiceOptionsImpl"%>
<%@page import="com.alepo.product.ase.model.ServiceOptions"%>
<%@page import="com.alepo.product.ase.model.TagsAndTokens"%>
<%@page import="com.alepo.product.ase.model.impl.TagsAndTokensImpl"%>
<%@page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil" %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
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
	
	
	PortletURL backURL = renderResponse.createRenderURL();
	backURL.setParameter("struts_action","/ase/services_action");
	backURL.setParameter("CMD", "update360");
	backURL.setWindowState(LiferayWindowState.NORMAL);
	backURL.setParameter("recId", serviceIndex);
	
	PortletURL cloneServiceOption = renderResponse.createRenderURL();
	cloneServiceOption.setParameter("struts_action","/ase/servicescost_action");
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
<script src="${pageContext.request.contextPath}/html/js/service_helper.js?<%=new Date()%>"></script>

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
 .text{
 	 text-align:left;
 }
.crudform input[type="text"] {
    width: 270px;
}

.crudform textarea {
    height: 45px;
    width: 270px;
}
.crudform select {
    width: 275px;
}
</style>
 <input type="hidden" name="<portlet:namespace/>serviceOptionIndex" id="serviceOptionIndex" value="<%=serviceOptions.getServiceOptionIndex() %>" />
 <input type="hidden"   name="currency"  id="currencySelected" value="USD"/>
					<table class="taglib-search-iterator">
						<alepo-core:tr valign="top" >
							<alepo-core:td width="49%" style="background:#EFEFEF;padding:10px" valign="top">
							  <fieldset class="ui-accordion-header" style="padding-bottom: 5px">
								<legend><alepo-core:message key="GENERAL_INFORMATION" /></legend>
								<table class="taglib-search-iterator">
									<alepo-core:tr dependson="serviceName">
										<alepo-core:td class="text">
											<label><alepo-core:message key="SERVICES_SERVICE_NAME" dependson="serviceName"/></label></alepo-core:td>
										<alepo-core:td>
												<input id="serviceIndex" type="hidden" name="<portlet:namespace/>serviceIndex" value="<%=serviceIndex %>" />
											     <label id="serviceNameId" class="" style="float: left"><%=serviceName %></label>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="serviceOptionName">
										<alepo-core:td class="text">
											<label style="padding-right:1px;"><alepo-core:message key="SERVICES_SERVICEOPTIONNAME" dependson="serviceOptionName"/></label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input  class="" id="serviceOptionName" name="serviceOptionName" maxlength="50"  value="<%=serviceOptions.getServiceOptionName() %>"/>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="serviceOptionDisplayName">
										<alepo-core:td class="text">
											<label style="padding-right:1px;"><alepo-core:message key="SERVICES_SERVICEOPTIONDISPLAYNAME" dependson="serviceOptionDisplayName"/></label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input class="" id="serviceOptionDisplayName" name="serviceOptionDisplayName" maxchars="240" value="<%=serviceOptions.getServiceOptionDisplayName() %>"/>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="description">
										<alepo-core:td class="text">
											<label><alepo-core:message key="DESCRIPTION" dependson="description"/></label></alepo-core:td>
										<alepo-core:td>
											<alepo-core:textarea name="description" class="" id="description"><%=serviceOptions.getDescription()%></alepo-core:textarea>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="active">
									 <%String active =(serviceOptions.isActive()) ? "true":"false"; %>
							 		 	 <alepo-core:td class="text">
							   				<label><alepo-core:message key="ACTIVE" dependson="active"/></label>
							   			 </alepo-core:td>
							  			 <alepo-core:td>
							    			<alepo-core:check name="active" checked="<%=active %>"/>
							   			</alepo-core:td>
									</alepo-core:tr>
									
									
									<alepo-core:tr dependson="selectCurrency"> 
							 		 	 <alepo-core:td class="text">
							   				<label><alepo-core:message key="Currency" /></label>
							   			 </alepo-core:td>
							  			 <alepo-core:td>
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
							   			</alepo-core:td>
									</alepo-core:tr>
									
									
									
									<alepo-core:tr dependson="serviceAvailable">
										<alepo-core:td class="text">
											<label ><alepo-core:message key="SERVICES_AVILABLE_TO_PURCHASE" /></label>
									    </alepo-core:td>
										<alepo-core:td>
											<alepo-core:input  name="startDate" size="20" readonly="readonly" id="optionStartDate" value="<%=sd %>"  class="dateTime notPastDate" style="width: 110px;" dependson="startDate"/>
											<b><alepo-core:message key="SERVICE_END_DATE" dependson="endDate"/>
											<alepo-core:input name="endDate" size="20" readonly="readonly" id="optionEndDate"   value="<%=ed %>" class="dateTime notPastDate" style="width: 110px;" dependson="endDate"/>
										</alepo-core:td>
									</alepo-core:tr>
								   	<alepo-core:tr dependson="purchaseOption">
										<alepo-core:td class="text">
											<label><alepo-core:message key="serviceOptions_purchaseOption" dependson="purchaseOption"/></label></alepo-core:td>
										<alepo-core:td>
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
										</alepo-core:td>
									</alepo-core:tr>   
								<alepo-core:tr dependson="providesTokens">
									<alepo-core:td class="text">
										<label>
											<alepo-core:message key="SERVICECOST_PROVIDES_TOKEN" dependson="providesTokens"/>
										</label>
										<alepo-core:td>
										   <alepo-core:textarea name="providesTokens"  id="providesTokens"><%=serviceOptions.getProvidesTokens()%></alepo-core:textarea>
										</alepo-core:td>
									</alepo-core:td>
									<alepo-core:tr dependson="purchaseCount">
										<alepo-core:td class="text">	
											<label style="float: right">
													<liferay-ui:icon-help message="Maximum number of times the service can be purchased by the customer" />
											 		<alepo-core:message key="serviceOptions_purchaseCount" dependson="purchaseCount"/>
											</label>
										 </alepo-core:td>
										<alepo-core:td >
											<alepo-core:input name="purchaseCount" maxlength="8" id="purchaseCount" class="digits purchaseCount" value="<%=serviceOptions.getPurchaseCount()%>" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="requiredTokens">
										<alepo-core:td class="text">
											<label style="float: right">
												<liferay-ui:icon-help message="Tokens required to purchase this service" />
												<alepo-core:message key="serviceOptions_requiredTokens" dependson="requiredTokens"/>
											</label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input  id="requiredTokens" name="requiredTokens" maxlength="50" value="<%=serviceOptions.getRequiredTokens()%>" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="disallowedTokens">
										<alepo-core:td class="text">		
											<label style="float: right">
												<liferay-ui:icon-help message="Tokens that don't work with this service" />
												<alepo-core:message key="serviceOptions_disallowedTokens" dependson="disallowedTokens"/>
											</label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input   name="disallowedTokens" id="disallowedTokens "maxlength="50" value="<%=serviceOptions.getDisallowedTokens()%>" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="rewardPont">
									   <alepo-core:td class="text">
									     <label style="white-space: nowrap;"><alepo-core:message key="REWARD_POINT" dependson="rewardPont"/></label>
									   </alepo-core:td>
									   <alepo-core:td>
									     <alepo-core:input name="rewardPoint" value="<%=serviceOptions.getRewardPoint() %>"  size="10" min="0" class="number" />
									   </alepo-core:td>
									</alepo-core:tr>
									
									<alepo-core:tr dependson="rewardPointsOnRenewal">
									   <alepo-core:td class="text"  id="rewardPointsOnRenewalTD1">
									     <label style="white-space: nowrap;">
										 <liferay-ui:icon-help message="To disable enter '0', if a non-zero value is entered then points equivalent to that value with be credited on service renewal" />
										 <alepo-core:message key="REWARD_POINT_ON_RENEWAL" dependson="rewardPointsOnRenewal"/></label>
									   </alepo-core:td>
									   <alepo-core:td  id="rewardPointsOnRenewalTD2">
									     <alepo-core:input id="rewardPointsOnRenewal" name="rewardPointsOnRenewal" value="<%=serviceOptions.getRewardPointsOnRenewal() %>"  size="10" min="0" class="number" />
									   </alepo-core:td>
									</alepo-core:tr>
									
									<% if ("true".equalsIgnoreCase(enableAutoDataTopup)) { %>
										<alepo-core:tr id="autoTopUpId" dependson="autoTopUp">
										<% String autoTopUp =(serviceOptions.getAutoTopUp()) ? "true":"false"; %>
											 <alepo-core:td class="text">
												<label><alepo-core:message key="AUTO_TOP_UP" dependson="autoTopUp"/></label>
											 </alepo-core:td>
											 <alepo-core:td>
												<alepo-core:check name="autoTopUp" id="autoTopUp" checked="<%=autoTopUp %>"/>
											</alepo-core:td>
										</alepo-core:tr>
									<% } %>
									
								</alepo-core:tr>
								</table>
							</fieldset>
							</alepo-core:td>
							<td></td>
							<alepo-core:td width="49%" style="background:#EFEFEF;padding:10px" valign="top">
							  <fieldset class="ui-accordion-header" style="padding-bottom: 5px">
								  <legend><alepo-core:message key="SERVICECOST_SERVICE_VALIDITY" /></legend>
									<table class="taglib-search-iterator">
									<alepo-core:tr dependson="autoRenew">
										<alepo-core:td>
											<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class=" autorenewRadio"  checked="checked" dependson="autoRenew"
												value="<%=serviceOptions.getAutoRenew() %>" <%=(Boolean.valueOf(serviceOptions.getAutoRenew()) == true) ? "checked": ""%> onchange="javascript:enableExpiryDays(); renewalPointOnAutoRenew();"/><b style="padding-right:8px;"><alepo-core:message key="PREPAY_CARD_AUTO_RENEW" dependson="autoRenew"/></b>
											<alepo-core:input id="recurringFeeCycle" size="10" name="recurringFeeCycle" style="margin-left:20px;"  class="recurringFeeCycle digits" value="<%=serviceOptions.getRecurringFeeCycle() %>" />
											<b><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></b>
										</alepo-core:td>										
									</alepo-core:tr>
									<alepo-core:tr dependson="expiresAfterCycles">
										<alepo-core:td>
											<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class="expiresafterRadio"  value="<%=serviceOptions.getAutoRenew() %>" <%=(Boolean.valueOf(serviceOptions.getAutoRenew()) == false) ? "checked": ""%> onchange="javascript:enableExpiryDays(); renewalPointOnExpiresAfterCycles();" dependson=expiresAfterCycles/>			<b><alepo-core:message key="SERVICECOST_EXPIRES_AFTER" dependson="expiresAfterCycles"/></b>
											<alepo-core:input id="validityDays" size="10" style="margin-left:20px;" name="validityDays" class="validityDays digits" value="<%=serviceOptions.getValidityDays() %>"  />
											<b><alepo-core:message key="DAYS" /></b>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="validityHours">
										<alepo-core:td>
											<b style="padding-left:80px;"><alepo-core:message key="OR" /></b>
											<alepo-core:input id="validityHours" size="10" style="margin-left:15px;" name="validityHours" class="validityHours digits" value="<%=serviceOptions.getValidityHours() %>" />
											<b><alepo-core:message key="HOURS" /></b>									
										</alepo-core:td>									
									</alepo-core:tr>
									<alepo-core:tr dependson="expiresAfterCycles">
										<alepo-core:td>
											<b style="padding-left:80px;"><alepo-core:message key="OR" /></b>
											<alepo-core:input id="expiresAfterCycles" size="10"  style="margin-left:15px;" name="expiresAfterCycles" class="expiresAfterCycles digits" value="<%=serviceOptions.getExpiresAfterCycles() %>"  />
											<b><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></b>									
										</alepo-core:td>									
									</alepo-core:tr>
									<alepo-core:tr dependson="perpetual">
										<alepo-core:td>
											<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class="perpetualRadio"  value="<%=serviceOptions.getAutoRenew() %>" <%=(serviceOptions.isPerpetual())?"checked":"" %> onchange="javascript:enableExpiryDays(); renewalPointOnExpiresAfterCycles();" dependson="perpetual" />
											<%String perpetual =(serviceOptions.isPerpetual()) ? "true":"false"; %>										
											<b style="padding-right:1px;"><alepo-core:message key="SERVICECOST_PERPETUAL" /></b>
											<alepo-core:check  size="10" style="margin-left:20px;display:none" name="perpetual" class="perpetual" dependson="perpetual"   checked="<%=perpetual%>"/>
										</alepo-core:td>
									</alepo-core:tr>
									<%String isDriveAccountValidity =(serviceOptions.isDriveAccountValidity()) ? "true":"false";
									  String displayRow = isDriveAccountValidity.equals("true") ? "block":"none";
									%>
									<alepo-core:tr dependson="isDriveAccountValidity" id="isDriveAccountValidityRow" style="display: <%=displayRow%>;">
										<alepo-core:td>										     		
											 <alepo-core:check name="DriveAccountValidity" checked="<%=isDriveAccountValidity %>"/>
												 <b><alepo-core:message key="IS_DRIVE_ACCOUNT_VALIDITY"/></b>											  		
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="cancelAllowedAfterDays">
										<alepo-core:td>
										     <%String cancelAllowed =(serviceOptions.isCancelAllowed()) ? "true":"false"; %>		
											 <alepo-core:check name="cancelAllowed" checked="<%=cancelAllowed %>"/><b><alepo-core:message key="ALLOWED_CANCEL"/></b>
											  <b style="padding-left:-13px;"><alepo-core:message key="AFTER"/></b><alepo-core:input name="cancelAllowedAfterDays" style="margin-left:3px;width:27px" 
											  class="digits" value="<%=serviceOptions.getCancelAllowedAfterDays() %>"/>
											  <b><alepo-core:message key="DAYS" dependson="cancelAllowedAfterDays"/></b>		
										</alepo-core:td>
									</alepo-core:tr>
									
									<alepo-core:tr dependson="allowBlockingOfService">
										<alepo-core:td>
											 <alepo-core:check name="blockAllowed" checked='<%=serviceOptions.getBlockAllowed()?"true":"false"%>'/>
											 <b><alepo-core:message key="ALLOW_BLOCKING_OF_SERVICE"/></b>
										</alepo-core:td>
									</alepo-core:tr> 
                                               
								</table>
								</fieldset>
								<table>
									<alepo-core:tr>
										<alepo-core:td nowrap="nowrap">
											<jsp:include page="prepaycards_banks.jsp"></jsp:include>
										</alepo-core:td>
									</alepo-core:tr>
								</table>
							</alepo-core:td>
						</alepo-core:tr>	
					</table>
              <hr/>
                <div class="actions">
					<%if (mode.equals("clone")){%>
					<input id="general-update" class="save-button" type="submit" value='<alepo-core:message key="CLONE" />' onclick="return OptionvalidateFields();"/>					
					<input id="cancel-button" type="button" class="cancel" dependson="cancel" value="<alepo-core:message key="Cancel" />" onClick="location.href='<%=backURL.toString()%>'"/>
					<%}else{ %>
				     <alepo-core:submit class="update-button" languageKey="UPDATE" onclick="return OptionvalidateFields();" dependson="updateServiceOptions"/> 
					 <input id="clone-button" class="save-button" type="button" value='<alepo-core:message key="CLONE" />' onclick="return cloneServiceOptions('<liferay-ui:message key="SERVICE_OPTION_CLONE" />','<%=cloneServiceOption%>');"/>	
					 <input id="cancel-button" type="button" class="cancel" dependson="cancel" value="<alepo-core:message key="Cancel" />" onClick="location.href='<%=backURL.toString()%>'"/>
				<%} %>
				</div>

	