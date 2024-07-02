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
	String dateFormat = "dd-M-yy";
	try
	{
		dateFormat = AjaxHelper.getAlepoJavaScriptDateFormat();
	}
	catch (Exception e){}

	if(serviceIndex != null && !serviceIndex.equalsIgnoreCase("-1"))
	{ 
		 serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	else if(!StringUtils.isEmpty(request.getParameter("serviceName"))    )
	{
		serviceName = request.getParameter("serviceName");
		logger.debug("Service Name :"+serviceName);
		List<Object> serviceList=ServicesLocalServiceUtil.dynamicQuery(ServicesLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("serviceName",serviceName)).setProjection(ProjectionFactoryUtil.property("serviceIndex")));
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
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath","/services/services_update360.jsp");
	backURL.setParameter("CMD", "update360");
	backURL.setWindowState(LiferayWindowState.NORMAL);
	if(serviceIndex!=null && !serviceIndex.equals("TO_BE_CHOSEN")){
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

<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>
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

<style>
 .text{
 text-align:left;
 }
</style>

<input type="hidden" id="serviceOptionIndex" value=""/>
<input type="hidden" id="serviceIndex" value=""/>
<input type="hidden"   name="currency"  id="currencySelected" value="USD"/>
<input type="checkbox" id="isPlanLevelTaxApplied" name="isPlanLevelTaxApplied" checked="true" style="display: none;" />
<input name="isPlanLevelDiscountApplied" value="1" type="hidden" />
<alepo-core:div  class="taglib-search-iterator">
			<alepo-core:div class="row" >
					<alepo-core:div class="col-md-5 pb-2">
							  <fieldset>
								<legend><label><alepo-core:message key="GENERAL_INFORMATION" /></label></legend>
								
								<alepo-core:div class="row px-3">
								        <alepo-core:div class="col-sm-6 pb-2 text">
								            	<label><alepo-core:message key="SERVICES_SERVICE_NAME" /><%=serviceIndex.equals("TO_BE_CHOSEN")?"<font color='red'>*</font>":""%></label>
								        	</alepo-core:div>
											<alepo-core:div class="col-sm-6 pb-2">
												<% if(serviceIndex!=null && serviceIndex.equals("TO_BE_CHOSEN") && serviceName.equals("TO_BE_CHOSEN") ){ %>
													<select id="serviceIndexTypeName" name="<portlet:namespace/>serviceIndex" class="required">
														<option value="">Select Service</option>
														<% List<Services> listServices = ServicesLocalServiceUtil.getServiceses(0, ServicesLocalServiceUtil.getServicesesCount());
														for (Services services : listServices) {
														%>
														<option value="<%=services.getServiceIndex() %>"><%=services.getServiceName() %></option>
														<%
														}
														%>
													</select>
												<% } else { %>
													<input id="serviceIndexhiddenId" type="hidden" name="<portlet:namespace/>serviceIndex" value="<%=serviceIndex %>" />
													<label id="serviceNameId" class=""><%=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName()%></label>
												<% } %>
											</alepo-core:div>
										</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="serviceOptionName">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								         <alepo-core:div class="row">
								            <label><alepo-core:message key="SERVICES_SERVICEOPTIONNAME" dependson="serviceOptionName"/></label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:input class="" id="serviceOptionName" name="serviceOptionName" maxlength="50" />
								        </alepo-core:div>
								   </alepo-core:div>
								</alepo-core:div>

								<alepo-core:div class="row px-4 pb-2" dependson="serviceOptionDisplayName">
										<alepo-core:div class="col-sm-12 pb-2 text">
											<alepo-core:div class="row">
												<label><alepo-core:message key="SERVICES_SERVICEOPTIONDISPLAYNAME" dependson="serviceOptionDisplayName"/></label>
											</alepo-core:div>
								        	<alepo-core:div class="row">
												<alepo-core:input class="" id="serviceOptionDisplayName" name="serviceOptionDisplayName" maxchars="240" />
											</alepo-core:div>
								   		</alepo-core:div>
								</alepo-core:div>

								
								<alepo-core:div class="row px-4 pb-2" dependson="description">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label><alepo-core:message key="DESCRIPTION" /></label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:textarea name="description" class="" id="description"></alepo-core:textarea>
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="active">
								        	<alepo-core:check name="active" checked="true"/>
								            <label><alepo-core:message key="ACTIVE"/></label>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="selectCurrency"> 
							 		 	<alepo-core:div class="col-sm-12 pb-2 text">
											<alepo-core:div class="row">
												<label><alepo-core:message key="Currency" /></label>
											</alepo-core:div>
								        	<alepo-core:div class="row">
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
							   				</alepo-core:div>
								    	</alepo-core:div>
									</alepo-core:div>

								<alepo-core:div class="row px-4 pb-2">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label><alepo-core:message key="SERVICES_AVILABLE_TO_PURCHASE" /></label>
								        </alepo-core:div>
								        <alepo-core:div class="row" dependson="endDate">
								        	<alepo-core:div class="col-sm-12 pb-2">
								        	<alepo-core:div class="row">
								        		<label><alepo-core:message key="From"/></label>
								        	</alepo-core:div>
								        	<alepo-core:div class="row">
								           		 <alepo-core:input name="startDate" size="20" readonly="readonly" id="optionStartDate" class="dateTime notPastDate" dependson="startDate"/>
								            </alepo-core:div>
								            <alepo-core:div class="row">
								            	<label><alepo-core:message key="SERVICE_END_DATE"/></label>
								            </alepo-core:div>
								            <alepo-core:div class="row">
								           		<alepo-core:input name="endDate" size="20" readonly="readonly" id="optionEndDate" class="dateTime notPastDate" dependson="endDate"/>
								        	</alepo-core:div>
								        	</alepo-core:div>
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="purchaseOption">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label><alepo-core:message key="serviceOptions_purchaseOption" /></label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:configselect name="purchaseOption" configGroup="PurchaseOption" />
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="providesTokens">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label>
												<liferay-ui:icon-help message="Subscription Tokens" />
												<alepo-core:message key="SERVICECOST_PROVIDES_TOKEN" />
											</label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:textarea name="providesTokens" id="providesTokens"></alepo-core:textarea>
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="purchaseCount">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label>
								                <liferay-ui:icon-help message="Maximum number of times the service can be purchased by the customer"/>
								                <alepo-core:message key="serviceOptions_purchaseCount" />
								            </label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:input name="purchaseCount" maxlength="8" value="1" id="purchaseCount" class="digits purchaseCount" />
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="requiredTokens">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label>
								                <liferay-ui:icon-help message="Tokens required to purchase this service" />
								                <alepo-core:message key="serviceOptions_requiredTokens" />
								            </label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:input id="requiredTokens" name="requiredTokens" maxlength="50" />
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="disallowedTokens">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label>
								                <liferay-ui:icon-help message="Tokens that don't work with this service" />
								                <alepo-core:message key="serviceOptions_disallowedTokens" />
								            </label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:input name="disallowedTokens" id="disallowedTokens" maxlength="50" />
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>
								
								<alepo-core:div class="row px-4 pb-2" dependson="rewardPoint">
								    <alepo-core:div class="col-sm-12 pb-2 text">
								        <alepo-core:div class="row">
								            <label style="white-space: nowrap;"><alepo-core:message key="REWARD_POINT"/></label>
								        </alepo-core:div>
								        <alepo-core:div class="row">
								            <alepo-core:input name="rewardPoint" value="0" size="10" min="0" class="number" />
								        </alepo-core:div>
								    </alepo-core:div>
								</alepo-core:div>

								<alepo-core:div class="row px-4 pb-2" dependson="rewardPointsOnRenewal">
									<alepo-core:div class="col-sm-12 pb-2 text">
									  	<alepo-core:div class="row" id="rewardPointsOnRenewalTD1">
											<label style="white-space: nowrap;">
											<liferay-ui:icon-help message="To disable enter '0', if a non-zero value is entered then points equivalent to that value with be credited on service renewal" />
											<alepo-core:message key="REWARD_POINT_ON_RENEWAL" dependson="rewardPointsOnRenewal"/></label>
									  	</alepo-core:div>
								        <alepo-core:div class="row" id="rewardPointsOnRenewalTD2">
									     	<alepo-core:input id="rewardPointsOnRenewal" name="rewardPointsOnRenewal" value="0"  size="10" min="0" class="number" />
										</alepo-core:div>
									</alepo-core:div>
								</alepo-core:div>
									
									<% if ("true".equalsIgnoreCase(enableAutoDataTopup)) { %>
										<alepo-core:div class="row px-4 pb-2" id="autoTopUpId" dependson="autoTopUp">
								 		 	<alepo-core:div class="col-sm-12 pb-2 text">
								        		<alepo-core:div class="row">
								   					<label><alepo-core:message key="AUTO_TOP_UP"/></label>
								   				</alepo-core:div>
								        		<alepo-core:div class="row">
								    				<alepo-core:check name="autoTopUp" id="autoTopUp" checked="false"/>
												</alepo-core:div>
								   			</alepo-core:div>
										</alepo-core:div>
									<% } %>

								</fieldset>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-7 pb-2">
							  <fieldset>
								  <legend><label><alepo-core:message key="SERVICECOST_SERVICE_VALIDITY" /></label></legend>
								  <alepo-core:div class="row px-4" dependson="autoRenew">
											<alepo-core:div class="col-sm-3 pb-2">
												<alepo-core:div class="row" >
													<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew" class="autorenewRadio" checked="checked" value="true" onchange="javascript:enableExpiryDays();renewalPointOnAutoRenew();" />
													<alepo-core:div class="services-radio"><b><alepo-core:message key="PREPAY_CARD_AUTO_RENEW" /></b></alepo-core:div>
												</alepo-core:div>
											</alepo-core:div>
											<alepo-core:div class="col-sm-9 pb-2">
												<div class="input-group row mb-3" >
                                                      <div class="input-group-prepend">
                                                        <span class="input-group-text input-group-left"><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></span>
                                                      </div>
                                                      <alepo-core:input id="recurringFeeCycle" size="10" name="recurringFeeCycle" class="recurringFeeCycle mx-0 prepend-left digits" />
                                                </div>
											</alepo-core:div>
									</alepo-core:div>
									
									<alepo-core:div class="row px-4" dependson="autoRenew">
										<alepo-core:div class="col-sm-3 pb-2">
											<alepo-core:div class="row" >
												<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew1" class="expiresafterRadio" value="false" onchange="javascript:enableExpiryDays();renewalPointOnExpiresAfterCycles();" />
												<alepo-core:div class="services-radio"><b><alepo-core:message key="SERVICECOST_EXPIRES_AFTER" class="services-radio" /></b></alepo-core:div>
											</alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="col-sm-9 pb-2">
												<div class="input-group row mb-3" >
                                                      <div class="input-group-prepend">
                                                        <span class="input-group-text input-group-left"><alepo-core:message key="DAYS" /></span>
                                                      </div>
                                                      <alepo-core:input id="validityDays" size="10" name="validityDays" class="validityDays mx-0 prepend-left digits" />
                                                </div>
										</alepo-core:div>				
									</alepo-core:div>
									
									<alepo-core:div class="row px-4" dependson="validityHours">
										<alepo-core:div class="col-sm-3 pb-2" >
											<alepo-core:div class="services-radio"><b><alepo-core:message key="OR" /></b></alepo-core:div>
									</alepo-core:div>	
									<alepo-core:div class="col-sm-9">
												<div class="input-group row mb-3" >
                                                      <div class="input-group-prepend">
                                                        <span class="input-group-text input-group-left"><alepo-core:message key="HOURS" /></span>
                                                      </div>
                                                      <alepo-core:input id="validityHours" size="10" name="validityHours" class="validityHours mx-0 prepend-left digits" />
                                                </div>
									</alepo-core:div>
									</alepo-core:div>
									
									<alepo-core:div class="row px-4" dependson="expiresAfterCycles">
										<alepo-core:div class="col-sm-3 pb-2" >
											<alepo-core:div class="services-radio"><b><alepo-core:message key="OR" /></b></alepo-core:div>
										</alepo-core:div>
										<alepo-core:div class="col-sm-9 pb-2">
												<div class="input-group row mb-3" >
                                                      <div class="input-group-prepend">
                                                        <span class="input-group-text input-group-left"><alepo-core:message key="SERVICECOST_RECURRING_FEE_CYCLE" /></span>
                                                      </div>
                                                      <alepo-core:input id="expiresAfterCycles" size="10" name="expiresAfterCycles" class="expiresAfterCycles mx-0 prepend-left digits" />
                                                </div>
										</alepo-core:div>
									</alepo-core:div>
									
									<alepo-core:div class="row px-4 pb-2"  dependson="autoRenew">
										<alepo-core:div class="col-sm-12 pb-2">
											<alepo-core:div class="row" >
												<input type="radio" name="<portlet:namespace/>autoRenew" id="autoRenew1" class="perpetualRadio" value="false" onchange="javascript:enableExpiryDays();renewalPointOnExpiresAfterCycles();" />
												<alepo-core:div class="services-radio"><b><alepo-core:message key="SERVICECOST_PERPETUAL" /></b></alepo-core:div>
												<alepo-core:check size="10" name="perpetual" style="display:none" class="perpetual" dependson="perpetual" checked="false" />
											</alepo-core:div>	
										</alepo-core:div>
									</alepo-core:div>
									
									<alepo-core:div class="row px-4 pb-2" dependson="isDriveAccountValidity" id="isDriveAccountValidityRow" style="display: none;">
									  <alepo-core:div class="col-sm-12 pb-2">
										<alepo-core:div class="row">										     		
											 <alepo-core:check name="DriveAccountValidity" checked=""/>
												 <b><alepo-core:message key="IS_DRIVE_ACCOUNT_VALIDITY"/></b>											  		
										</alepo-core:div>
									  </alepo-core:div>
									</alepo-core:div>

									<alepo-core:div class="row px-4 pb-2" dependson="cancelAllowedAfterDays">
									 <alepo-core:div class="col-sm-12 pb-2" >
										<alepo-core:div class="row">
												 <alepo-core:check name="cancelAllowed" checked="false"/><label class="pt-1"><alepo-core:message key="ALLOWED_CANCEL"/></label>
											  <label class="pt-1"><alepo-core:message key="AFTER"/></label> &nbsp; 
										
											<div class="input-group mb-3" >
												<alepo-core:check name="cancelAllowed" checked="false"/><label class="pt-1"><alepo-core:message key="ALLOWED_CANCEL"/></label>
												<label><alepo-core:message key="AFTER"/></label>
												<div class="input-group-prepend">
													<span class="input-group-text input-group-left"><alepo-core:message key="DAYS" /></span>
												</div>
												<alepo-core:input name="cancelAllowedAfterDays" value="0" readOnly="readOnly"  class="digits mx-0 prepend-left"/>
											</div>
										</alepo-core:div>
										
									  </alepo-core:div>
									</alepo-core:div>

									<alepo-core:div class="row px-4 pb-2" dependson="allowBlockingOfService">
										<alepo-core:div class="col-sm-12 pb-2">
											<alepo-core:div class="row" >
												 <alepo-core:check name="blockAllowed" checked='<%=serviceTagsList.contains(alacarteServiceTag)?"false":"true"%>'/>
												 <b><alepo-core:message key="ALLOW_BLOCKING_OF_SERVICE"/></b> 		
											</alepo-core:div>
										</alepo-core:div>
									</alepo-core:div>
									<alepo-core:div class="row px-4 pb-2" dependson="isupdateAllowed">
               							<alepo-core:div class="col-sm-12 pb-2">
                  							<alepo-core:div class="row" >
                     							<alepo-core:check name="updateAllowed" checked='<%=serviceTagsList.contains(alacarteServiceTag)?"false":"true"%>'/>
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
				<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
					<alepo-core:submit id="general-add" class="save-button"  languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon"  onclick="return OptionvalidateFields();" dependson="addServiceOptions"/>
					<%if(serviceIndex!=null && serviceIndex.equals("TO_BE_CHOSEN") && serviceName.equals("TO_BE_CHOSEN")){ %>
					<%}else{%>
					 <alepo-core:button id="cancel-button" languageKey="Cancel" iconClass="fa-solid fa-xmark btn-outline-icon" dependson="cancel" onclick="Close()"/>
					<%}%>
				</alepo-core:div>
</div>