<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.service.TieredTariffPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.TieredTariffPolicy"/>
<jsp:directive.page import="com.alepo.product.ase.model.ChargeableEvent"/>
<jsp:directive.page import="com.alepo.product.ase.service.ChargeableEventLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.CUG"/>
<jsp:directive.page import="com.alepo.product.ase.service.CUGLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.RatePlanLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.RatePlan"/>
<jsp:directive.page import="com.alepo.product.ase.model.ServiceOptions"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.Services"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.FeesTypeLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<div class="content-tab">


<%@include file="../init.jsp" %>

<%

		
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	Log logger=LogFactoryUtil.getLog(ServiceOptions.class.getName());
	session.setAttribute("selectedTab","SERVICE_OPTION");
	Map<String, String[]> result = new HashMap<String, String[]>();
	Map<String, String[]> resultServices = new HashMap<String, String[]>();
	String enableAutoDataTopup = GetterUtil.getString(ConfUtil.getInstance().getKeyValue("Misc", "enableAutoDataTopup", "false"));
	int resultCount = 0;String serviceName="";
	
	String serviceIndex = request.getParameter("serviceIndex");
	String serviceOptionIndex = request.getParameter("recId");
	String recId = request.getParameter("recId");
	String alacarteServiceTag = SystemConfigurationsLocalServiceUtil.get("alacarteServiceTag", "");
	List<String> serviceTagsList = new ArrayList<String>();
	logger.debug("recId.."+recId);
	logger.debug("Record Id  :"+serviceIndex);
	Map<String,String> currencySymbolMap=ConfUtil.getInstance().getKeyValues("[Constants]","rbs.conf");
	String currencyName=currencySymbolMap.get("CurrencyName");
	logger.debug("CurrencyName : "+currencyName);
	

	if(serviceIndex != null && !serviceIndex.equalsIgnoreCase("-1"))
	{ 
		 serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	else if(!StringUtils.isEmpty(request.getParameter("serviceName"))    )
	{
		serviceName = request.getParameter("serviceName");
		logger.debug("Service Name :"+serviceName);
		List<Object> serviceList=ServicesLocalServiceUtil.dynamicQuery(DynamicQueryFactoryUtil.forClass(Services.class).add(RestrictionsFactoryUtil.eq("serviceName",serviceName)).setProjection(ProjectionFactoryUtil.property("serviceIndex")));
		logger.debug("serviceList : "+serviceList.size());
		if(serviceList.size()!=0)
		{
			serviceIndex=String.valueOf((Long)serviceList.get(0));
			logger.debug("serviceIndex : "+serviceIndex);
		}
	}else{
	
		serviceName ="TO_BE_CHOSEN";
		serviceIndex="TO_BE_CHOSEN";
	}
	Map<String, String> objMap1 = null;
	logger.debug(serviceName);
	logger.debug(serviceIndex);
	PortletURL backURL = renderResponse.createRenderURL();
	backURL.setParameter("struts_action","/ase/services_action");
	backURL.setParameter("CMD", "update360");
	backURL.setWindowState(LiferayWindowState.NORMAL);
	if(serviceIndex!=null && !serviceIndex.equals("TO_BE_CHOSEN"))
	{
		backURL.setParameter("recId", serviceIndex);
   		serviceTagsList = Arrays.asList(TagsAndTokensLocalServiceUtil.getTag(Long.valueOf(serviceIndex), Services.class).split(","));
	}
	
	logger.debug("Service Tags for " + serviceName + " : " + serviceTagsList);
 
	//this configuration contains 3 default charge types Service Period Fee,Service Setup Fee,Deposit Fees.
	//At the time of service option creation,these default values are required  
    Map<String, String> feesConfigurationMap = ConfUtil.getInstance().getKeyValues("[FeesConfiguration]", "admin.conf");
	String[] serviceOptionFeesArray = feesConfigurationMap.get("ServiceOptionsFees").split(",");
	List<String> feeList = Arrays.asList(serviceOptionFeesArray);
	List<FeesType> feeTypeList = FeesTypeLocalServiceUtil.getFeesTypes(0, FeesTypeLocalServiceUtil.getFeesTypesCount());
	int count=1;

   
		
		
		
%>

<style>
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
	.text{
 		text-align:left;
 	}
</style>
<script src="${pageContext.request.contextPath}/html/js/service_helper.js?<%=new Date()%>"></script>
<script>

 jQuery(document).ready(function() 
 {
	$('#autoTopUpId').hide();
 	enableExpiryDays();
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
	$("#rewardPointsOnRenewal").val("0");
	$("#rewardPointsOnRenewalTD1").show();
	$("#rewardPointsOnRenewalTD2").show();
};
function renewalPointOnExpiresAfterCycles(){
	$("#rewardPointsOnRenewal").val("0");
	$("#rewardPointsOnRenewalTD1").hide();
	$("#rewardPointsOnRenewalTD2").hide();
};

function Close()
{
	   location.href="<%=backURL.toString()%>";
}
</script>

<% if(feeTypeList!=null)
{
	for(java.util.Iterator<FeesType> objFee=feeTypeList.iterator(); objFee.hasNext();) 
	{ 
		FeesType feesType=objFee.next();
		if(feeList.contains(feesType.getName()) )
		{
			
	%>
	<input type="hidden" class="feeTypes" name='<%="optionFeeType-"+count%>'  value='<%=feesType.getFeeTypeIndex()%>'/>
	<input type="hidden" class="feeTypes" name='<%="optionFeeAmount-"+count%>'  value="0"/>
	<% 	count++;
		}
	} 
}%>


<input type="hidden" id="serviceOptionIndex" value=""/>
<input type="hidden" id="serviceIndex" value=""/>
<input type="hidden"   name="currency"  id="currencySelected" value="USD"/>
<input type="checkbox" id="isPlanLevelTaxApplied" name="isPlanLevelTaxApplied" checked="true" style="display: none;" />
<input name="isPlanLevelDiscountApplied" value="1" type="hidden" />
			<table class="taglib-search-iterator">
						<alepo-core:tr valign="top">
							<alepo-core:td width="49%" style="background:#EFEFEF;padding:10px" valign="top">
							  <fieldset class="ui-accordion-header" style="padding-bottom: 5px">
								<legend><alepo-core:message key="GENERAL_INFORMATION" /></legend>
							      <table class="taglib-search-iterator" >
									<alepo-core:tr>
										<alepo-core:td class="text" >
											<label><alepo-core:message key="SERVICES_SERVICE_NAME" /><%=serviceIndex.equals("TO_BE_CHOSEN")?"<font color='red'>*</font>":""%></label>
									  </alepo-core:td>
										<alepo-core:td>
										<% if(serviceIndex!=null && serviceIndex.equals("TO_BE_CHOSEN") && serviceName.equals("TO_BE_CHOSEN") ){ %>
											<select id="serviceIndexTypeName" name="<portlet:namespace/>serviceIndex" class="required" >
											      <option value="">Select Service</option> 
												<% List<Services>listServices =   ServicesLocalServiceUtil.getServiceses(0, ServicesLocalServiceUtil.getServicesesCount()) ;
													for(Services services : listServices){
												%>
												<option value="<%=services.getServiceIndex() %>"> <%=services.getServiceName() %></option>
												<% 
												}
												%>
											</select>          					
										<% } else { %>
											<input id="serviceIndexhiddenId" type="hidden" name="<portlet:namespace/>serviceIndex" value="<%=serviceIndex %>" />
											<label id="serviceNameId" class="" style="float: left"><%=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName()%></label>
										<% } %>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="serviceOptionName">
										<alepo-core:td class="text">
											<label style="padding-right:1px;"><alepo-core:message key="SERVICES_SERVICEOPTIONNAME" dependson="serviceOptionName"/></label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input class="" id="serviceOptionName" name="serviceOptionName" maxlength="50" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="serviceOptionDisplayName">
										<alepo-core:td class="text">
											<label style="padding-right:1px;"><alepo-core:message key="SERVICES_SERVICEOPTIONDISPLAYNAME" dependson="serviceOptionDisplayName"/></label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input class="" id="serviceOptionDisplayName" name="serviceOptionDisplayName" maxchars="240" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="description">
										<alepo-core:td class="text">
											<label><alepo-core:message key="DESCRIPTION" /></label></alepo-core:td>
										<alepo-core:td>
											<alepo-core:textarea name="description" class="" id="description"></alepo-core:textarea>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="active">
							 		 	 <alepo-core:td class="text">
							   				<label><alepo-core:message key="ACTIVE"/></label>
							   			 </alepo-core:td>
							  			 <alepo-core:td>
							    			<alepo-core:check name="active" checked="true"/>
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
																for (Object key : currencyOptionList.keySet().toArray()) {										
																			if(currencyOptionList.get((String) key).equals("$")){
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
									
									
									
									
									
									<alepo-core:tr>
										<alepo-core:td class="text" >
											<label ><alepo-core:message key="SERVICES_AVILABLE_TO_PURCHASE" /></label>
									    </alepo-core:td>
										<alepo-core:td dependson="endDate">
											<alepo-core:input  name="startDate" size="20" readonly="readonly" id="optionStartDate"  class="dateTime notPastDate" style="width: 110px;" dependson="startDate"/>
											<b><alepo-core:message key="SERVICE_END_DATE"/>	
											<alepo-core:input  name="endDate" size="20" readonly="readonly" id="optionEndDate"  class="dateTime notPastDate" style="width: 110px;" dependson="endDate"/>
										</alepo-core:td>
									</alepo-core:tr>
								   	<alepo-core:tr dependson="purchaseOption">
										<alepo-core:td class="text">
											<label><alepo-core:message key="serviceOptions_purchaseOption" /></label></alepo-core:td>
										<alepo-core:td>
							                <alepo-core:configselect name="purchaseOption" configGroup="PurchaseOption" />
										</alepo-core:td>
									</alepo-core:tr>   
								  <alepo-core:tr dependson="providesTokens">
									<alepo-core:td class="text">
										<label>
											<liferay-ui:icon-help message="Subscription Tokens" />
											<alepo-core:message key="SERVICECOST_PROVIDES_TOKEN" />
										</label>
										<alepo-core:td>
										   <alepo-core:textarea name="providesTokens"  id="providesTokens"></alepo-core:textarea>
										</alepo-core:td>
									</alepo-core:td>
									<alepo-core:tr dependson="purchaseCount">
										<alepo-core:td class="text">
											<label style="float: right">
													<liferay-ui:icon-help message="Maximum number of times the service can be purchased by the customer"/>
											 		<alepo-core:message key="serviceOptions_purchaseCount" />
											</label>
										 </alepo-core:td>
										<alepo-core:td>
											<alepo-core:input name="purchaseCount" maxlength="8" value="1" id="purchaseCount" class="digits purchaseCount" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="requiredTokens">
										<alepo-core:td class="text">
											<label style="float: right">
												<liferay-ui:icon-help message="Tokens required to purchase this service" />
												<alepo-core:message key="serviceOptions_requiredTokens" />
											</label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input  id="requiredTokens" name="requiredTokens" maxlength="50" />
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="disallowedTokens">
										<alepo-core:td class="text">
											<label style="float: right">
												<liferay-ui:icon-help message="Tokens that don't work with this service" />
												<alepo-core:message key="serviceOptions_disallowedTokens" />
											</label>
										</alepo-core:td>
										<alepo-core:td>
											<alepo-core:input  name="disallowedTokens" id="disallowedTokens" maxlength="50" />
										</alepo-core:td>
									</alepo-core:tr>
									 <alepo-core:tr dependson="rewardPoint">
									   <alepo-core:td class="text">
									     <label style="white-space: nowrap;"><alepo-core:message key="REWARD_POINT"/></label>
									   </alepo-core:td>
									   <alepo-core:td>
									     <alepo-core:input name="rewardPoint" value="0"  size="10" min="0" class="number" />
									   </alepo-core:td>
									</alepo-core:tr>
									
									<alepo-core:tr dependson="rewardPointsOnRenewal">
									   <alepo-core:td class="text"  id="rewardPointsOnRenewalTD1">
									     <label style="white-space: nowrap;">
										 <liferay-ui:icon-help message="To disable enter '0', if a non-zero value is entered then points equivalent to that value with be credited on service renewal" />
										 <alepo-core:message key="REWARD_POINT_ON_RENEWAL" dependson="rewardPointsOnRenewal"/></label>
									   </alepo-core:td>
									   <alepo-core:td  id="rewardPointsOnRenewalTD2">
									     <alepo-core:input id="rewardPointsOnRenewal" name="rewardPointsOnRenewal" value="0"  size="10" min="0" class="number" />
									   </alepo-core:td>
									</alepo-core:tr>
									
									<% if ("true".equalsIgnoreCase(enableAutoDataTopup)) { %>
										<alepo-core:tr id="autoTopUpId" dependson="autoTopUp">
								 		 	 <alepo-core:td class="text">
								   				<label><alepo-core:message key="AUTO_TOP_UP"/></label>
								   			 </alepo-core:td>
								  			 <alepo-core:td>
								    			<alepo-core:check name="autoTopUp" id="autoTopUp" checked="false"/>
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
											<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class=" autorenewRadio"  checked="checked" value="true" onchange="javascript:enableExpiryDays();renewalPointOnAutoRenew();" />
											<b style="padding-right:6px;"><alepo-core:message key="PREPAY_CARD_AUTO_RENEW" /></b>
											<alepo-core:input id="recurringFeeCycle" size="10" style="margin-left:20px;" name="recurringFeeCycle" class="recurringFeeCycle digits" />
										 	<b><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></b>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="autoRenew">
										<alepo-core:td>
											<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew1" class="expiresafterRadio"  value="false" onchange="javascript:enableExpiryDays(); renewalPointOnExpiresAfterCycles();" />										
											<b><alepo-core:message key="SERVICECOST_EXPIRES_AFTER" /></b>
											<alepo-core:input id="validityDays" size="10" style="margin-left:20px;" name="validityDays" class="validityDays digits" />
											<b><alepo-core:message key="DAYS" /></b>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="validityHours">
										<alepo-core:td>
											<b style="padding-left:76px;"><alepo-core:message key="OR" /></b>
											<alepo-core:input id="validityHours" size="10" style="margin-left:15px;" name="validityHours" class="validityHours digits"  />
											<b><alepo-core:message key="HOURS" /></b>									
										</alepo-core:td>									
									</alepo-core:tr>
									<alepo-core:tr dependson="expiresAfterCycles">
										<alepo-core:td>
											<b style="padding-left:76px;"><alepo-core:message key="OR" /></b>
											<alepo-core:input id="expiresAfterCycles" size="10"  style="margin-left:15px;" name="expiresAfterCycles" class="expiresAfterCycles digits" />
											<b><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></b>									
										</alepo-core:td>									
									</alepo-core:tr>
									<alepo-core:tr dependson="autoRenew">
										<alepo-core:td>
											<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew1" class="perpetualRadio"  value="false" onchange="javascript:enableExpiryDays(); renewalPointOnExpiresAfterCycles();" />										
											<b style="padding-right:1px;"><alepo-core:message key="SERVICECOST_PERPETUAL" /></b>
											<alepo-core:check   size="10" style="margin-left:20px;display:none" name="perpetual" class="perpetual" dependson="perpetual"  checked="false"/>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="isDriveAccountValidity" id="isDriveAccountValidityRow" style="display: none;">
										<alepo-core:td>										     		
											 <alepo-core:check name="DriveAccountValidity" checked=""/>
												 <b><alepo-core:message key="IS_DRIVE_ACCOUNT_VALIDITY"/></b>											  		
										</alepo-core:td>
									</alepo-core:tr>
                                                          
                                                                                                    
									<alepo-core:tr dependson="cancelAllowedAfterDays">
										<alepo-core:td>
											 <alepo-core:check name="cancelAllowed" checked="false"/><b><alepo-core:message key="ALLOWED_CANCEL"/></b>
											  <b style="padding-left:-13px;"><alepo-core:message key="AFTER"/></b>
											  <alepo-core:input name="cancelAllowedAfterDays" value="0" readOnly="readOnly" style="margin-left:3px;width:27px" class="digits"/>
											  <b><alepo-core:message key="DAYS" /></b>		
										</alepo-core:td>
									</alepo-core:tr>
									
									<alepo-core:tr dependson="allowBlockingOfService">
										<alepo-core:td>
											 <alepo-core:check name="blockAllowed" checked='<%=serviceTagsList.contains(alacarteServiceTag)?"false":"true"%>'/>
											 <b><alepo-core:message key="ALLOW_BLOCKING_OF_SERVICE"/></b> 		
										</alepo-core:td>
									</alepo-core:tr>
								
								</table>
								</fieldset>
								<table>
									<alepo-core:tr>
										<alepo-core:td width="49%" style="background:#EFEFEF;padding:10px" valign="top">
											<jsp:include page="prepaycards_banks.jsp"></jsp:include>
										</alepo-core:td>
									</alepo-core:tr>
								</table>
							</alepo-core:td>
						</alepo-core:tr>
						
					</table>
				<hr/>
				<alepo-core:div class="actions">
					<alepo-core:submit id="general-add" class="save-button"  languageKey="SAVE"  onclick=" return OptionvalidateFields();" dependson="addServiceOptions"/>
					<%if(serviceIndex!=null && serviceIndex.equals("TO_BE_CHOSEN") && serviceName.equals("TO_BE_CHOSEN")){ %>
					<%}else{%>
					 <alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Close()"/>
					<%}%>
				</alepo-core:div>
</body>
</div>