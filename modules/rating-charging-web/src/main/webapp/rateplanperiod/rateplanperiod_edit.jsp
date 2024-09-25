<jsp:directive.include file="../init.jsp"/>
<jsp:directive.include file="../js/bankstoDeductSelect.jsp"/>
<jsp:include page="ratePlanPeriod.js.jsp"></jsp:include>
<%@page import="java.math.MathContext"%>
<%@page import="java.math.BigDecimal"%>

<% 
	String usageSectionCodeIndex = "";
	BigDecimal convertedRateValue = null;
	final Log logger = LogFactoryUtil.getLog("rateplanperiod_form.jsp");
	int sunday = 0, monday = 0, tuesday = 0, wednesday = 0, thursday = 0, friday = 0, saturday = 0;
	String ratePlanIndexRPP = request.getParameter("rateplanindex");
	RatePlan ratePlanObjRPP = RatePlanLocalServiceUtil.getRatePlan(Long.parseLong(ratePlanIndexRPP));
	String serviceUnittype = ratePlanObjRPP.getServiceUnitType();
	String ratePlanName = ratePlanObjRPP.getName();
	List<HolidayPolicy> holidayPolicyList = HolidayPolicyLocalServiceUtil.getHolidayPolicies(0, HolidayPolicyLocalServiceUtil.getHolidayPoliciesCount());
	List<BankTypes> activeBankListRPP = BankTypesLocalServiceUtil.getActiveBanks();
	
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues("[Time]", "Message.properties");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues("[Volume]", "Message.properties");
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	RatePlanPeriod ratePlanPeriod  = null;
	long recordId = GetterUtil.getLong(ratePlanIndexRPP);
	String modeCMD = request.getParameter("CMD");
	long daysinweek = ParamUtil.getInteger(request, "daysinweek");
	long starttime = ParamUtil.getInteger(request, "starttime");
	long holidayindex = ParamUtil.getInteger(request, "holidayindex");
	String ratePlanPeriodPrimaryKey = ratePlanIndexRPP + "@@" + daysinweek + "@@" + starttime + "@@" + holidayindex;
	
	actionURL.setParameter("ENTITY", RatePlanPeriod.class.getName());
	
	logger.info("daysinweek : "+ daysinweek);
	logger.info("starttime : "+ starttime);
	logger.info("holidayindex : "+ holidayindex);
	
	
	List<Object> rateplanperiodList = RatePlanPeriodLocalServiceUtil.dynamicQuery
				(RatePlanPeriodLocalServiceUtil.dynamicQuery()
				.add(RestrictionsFactoryUtil.eq("primaryKey.ratePlanIndex", Integer.parseInt(ratePlanIndexRPP)))
				.add(RestrictionsFactoryUtil.eq("primaryKey.startTime", Integer.parseInt(String.valueOf(starttime))))
				.add(RestrictionsFactoryUtil.eq("primaryKey.daysInWeek", Integer.parseInt(String.valueOf(daysinweek))))
				.add(RestrictionsFactoryUtil.eq("primaryKey.holidayPolicyIndex", Integer.parseInt(String.valueOf(holidayindex)))));
	
	if(rateplanperiodList != null && !rateplanperiodList.isEmpty())
	{
		ratePlanPeriod = (RatePlanPeriod)rateplanperiodList.get(0);
	}
	int rateunit1 = ratePlanPeriod.getRateDisplayUnit();
	convertedRateValue = new BigDecimal(ratePlanPeriod.getRate(), new MathContext(7));
	usageSectionCodeIndex = String.valueOf(ratePlanPeriod.getUsageSectionCode());
	if ("cloneRatePlanPeriod".equals(modeCMD))
	{
		actionURL.setParameter("CMD", "addRatePlanPeriod");
		actionURL.setParameter("generatePrimaryKey", "true");
	}
	else
	{
	    actionURL.setParameter("CMD", "updateRatePlanPeriod");
	}
	
	request.setAttribute("ratePlanName", ratePlanName);
	request.setAttribute("holidayindex", holidayindex);
	request.setAttribute("starttime", starttime);
	request.setAttribute("daysinweek", daysinweek);
	request.setAttribute("recordId", recordId);
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("ratePlanPeriod", ratePlanPeriod);
	request.setAttribute("usageSectionCodeIndex", usageSectionCodeIndex);
	request.setAttribute("holidayPolicyList",holidayPolicyList);
	request.setAttribute("usageChargeMap",ConfUtil.getInstance().getKeyValues("[UsageCharge]","admin.conf"));
	request.setAttribute("currencySymbol", currencySymbol);
	
	int dayOfWeek = ratePlanPeriod.getDaysInWeek();
	
	saturday = dayOfWeek / 64;
	dayOfWeek %= 64;
	
	friday = dayOfWeek / 32;
	dayOfWeek %= 32;
	
	thursday = dayOfWeek / 16;
	dayOfWeek %= 16;
	
	wednesday = dayOfWeek / 8;
	dayOfWeek %= 8;
	
	tuesday = dayOfWeek / 4;
	dayOfWeek %= 4;
	
	monday = dayOfWeek / 2;
	dayOfWeek %= 2;
	
	sunday = dayOfWeek;
	
	String startTime = "";
	String endTime = "";
	startTime = ratePlanPeriod.getStartTime() + "";
	endTime = ratePlanPeriod.getEndTime() + "";
	
	String callRatePortlet = "voicerates_WAR_ratingcharging";
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	long callRatePLID = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), callRatePortlet);
	
	PortletURL callRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	callRateURL.setParameter("CMD", "form");
	callRateURL.setParameter("mode", "fromRatePlan");
	callRateURL.setParameter("recId", "recIdValue");
	callRateURL.setParameter("mvcPath","/voiceratenames/voiceratenames_form.jsp");
	callRateURL.setWindowState(LiferayWindowState.POP_UP);
%>


<script type="text/javascript">
	
	jQuery(document).ready(function() 
	{
		var value = $(".serviceUnitTypeUpdate").val();
		 if(value == 'Time')
		 {
			$(".showhidecallrates").show();
		}
		enableDisableDaysOfWeekSection();
		callEnablePluseRatingInPeriod();
		convertPulseUnitOnPeriodEdit();
		makeAjaxSubmit('alepo-rateplanperiod-updatefm', false, true);
		chkChargingMonetaryBalance('flatRateRadioRatePlanPeriodUpdate', 'callRateRadioRatePlanPeriodUpdate', 'ratePlanPeriodRateUpdate', 'ratePlanPeriodRateDisplayunitUpdate', 'ratePlanPeriodCallrateUpdate');
		hideShowLink();
	});
	
	function hideShowLink(){
	 	if($("#zoneRateID1").val() == 0){
	 		$('#callRateV1iewLink').hide();
	 	}else{
	 		$('#callRateV1iewLink').show();
	 	}
	}
	function onEnablePulseUnit(enablePulse, pulse)
	{
		if($(".flatRateRadioRatePlanPeriodUpdate").is(':checked'))
		{
			$("#"+enablePulse).removeAttr("disabled");
			$("#"+pulse).removeAttr("disabled");
			$("."+enablePulse).val(0);
			$("#"+enablePulse).attr('checked', false);
			$("#"+pulse).val(1);
		}
		
		if($(".callRateRadioRatePlanPeriodUpdate").is(':checked'))
		{
			$("#"+enablePulse).attr("disabled", "disabled");
			$("#"+pulse).attr("disabled", "disabled");
			$("."+enablePulse).val(0);
			$("#"+enablePulse).attr('checked', false);
			$("."+pulse).val(0);
			$("#"+pulse).val(0);
		}		
	}
	
	function chkChargingMonetaryBalance(ratebuttonselect1, callratebuttonselected1, rate1, rateunit1, callrate1)
	{
		onEnablePulseUnit('enablePulseRatingInPeriod', 'pulseUnitInPeriod');
		if($('.'+ratebuttonselect1).is(':checked'))
		{		
			setEnablePluseRatingEditValue();
			//makeMandatory(rate1);
			$("."+rate1).removeAttr("disabled");
			$("."+rateunit1).removeAttr("disabled");
			$("."+callrate1).attr("disabled", "disabled");
			$("#zoneRateID1").val("None");			
			$("#ratePeriodUpdateSpecifiedasValue").val("1");
		}
		
		if($('.'+callratebuttonselected1).is(':checked'))
		{
			$('.'+ratebuttonselect1).attr('checked', false);
			$("."+rate1).attr("disabled", "disabled");
			$("."+rateunit1).attr("disabled", "disabled");
			$("."+callrate1).removeAttr("disabled");
			$("#rate1").val("");
			$("#ratePeriodUpdateSpecifiedasValue").val("2");
		}		
	}

	function setEnablePluseRatingEditValue()
	{
		var isEnablePulseRating = '<%=ratePlanPeriod != null ? (ratePlanPeriod.getEnablePulseRating() == 1 ? true : false) : false %>';
		
		var isFlatRating = '<%=ratePlanPeriod != null ? ((ratePlanPeriod.getRatespecifiedas() == 1 || ratePlanPeriod.getRatespecifiedas() == 3) ? true : false) : false %>';
		
		if(isEnablePulseRating == "true")
		{
			$("#enablePulseRatingInPeriod").attr('checked', true);
			$(".enablePulseRatingInPeriod").val(1);
		}
		
		if(isFlatRating == "true")
		{
			$('.flatRateRadioRatePlanPeriodUpdate').attr('checked', true);
		}
		
		callEnablePluseRatingInPeriod();
		var rateValue = parseFloat('<%= convertedRateValue != null ? convertedRateValue : 0 %>');
		$("#rate1").val(rateValue);
		var pulseUnitValue = parseInt(<%= ratePlanPeriod != null ? ratePlanPeriod.getPulseUnit() : 1 %>);
		$(".pulseUnitInPeriod").val(pulseUnitValue);
		convertPulseUnitOnPeriodEdit();
	}
	
	function onSuccessExecute(data)	
	{	
		if(data.statusCode == 0)
		{	
			setTimeout(Show4, 2000);
		}
	}

	function Show4()
	{
		parent.oTableRatePlanPeriod.draw(true);
	}
	
	function frmSubmit()
	{		
		if($("#sunday").is(':checked') == false &&
				$("#monday").is(':checked') == false &&
				$("#tuesday").is(':checked') == false &&
				$("#wednesday").is(':checked') == false &&
				$("#thursday").is(':checked') == false &&
				$("#friday").is(':checked') == false &&
				$("#saturday").is(':checked') == false && 
				$("#holidayIndex").val() == 0)
		{
			alert("No day or holiday policy given.");
			return false;
		}	
		return true;
	}

	function frmSubmitCheckEdit()
	{
		var chkFlag = true;
		var ratevalue =  $(".ratePlanPeriodRateUpdate").val();
		if(typeof(ratevalue) != 'undefined')
		{
			if(!isNaN(ratevalue))
			{
				if(ratevalue < 0)
				{
					alert("Enter positive number value for 'Flat Rate'");
					chkFlag = false;
				}
			}
			else
			{
				alert("Enter positive number value for 'Flat Rate'");
				chkFlag = false;
			}
		}
		
		if(chkFlag)
		{
			$(".bankTodeductRPPEdit").find("option").each(function() 
			{
		    	$(this).attr('selected', 'selected');
	    	});
			
			if($("#sunday").is(':checked') == false &&
					$("#monday").is(':checked') == false &&
					$("#tuesday").is(':checked') == false &&
					$("#wednesday").is(':checked') == false &&
					$("#thursday").is(':checked') == false &&
					$("#friday").is(':checked') == false &&
					$("#saturday").is(':checked') == false && 
					$("#holidayIndex").val() == 0)
			{
				alert("No day or holiday policy given.");
				chkFlag =  false;
			}
			else if(isStartEndDateOk() == false)
			{
				chkFlag =  false;
			}
			setStartTime();
			setEndTime();
			if(chkFlag)
			{
				chkFlag = convertPulseUnitInPeriod();
			}
		}
		if($("#rateQueryId1").val() === "")
		{
			$("#rateQueryId1").removeClass("selectQueryOnly");
		}
		return chkFlag;
	}

    function enableDisableDaysOfWeekSection()
    {
        var holidayIndex = jQuery("#holidayPolicyIndex").val();
        if(holidayIndex == 0)
	    {
	    	$("#sunday").attr('disabled', false);
			$("#monday").attr('disabled', false);
			$("#tuesday").attr('disabled', false);
			$("#wednesday").attr('disabled', false);
			$("#thursday").attr('disabled', false);
			$("#friday").attr('disabled', false);
			$("#saturday").attr('disabled', false);
			$("#buttonSelectAll").attr('disabled', false);
			$("#buttonSelectNone").attr('disabled', false);
	    }
	    else
	    {
	        $("#sunday").attr('disabled', true);
			$("#monday").attr('disabled', true);
			$("#tuesday").attr('disabled', true);
			$("#wednesday").attr('disabled', true);
			$("#thursday").attr('disabled', true);
			$("#friday").attr('disabled', true);
			$("#saturday").attr('disabled', true);
			$("#buttonSelectAll").attr('disabled', true);
			$("#buttonSelectNone").attr('disabled', true);
	    }
    } 
    
	function funselectall() 
	{
		var endHour = jQuery("#e_hourTime").val();
		
		$("#sunday").attr('checked', true);
		$("#monday").attr('checked', true);
		$("#tuesday").attr('checked', true);
		$("#wednesday").attr('checked', true);
		$("#thursday").attr('checked', true);
		$("#friday").attr('checked', true);
		$("#saturday").attr('checked', true);
		
		if(endHour == "24")
		{
			jQuery("#e_minuteTime").val("00");
			jQuery("#e_minuteTime").attr("disabled", true);
		}
	}
	
	function funselectnone() 
	{
		$("#sunday").attr('checked', false);
		$("#monday").attr('checked', false);
		$("#tuesday").attr('checked', false);
		$("#wednesday").attr('checked', false);
		$("#thursday").attr('checked', false);
		$("#friday").attr('checked', false);
		$("#saturday").attr('checked', false);
		
		jQuery("#s_hourTime").val("00");
		jQuery("#s_minuteTime").val("00");
		jQuery("#e_hourTime").val("00");
		jQuery("#e_minuteTime").val("00");
		jQuery("#e_minuteTime").attr("disabled", false);
	}
	
	function setStartTime()
	{
		var s_hourTime = jQuery("#s_hourTime").val();
		var s_minuteTime = jQuery("#s_minuteTime").val();
		
		if(s_hourTime == 24)
		{
		    jQuery("#s_minuteTime").val("00");
		    jQuery("#s_minuteTime").attr("disabled", true);
		    s_minuteTime = "00";
		}
		else
		{
			jQuery("#s_minuteTime").attr("disabled", false);
		}
		
		var result = s_hourTime + s_minuteTime;
		jQuery("#startTime").val(result);
	}
	
	function setEndTime()
	{
		var e_hourTime = jQuery("#e_hourTime").val();
		var e_minuteTime = jQuery("#e_minuteTime").val();
		
		if(e_hourTime == 24)
		{
		    jQuery("#e_minuteTime").val("00");
		    jQuery("#e_minuteTime").attr("disabled", true);
		    e_minuteTime = "00";
		}
		else
		{
			jQuery("#e_minuteTime").attr("disabled", false);
		}
		
		var result = e_hourTime + e_minuteTime;
		jQuery("#endTime").val(result);
	}
	
	function isStartEndDateOk()
	{
		var validateFlagEdit = true;
		var s_hourTime = jQuery("#s_hourTime").val();
		s_hourTime = parseInt(s_hourTime);
		var s_minuteTime = jQuery("#s_minuteTime").val();
		s_minuteTime = parseInt(s_minuteTime);
		var e_hourTime = jQuery("#e_hourTime").val();
		e_hourTime = parseInt(e_hourTime);
		var e_minuteTime = jQuery("#e_minuteTime").val();
		e_minuteTime = parseInt(e_minuteTime);
		
		if(s_hourTime > e_hourTime)
		{
			validateFlagEdit = false;
			alert("Start time should be less then end time.");
		}
		if(s_hourTime == e_hourTime)
		{
			if(s_minuteTime > e_minuteTime)
			{
				validateFlagEdit = false;
				alert("Start time should be less then end time.");
			}
			else if(s_minuteTime == e_minuteTime)
			{
				validateFlagEdit = false;
				alert("Start time and end time cannot be same.");
			}
		}
		if(validateFlagEdit)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	function chkSelectedBanksRPPEdit()
	{
		$(".bankTodeductRPPEdit").find("option").each(function() 
		{
	    	$(this).attr('selected', 'selected');
	    });	
	}	
	
	function callEnablePluseRatingInPeriod()
	{
		if ($("#enablePulseRatingInPeriod").is(":checked"))
		{
			$(".enablePulseRatingInPeriod").val(1);
		}
		else 
		{
			$(".enablePulseRatingInPeriod").val(0);
		}
	}
	
	/* 	Conversion on 
	* 	1 = Minute, 3 = KB, 5 = Event
	*/
	function convertPulseUnitInPeriod()
	{
		var ratePlanUnit = $("#rateDisplayUnitInPeriod").val();
		var pulseUnitValueInPeriod = parseInt($("#pulseUnitInPeriod").val());
		var convertedPulseUnitInPeriod = 0;
		
		if($(".flatRateRadioRatePlanPeriodUpdate").is(':checked'))
		{
			convertedPulseUnitInPeriod = 1;
			if(pulseUnitValueInPeriod == 0)
	        {
	        	alert("Value for 'Pulse Unit' cannot be zero.");
	        	return false;
	        }
	        
	        if(pulseUnitValueInPeriod < 0)
	        {
	        	alert("Value for 'Pulse Unit' cannot be negativa.");
	        	return false;
	        }
        
	        if(ratePlanUnit == 1)
	        {
	        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod * 60);
	        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
	        }
	        if(ratePlanUnit == 2)
	        {
	        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod);
	        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
	        }
	        else if(ratePlanUnit == 3)
	        {
	        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod * 1024);
	        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
	        }
	        else if(ratePlanUnit == 5)
	        {
	        	convertedPulseUnitInPeriod = pulseUnitValueInPeriod;
	        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
	        }
		}
		else
		{
			$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
		}
        return true;
	}
	
	/* 	Conversion on 
	* 	1 = Minute, 3 = KB, 5 = Event
	*/
	function convertPulseUnitOnPeriodEdit()
	{ 	// rateDisplayUnitInPeriod
		var ratePlanUnit = $("#rateDisplayUnitInPeriod").val();
		var pulseUnitValueInPeriod = parseInt($(".pulseUnitInPeriod").val());
		var convertedPulseUnitInPeriod = 1;
		
		if(ratePlanUnit == 1)
        {
        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod / 60);
        	$("#pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
        }
		if(ratePlanUnit == 2)
        {
        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod);
        	$("#pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
        }
        else if(ratePlanUnit == 3)
        {
        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod / 1024);
        	$("#pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
        }
        else if(ratePlanUnit == 5)
        {
        	convertedPulseUnitInPeriod = pulseUnitValueInPeriod;
        	$("#pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
        }
	}
	function getCallRateUrl()
	{
		var url = "<%= callRateURL%>";
		url = url.replace("recIdValue", $("#zoneRateID1 option:selected").val());
		modalPopup('Call Rate', url,1050,600);
	}
</script>
<alepo-core:div class="container-fluid">
<form id="alepo-rateplanperiod-updatefm" name="<portlet:namespace/>updatefm" action="${actionURL}" method="POST">
	<input type="hidden" value="${serviceUnittype}" class="serviceUnitTypeUpdate">
	<%	if(modeCMD.equals("edit")) { %>
			<input type="hidden" name="<portlet:namespace/>ratePlanPeriodPrimaryKey" value="<%=ratePlanPeriodPrimaryKey %>" />
	<%	} %>
	<fieldset>	
		<legend><label>
			 <alepo-core:message key="RATEPLANPERIOD"/></label>
		</legend>
		<alepo-core:div class="taglib-search-iterator">
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row">
							<alepo-core:div class="col-md-6 pb-2">
								<input type="hidden" name="<portlet:namespace/>ratePlanIndex" value="<%=ratePlanIndexRPP %>">
								<input type="hidden" id="ratePeriodUpdateSpecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="<%=ratePlanPeriod.getRatespecifiedas()%>" />
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:div class="col-md-6 pb-2">
								<label><alepo-core:message key="RATEPLAN_NAME"/></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2"><b>${ratePlanName}</b></alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="row" dependson="holidayPolicyIndex">
							<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="RATEPLANPERIOD_HOLIDAYPOLICYINDEX" /></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:select name="holidayPolicyIndex" id="holidayPolicyIndex" onchange="enableDisableDaysOfWeekSection();">
									<option value="0">Regular Days</option>
									<c:set var="holidayPolicyIndex" scope="request" value="${ratePlanPeriod.holidayPolicyIndex}"/>
									<c:forEach var="holidayPolicyList" items="${holidayPolicyList}">
										<option	value="${holidayPolicyList.holidayPolicyIndex}" <c:out value="${(holidayPolicyList.holidayPolicyIndex == holidayPolicyIndex)?'selected' : ''}" />>${holidayPolicyList.holidayPolicyName}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>	
						<alepo-core:div class="row" dependson="startTime">
							<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="RATEPLANPERIOD_START_TIME" /></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<%	StringBuffer strBuffer = new StringBuffer("");
								strBuffer.append(startTime);
								int strLength = strBuffer.length();
								String mins;
								String hrs;
								if (strLength == 1) 
								{
									hrs = "00";
									mins = "0" + startTime;
								}
								else if(strLength == 2)
								{
									mins = strBuffer.substring(strLength - 2);
									hrs = "00" + strBuffer.substring(0, strLength - 2);
								}
								else if(strLength == 3)
								{
									mins = strBuffer.substring(strLength - 2);
									hrs = "0" + strBuffer.substring(0, strLength - 2);
								}
								else 
								{
									mins = strBuffer.substring(strLength - 2);
									hrs = strBuffer.substring(0, strLength - 2);
								}
								%> 
								
								<alepo-core:select name="s_hourTime" id="s_hourTime" style="min-width: 45%; width:30px;" onchange="setStartTime()">
								<%	for (int i = 0; i <= 24; i++) { %>
								<%		if (i < 10) { %>
											<% String selected = ((hrs.equals("0" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=" + i + ">0" + i + " </option>" %>
								<%		} else {	%>
											<%	String selected = ((hrs.equals("" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=" + i + ">" + i + " </option>"%>
								<%		}
									}	%>
								</alepo-core:select>
								hrs&nbsp;
								<alepo-core:select name="s_minuteTime" id="s_minuteTime" style="min-width: 40%; width:30px;" onchange="setStartTime()">
								<%	for (int i = 0; i <= 59; i++) { %>
								<%		if (i < 10) { %>
											<%	String selected = ((mins.equals("0" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=0" + i + ">0" + i + " </option>"%>
								<%		} else { %>
											<%	String selected = ((mins.equals("" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=" + i + ">" + i + " </option>"%>
								<%		}
									}	%>
								</alepo-core:select>
								mins 
								<input type="hidden" name="startTime" id="startTime" value ="${ratePlanPeriod.startTime}" />
								
							</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>	
						<alepo-core:div class="row" dependson="endTime">
							<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row">
								<label><alepo-core:message key="RATEPLANPERIOD_END_TIME" /></label>
							</alepo-core:div>
							<alepo-core:div class="row">
							<%	StringBuffer strBuffer1 = new StringBuffer("");
								strBuffer1.append(endTime);
								int strLength1 = strBuffer1.length();
								String mins1;
								String hrs1;
								if (strLength1 == 1)
								{
									hrs1 = "00";
									mins1 = "0" + endTime;
								}
								else if(strLength1 == 2)
								{
									mins1 = strBuffer1.substring(strLength1 - 2);
									hrs1 = "00" + strBuffer1.substring(0, strLength1 - 2);
								}
								else if(strLength1 == 3)
								{
									mins1 = strBuffer1.substring(strLength1 - 2);
									hrs1 = "0" + strBuffer1.substring(0, strLength1 - 2);
								}
								else 
								{
									mins1 = strBuffer1.substring(strLength1 - 2);
									hrs1 = strBuffer1.substring(0, strLength1 - 2);
								}
							%>
								
								<alepo-core:select name="e_hourTime" id="e_hourTime" style="min-width: 45%; width:30px;" onchange="setEndTime()">
								<%	for (int i = 0; i <= 24; i++) { %>
								<%		if (i < 10) { %>
											<%	String selected = ((hrs1.equals("0" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=" + i + ">0" + i + " </option>"%>
								<%		} else { %>
											<%	String selected = ((hrs1.equals("" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=" + i + ">" + i + " </option>"%>
								<%		}	
									}	%>
								</alepo-core:select>
								hrs &nbsp;
								<select name="s_minuteTime" id="e_minuteTime" style="min-width: 40%; width:30px;" onchange="setEndTime()">
								<%	for (int i = 0; i <= 59; i++) { %>
								<%		if (i < 10) { %>
											<%	String selected = ((mins1.equals("0" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=0" + i + ">0" + i + " </option>"%>
								<%		} else { %>
											<%	String selected = ((mins1.equals("" + i)) ? "selected" : ""); %>
											<%="<option " + selected + " value=" + i + ">" + i + " </option>"%>
								<%		}
									}	%>
								</select>
								mins
								<input type="hidden" name="endTime" id="endTime" value ="${ratePlanPeriod.endTime}" />
							</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="row px-1" dependson="usageSectionCode">
							<alepo-core:div class="col-md-12 pb-2">
								<alepo-core:div class="row">
									<label><alepo-core:message key="RATEPLAN_USAGESECTIONCODE" /></label> 
								</alepo-core:div>
								<alepo-core:div class="row">
								<alepo-core:select name="usageSectionCode"  id="usageSectionCode" >
									<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
										<option value="${entryusageSectionCode.key}" <c:out value="${usageSectionCodeIndex == entryusageSectionCode.key ? 'selected' : ''}"/>>${entryusageSectionCode.value}</option>
									</c:forEach>
								</alepo-core:select>
								</alepo-core:div>
							</alepo-core:div>	
						</alepo-core:div>			
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div>
						<alepo-core:div class="row px-8">
							<alepo-core:div class="col-md-6 pb-2">
									<legend><label>
										<alepo-core:message key="RATEPLANPERIOD_DAYS_IN_WEEK" /></label>
									</legend>
									<alepo-core:div class="taglib-search-iterator">
										<alepo-core:div class="row pb-2" dependson="monday">
												<input type="checkbox" id="monday" name="<portlet:namespace/>monday" value="1" <%=(monday == 1) ? "checked" : ""%> onclick="frmSubmit();" />
												<alepo-core:message key="RATEPLANPERIOD_MONDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="tuesday">
												<input type="checkbox" id="tuesday" name="<portlet:namespace/>tuesday" value="2" <%=(tuesday == 1) ? "checked" : ""%> onclick="frmSubmit();" />
												<alepo-core:message key="RATEPLANPERIOD_TUESDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="wednesday">
												<input type="checkbox" id="wednesday" name="<portlet:namespace/>wednesday" value="3" <%=(wednesday == 1) ? "checked" : ""%> onclick="frmSubmit();" />
												<alepo-core:message key="RATEPLANPERIOD_WEDNESDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="thursday">
												<input type="checkbox" id="thursday" name="<portlet:namespace/>thursday" value="4" <%=(thursday == 1) ? "checked" : ""%> onclick="frmSubmit();" />
												<alepo-core:message key="RATEPLANPERIOD_THURSDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="friday">
												<input type="checkbox" id="friday" name="<portlet:namespace/>friday" value="5" <%=(friday == 1) ? "checked" : ""%> onclick="frmSubmit();" /> 
												<alepo-core:message key="RATEPLANPERIOD_FRIDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="saturday">
												<input type="checkbox" id="saturday" name="<portlet:namespace/>saturday" value="6" <%=(saturday == 1) ? "checked" : ""%> onclick="frmSubmit();" />
												<alepo-core:message key="RATEPLANPERIOD_SATURDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="sunday">
												<input type="checkbox" id="sunday" name="<portlet:namespace/>sunday" value="0" <%=(sunday == 1) ? "checked" : ""%> onclick="frmSubmit();"/>
												<alepo-core:message key="RATEPLANPERIOD_SUNDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pt-2 actions">
											<alepo-core:div class="col-md-2 pb-2">
												<input type="Button" name="selectall" class="btn-add btn btn-primary" value="<alepo-core:message key="ALL" />" onclick="javascript:funselectall();" id="buttonSelectAll"/>
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2">
											</alepo-core:div>
											<alepo-core:div class="col-md-2 pb-2">
												<input type="Button" name="selectnone" class="btn-add btn btn-primary" value="<alepo-core:message key="NONE" />" onclick="javascript:funselectnone();" id="buttonSelectNone"/>
											</alepo-core:div>
										</alepo-core:div>
									</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>	
			</alepo-core:div>	
		</alepo-core:div>
		</fieldset>	
		<fieldset>
			<legend><label>
				<alepo-core:message key="RATEPLAN_BANKSTODEDUCT" /></label>
			</legend>
			<alepo-core:div class="taglib-search-iterator" >
				<alepo-core:div class="row">
					<alepo-core:div class="col-md-4 pb-2" dependson="fieldList">
						<b><alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/></b>
						<br>
						<select id="fieldList" name="<portlet:namespace/>fieldList" class="mulsel-ht-70" size="8" style="width: 280px;" multiple="multiple">
						<%	String tempBankListRPP = "";
							List<String> bankOptionsRPP = new ArrayList(); 
							tempBankListRPP = ratePlanPeriod.getBanksToDeduct();
							bankOptionsRPP = Arrays.asList(tempBankListRPP.split(","));
							for (BankTypes obBankTypes : activeBankListRPP)
							{
								if(ratePlanObjRPP.getServiceUnitType().contains("Volume"))
								{
									if(obBankTypes.getServiceUnitType().contains("Volume") || obBankTypes.getServiceUnitType().equals("Money"))
									{
										if(!bankOptionsRPP.contains(String.valueOf(obBankTypes.getBankTypeIndex())))
										{
					%>
											<option <%=(bankOptionsRPP.contains(bankOptionsRPP))?"selected" : "" %> value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
					<%					}
									}
								}
								else
								{
									if(obBankTypes.getServiceUnitType().equals(ratePlanObjRPP.getServiceUnitType()) || obBankTypes.getServiceUnitType().equals("Money"))
									{
										if(!bankOptionsRPP.contains(String.valueOf(obBankTypes.getBankTypeIndex())))
										{
					%>
											<option <%=(bankOptionsRPP.contains(bankOptionsRPP))? "selected" : "" %> value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
					<%					}
									 }
								}
							}	%>
						</select>
					</alepo-core:div>
					<alepo-core:div class="col-md-3 px-5 actions">
						<input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/>
						<br/>
						<button id="add-button" type="button" class="btn-add" data-to="<portlet:namespace/>banksToDeduct" data-from="<portlet:namespace/>fieldList">
                        <i class="fa-solid fa-add btn-icon"></i><liferay-ui:message key="ADD_SELECTED" />
                        </button>
                        <br/>
                        <button type="button" class="btn-remove delete-button pt-1" data-to="<portlet:namespace/>banksToDeduct" data-from="<portlet:namespace/>fieldList">
                        <i class="fa-solid fa-remove btn-icon"></i><liferay-ui:message key="REMOVE_DATA" />
                        </button>
					</alepo-core:div>
					<alepo-core:div class="col-md-4 pb-2" dependson="banksToDeduct">
						<b><alepo-core:message key="Selected Banks"/></b>
						<br>
						<select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" size="8" style="width: 280px;" multiple="multiple" class="bankTodeductRPPEdit mulsel-ht-70">
						<%	String tempBankListRPP = "";
							String[] selectdeBankOpeionsRPP = {}; 
							if(ratePlanPeriod != null)
							{
								tempBankListRPP = ratePlanPeriod.getBanksToDeduct();
								selectdeBankOpeionsRPP = tempBankListRPP.split(",");
							}
							for (String bankIndex : selectdeBankOpeionsRPP)
							{		
								if(!StringUtils.isEmpty(bankIndex))
								{
									BankTypes obBankTypes1 = BankTypesLocalServiceUtil.getBankTypes(new Long(bankIndex));
						%>
									<option selected value="<%=obBankTypes1.getBankTypeIndex()%>"><%=obBankTypes1.getBankName()%></option>
						<%		}
							}	%>
						</select>
					</alepo-core:div>
					<alepo-core:div class="col-md-1 pt-4">
<%-- 						<img src="<%=ctxPath %>/images/Up.png" class="btn-up" to="<portlet:namespace/>banksToDeduct"/> --%>
						<i class="btn-up fa-regular fa-circle-up iconssize" to="<portlet:namespace/>banksToDeduct"></i>
						<br/>
						<br/>
<%-- 						<img src="<%=ctxPath %>/images/Down.png" class="btn-down" to="<portlet:namespace/>banksToDeduct"/>			 --%>
						<i class="btn-down fa-regular fa-circle-down iconssize" to="<portlet:namespace/>banksToDeduct"></i>			
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</fieldset>
		<fieldset>
			<legend><label>
				<alepo-core:message key="RATEPLANPERIOD_USAGERATE" /></label>
			</legend>
			<alepo-core:div class="taglib-search-iterator">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<alepo-core:div>
							<alepo-core:div class="row pb-2"> 
									<h4><alepo-core:message key="RATEPLAN_CHARGINGMONETARYBALANCE"/></h4>
									<br/>
							</alepo-core:div>
							<alepo-core:div class="row" dependson="rate">
								<alepo-core:div class="col-md-3 pb-2">
									<alepo-core:div class="row pt-1">
										<input type="radio" <%=ratePlanPeriod != null ? (ratePlanPeriod.getRatespecifiedas() == 1 ? "checked" : "") : "checked" %> 
										onclick="chkChargingMonetaryBalance('flatRateRadioRatePlanPeriodUpdate', 'callRateRadioRatePlanPeriodUpdate', 'ratePlanPeriodRateUpdate', 'ratePlanPeriodRateDisplayunitUpdate', 'ratePlanPeriodCallrateUpdate')"  
										class="flatRateRadioRatePlanPeriodUpdate" value="1" />
										<b for="ratePlanPeriodRateAdd"><alepo-core:message key="RATEPLAN_FLATRATE"/></b>
									</alepo-core:div>
								</alepo-core:div>
								<alepo-core:div class="col-md-9 pb-2">
									<div>
										<input type="checkbox" id="enablePulseRatingInPeriod" onchange="javascript:callEnablePluseRatingInPeriod()" class="" <%=ratePlanPeriod != null ? (ratePlanPeriod.getEnablePulseRating() == 1 ? "checked" : "") : "" %>/>
										<input type="hidden" name="<portlet:namespace/>enablePulseRating" class="enablePulseRatingInPeriod" value="<%= ratePlanPeriod != null ? ratePlanPeriod.getEnablePulseRating() : 0%>"/>
										<b><alepo-core:message key="ENABLE_PULSE_RATING" /></b>
									</div>
									<br/>
									<alepo-core:div class="row px-3 pt-2 pb-2">
									<alepo-core:span><b>${currencySymbol}&nbsp; </b></alepo-core:span>
									<input id="rate1" type="text" name="<portlet:namespace/>rate" value="<%=convertedRateValue != null ? convertedRateValue : ""%>" style="width: 50px;" class="ratePlanPeriodRateUpdate" />
									<b>/</b>
									<input id="pulseUnitInPeriod" type="text" style="width: 100px;" class="number" value="1" />
									<input type="hidden" name="<portlet:namespace/>pulseUnit" class="pulseUnitInPeriod number" value="<%= ratePlanPeriod != null ? ratePlanPeriod.getPulseUnit() : 1 %>" />
									<select name="<portlet:namespace/>rateDisplayUnit" id="rateDisplayUnitInPeriod" style="width: 120px;" class="ratePlanPeriodRateDisplayunitUpdate"> 
									<%	if(serviceUnittype.contains("Volume")) 
										{
											for(Map.Entry v: volumeObjMap.entrySet())
											{
												if(v.getValue().toString().equalsIgnoreCase("KB")) 
												{ 	
									%>
													<option value='<%=v.getKey()%>'><%=v.getValue()%></option> 
									<%			}
											}
										} 	
									
										else if(serviceUnittype.contains("Time"))
										{
											for(Map.Entry t: timeObjMap.entrySet())
											{
											    if(t.getValue().toString().equalsIgnoreCase("Minute") || t.getValue().toString().equalsIgnoreCase("Sec"))
												{	
											        if(rateunit1 == 1 && t.getValue().toString().equalsIgnoreCase("Minute")) 
												    {
									%>
														<option value='<%=t.getKey()%>' selected="selected"><%=t.getValue()%></option> 
									<%				}
												    else if(rateunit1 == 2 && t.getValue().toString().equalsIgnoreCase("Sec")) 
												    {
									%>
														<option value='<%=t.getKey()%>' selected="selected"><%=t.getValue()%></option>
									<%
												    }
												    else
												    {
									%>
														<option value='<%=t.getKey()%>'><%=t.getValue()%></option>
									<%				}
												}
											}
										}	
										else if(serviceUnittype.contains("Event")) 
										{ 
									%>
											<option value="5">Event</option>
									<%	} %>
									</select>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row showhidecallrates">
								<alepo-core:div class="col-md-3 pb-2" dependson="ratespecifiedas">
									<alepo-core:div class="row pt-1">
										<input type="radio" name="ratespecifiedas" <%=ratePlanPeriod != null ? (ratePlanPeriod.getRatespecifiedas()==2?"checked":"") : "" %> 
										onclick="chkChargingMonetaryBalance('flatRateRadioRatePlanPeriodUpdate', 'callRateRadioRatePlanPeriodUpdate', 'ratePlanPeriodRateUpdate', 'ratePlanPeriodRateDisplayunitUpdate', 'ratePlanPeriodCallrateUpdate')"  
										class="callRateRadioRatePlanPeriodUpdate" value="2"/>
										<b><alepo-core:message key="RATEPLAN_CALLRATENAME" /> </b>				
									</alepo-core:div>
								</alepo-core:div>
								<alepo-core:div class="col-md-9 pb-2" dependson="zoneRateID1">
									<select name="<portlet:namespace/>zoneRateID" id="zoneRateID1" onChange="hideShowLink()" class="ratePlanPeriodCallrateUpdate" > 
									<% 	int zoneRateValRPP =  0;
										if(ratePlanPeriod != null && ratePlanPeriod.getZoneRateID() != null)
										{
											zoneRateValRPP = ratePlanPeriod.getZoneRateID();
										}
										List<ZoneRateNames> listZoneRateNamesRPP = ZoneRateNamesLocalServiceUtil.getZoneRateNameses(0,ZoneRateNamesLocalServiceUtil.getZoneRateNamesesCount());
										for(ZoneRateNames zoneRateNames :listZoneRateNamesRPP)
										{
									%>
											<option <%=zoneRateValRPP == zoneRateNames.getZoneRateID() ? "selected" : ""%> value="<%=zoneRateNames.getZoneRateID()%>"><%=zoneRateNames.getZoneRateName()%></option>
									<%	} %>	
										<option <%=(zoneRateValRPP == 0 ) ? "selected": ""%> value="0">None </option>											
									</select>
									<span id="callRateV1iewLink" class="pl-1">
											<a href="#" onClick="javascript:getCallRateUrl();" ><liferay-ui:message key="VIEW"/></a>
										</span>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-3 pb-2" dependson="ratespecifiedas">									
									<label for="ratePlanPeriodRatequeryAdd"><alepo-core:message key="RATEPLAN_RATEQUERY"/></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-9 pb-2" dependson="rateQuery">
									<textarea id="rateQueryId1" name="<portlet:namespace/>rateQuery" class="ratePlanPeriodRatequeryUpdate selectQueryOnly"><%=ratePlanPeriod != null ? ratePlanPeriod.getRateQuery() : ""%></textarea>
								</alepo-core:div>
							</alepo-core:div>	
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</fieldset>
		
	    <div class="actions alepo-card-footer p-3 mx-2">
	 	<%if("cloneRatePlanPeriod".equals(modeCMD)){ %>
			<button type="submit" id="save-button" onclick="return frmSubmitCheckEdit(); chkSelectedBanksRPPEdit();">
				<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key='SAVE' />
			</button>			
		<%}else{ %>
			<button type="submit" id="save-button" onclick="return frmSubmitCheckEdit(); chkSelectedBanksRPPEdit();" class="save-button">
				<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key='UPDATE' />
			</button>			
		<%} %>	
		<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);" class="cancel-button">
			<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key='CANCEL' />
		</button>
			
		</div>
</form>
</alepo-core:div>