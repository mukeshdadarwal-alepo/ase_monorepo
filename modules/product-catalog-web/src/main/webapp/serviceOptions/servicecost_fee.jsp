
<%@include file="../init.jsp" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.workflow.utils.DateParserHelper"%>;
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>;
<%@page import="com.alepo.se.utils.constants.StringPoolExt"%>;
<%
	Log logger = LogFactoryUtil.getLog("servicecost_fee.jsp");
	Map<String, String> GLCodes = ConfUtil.getInstance().getKeyValues( "GLCode","Message.properties");
	request.setAttribute("GLCodes", GLCodes);
	
	boolean formulateFee = false;
	String itemTable = "";
	PortletURL fetchChannel = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	fetchChannel.setParameter("mvcPath", "/ase/servicesparameters_action");
	fetchChannel.setParameter("CMD", "getPCChannelList");
	
	Map<String,String> chargeableEventMap = new HashMap<String,String>();
	List<RatePlan> ratePlanList = RatePlanLocalServiceUtil.getRatePlans(0, 
	RatePlanLocalServiceUtil.getRatePlansCount());
	
	DynamicQuery chargeableEventQuery = ChargeableEventLocalServiceUtil.dynamicQuery().add(
		RestrictionsFactoryUtil.isNotNull("chargingEventLabel")).setProjection(
		ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("chargingEventLabel")));
		
	List<Object> chargeableEventList = ChargeableEventLocalServiceUtil.dynamicQuery(chargeableEventQuery);
	Map<Object, Object> map = new HashMap<Object, Object>();
	Iterator iterator = chargeableEventList.iterator();
	while (iterator.hasNext())
	{
		String str = (String) iterator.next();
		if (null != str && !str.equals("") )
		{
		   	for(String ch:str.split(","))
			{
			 	chargeableEventMap.put(ch,ch);
			}
		 }
	 }

	List<TieredTariffPolicy> tieredTarrifPolicy = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicies(0, TieredTariffPolicyLocalServiceUtil.getTieredTariffPoliciesCount());
	List<TaxTypes> taxTypes = TaxTypesLocalServiceUtil.getTaxTypeses(0, TaxTypesLocalServiceUtil.getTaxTypesesCount());
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencyName = currencySymbolMap.get("CurrencySymbol");
	Map<String, String> taxBeforeDiscountMap = ConfUtil.getInstance().getKeyValues("[Billing]", "admin.conf");

	String serviceOptionIndex = request.getParameter("serviceOptionIndex");
	String serviceOptionName= request.getParameter("serviceOptionName");
	String recId = request.getParameter("recId");
	
	if(serviceOptionIndex == null)
	{
		serviceOptionIndex = request.getParameter("recId");
	}
	
	ServiceOptions serviceOption = null;
	boolean isRatecutter =false;
	String serviceName ="";
	if(serviceOptionIndex != null)
	{
  		serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(serviceOptionIndex));
		Services service = serviceOption.fetchService();
		if(service.getServiceType() == 3)
		{
			isRatecutter = true;
			serviceName=service.getServiceName();
		}
	}
	
	Map<String, String> feesConfigurationMap = ConfUtil.getInstance().getKeyValues("[FeesConfiguration]", "admin.conf");
	List<String> feeList = Arrays.asList(feesConfigurationMap.get("ServiceOptionsFees").split(","));
	List<FeesType> feeTypeList = FeesTypeLocalServiceUtil.getFeesTypes(0, FeesTypeLocalServiceUtil.getFeesTypesCount());	
	
	List<String> serviceOptionAllowedFeeCategoryList = Arrays.asList(feesConfigurationMap.get("ServiceOptionsAllowedFeeCategory").split(","));
	
			List<FeesType> copyFeeTypeList = new ArrayList<>(feeTypeList);
				Iterator<FeesType> iterator_ = copyFeeTypeList.iterator();
				
				while (iterator_.hasNext()) {
					FeesType feesType = iterator_.next();
					
					if (!serviceOptionAllowedFeeCategoryList.contains(String.valueOf(feesType.getFeeCategory()))) {
						iterator_.remove();
					}
				}
				feeTypeList = copyFeeTypeList;
	/*
	List<FeesType> feeTypeListObj = null;
	for(FeesType obj : feeTypeListObj)
	{
	    if(feeList.contains(obj.getName()))
	    {
	        feeTypeList.add(obj);
	    }
	}*/
	
	List<ServiceOptionsFees> serviceOptionsFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOption(Long.parseLong(serviceOptionIndex));
	
	boolean feesListFlag = false;
	if(serviceOptionsFeesList != null && !serviceOptionsFeesList.isEmpty())
	{
	    feesListFlag = true;
		for(ServiceOptionsFees optionsFees : serviceOptionsFeesList)
		{
			if(optionsFees.getReferenceColumn() != null && !optionsFees.getReferenceColumn().isEmpty())
			{
				formulateFee = true;
				if(optionsFees.getReferenceColumn().contains("$"))
				{
					itemTable = optionsFees.getReferenceColumn().substring(0,optionsFees.getReferenceColumn().indexOf("$"));
					optionsFees.setReferenceColumn(optionsFees.getReferenceColumn().substring(optionsFees.getReferenceColumn().indexOf("$"),optionsFees.getReferenceColumn().length()));
					
				}	
			}
		}
	}
	
	request.setAttribute("serviceOption", serviceOption);
	request.setAttribute("currencyName", currencyName);
	request.setAttribute("chargeableEventMap", chargeableEventMap);
	request.setAttribute("ratePlanList", ratePlanList);
	request.setAttribute("tieredTarrifPolicy", tieredTarrifPolicy);
	request.setAttribute("taxTypes", taxTypes);
	request.setAttribute("feeTypeList", feeTypeList);
	request.setAttribute("formulateFee", formulateFee);
	request.setAttribute("itemTable", itemTable);

	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath","/services/services_update360.jsp");
	backURL.setParameter("CMD", "update360");
	backURL.setWindowState(LiferayWindowState.NORMAL);
	backURL.setParameter("recId", String.valueOf(serviceOption.getServiceIndex()));
	
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL2.setParameter("mvcPath","/serviceOptions/servicescost_template.jsp");
	renderURL2.setWindowState(LiferayWindowState.POP_UP);
	renderURL2.setParameter("CMD", "viewtemplate");
	
%>

<style type="text/css">
	.error_setupFeeInstalmentPeriod
	{
	   font-weight:bold;
	   color:red;
	}
    input[type=Number]{
		background-repeat: no-repeat;
		border: 1px solid;
		border-color: #BFBFBF #DEDEDE #DEDEDE #BFBFBF;
		font: 1em Arial,Helvetica,Verdana,sans-serif;
		height:35px;
		padding: 3px 3px;
		width: 70px;
	}
	.col-width
	{
	 width : 30%;
	}
</style>
<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>

<script type="text/javascript">
	function Close()
	{
		location.href = "<%=backURL.toString()%>";
	}
	
	//Insert new Usage Rating
	function addUsageRatingRow(element)
	{
		var usageRatingRowCount = parseInt($("#serviceUsageRatingConfigurationBase").children().length) + 1;
		
		$('#serviceUsageRatingConfigurationBase').
			append("<tr id='UsageRatingRow-"+usageRatingRowCount+"'>"+
			"<td>"+
			"<select index="+usageRatingRowCount+" name='<portlet:namespace/>eventChargeLabel' id='eventChargeLabel-"+usageRatingRowCount+"' class='eventChargeName form-control' style='width:210px;' >"+
			"</select>"+
			"</td>"+
			"<td>"+
			"<select index="+usageRatingRowCount+" name='<portlet:namespace/>ratePlan' class='form-control' id='ratePlanId-"+usageRatingRowCount+"' style='width:210px;'>"+
			"</select>"+
			"</td>"+
			"<td id='priorityColumn-"+usageRatingRowCount+"'>"+
			"<input id='priority-"+usageRatingRowCount+"'  type='Number' class='ratePlanPriority form-control' min='1' />"+
			"</td>"+
			"<td>"+
			"<i class='fa-solid fa-circle-plus' id='buttonUsageRatingRow-"+usageRatingRowCount+"' name='addUsageRatingRow-"+usageRatingRowCount+"' onclick='addUsageRatingRow(this)'></i>"+
			"</td>"+
			"<td>"+
			"<i class='fa-solid fa-circle-minus' id='buttonRemoveUsageRatingRow-"+usageRatingRowCount+"' name='removeUsageRatingRow-"+usageRatingRowCount+"' onclick='removeUsageRatingRow(this)'></i>"+
			"</td>"+
		"</tr>"
		);
		
		<%if(!isRatecutter){%>
			$("#priorityColumn-"+usageRatingRowCount).remove();
		<%}%>
		
		var eventElementId = "#eventChargeLabel-"+usageRatingRowCount;
		$(eventElementId).append($("<option></option>").attr("value", "").text("--Select--"));
		<%for (String key : chargeableEventMap.keySet()){%>
			$(eventElementId).append($("<option></option>").attr("value", '<%=key%>').text('<%=key%>'));
		<%}%>

		var ratePlanElementId = "#ratePlanId-"+usageRatingRowCount;
		$(ratePlanElementId).append($("<option></option>").attr("value", "").text("--Select--"));
		
		$(ratePlanElementId).append($("<option style='font-weight: bold; color: red' disabled='disabled'></option>").attr("value", "--Rate Plan--").text(" --Rate Plan-- "));		
		<%for(RatePlan ratePlanObj : ratePlanList){%>
		    $(ratePlanElementId).append($("<option></option>").attr("value", '<%=ratePlanObj.getRatePlanIndex()%>').text('<%=ratePlanObj.getName()%>'));
		<%}%>
		
		$(ratePlanElementId).append($("<option style='font-weight: bold; color: red' disabled='disabled'></option>").attr("value", "--Tiered Tariff--").text(" --Tiered Tariff-- "));
		<%for(TieredTariffPolicy tieredTarrifPolicyObj : tieredTarrifPolicy){%>
			$(ratePlanElementId).append($("<option></option>").attr("value", '<%= tieredTarrifPolicyObj.getTieredTariffPolicyIndex() %>').text('<%=tieredTarrifPolicyObj.getName()%>'));
		<%}%>
		
		var hidePreviousUsageRatingRemoveId = "buttonRemoveUsageRatingRow-" + (usageRatingRowCount - 1);
		$("#"+hidePreviousUsageRatingRemoveId).hide();
		
	}
	
	//Remove newly added Usage Rating
	function removeUsageRatingRow(element)
	{
		var usageRatingRowCount = parseInt($("#serviceUsageRatingConfigurationBase").children().length);
		var elementId = $(element).attr('id');
		var tableNo = elementId.split('-');
		var optionTable = tableNo[1]; 
		var UsageRatingTRId = "UsageRatingRow-" + optionTable;
		var showPreviousOptionRemoveId = "buttonRemoveUsageRatingRow-" + (optionTable - 1);
		$("#"+showPreviousOptionRemoveId).show();
		$("#"+UsageRatingTRId).remove();
	}
	
	//Insert new rows for saved Usage Rating  
	function addUsageRating()
	{
		var isRatecutter = '<%=isRatecutter%>';
		var defaultUsageRatingRowCount = 8;
		var ratingTokenText=$('#desc').val();
		if(ratingTokenText != '')
		{
			if(isRatecutter === "true")
			{
				var ratingTokenJsonArray = JSON.parse($('#desc').val());
				defaultUsageRatingRowCount = Object.keys(ratingTokenJsonArray).length;	
			}
			else
			{
				var ratingTokens = ratingTokenText.split(",");
				defaultUsageRatingRowCount = ratingTokens.length;
			}
		}
	
		// 8 default row are present in UsageRating
		for(var rateplan=9; rateplan <= defaultUsageRatingRowCount ;rateplan++)
		{
				addUsageRatingRow(this);	
		}		
	}
	
	jQuery(document).ready(function() 
	{
		addUsageRating();
		setRatingTokens('<%=isRatecutter%>');
		var CurrencyVal = document.getElementById("CurrencyIndex").value;
		$('.currencyName').text(CurrencyVal);

	   $("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		
		
	});

	function validateCheckbox(){
		var isPlanLevelTaxApplied = document.getElementById("isPlanLevelTaxApplied");
		var parent = isPlanLevelTaxApplied.parentElement;
		parent.removeChild(isPlanLevelTaxApplied);
		var newIsPlanLevelTaxApplied = document.createElement("input");
		newIsPlanLevelTaxApplied.type = "checkbox";
		newIsPlanLevelTaxApplied.id = "isPlanLevelTaxApplied";
		newIsPlanLevelTaxApplied.onchange = validateCheckbox;
		parent.appendChild(newIsPlanLevelTaxApplied);
	}
	 
	function validateSetupFeeInstalmentPeriod()
	{
		var setupFeeInstalmentPeriod = $("#setupFeeInstalmentPeriod").val();
		var regex = /^[0-9]+$/;
		if(setupFeeInstalmentPeriod < 1)
		{
			$(".error_setupFeeInstalmentPeriod").text("Enter the value greater than or equal to 1");
		}
		else if(!setupFeeInstalmentPeriod.match(regex))
		{
			$(".error_setupFeeInstalmentPeriod").text("Enter only non-decimal numeric value");
		}
		else
		{
			$(".error_setupFeeInstalmentPeriod").remove();
		}
	}
	
	function onSuccessExecute(data)	
	{
		$(".save-button").hide();
		$(".update-button").hide();
	}
	
	function enableItemList() 
	{
		if($('#formulateFee').is(":checked"))
		{
			//$('#formulateFee').val("true");
			showItems();
		}
		else
		{
			//$('#fixedFee').val("false");
			hideItems();	
		}
		
	}
	
	function hideItems() 
	{
		$('#itemListTh1').css('display','none');
		$('#itemListTh2').css('display','none');
		$('#itemListTh3').css('display','none');
		$('#serviceOptionFeesConfiguration td:nth-child(2)').css('display','none');
		$('#serviceOptionFeesConfiguration td:nth-child(3)').css('display','none');	
		$('#serviceOptionFeesConfiguration td:nth-child(4)').css('display','');	
		$('#feeListTh1').css('display','none');
		$('#feeListTh2').css('display','none');
		$('#feeListTh3').css('display','none');
		$('#fixedFeeTypeTh1').css('display','');
		$('#currencyName').css('display','');
	}
	
	function showItems() 
	{
		$('#itemListTh1').css('display','');
		$('#itemListTh2').css('display','');
		$('#itemListTh3').css('display','');
		$('#serviceOptionFeesConfiguration td:nth-child(2)').css('display','');
		$('#serviceOptionFeesConfiguration td:nth-child(3)').css('display','');	
		$('#serviceOptionFeesConfiguration td:nth-child(4)').css('display','none');			
		$('#feeListTh1').css('display','');
		$('#feeListTh2').css('display','');
		$('#feeListTh3').css('display','');
		$('#fixedFeeTypeTh1').css('display','none');
		$('#currencyName').css('display','none');
	}
	
	function getItem() {
		
		$.ajax({
				type: "POST",
				dataType: "json",
				url: '<%=fetchChannel%>',
				data: {},
				success: function(json)
				{
					if(json.statusCode == "0")
					{
						$('.error').hide();
						$.each(json.additional.rowMap, function (i,obj){
							console.log("Name : " + obj.name + " ");
						});
					}
				},
				error: function(data)
				{
					$('.error').show();
				},
				
			});
		
	}
	
	function showTemplate(){
	   	var referencetable = $('#itemList').val();
	   	modalPopup('<liferay-ui:message key="REFERENCE_TEMPLATE"/>','<%=renderURL2%>&referencetable='+referencetable,400,400);
	   	return false;
	}
		function alphabeticSort(a, b) {    
          if (a.innerHTML == 'NA') {
              return 1;   
          }
          else if (b.innerHTML == 'NA') {
              return -1;   
          }       
          return (a.innerHTML > b.innerHTML) ? 1 : -1;
      };
</script>

<%	if(request != null && request.getParameter("mode") != null && !request.getParameter("mode").equalsIgnoreCase("clone")) { %>
		<input type="hidden" name=serviceOptionName value="<%=serviceOptionName %>">
<%	}	%>

<div class="table-responsive">
<table class="taglib-search-iterator">
	<alepo-core:tr>
   		<alepo-core:td width="49%" valign="top">
			<table class="taglib-search-iterator" width="50%">
			<alepo-core:tr style="display:none"> 
	  			<c:choose>
	    			<c:when test="<%= serviceOption.getAutoRenew() %>">
  			  				<alepo-core:td>
  			  					<label><alepo-core:message key="SETUP_FEE_INSTALMENT_PERIOD_SETUP_FEE" /></label>
  			  				</alepo-core:td>
		  				<alepo-core:td>
		  					<alepo-core:input name="setupFeeInstalmentPeriod" id="setupFeeInstalmentPeriod" value="${serviceOption.setupFeeInstalmentPeriod}" onChange="validateSetupFeeInstalmentPeriod()"/>
		  					<p class="error_setupFeeInstalmentPeriod"></p>
		  				</alepo-core:td>
	   				</c:when>
	   				<c:otherwise>
	     				<% serviceOption.setSetupFeeInstalmentPeriod(1); %>
	   				</c:otherwise>
	  			</c:choose>				
		 		</alepo-core:tr>
			</table>
			<fieldset class="ui-accordion-header" style="padding-bottom: 5px">
				<legend><label><alepo-core:message key="FEES" /></label></legend>
				<table class="taglib" style="margin-left:60px;width:85%;">
					<tr style="margin-top:-35px;">
						<th style="white-space:normal;width:120px;">
							<input type="radio" name="<portlet:namespace/>formulateFee" checked="checked"
							onclick="enableItemList()" id="fixedFee" value="0" />
						<b style="padding-right:8px;"><alepo-core:message key="FIXED_FEES" />
						</th>
						<th style="white-space:normal;width:150px;">
							<input type="radio" name="<portlet:namespace/>formulateFee"
							onclick="enableItemList()" id="formulateFee" value="1"/>
							<b style="padding-right:8px;"><alepo-core:message key="FORMULA_BASED_FEES" />
						</th>
						<th style="white-space:normal;text-align:center;width:100px;" id="itemListTh1">
							<liferay-ui:message key="REFERENCE_TABLE"/>
						</th>
						<th id="itemListTh2">
						
							<alepo-core:select name="itemList" id="itemList" class="" style="width:130px;">
								<option value="">None </option>
									<% List<RateReferenceTables> rateRefereencetableList =  RateReferenceTablesLocalServiceUtil.getRateReferenceTableses(0, RateReferenceTablesLocalServiceUtil.getRateReferenceTablesesCount()); 
										for(RateReferenceTables obj : rateRefereencetableList){
									%>		
										<option value="<%=obj.getReferenceTableName() %>"> <%=obj.getReferenceTableName() %></option>
									<%} %>
							</alepo-core:select>
						</th>
						<th  id="itemListTh3">
							<label id="viewItemDetails">
								<a href="javascript: ;;" onclick="showTemplate();">
									<alepo-core:message key="BROWSE_CHANNELS"/>
								</a>
							</label>
						</th>
					</tr>
				</table>
				<br>
				<table>
					<tr>
						<td>
				
				<label id="feeListTh1" style="font-weight: bold;white-space:normal;margin-left:200px; text-align: center;">
					<liferay-ui:message key="AMOUNT"/>
				</label>
				</td>
						<tr>
				</table>
				
				<br>
				<table class="taglib-search-iterator" style="margin-left:20px;width:95%;">
					<tr>
						<th style="font-weight: bold;white-space:normal;width:220px;text-align:center;">
							<liferay-ui:message key="FEE_NAME"/>
						</th>
						<th style="font-weight: bold; white-space:normal;text-align:center;" id="fixedFeeTypeTh1">
							<liferay-ui:message key="AMOUNT"/>
						</th>
						<th style="font-weight: bold; white-space:normal;text-align:center;" id="feeListTh2">
							<liferay-ui:message key="REFERENCE_COLUMN"/>
						</th>
						<th style="font-weight: bold; white-space:normal;text-align:center;" id="feeListTh3">
							<liferay-ui:message key="MULTIPLIER"/>
						</th>
						<th style="font-weight: bold; white-space:normal;">
							&nbsp;
						</th>
						<th style="font-weight: bold; white-space:normal;">
							&nbsp;
						</th>
					</tr>
					<tbody id="serviceOptionFeesConfiguration">
					</tbody>
				</table>
	 		</fieldset>
			<fieldset> 
				<legend><label><alepo-core:message key="DISCOUNT_SETTINGS" /></label></legend>
				<alepo-core:div class="taglib">
					<alepo-core:div class="row px-4 pb-3"  dependson="applyPlanLevelDiscount">
		                        <label>
		                        	<alepo-core:check id="isPlanLevelDiscountApplied" name="isPlanLevelDiscountApplied" checked='<%=serviceOption.isIsPlanLevelDiscountApplied() ? "true" : "false"%>'  />
		                            <alepo-core:message key="APPLY_PLAN_LEVEL_DISCOUNT" />
		                        </label>
		            </alepo-core:div>
		            
		            <aalepo-core:div class="row px-4 pt-2" >
						<alepo-core:div class="col-md-6 pb-2 px-0" dependson="discountPolicy" >
								<label><alepo-core:message key="SERVICE_LEVEL_DISCOUNT" /></label>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<select name="discountPolicyIndexes" multiple="multiple" id="discountPolicy" class=""  >
								<%	
									String discountIndex=serviceOption.getDiscountPolicyIndexes();
									List discList = null;
									if(discountIndex != null){
										discList = Arrays.asList(discountIndex.split(","));
									}

									List<DiscountPolicies> discountPoliciesList = DiscountPoliciesLocalServiceUtil.getActiveDiscountPolicies();
									for (DiscountPolicies rowObj : discountPoliciesList) {
										
									String name = rowObj.getDiscountPolicyName();
									Long index = rowObj.getDiscountPolicyIndex();
									Date currentDate = new Date();
                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format")+ " " + ConfUtil.get("admin.time.format"));
									Date startDate=rowObj.getStartDate();
									Date endDate=rowObj.getEndDate();
                                    String startDateRange ="";
									String endDateRange ="";
                                    Date newStartDate = null;
                                    Date newEndDate = null;
                                    if (startDate != null) 
									{
										startDateRange = simpleDateFormat.format(startDate);
										newStartDate = DateParserHelper.getInstance().parseDate(startDateRange, StringPoolExt.EQ);
                                    }
                                    if (endDate != null)
                                    {
										endDateRange = simpleDateFormat.format(endDate);
										newEndDate =  DateParserHelper.getInstance().parseDate(endDateRange, StringPoolExt.EQ);
                                    }
                                    boolean showPolicy = false;
                                    if (startDate == null && endDate == null) {
                                       showPolicy = true;
                                    } else if (startDate != null && endDate == null) {
                                       showPolicy = currentDate.after(newStartDate) || currentDate.equals(newStartDate);
                                    } else if (startDate == null && endDate != null) {
                                       showPolicy = currentDate.before(newEndDate) || currentDate.equals(newEndDate);
                                    } else {
                                       showPolicy = currentDate.after(newStartDate) && currentDate.before(newEndDate) || currentDate.equals(newStartDate) || currentDate.equals(newEndDate);
                                    }

                                    if (showPolicy) {
                                    %>
                                    <% if (discountIndex != null) { %>
                                      <option value="<%=index.intValue()%>" <% if (discList.contains(index + "")) { %> selected="selected" <% } %> ><%=name%></option>
                                    <% } else { %>
                                      <option value="<%=index.intValue()%>"><%=name%></option>
                                    <% } %>
                                    <%
                                     }
                                     %>
                                     <% } %>
								</select>	
						</alepo-core:div>		
					</aalepo-core:div>
				</alepo-core:div>
	 		</fieldset>  
	 		<fieldset> 
				<legend><label><alepo-core:message key="TAX_SETTING" /></label></legend>
				<alepo-core:div class="taglib">
					<alepo-core:div class="row px-4 pb-3" dependson="applyPlanLevelTax">
		                        <label>
		                        	<alepo-core:check id="isPlanLevelTaxApplied" name="isPlanLevelTaxApplied" checked='<%=serviceOption.isIsPlanLevelTaxApplied() ? "true" : "false"%>' />
		                            <alepo-core:message key="APPLY_PLAN_LEVEL_TAX" />
		                        </label>		                    
		            </alepo-core:div>
		            
		            <alepo-core:div class="row px-4 pt-2" dependson="taxPolicyIndex">
						<alepo-core:div class="col-md-6 pb-2 px-0" dependson="taxType">
			 				<label><alepo-core:message key="SERVICE_LEVEL_TAX" /></label>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:select name="taxPolicyIndex" id="taxType" >
								<option value="0" <%= 0 == serviceOption.getTaxPolicyIndex()? "selected" : "" %> > <alepo-core:message key="NONE" /></option>
			  					<c:set var="taxType" scope="request" value="${serviceOption.taxPolicyIndex}"/> 
			 				 	<c:forEach var="taxTypes" items="${taxTypes}">
									<option	 value="${taxTypes.taxTypeIndex}" 
										<c:out value="${taxTypes.taxTypeIndex  == taxType ? 'selected' : ' '}" />>${taxTypes.name}
						 				</option>
							 	</c:forEach>
							</alepo-core:select>
						</alepo-core:div>		
					</alepo-core:div>
				</alepo-core:div>
	 		</fieldset>
   		</alepo-core:td>
   		
   		<td></td>
   		<alepo-core:td width="49%" valign="top">
	 		<fieldset class="ui-accordion-header" style="padding-bottom: 5px">
				<legend><label><alepo-core:message key="USEAGE_RATING" /></label></legend>
				<table class="taglib-search-iterator" > 
			 		<alepo-core:tr>
						<th>
							<b><alepo-core:message key="EVENT_CHARGE_LABEL" /></b>
						</th>
				 		<th>
							<b><alepo-core:message key="RATE_PLAN"/></b>
			    		</th>
						<%if(isRatecutter){%>
						<th colspan="3" >
							<b><alepo-core:message key="RATE_PLAN_PRIORITY"/></b>
			    		</th>
						<%}%>
						<th style="font-weight: bold; white-space:normal;">
							&nbsp;
						</th>
						<th style="font-weight: bold; white-space:normal;">
							&nbsp;
						</th>
			  		</alepo-core:tr>
			  		<tbody id="serviceUsageRatingConfigurationBase">
			<%	for(int index = 1; index <= 8; index++) { %>
					<alepo-core:tr dependson="eventChargeLabel">
						<alepo-core:td>
							<select index="<%=index %>" name="<portlet:namespace/>eventChargeLabel" id="eventChargeLabel-<%=index %>" class="eventChargeName" style="width:210px;" >
								<option value="">--Select--</option>
								<c:forEach var="chargeableEvent" items="${chargeableEventMap}">
						 			<option value="${chargeableEvent.key}">${chargeableEvent.value}</option>
								</c:forEach>
							</select>
						</alepo-core:td>
						<alepo-core:td>
							<select name="<portlet:namespace/>ratePlan" id="ratePlanId-<%=index %>" style="width:210px;" index="<%=index %>" class=""  >
								<option  value="">--Select--</option>
								<option style="font-weight: bold; color: red" disabled="disabled" value="--Rate Plan--"> --Rate Plan-- </option>
								<c:forEach var="ratePlanObj" items="${ratePlanList}">
						 			<option value="${ratePlanObj.ratePlanIndex}"  >${ratePlanObj.name}</option>
								</c:forEach>
								<option style="font-weight: bold; color: red" disabled="disabled" value="--Tiered Tariff--"> --Tiered Tariff-- </option>
								<c:forEach var="tieredTarrifPolicyObj" items="${tieredTarrifPolicy}">
						 			<option value="${tieredTarrifPolicyObj.tieredTariffPolicyIndex}">${tieredTarrifPolicyObj.name}</option>
								</c:forEach>
							</select>
						</alepo-core:td>
						<%if(isRatecutter){%>
						<alepo-core:td>
						 <input id="priority-<%=index %>"  type="Number" style="width:65px;" class="ratePlanPriority form-control" min="1" />
						</alepo-core:td>						
				<%}	if(index == 8) { %>
					<alepo-core:td>
							<i class="fa-solid fa-circle-plus" id='buttonUsageRatingRow-<%=index %>' name='addUsageRatingRow-<%=index %>' onclick='addUsageRatingRow(this)'></i>
						</alepo-core:td>
						<alepo-core:td>
							<i class="fa-solid fa-circle-minus" name='buttonRemoveUsageRatingRow-<%=index %>' name='removeUsageRatingRow-<%=index %>' style="display: none;"></i>
						</alepo-core:td>
				<%	} %> 
					</alepo-core:tr>  
			<% 	}	%>
				</tbody>
			    </table>
				
	
				<alepo-core:tr >
					<alepo-core:td colspan="2">
						&nbsp; <textarea  style="width: 350px; height: 68px; display: none;" class="" name="<portlet:namespace/>ratingTokens" id="desc" >${serviceOption.ratingTokens}</textarea>
					</alepo-core:td>
				</alepo-core:tr> 		    
	 		</fieldset>
   		</alepo-core:td>
 	</alepo-core:tr>
</table>
</div>
<alepo-core:div class="actions alepo-card-footer mx-2">
	<%  if(request.getParameter("mode") == null) { %>
        <button id="fee-add" type="submit" class="save-button" languageKey="SAVE" onclick="validateCheckbox(); return validateOptionFee('<%=isRatecutter%>','<%=serviceName%>');"><i class="fa-solid fa-floppy-disk btn-icon"></i> <alepo-core:message key="SAVE" />
        </button>
   <%  } else if(request.getParameter("mode").equals("clone")) { %>
        <button type="submit" id="fee-add" class="save-button" languageKey="CLONE" onclick="return validateOptionFee('<%=isRatecutter%>','<%=serviceName%>');"><i class="fa-solid  fa-clone btn-icon"></i> <alepo-core:message key="CLONE" />
        </button>
    <%  } else { %>    
        <button id="fee-update" class="update-button" type="submit" onclick="return validateOptionFee('<%=isRatecutter%>','<%=serviceName%>');"><i class="fa-solid  fa-floppy-disk btn-outline-icon"></i> <alepo-core:message key="UPDATE" />
        </button>
    <%  } %>
	<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Close()"/>
</alepo-core:div>
<script type="text/javascript">
	var defaultFeesConfiguredArray = [];

    function addRatePlanValidations(){
      $(".ratePlanPriority").change(function(){
		  var priority = parseInt($(this).val());
		  if(isNaN(priority) || priority < 1)
		  {
			  $(this).val('');
			  alert('Please enter valid priority');
		  }
	  });		
	}
	var test="hhi";
	jQuery(document).ready(function() {
        addRatePlanValidations();
		var feesListFlag = '<%=feesListFlag%>';
		hideItems();
		$('#itemList').val('<%=itemTable%>');
		
		if('<%=formulateFee%>' == 'true')
		{
			$('#formulateFee').attr('checked', '<%=formulateFee%>');
		}
		else
		{
			$('#fixedFee').attr('checked', '<%=formulateFee%>');
		}
	<%	for(FeesType optionFeeObj : feeTypeList)
		{
	    	if(feeList.contains(optionFeeObj.getName()))
	    	{
	%>
				defaultFeesConfiguredArray.push('<%=optionFeeObj.getFeeTypeIndex()%>');
	<%		}
		}	%>
		if(feesListFlag === 'true')
		{
		<%
			for(ServiceOptionsFees optionFeeObj : serviceOptionsFeesList)
			{
			    long optionFeeTypeIndex = optionFeeObj.getFeeTypeIndex();
				double optionFeeAmount = optionFeeObj.getFeeAmount();
				double optionFeeMultiplier = optionFeeObj.getFeeMultiplier();
				String optionFeePrice = optionFeeObj.getReferenceColumn();
		%>
				var optionFeeTypeIndex = '<%=optionFeeTypeIndex%>';
				var optionFeeAmount = parseFloat('<%=optionFeeAmount%>');
				var optionFeePrice = '<%=optionFeePrice%>';
				var optionFeeMultiplier = '<%=optionFeeMultiplier%>';
				if(optionFeePrice != null && optionFeePrice.length != 0)
				{
					showItems();
				}
				addNewOptionFeesRow(this, optionFeeTypeIndex, optionFeeAmount,optionFeePrice,optionFeeMultiplier);
		<%	}	%>	
		}
		else
		{
			var defaultFees = defaultFeesConfiguredArray.length;
			for(var o = 0; o < defaultFees; o++)
			{
				addNewOptionFeesRow(this, defaultFeesConfiguredArray[o], 0,'',0.0);
			}
		}
	});
	
	function addNewOptionFeesRow(element, optionFeeTypeIndex, optionFeeAmount,optionFeePrice,optionFeeMultiplier)
	{
		var feesChildren = parseInt($("#serviceOptionFeesConfiguration").children().length) + 1;
		
		$("#serviceOptionFeesConfiguration").
		append("<tr id='serviceOptionFee-" + feesChildren + "' class='serviceOptionFeeTRData'>" +
				"	<td>" +
				"		<select id='optionFeeType-" + feesChildren + "' name='optionFeeType-" + feesChildren + "' class='optionFeeType form-control'>" +
				"		</select>" +
				"	</td>" +
				"	<td class='col-width'>" +
				"    <div class='d-flex'>"+
				"		<input type='text' placeholder='$column name' value='' id='optionFeePriceColumn-" + feesChildren + "' name='optionFeePriceColumn-" + feesChildren + "' class='optionFeePriceColumn form-control'/>" +
				"		&nbsp;<span class='mt-2 pl-1'>X</span>" +
				"    </div>"+
				"	</td>" +
				"	<td>" +
				"    <div class='d-flex'>"+
				"		<input type='text' value='0.0' id='optionFeeMultiplier-" + feesChildren + "' name='optionFeeMultiplier-" + feesChildren + "' class='optionFeeMultiplier form-control' oninput='validateDecimalInput(event)'/>" +
				"		&nbsp;" +
				"    </div>"+
				"	</td>" +
				"	<td>" +
                "    <div class='input-group'>"+
                "      <div class='input-group-prepend'>"+
                "        <span class='input-group-text input-group-left'><span id='currencyName' class='currencyName'></span></span>"+
                "      </div>"+
                "      <input type='text' value='0' id='optionFeeAmount-" + feesChildren + "' name='optionFeeAmount-" + feesChildren + "' class='optionFeeAmount mx-0 prepend-left form-control number' oninput='validateDecimalInput(event)'/>"+
                "    </div>"+
				"	</td>" +
				"	<td>" +
				"	<i class='fa-solid fa-circle-plus' id='buttonAddNewOptionFee-" + feesChildren + "' name='addFeesOptionRow' onclick='addNewOptionFeesRow(this)'></i>"+
				"	</td>" +
				"	<td>" +
			    " 	<i class='fa-solid fa-circle-minus' id='buttonRemoveOptionFee-" + feesChildren + "' name='removeFeesOptionRow' onclick='removeNewOptionFeesRow(this)'></i>"+
				"	</td>" +
				"</tr>");
		var elementId = "#optionFeeType-" + feesChildren;
		$(elementId).append($("<option></option>").attr("value", "0"));
		<% for(FeesType objFee : feeTypeList) { %>
				var tempFeesTypeIndex = '<%=objFee.getFeeTypeIndex()%>';
				if(tempFeesTypeIndex === optionFeeTypeIndex)
					$(elementId).append($("<option selected='selected'></option>").attr("value", '<%=objFee.getFeeTypeIndex()%>').text('<%=objFee.getName()%>'));
				else
					$(elementId).append($("<option></option>").attr("value", '<%=objFee.getFeeTypeIndex()%>').text('<%=objFee.getName()%>'));
				
		<% } %>
		var optionFeeAmountText = "#optionFeeAmount-" + feesChildren;
		$(optionFeeAmountText).val(optionFeeAmount);
		var optionFeePriceColumnText = "#optionFeePriceColumn-" + feesChildren;
		$(optionFeePriceColumnText).val(optionFeePrice);
		var optionFeeMultiplierText = "#optionFeeMultiplier-" + feesChildren;
		$(optionFeeMultiplierText).val(optionFeeMultiplier);
		
		var hidePreviousOptionFeeRemoveId = "buttonRemoveOptionFee-" + (feesChildren - 1);
		$("#"+hidePreviousOptionFeeRemoveId).hide();
		selectCurrency();
		
		if($('#formulateFee').is(":checked"))
		{
			$('#serviceOptionFeesConfiguration td:nth-child(2)').css('display','');
			$('#serviceOptionFeesConfiguration td:nth-child(3)').css('display','');	
			$('#serviceOptionFeesConfiguration td:nth-child(4)').css('display','none');	
		}
		else
		{
			$('#serviceOptionFeesConfiguration td:nth-child(2)').css('display','none');
			$('#serviceOptionFeesConfiguration td:nth-child(3)').css('display','none');	
			$('#serviceOptionFeesConfiguration td:nth-child(4)').css('display','');	
		}
	}
	
	function removeNewOptionFeesRow(element)
	{
		var defaultFees = defaultFeesConfiguredArray.length;
		var optionFeesChild = parseInt($("#serviceOptionFeesConfiguration").children().length);
		if(optionFeesChild == defaultFees) 
		{
			alert("You can not remove this, because this is default setting.");
		}
		else
		{
			var elementId = $(element).attr('id');
			var tableNo = elementId.split('-');
			var optionTable = tableNo[1];
			var optionFeeTRId = "serviceOptionFee-" + optionTable;
			var showPreviousOptionRemoveId = "buttonRemoveOptionFee-" + (optionTable - 1);
			$("#"+showPreviousOptionRemoveId).show();
			$("#"+optionFeeTRId).remove();
		}
	}
	
</script>