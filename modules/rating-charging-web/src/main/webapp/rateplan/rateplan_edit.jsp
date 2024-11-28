<%@include file="../init.jsp"%>
<%@include file="../js/bankstoDeductSelect.jsp"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.math.MathContext"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="com.alepo.se.crm.rc.utils.RatingChargingUtils"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<jsp:include page="ratePlan.js.jsp"></jsp:include>

<%
	String serviceUnitType = "";
    String redirectAddressTypeIndex = "";
    String usageSectionCodeIndex = "";
    String ratingMethodIndex = "";
    String zoneRateIndex = "";
    RatePlanPeriod ratePlanPeriod  = null;
	RatePlan ratePlan  = null;
    String mode = request.getParameter("CMD");
    long ratePlanIndex = GetterUtil.getLong(request.getParameter("recId"));
    BigDecimal convertedRate = null;
	int rateunit = 0;
	DecimalFormat decimalFormat = new DecimalFormat("#.##");
	
	actionURL.setParameter("ENTITY", RatePlan.class.getName());
	actionURL.setParameter("CMD", "updateRatePlan");
	
	if(mode.equals("clone")){
		actionURL.setParameter("CMD","cloneRatePlan");
		actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
	}
	
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/call-rates");
	PortletURL callRateURL = PortletURLFactoryUtil.create(request, "voicerates_WAR_ratingcharging", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	callRateURL.setParameter("CMD", "form");
	callRateURL.setParameter("mode", "fromRatePlan");
	callRateURL.setParameter("recId", "recIdValue");
	callRateURL.setParameter("mvcPath", "/voiceratenames/voiceratenames_form.jsp");
	callRateURL.setWindowState(LiferayWindowState.POP_UP);
	
	List<Object> ratePlanPeriodList = RatePlanPeriodLocalServiceUtil.dynamicQuery(RatePlanPeriodLocalServiceUtil.dynamicQuery()
	        .add(RestrictionsFactoryUtil.eq("primaryKey.ratePlanIndex", new Long(ratePlanIndex).intValue())));
	
	if(ratePlanPeriodList.size() != 0)
	{
		ratePlanPeriod = (RatePlanPeriod)ratePlanPeriodList.get(0);
		rateunit = ratePlanPeriod.getRateDisplayUnit();
		convertedRate = new BigDecimal(ratePlanPeriod.getRate(), new MathContext(7)); 
	}
	
	ratePlan = RatePlanLocalServiceUtil.getRatePlan(ratePlanIndex);
	serviceUnitType = String.valueOf(ratePlan.getServiceUnitType());
	redirectAddressTypeIndex = String.valueOf(ratePlan.getRedirectAddressType());
	ratingMethodIndex = String.valueOf(ratePlan.getRatingMethod());
	if(ratePlanPeriod != null)
	{
		usageSectionCodeIndex = String.valueOf(ratePlanPeriod.getUsageSectionCode());
		zoneRateIndex = String.valueOf(ratePlanPeriod.getZoneRateID());
	}
	
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	List<ZoneRateNames> listZoneRateNamesList = ZoneRateNamesLocalServiceUtil.getZoneRateNameses(0, ZoneRateNamesLocalServiceUtil.getZoneRateNamesesCount());
	List<BankTypes> activeBankList = BankTypesLocalServiceUtil.getActiveBanks();
	
	PortletURL cloneRatePlan = renderResponse.createRenderURL();
	cloneRatePlan.setParameter("mvcPath", "/rateplan/rateplan_cloneForm.jsp");
	cloneRatePlan.setParameter("CMD", "cloneRatePlan");
	cloneRatePlan.setWindowState(LiferayWindowState.POP_UP);
	cloneRatePlan.setParameter("ratePlanIndexForClone", ratePlan.getRatePlanIndex()+"");
	
	int qunit = ratePlan.getQuotaUnit();
	double qvalue = ratePlan.getQuota();
	double convertedQuota = GetterUtil.getDouble(decimalFormat.format(RatingChargingUtils.convertQuotaSmallUnitToBigUnit(qvalue, qunit)));
	int qtunit = ratePlan.getQuotaThresholdUnit();
	double qtvalue = ratePlan.getQuotaThreshold();
	double convertedQuotaThreshold = GetterUtil.getDouble(decimalFormat.format(RatingChargingUtils.convertQuotaSmallUnitToBigUnit(qtvalue, qtunit)));
	
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues( "[Time]","Message.properties");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues( "[Volume]","Message.properties");
	
    request.setAttribute("ratePlan", ratePlan);
	request.setAttribute("actionURL", actionURL);
	
	request.setAttribute("activeBankList", activeBankList);
	request.setAttribute("serviceUnitTypeMap", ConfUtil.getInstance().getKeyValues("[ServiceUnitType]","admin.conf"));
	request.setAttribute("usageChargeMap", ConfUtil.getInstance().getKeyValues("[UsageCharge]","admin.conf"));
	
	request.setAttribute("redirectAddressTypeMap", ConfUtil.getInstance().getKeyValues( "[RedirectAddressType]","admin.conf"));
	
	request.setAttribute("convertedQuota", convertedQuota);
	request.setAttribute("convertedQuotaThreshold", convertedQuotaThreshold);
	request.setAttribute("serviceUnitType", serviceUnitType);
	request.setAttribute("redirectAddressTypeIndex", redirectAddressTypeIndex);
	request.setAttribute("ratingMethodIndex", ratingMethodIndex);
	request.setAttribute("usageSectionCodeIndex", usageSectionCodeIndex);
	request.setAttribute("ratePlanPeriod", ratePlanPeriod);
	
	request.setAttribute("currencySymbol", currencySymbol);
	request.setAttribute("listZoneRateNamesList", listZoneRateNamesList);
	request.setAttribute("zoneRateIndex", zoneRateIndex);
%>
<script type="text/javascript">

	jQuery(document).ready(function() 
	{
		var value = $(".serviceUnitTypeUpdate").val();
		chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate');
		chkRuleID('rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate');
		chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanUpdate', 'callRateRadioRatePlanUpdate', 'ratePlanRateUpdate', 'ratePlanRatedisplayunitUpdate', 'ratePlanCallrateUpdate', 'enablePulseRating', 'pulseUnit')
		showRating('ratingMethodEdit', 'banksToDeductEdit','ratePlanRatequeryUpdate');
		$(".content").hide();
		convertPulseUnitOnEdit();
		callEnablePluseRating();
		setEnableRatePlanPluseRatingEditValue();
		makeAjaxSubmit('alepo-rateplan-updatefm', false, true);
		hideView($('#zoneRateID').val());
		
		<%if(mode.equals("clone")){%>
		   $("#ratePlanIndex").attr("disabled","disabled");
		   $("#ratePlanName").val("");
		   $("#serviceIdentifier").val("");
		   $("#ratingGroupIdentifier").val("");
		<%}else{%>
		$("#ratePlanName").attr('readonly','readonly');
		<%}%>
		
	
	});

	function onSuccessExecute(data)
	{
		var index = <%= ratePlanIndex %>;
		var rMethod = $(".ratingMethodEdit").val();
		if(index !== undefined && rMethod == 1)
		{
		<%	
			PortletURL pRateGroupURL = renderResponse.createRenderURL();
			pRateGroupURL.setWindowState(WindowState.NORMAL);
			pRateGroupURL.setParameter("mvcPath", "/rateplan/rateplan_edit.jsp");
			pRateGroupURL.setParameter("CMD", "edit");
		%>
			var url = '<%=pRateGroupURL%>' + '&' + 'recId=' + index;
			window.location.href = url;
		}
	}

	function getcallRateUrl()
	{
		var url = "<%= callRateURL%>";
		url = url.replace("recIdValue", $("#zoneRateID option:selected").val());
		modalPopup('<liferay-ui:message key="CALL_RATE" />', url,'1050','900');
	}
	
	function hideView(obj) 
	{ 
		if (obj == 0)
		{
	        $('#view').hide();
	    }
	    else 
	    {
	        $('#view').show();
	    }
	}

	function chkSelectedBanks()
	{
		var flag = true;
		var ratevalue =  $(".ratePlanRateUpdate").val();
		if(typeof(ratevalue) != 'undefined')
		{
			if(!isNaN(ratevalue))
			{
				if(ratevalue < 0)
				{
					alert("Enter positive Number value for 'Flat Rate'");
					flag = false;
				}
			}
			else
			{
				alert("Enter positive Number value for 'Flat Rate'");
				flag = false;
			}
		}
		if(flag)
		{
			$(".banksToDeductEdit1").find("option").each(function() 
			{
		    	$(this).attr('selected', 'selected');
		    });	
	        
	        var quotaValue = parseInt($("#quotaValue").val());
	        if(quotaValue == 0)
	        {
	        	alert("Value for 'Quota' cannot be zero.");
	        	return false;
	        }
	        
			var quotaThresholdValue = parseInt($("#quotaThresholdValue").val());
			var typeOfRatePlan = $('.serviceUnitTypeUpdate').val();
	        if(typeOfRatePlan == "Time")
	        {
				var quotaThresholdUnit = $("#quotaThresholdUnitId").val();
				var quotaUnit = $("#quotaUnitId").val();
				if(quotaThresholdUnit == '0')
				{
					quotaThresholdValue = quotaThresholdValue * 3600;
				}
				else if(quotaThresholdUnit == '1')
				{
					quotaThresholdValue = quotaThresholdValue * 60;
				}
				if(quotaUnit == '0')
				{
					quotaValue=quotaValue*3600;
				}
				else if(quotaUnit == '1')
				{
					quotaValue = quotaValue * 60;
				}
				if(quotaThresholdValue > quotaValue)
				{
					alert("'Quota Threshold' should be less than 'Quota'");
					flag = false;
					return flag;
				}
			}
			else
			{
				var quotaThresholdUnit = $("#quotaThresholdUnitId").val();
				var quotaUnit = $("#quotaUnitId").val();
				if(quotaThresholdUnit == '4')
				{
					quotaThresholdValue = quotaThresholdValue * 1024;
				}
				if(quotaUnit == '4')
				{	
					quotaValue = quotaValue * 1024;
				}
				if(quotaThresholdValue > quotaValue)
				{
					alert("'Quota Threshold' should be less than 'Quota'");
					flag = false;
					return flag;
				}
			}
			flag = convertPulseUnit();
		}
		if($("#rateQueryId").val() === "")
		{
			$("#rateQueryId").removeClass("selectQueryOnly");
		}
		return flag;
	}

	function callEnablePluseRating()
	{
		if ($("#enablePulseRating").is(":checked"))
		{
			$(".enablePulseRating").val(1);
			$("#pulseUnit").val(1);
		}
		else 
		{
			$(".enablePulseRating").val(0);
			$("#pulseUnit").val(1);
		}
	}
	
	/* 	Conversion on 
	* 	1 = Minute, 3 = KB, 5 = Event
	*/
	function convertPulseUnit()
	{ 	
		var ratePlanUnit = $("#rateDisplayUnit").val();
		var pulseUnitValue = parseInt($("#pulseUnit").val());
		var convertedPulseUnit = 0;
		
		if($(".ratingMethodEdit option:selected").val()==2)
		{
			if($(".flatRateRadioRatePlanUpdate").is(':checked'))
			{
				convertedPulseUnit = 1;
			
				/*if(pulseUnitValue == 0)
		        {
		        	alert("Value for 'Pulse Unit' cannot be zero.");
		        	return false;
		        }*/
		        
		        if(pulseUnitValue < 0)
		        {
		        	alert("Value for 'Pulse Unit' cannot be negativa.");
		        	return false;
		        }
	        
		        if(ratePlanUnit == 1)
		        {
		        	convertedPulseUnit = pulseUnitValue * 60;
		        	$(".pulseUnit").val(convertedPulseUnit);
		        }
		        if(ratePlanUnit == 2)
		        {
		        	convertedPulseUnit = parseInt(pulseUnitValue);
		        	$(".pulseUnit").val(convertedPulseUnit);
		        }
		        else if(ratePlanUnit == 3)
		        {
		        	convertedPulseUnit = pulseUnitValue * 1024;
		        	$(".pulseUnit").val(convertedPulseUnit);
		        }
		        else if(ratePlanUnit == 5)
		        {
		        	convertedPulseUnit = pulseUnitValue;
		        	$(".pulseUnit").val(convertedPulseUnit);
		        }
			}
			else
			{
				$(".pulseUnit").val(convertedPulseUnit);
			}
		}
        return true;
	}
	
	function setEnableRatePlanPluseRatingEditValue()
	{
		var isEnablePulseRating = '<%=ratePlanPeriod != null ? (ratePlanPeriod.getEnablePulseRating() == 1 ? true : false) : false %>';
		
		var isFlatRating = '<%=ratePlanPeriod != null ? ((ratePlanPeriod.getRatespecifiedas() == 1 || ratePlanPeriod.getRatespecifiedas() == 3) ? true : false) : false %>';
		if(isEnablePulseRating == "true")
		{
			$("#enablePulseRating").attr('checked', true);
			$(".enablePulseRating").val(1);
		}
		
		if(isFlatRating == "true")
		{
			$('.flatRateRadioRatePlanUpdate').attr('checked', true);
		}
		
		callEnablePluseRating();
		var rateValue = parseFloat('<%=convertedRate != null ? convertedRate : 0 %>');
		$("#rate").val(rateValue);
		var pulseUnitValue = parseInt(<%= ratePlanPeriod != null ? ratePlanPeriod.getPulseUnit() : 1 %>);
		
		$(".pulseUnit").val(pulseUnitValue);
		convertPulseUnitOnEdit();
	}
	
	function goRatePlanListPage()
	{
		location.href='<%=renderURL.toString()%>';
	}
	
	/* 	Conversion on 
	* 	1 = Minute, 3 = KB, 5 = Event
	*/
	function convertPulseUnitOnEdit()
	{ // rateDisplayUnit
		var ratePlanUnit = $("#rateDisplayUnit").val();
		var pulseUnitValue = parseInt($(".pulseUnit").val());
		var convertedPulseUnit = 1;
		if(ratePlanUnit == 1)
        {
        	convertedPulseUnit = parseInt(pulseUnitValue / 60);
        	$("#pulseUnit").val(convertedPulseUnit);
        }
		if(ratePlanUnit == 2)
        {
        	convertedPulseUnit = parseInt(pulseUnitValue);
        	$("#pulseUnit").val(convertedPulseUnit);
        	$(".pulseUnit").val(convertedPulseUnit);
        }
        else if(ratePlanUnit == 3)
        {
        	convertedPulseUnit = parseInt(pulseUnitValue / 1024);
        	$("#pulseUnit").val(convertedPulseUnit);
        }
        else if(ratePlanUnit == 5)
        {
        	convertedPulseUnit = pulseUnitValue;
        	$("#pulseUnit").val(convertedPulseUnit);
        }
	}
	
	function more(obj) {
	    var content = document.getElementById("showMoreAdd");  
	    if (content.style.display == "none") {
	        content.style.display = "";
	    } else {
	        content.style.display = "none";
	    }
	}
	
	$(document).ready(function () {
	    $("#showmenu").click(function () {
	        $("#showmenu").fadeOut(function () {
	            $("#showmenu").text(($("#showmenu").text() == 'Hide Advanced Options') ? 'Show Advanced Options' : 'Hide Advanced Options').fadeIn();
	        })
	    })
	    if($('#radio1').is(':checked')) 
		{
	    	$('#view').hide();
		}
	    else if($('#radio2').is(':checked')) 
		{
	    	$('#view').show();
		}
	});

	$(document).ready(function() {
        // Function to handle radio button clicks
        function handleRadioClick(showClass, hideClass) {
            $('.' + showClass).show();
            $('.' + hideClass).hide();
        }

        // Click handler for terminatesessionRBUpdate
        $('.terminatesessionRBUpdate').click(function() {
            $('.restrictionFilterRule, .redirectAddressType').hide();
        });

        // Click handler for redirectRBUpdate
        $('.redirectRBUpdate').click(function() {
            handleRadioClick('redirectAddressType', 'restrictionFilterRule');
        });

        // Click handler for restrictedaccessRBUpdate
        $('.restrictedaccessRBUpdate').click(function() {
            handleRadioClick('restrictionFilterRule', 'redirectAddressType');
        });

        // Initial state setup (assuming terminatesessionRBUpdate is checked by default)
        if ($('.terminatesessionRBUpdate').is(':checked')) {
            $('.restrictionFilterRule, .redirectAddressType').hide();
        } else if ($('.redirectRBUpdate').is(':checked')) {
            handleRadioClick('redirectAddressType', 'restrictionFilterRule');
        } else if ($('.restrictedaccessRBUpdate').is(':checked')) {
            handleRadioClick('restrictionFilterRule', 'redirectAddressType');
        }
    });
	
</script>
<style>
	.h100{
		height: 100px !important;
	}
	#add-button
	{
	 width : 100px !important;
	}
</style>
<div class="card">
	<form id="alepo-rateplan-updatefm" name="<portlet:namespace/>updatefm" action="${actionURL}" method="POST">
		<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="RATEPLAN"/></h4>
		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="ratingGroupIdentifier, serviceIdentifier" />
		<input type="hidden" id="ratePlanIndex" name="ratePlanIndex" value ="${ratePlan.ratePlanIndex}"/>
		<input type="hidden" id="ratePlanIndexForClone" name="ratePlanIndexForClone" value ="${ratePlan.ratePlanIndex}"/>
		<input type="hidden" id="ratespecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="<%= ratePlanPeriod != null ? ratePlanPeriod.getRatespecifiedas() : 0 %>" />
		<input type="hidden" id="ratePlanPeriodIndex" name="ratePlanPeriodIndex" value ="${ratePlanPeriod.ratePlanPeriodIndex}"/>
		<div class="alepo-card-body border-bottom card-border-color">
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2" dependson="name">
					<alepo-core:div class="row">
						<label><alepo-core:message key="RATEPLAN_NAME" dependson="name"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" name="name" id="ratePlanName" value="${ratePlan.name}" maxchars="56" dependson="name"/>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2" dependson="description">
					<alepo-core:div class="row">
						<label><alepo-core:message key="RATEGROUP_DESCRIPTION"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<textarea name="description" value="${ratePlan.description}" maxchars="255">${ratePlan.getDescription()}</textarea>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>

			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2" dependson="ratingGroupIdentifier">
					<alepo-core:div class="row">
						<label><alepo-core:message key="RATEPLAN_RATINGIDENTIFIER"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="text" id="ratingGroupIdentifier" name="ratingGroupIdentifier" value="${ratePlan.ratingGroupIdentifier}" class="number" maxchars="11"/>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2" dependson="serviceIdentifier">
					<alepo-core:div class="row">
						<label><alepo-core:message key="RATEPLAN_SERVICEIDENTIFIER"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="text" id="serviceIdentifier" name="serviceIdentifier" value="${ratePlan.serviceIdentifier}" class="number" maxchars="11"/>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>

			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2" dependson="ratingMethod">
					<alepo-core:div class="row">
						<label><alepo-core:message key="RATEPLAN_RATINGMETHDO" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:select name="ratingMethod" class="ratingMethodEdit" onchange="showRating('ratingMethodEdit', 'banksToDeductEdit','ratePlanRatequeryAdd');">
							<option value="0" <c:out value="${ratePlan.ratingMethod == 0 ? 'selected' : ''}" />><alepo-core:message key="NO_USAGE_RATING" /></option>
							<option value="1" <c:out value="${ratePlan.ratingMethod == 1 ? 'selected' : ''}" />><alepo-core:message key="TIMEBAND_BASE_RATE" /></option>
							<option value="2" <c:out value="${ratePlan.ratingMethod == 2 ? 'selected' : ''}" />><alepo-core:message key="NON_TIMEBAND_BASE_RATE" /></option>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>
								
				<alepo-core:div class="col-md-6 pb-2" dependson="serviceUnitType">
					<alepo-core:div class="row">
						<label><alepo-core:message key="RATEPLAN_SERVICEUNITTYPE" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:select name="serviceUnitType" id="" onchange="chkOptions('serviceUnitTypeUpdate', 'quotaUnitUpdate', 'banksToDeductEdit', 'banksToDeductEdit1')" class="serviceUnitTypeUpdate">
							<c:forEach items="${serviceUnitTypeMap}" var="entryserviceUnitType">
								<option value="${entryserviceUnitType.key}" <c:out value="${serviceUnitType == entryserviceUnitType.key ? 'selected' : ''}" />>${entryserviceUnitType.value}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row" style="display:none">
						<input type="checkbox" name="isActive" value="1" checked />
						<label><alepo-core:message key="RATEPLAN_ACTIVE" /></label>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			<div class="row px-4">
			<fieldset style="width:98%">
				<legend>
					<h4><alepo-core:message key="RATEPLAN_RESERVATIONQUOTAS"/></h4>
				</legend>
				<div class="row px-3">
					<alepo-core:div dependson="quota" class="col-md-6 pb-2">
						<alepo-core:div class="row">
							<label><alepo-core:message key="RATEPLAN_QUOTA" dependson="quota"/></label>
						</alepo-core:div>
						<div class="row input-group">
							<alepo-core:input type="text" name="quota" value="${convertedQuota}" id="quotaValue" maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quota"/>
							<div class="input-group-postpend wunit mr-2">
								<alepo-core:select name="quotaUnit" id="quotaUnitId" class="quotaUnitUpdate  w-100">
									<% if (serviceUnitType.equals("Time")) { %>
										<option <%= (qunit == 0 ) ? "selected" : "" %> value="0">Hour </option>
										<option <%= (qunit == 1 ) ? "selected" : "" %> value="1">Minute </option>
										<option <%= (qunit == 2 ) ? "selected" : "" %> value="2">Sec </option>
									<% } else if (serviceUnitType.equals("Uplink Volume") || serviceUnitType.equals("Total Volume") || serviceUnitType.equals("Downlink Volume")) { %>
										<option <%= (qunit == 3 ) ? "selected" : "" %> value="3">KB </option>
										<option <%= (qunit == 4 ) ? "selected" : "" %> value="4">MB </option>
									<% } else if (serviceUnitType.equals("Event")) { %>
										<option <%= (qunit == 5 ) ? "selected" : "" %> value="5">Event </option>
									<% } %>
								</alepo-core:select>
								</div>
							</div>
					
					</alepo-core:div>
					<alepo-core:div dependson="quotaThreshold" class="col-md-6 pl-4 pr-0 pb-2">
						<alepo-core:div class="row">
							<label><alepo-core:message key="RATEPLAN_QUOTATHRESHOLD" dependson="quotaThreshold"/></label>
						</alepo-core:div>
						<div class="row input-group">
							<alepo-core:input type="text" name="quotaThreshold" value="${convertedQuotaThreshold}" id="quotaThresholdValue" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quotaThreshold"/>
							<div class="input-group-postpend wunit">
								<alepo-core:select name="quotaThresholdUnit" id="quotaThresholdUnitId" class="quotaUnitUpdate  w-100">
									<% if (serviceUnitType.equals("Time")) { %>
										<option <%= (qtunit == 0 ) ? "selected" : "" %> value="0">Hour </option>
										<option <%= (qtunit == 1 ) ? "selected" : "" %> value="1">Minute </option>
										<option <%= (qtunit == 2 ) ? "selected" : "" %> value="2">Sec </option>
									<% } else if (serviceUnitType.equals("Uplink Volume") || serviceUnitType.equals("Total Volume") || serviceUnitType.equals("Downlink Volume")) { %>
										<option <%= (qtunit == 3 ) ? "selected" : "" %> value="3">KB </option>
										<option <%= (qtunit == 4 ) ? "selected" : "" %> value="4">MB </option>
									<% } else if (serviceUnitType.equals("Event")) { %>
										<option <%= (qtunit == 5 ) ? "selected" : "" %> value="5">Event </option>
									<% } %>
								</alepo-core:select>
							</div>
						</div>	
						
					</alepo-core:div>
					</div>
				</fieldset>
			 </div>
			 <div class="row px-4">
			<alepo-core:div class="row px-4 taglib-search-iterator nontimebandbasedsection">
                    <fieldset>
						<legend>
							<h4><alepo-core:message key="RATEPLAN_NONTIMEBASED"/></h4>
						</legend>
						<div class="row px-4">
							<alepo-core:div dependson="usageSectionCode" class="col-md-6 pb-2">
		                        <div class="row">
		                            <label><alepo-core:message key="RATEPLAN_USAGESECTIONCODE" /></label>
		                        </div>
		                        <div class="row">
		                            <alepo-core:select name="usageSectionCode"  id="usageSectionCode" >
										<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
											<option value="${entryusageSectionCode.key}"> <c:out value="${usageSectionCodeIndex == entryusageSectionCode.key?'selected':''}" />>${entryusageSectionCode.value}${entryusageSectionCode.value}</option>
										</c:forEach>
									</alepo-core:select>
		                        </div>
	                    	</alepo-core:div>							
							
							<alepo-core:div class="col-md-6 pb-2">
							</alepo-core:div>
     	                     <alepo-core:div dependson="fieldList" class="col-md-4 pb-2">
								<div class="row">
									<alepo-core:span class="serviceUnitType">
										<label><alepo-core:message key="RATEPLAN_BANKSTODEDUCT" dependson="serviceUnitType"/></label>
									</alepo-core:span>
									</div>
									
									<div class="row">
									<select id="fieldList" name="<portlet:namespace/>fieldList" size="8" class="banksToDeductEdit mulsel-ht h100" multiple="multiple">
										<% String tempBankList = "";
										   List<String> bankOptions = new ArrayList(); 
										   if (ratePlanPeriod != null) {
											   tempBankList = ratePlanPeriod.getBanksToDeduct();
											   bankOptions = Arrays.asList(tempBankList.split(","));
										   }
										   for (BankTypes obBankTypes : activeBankList) {
											   if (ratePlan.getServiceUnitType().contains("Volume")) {
												   if (obBankTypes.getServiceUnitType().contains("Volume") || obBankTypes.getServiceUnitType().equals("Money")) {
													   if (!bankOptions.contains(String.valueOf(obBankTypes.getBankTypeIndex()))) {
										%>
														   <option <%=(bankOptions.contains(bankOptions)) ? "selected" : "" %> value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
										<%				}
												   }
											   } else {
												   if (obBankTypes.getServiceUnitType().equals(ratePlan.getServiceUnitType()) || obBankTypes.getServiceUnitType().equals("Money")) {
													   if (!bankOptions.contains(String.valueOf(obBankTypes.getBankTypeIndex()))) {
										%>
														   <option <%=(bankOptions.contains(bankOptions)) ? "selected" : "" %> value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
										<%				}
												   }
											   }
										   }
										%>
									</select>
									</div>
									</alepo-core:div>
								<alepo-core:div  class=" actions col-md-2 pb-2">
								 	<div class="row pt-4">
										<input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/>
										<button id="add-button" class="btn-add w-50" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><i class="fa-solid fa-add btn-icon"></i><liferay-ui:message key="ADD_SELECTED" /></button><br>
									</div>
									<div class="row pt-4">
										<button id="button" class="btn-remove delete-button" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><i class="fa-solid fa-minus btn-icon"></i><liferay-ui:message key="REMOVE_DATA" /></button><br>
									</div>	
								
								</alepo-core:div>
								<alepo-core:div dependson="banksToDeduct" class="col-md-4 pb-2">
									<label><liferay-ui:message key="SELECTED_BANK"/></label>
									
									<select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" class="banksToDeductEdit1 mulsel-ht h100" size="8" multiple="multiple">
										<% String tempBankList = "";
										   String[] selectdeBankOpeions = {}; 
										   if (ratePlanPeriod != null) {
											   tempBankList = ratePlanPeriod.getBanksToDeduct();
											   selectdeBankOpeions = tempBankList.split(",");
										   }
										   for (String bankIndex : selectdeBankOpeions) {
											   if (!StringUtils.isEmpty(bankIndex)) {
												   BankTypes obBankTypes1 = BankTypesLocalServiceUtil.getBankTypes(new Long(bankIndex));
										%>
												   <option selected value="<%=obBankTypes1.getBankTypeIndex()%>"><%=obBankTypes1.getBankName()%></option>
										<%		}
										   }	%>
									</select>
								</alepo-core:div>
								<alepo-core:div class="col-md-2 pb-2">
								<div class="row pt-5">
									<img src="<%=ctxPath %>/images/Up.png" class="btn-up" to="<portlet:namespace/>banksToDeduct"/>
									</div>
									<div class="row pt-4">
									<img src="<%=ctxPath %>/images/Down.png" class="btn-down" to="<portlet:namespace/>banksToDeduct"/>
									</div>
								</alepo-core:div>
							
						
										
							<alepo-core:div class="col-md-12 pb-2">
								<div class="row">
									<h4><alepo-core:message key="RATEPLAN_CHARGINGMONETARYBALANCE"/></h4>
								</div>
								</alepo-core:div>
								<alepo-core:div class="col-md-4 pb-4" dependson="rate">
								<div class="row">
										<label for="ratePlanRateUpdate">
										<input type="radio" id="radio1"name="ratespecifiedas" <%=ratePlanPeriod != null ? (ratePlanPeriod.getRatespecifiedas() == 1 ? "checked" : "") : "checked" %> 
											onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanUpdate', 'callRateRadioRatePlanUpdate', 'ratePlanRateUpdate', 'ratePlanRatedisplayunitUpdate', 'ratePlanCallrateUpdate', 'enablePulseRating', 'pulseUnit'); setEnableRatePlanPluseRatingEditValue();" 
											class="flatRateRadioRatePlanUpdate" value="1"/>
											<liferay-ui:message key="RATEPLAN_FLATRATE"/>
										</label>
								</div>		
								</alepo-core:div>
                    			<alepo-core:div class="col-md-8 pb-2" dependson="rate">
                    			<div class="row">
									<input type="hidden" name="<portlet:namespace/>enablePulseRating" class="enablePulseRating" value="<%= ratePlanPeriod != null ? ratePlanPeriod.getEnablePulseRating() : 0%>"/>
									<label><alepo-core:message key="ENABLE_PULSE_RATING" /><input type="checkbox" id="enablePulseRating" onchange="javascript:callEnablePluseRating()" <%=ratePlanPeriod != null ? (ratePlanPeriod.getEnablePulseRating() == 1 ? "checked" : "") : "" %>/>
									</label>
								</div>	
								
								<div class="row">
									<alepo-core:span><b>${currencySymbol}&nbsp; </b></alepo-core:span>
									<input id="rate" type="text" name="rate" style="width: 100px;" class="ratePlanRateUpdate number">
									<b>/</b>
									<input id="pulseUnit" type="text" style="width: 100px;" class="number" value="1">
									<input type="hidden" name="<portlet:namespace/>pulseUnit" class="pulseUnit number" value="1">
									<select name="<portlet:namespace/>rateDisplayUnit" style="width: 120px;" id="rateDisplayUnit" class="quotaUnitUpdate1 ratePlanRatedisplayunitUpdate"> 
									<% 	if(serviceUnitType.equals("Time")) {
											for(Map.Entry t: timeObjMap.entrySet())
											{
												if(t.getValue().toString().equalsIgnoreCase("Minute") || t.getValue().toString().equalsIgnoreCase("Sec"))
												{
												    if(rateunit == 1 && t.getValue().toString().equalsIgnoreCase("Minute")) 
												    {
									%>
														<option value='<%=t.getKey()%>' selected="selected"><%=t.getValue()%></option> 
									<%				}
												    else if(rateunit == 2 && t.getValue().toString().equalsIgnoreCase("Sec")) 
												    {
									%>
														<option value='<%=t.getKey()%>' selected="selected"><%=t.getValue()%></option>
									<%
												    }
												    else
												    {
									%>
												        <option value='<%=t.getKey()%>'><%=t.getValue()%></option>
									<%			        
												    }
												}
											}
										}
										else if(serviceUnitType.contains("Volume"))
										{ 
											for(Map.Entry v : volumeObjMap.entrySet())
											{
												if(v.getValue().toString().equalsIgnoreCase("KB"))
												{
									%>
													<option value='<%=v.getKey()%>'><%=v.getValue()%></option> 
									<%			}
											}
										}
										else if(serviceUnitType.equals("Event"))
										{
									%>
											<option <%=(rateunit == 5 ) ? "selected": ""%> value="5">Event </option>
									<%	} %>
									</select>
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2 showhidecallratesedit" dependson="ratespecifiedas" >
								<div class="row">
									<label>
									<input type="radio" id="radio2" name="ratespecifiedas" <%=ratePlanPeriod != null ? (ratePlanPeriod.getRatespecifiedas() == 2 ? "checked" : "") : "" %> 
										onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanUpdate', 'callRateRadioRatePlanUpdate', 'ratePlanRateUpdate', 'ratePlanRatedisplayunitUpdate', 'ratePlanCallrateUpdate', 'enablePulseRating', 'pulseUnit')" 
										class="callRateRadioRatePlanUpdate" value="2"/>
										<liferay-ui:message key="RATEPLAN_CALLRATENAME" />
									</label>
								</div>
								</alepo-core:div>
								<alepo-core:div class="col-md-8 pb-2 showhidecallratesedit" dependson="zoneRateID" >
								<div class="row">
									<select name="<portlet:namespace/>zoneRateID"  id="zoneRateID" style="width: 170px;"  class="ratePlanCallrateUpdate" 
										onChange="hideView(this.value)" > 
									<%	int zoneRateVal =  0;
										if(ratePlanPeriod != null && ratePlanPeriod.getZoneRateID() != null)
										{
											zoneRateVal = ratePlanPeriod.getZoneRateID();
										}
										for(ZoneRateNames zoneRateNames :listZoneRateNamesList)
										{
									%>
											<option <%=zoneRateVal == zoneRateNames.getZoneRateID() ? "selected" : ""%> value="<%=zoneRateNames.getZoneRateID()%>"><%=zoneRateNames.getZoneRateName()%></option>
									<%	} %>	
									<option <%=(zoneRateVal==0 ) ? "selected": ""%> value="0">None </option>
									</select>
									<span id="view">
										<a href="#" onClick="javascript:getcallRateUrl();" ><liferay-ui:message key="VIEW"/></a>
									</span>
								</div>
								</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="ratespecifiedas" >
								<div class="row">
									<label for="ratePlanRatequeryUpdate"><liferay-ui:message key="RATEPLAN_RATEQUERY"/></label>
								</div>
								<alepo-core:div dependson="rateQuery" class="row">
									<textarea id="rateQueryId" name="<portlet:namespace/>rateQuery"  
									class="ratePlanRatequeryUpdate selectQueryOnly"><%=ratePlanPeriod != null ? ratePlanPeriod.getRateQuery() : ""%></textarea>
								</alepo-core:div>
							</alepo-core:div>
					
						</fieldset>
					</alepo-core:div>		
				</div>
			<h4 id="showmenu" class=" col-md-12 pb-2 alepo-theme-color" onclick="more(this);"><liferay-ui:message key="RATEPLAN_SHOWADVANCEDOPTIONS" /></h4>
            <div class="row px-3">
            <alepo-core:div id="showMoreAdd" class="row px-4 taglib-search-iterator content" >	
				<fieldset style="width:100%">
					<legend>
						<h4><alepo-core:message key="RATEPLAN_BALANCEEXHAUSTIONACTION"/></h4>
					</legend>
					<div class="row px-4">
							<alepo-core:div class="col-md-4 pb-4" dependson="balanceexpiryaction">
							<div class="row">
								<input type="radio" name="<portlet:namespace/>balanceexpiryaction" class="terminatesessionRBUpdate" <%=ratePlan.getBalanceexpiryaction() == 0 ? "checked" : "" %> 
										onclick="chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')"  
										checked value="0"/>
								<label><liferay-ui:message key="RATEPLAN_TERMINATESESSION" /></label>
							</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-4" dependson="balanceexpiryaction">
								<div class="row">
									<input type="radio" name="<portlet:namespace/>balanceexpiryaction" <%=ratePlan.getBalanceexpiryaction() == 1 ? "checked" : "" %> 
										onclick="chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')"  
										class="redirectRBUpdate" value="1"/>
										<label><liferay-ui:message key="RATEPLAN_REDIRECT" /></label>
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-4" dependson="balanceexpiryaction">
                                <alepo-core:div class="row" dependson="balanceexpiryaction">
                                    <input type="radio" name="<portlet:namespace/>balanceexpiryaction" <%= ratePlan.getBalanceexpiryaction() == 2 ? "checked" : "" %>
                                        onclick="chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')"
                                        class="restrictedaccessRBUpdate" value="2"/><label><liferay-ui:message key="RATEPLAN_RESTRICTEDACCESS" /></label>
                                </alepo-core:div>
                            </alepo-core:div>
							
							<alepo-core:div class="row col-12 px-0 redirectAddressType" dependson="balanceexpiryaction">
                                <alepo-core:div class="col-md-6 pb-2" dependson="redirectAddressType">
                                    <alepo-core:div class="mb-3">
                                        <label class="form-label"><alepo-core:message key="RATEPLAN_REDIRECTADDRESSTYPE" /></label>
                                        <alepo-core:select name="redirectAddressType" class="form-select redirectAddressTypeUpdate">
                                            <c:forEach items="${redirectAddressTypeMap}" var="entryredirectAddressType">
                                                <option value="${entryredirectAddressType.key}" <c:out value="${redirectAddressTypeIndex == entryredirectAddressType.key?'selected':''}" />>${entryredirectAddressType.value}</option>
                                            </c:forEach>
                                        </alepo-core:select>
                                    </alepo-core:div>
                                </alepo-core:div>

                                <alepo-core:div class="col-md-6 pb-2" dependson="redirectAddress">
                                    <alepo-core:div class="mb-3">
                                        <label for="redirectAddress" class="form-label"><alepo-core:message key="RATEPLAN_REDIRECTADDRESS"/></label>
                                        <input type="text" name="<portlet:namespace/>redirectAddress" value="${ratePlan.redirectAddress}" maxlength="255" class="form-control redirectAddressUpdate">
                                    </alepo-core:div>
                                </alepo-core:div>
                            </alepo-core:div>

                            <alepo-core:div class="row col-12 px-0 restrictionFilterRule" dependson="restrictionFilterRule">
                                <alepo-core:div class="col-md-6 pb-2">
                                    <alepo-core:div class="mb-3">
                                        <div class="form-check d-flex">
                                            <input type="radio" name="restrictedaccess" class="form-check-input mt-2 rRuleRBUpdate" onclick="chkRuleID('rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')" id="rRuleRB" />
                                            <label class="pt-2" for="rRuleUpdate"><liferay-ui:message key="RATEPLAN_RESTRICTIONFILTERRULE" /></label>
                                        </div>
                                        <br>
                                        <textarea name="<portlet:namespace/>restrictionFilterRule" maxlength="4000" class="form-control rRuleUpdate" rows="3">
                                            <%=ratePlan.getRestrictionFilterRule() %>
                                        </textarea>
                                    </alepo-core:div>
                                </alepo-core:div>

                                <alepo-core:div class="col-md-6 pb-2" dependson="restrictionFilterID">
                                    <alepo-core:div class="mb-3">
                                        <div class="form-check d-flex">
                                            <input type="radio" name="restrictedaccess" class="form-check-input mt-2 rIdRBUpdate" onclick="chkRuleID('rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')" id="rIdRB" />
                                            <label class="pt-2" for="rIdUpdate"><liferay-ui:message key="RATEPLAN_RESTRICTIONFILTERID" /></label>
                                        </div>
                                         <br>
                                        <input type="text" name="<portlet:namespace/>restrictionFilterID" value="${ratePlan.restrictionFilterID}" maxlength="255" class="form-control rIdUpdate">
                                    </alepo-core:div>
                                </alepo-core:div>
                            </alepo-core:div>
					</div>
				</fieldset>
			</alepo-core:div>
			</div>
			</div>
	
		<div class="actions alepo-card-footer mx-2">
			<%if (mode.equals("clone")){%>
				<alepo-core:submit id="update-button" onclick="return chkSelectedBanks();" languageKey="CLONE" iconClass="fa-solid fa-clone btn-icon" dependson="update"/>	
				<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="goRatePlanListPage()" />
			<%}else{ %>
				<alepo-core:submit id="update-button" onclick="return chkSelectedBanks();" languageKey="UPDATE" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon" />
				<button type="button" id="clone-button" class="save-button" onclick="return modalPopup('<liferay-ui:message key="RATEPLAN_CLONE"/>','<%=cloneRatePlan%>', '450','400');"><i class="fa-regular fa-clone btn-icon"></i> <alepo-core:message key="CLONE" /></button>
				<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="goRatePlanListPage()" iconClass="fa-solid fa-xmark btn-outline-icon" />
				</button>
			<%} %> 
		</div>
	</form>		
</div>
<% if(ratePlanIndex != 0L && ratePlan.getRatingMethod() == 1) { %>
	<div class="showhidelist"> 
		<br/>
		<jsp:include page="/rateplanperiod/rateplanperiod_list.jsp"></jsp:include>
	</div>
<% } %>