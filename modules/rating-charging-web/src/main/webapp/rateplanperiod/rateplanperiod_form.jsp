<jsp:directive.include file="../init.jsp"/>
<jsp:directive.include file="../js/bankstoDeductSelect.jsp"/>
<jsp:include page="ratePlanPeriod.js.jsp"></jsp:include>
<jsp:directive.page import="java.util.Map.Entry"/>

<%
	String usageSectionCodeIndex = "";
	int sunday = 0, monday = 0, tuesday = 0, wednesday = 0, thursday = 0, friday = 0, saturday = 0;
	
	long rateplanindex = GetterUtil.getLong(request.getParameter("recId"));
	RatePlan ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(rateplanindex);
	String serviceUnittype = ratePlanObj.getServiceUnitType();
	String ratePlanName = ratePlanObj.getName();
	List<HolidayPolicy> holidayPolicyList = HolidayPolicyLocalServiceUtil.getHolidayPolicies(0, HolidayPolicyLocalServiceUtil.getHolidayPoliciesCount());
	List<ZoneRateNames> listZoneRateNamesRPP = ZoneRateNamesLocalServiceUtil.getZoneRateNameses(0, ZoneRateNamesLocalServiceUtil.getZoneRateNamesesCount());
	
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues("[Time]", "Message.properties");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues("[Volume]", "Message.properties");
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	actionURL.setParameter("CMD", "addRatePlanPeriod");
	actionURL.setParameter("ENTITY", RatePlanPeriod.class.getName());
	
	request.setAttribute("usageChargeMap", ConfUtil.getInstance().getKeyValues("[UsageCharge]","admin.conf"));
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("rateplanindex", rateplanindex);
	request.setAttribute("ratePlanName", ratePlanName);
	request.setAttribute("serviceUnittype", serviceUnittype);
	request.setAttribute("currencySymbol", currencySymbol);
	request.setAttribute("holidayPolicyList", holidayPolicyList);
	request.setAttribute("listZoneRateNamesRPP", listZoneRateNamesRPP);
	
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
		showBankOptions('<%= serviceUnittype %>', 'bankstodeduct', 'bankstodeductformRPP');
		$("#enablePulseRatingInPeriod").attr("disabled", "disabled");
		$("#pulseUnitInPeriod").attr("disabled", "disabled");
		makeAjaxSubmit('alepo-rateplanperiod-fm', false, true);
		var value = $(".serviceUnitTypeUpdate").val();
	 	if(value == 'Time')
	 	{
			$(".showhidecallrates").show();
		}
	 	convertPulseUnitInPeriod();
	 	hideShowLink();
	});
	
	function hideShowLink(){
	 	if($("#zoneRateID1").val() == 0){
	 		$('#callRateV1iewLink').hide();
	 	}else{
	 		$('#callRateV1iewLink').show();
	 	}
	}
	
	function chkchargingMonetaryBalance(ratebuttonselectPeriod, callratebuttonselectedPeriod, ratePeriod, rateUnitPeriod, callRatePeriod, enablePulseRatingedit, pulseUnit)
	{
		if($('.'+ratebuttonselectPeriod).is(':checked')) 
		{
			$("."+ratePeriod).removeAttr("disabled");
			$("."+rateUnitPeriod).removeAttr("disabled");
			$("#"+enablePulseRatingedit).removeAttr("disabled");
			$("#"+pulseUnit).removeAttr("disabled");
			$("."+callRatePeriod).attr("disabled", "disabled");
			$("#zoneRateID1").val("None");
			$("."+enablePulseRatingedit).val(0);
			$("#"+enablePulseRatingedit).attr('checked', false);
			$("#"+pulseUnit).val(1);
			convertPulseUnitInPeriod();
			//$("#"+pulseUnit).hide();			
			$("#ratePeriodSpecifiedasValue").val("1");
		}
		
		if($('.'+callratebuttonselectedPeriod).is(':checked')) 
		{
			$('.'+ratebuttonselectPeriod).attr('checked', false);
			$("."+ratePeriod).attr("disabled", "disabled");
			$("."+rateUnitPeriod).attr("disabled", "disabled");
			$("."+callRatePeriod).removeAttr("disabled");			
			$("#"+enablePulseRatingedit).attr("disabled", "disabled");
			$("#"+pulseUnit).attr("disabled", "disabled");
			$("#rate1").val("");
			$("."+enablePulseRatingedit).val(0);
			$("#"+enablePulseRatingedit).attr('checked', false);
			$("."+pulseUnit).val(0);
			$("#"+pulseUnit).val(0);
			//$("#"+pulseUnit).hide();
			$("#ratePeriodSpecifiedasValue").val("2");
		}		
	}

	function onSuccessExecute(data)	
	{	
		if(data.statusCode == 0)
		{	
			setTimeout(Show3, 2000);
		}
	}
	
	function Show3()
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
				$("#holidayPolicyIndex").val() == 0)
		{
			alert("No day or holiday policy given.");
			return false;
		}
		return true;
	}

	function frmSubmitCheck()
	{
		var flag = true;
		var rateValue =  jQuery(".ratePlanPeriodRateAdd").val();
		if(typeof(rateValue) != 'undefined')
		{
			if(!isNaN(rateValue))
			{
				if(rateValue < 0)
				{
					alert("Enter positive number value for 'Flat Rate'");
					flag = false;
				}
			}
			else
			{
				alert("Enter positive number value for 'Flat Rate'");
				flag = false;
			}
		}
	
		if(flag)
		{	
			if($("#sunday").is(':checked') == false &&
					$("#monday").is(':checked') == false &&
					$("#tuesday").is(':checked') == false &&
					$("#wednesday").is(':checked') == false &&
					$("#thursday").is(':checked') == false &&
					$("#friday").is(':checked') == false &&
					$("#saturday").is(':checked') == false && 
					$("#holidayPolicyIndex").val() == 0)
				{
					alert("No day or holiday policy given.");
					flag = false;
				}
		}
		if(flag)
		{
			flag = isStartEndDateOk();
			setStartTime();
			setEndTime();
			chkSelectedBanksRPP();
			if(flag)
			{
				flag = convertPulseUnitInPeriod();
			}
		}
		if($("#rateQueryId1").val() === "")
		{
			$("#rateQueryId1").removeClass("selectQueryOnly");
		}
		return flag;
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
		var result = s_hourTime+s_minuteTime;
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
		
		var result = e_hourTime+e_minuteTime;
		jQuery("#endTime").val(result);
	}
	
	function isStartEndDateOk()
	{
		var validateFlag = true;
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
			validateFlag = false;
			alert("Start time should be less then end time.");
		}
		if(s_hourTime == e_hourTime)
		{
			if(s_minuteTime > e_minuteTime)
			{
				validateFlag =  false;
				alert("Start time should be less then end time.");
			}
			else if(s_minuteTime == e_minuteTime)
			{
				validateFlag = false;
				alert("Start time and endTime cannot be same.");
			}
		}
		if(validateFlag)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	function chkSelectedBanksRPP()
	{
		$(".bankstodeductformRPP").find("option").each(function()
		{
	    	$(this).attr('selected', 'selected');
	    });	
	}
	
	function callEnablePluseRatingInPeriod()
	{
		if ($("#enablePulseRatingInPeriod").is(":checked"))
		{
			$(".enablePulseRatingInPeriod").val(1);
			$("#pulseUnitInPeriod").val(1);
		}
		else 
		{
			$(".enablePulseRatingInPeriod").val(0);
			$("#pulseUnitInPeriod").val(1);
		}
	}
	
	/* 	Conversion on 
	* 	1 = Minute, 3 = KB, 5 = Event
	*/
	function convertPulseUnitInPeriod()
	{ 	// rateDisplayUnitInPeriod
		var ratePlanUnit = $("#rateDisplayUnitInPeriod").val();
		var pulseUnitValueInPeriod = parseInt($("#pulseUnitInPeriod").val());
		var convertedPulseUnitInPeriod = 0;
		
		if($(".flatRateRadioRatePlanPeriodAdd").is(':checked'))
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
	        	convertedPulseUnitInPeriod = pulseUnitValueInPeriod * 60;
	        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
	        }
	        if(ratePlanUnit == 2)
	        {
	        	convertedPulseUnitInPeriod = parseInt(pulseUnitValueInPeriod);
	        	$(".pulseUnitInPeriod").val(convertedPulseUnitInPeriod);
	        }
	        else if(ratePlanUnit == 3)
	        {
	        	convertedPulseUnitInPeriod = pulseUnitValueInPeriod * 1024;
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
	function getCallRateUrl()
	{
		var url = "<%= callRateURL%>";
		url = url.replace("recIdValue", $("#zoneRateID1 option:selected").val());
		modalPopup('Call Rate', url,1050,600);
	}
</script>
<alepo-core:div class="container-fluid">
<form id="alepo-rateplanperiod-fm" name="fm" action="${actionURL}" method="POST" >
	<input type="hidden" value="${serviceUnittype}" class="serviceUnitTypeUpdate">
	<input type="hidden" name="<portlet:namespace/>ratePlanIndex" value="<%=rateplanindex %>">
	<input type="hidden" id="ratePeriodSpecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="" />
	<fieldset>	
		<legend><label>
			 <alepo-core:message key="RATEPLANPERIOD"/></label>
		</legend>
		<alepo-core:div class="taglib-search-iterator" >
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div>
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
									<c:forEach items="${holidayPolicyList}" var="holidayPolicy">
										<option	value="${holidayPolicy.holidayPolicyIndex}">${holidayPolicy.holidayPolicyName}</option>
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
									
									<alepo-core:select name="s_hourTime" id="s_hourTime" style="min-width: 45%; width:30px;"  onchange="setStartTime()">
									<%	for (int i = 0; i <= 24; i++) {	%>
									<%		if (i < 10) {	%>
												<%="<option value=" + i + ">0" + i + " </option>"%>
									<%		} else { %>
												<%="<option value=" + i + ">" + i + " </option>"%>
									<%		}
										}	%>
									</alepo-core:select>
									hrs&nbsp;&nbsp;
									<alepo-core:select name="s_minuteTime" id="s_minuteTime" style="min-width: 40%; width:30px;" onchange="setStartTime()">
									<%	for (int i = 0; i <= 59; i++) {%>
									<%		if (i < 10) {%>
												<%="<option value=0" + i + ">0" + i + " </option>"%>
									<%		} else {	%>
												<%="<option value=" + i + ">" + i + " </option>"%>
									<%		}
										} 	%>
									</alepo-core:select>
									mins 
									<input type="hidden" name="<portlet:namespace/>startTime" id="startTime" />
							</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>		
						<alepo-core:div class="row" dependson="endTime">
							<alepo-core:div class="col-md-12 pb-2">
								<alepo-core:div class="row">
									<label><alepo-core:message key="RATEPLANPERIOD_END_TIME" /></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:select name="e_hourTime" id="e_hourTime" style="min-width: 45%; width:30px;" onchange="setEndTime()">
									<%	for (int i = 0; i <= 24; i++) {	%>
									<%		if (i < 10) {	%>
												<%="<option value=" + i + ">0" + i + " </option>"%>
									<%		} else { %>
												<%="<option value=" + i + ">" + i + " </option>"%>
									<%		} 
										} %>
									</alepo-core:select>
									hrs&nbsp;&nbsp;
									<alepo-core:select name="s_minuteTime" id="e_minuteTime" style="min-width: 40%; width:30px;"  onchange="setEndTime()">
									<%	for (int i = 0; i <= 59; i++) { %>
									<%		if (i < 10) { %>
												<%="<option value=0" + i + ">0" + i + " </option>"%>
									<%		} else { %>
												<%="<option value=" + i + ">" + i + " </option>"%>
									<%		} 
										} %>
									</alepo-core:select>
									mins
									<input type="hidden" name="<portlet:namespace/>endTime" id="endTime" />
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="row" dependson="usageSectionCode">
							<alepo-core:div class="col-md-12 pb-2">
								<alepo-core:div class="row">
									<label><alepo-core:message key="RATEPLAN_USAGESECTIONCODE" /></label> 
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:select name="usageSectionCode" id="usageSectionCode">
										<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
											<option value="${entryusageSectionCode.key}">${entryusageSectionCode.value}</option>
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
												<input type="checkbox" id="monday" name="<portlet:namespace/>monday" value="1"  onclick="return frmSubmit();"/>
												<liferay-ui:message key="RATEPLANPERIOD_MONDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="tuesday">
												<input type="checkbox" id="tuesday" name="<portlet:namespace/>tuesday" value="2"  onclick="return frmSubmit();"/>
												<liferay-ui:message key="RATEPLANPERIOD_TUESDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="wednesday">
												<input type="checkbox" id="wednesday" name="<portlet:namespace/>wednesday" value="3" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_WEDNESDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="thursday">
												<input type="checkbox" id="thursday" name="<portlet:namespace/>thursday" value="4" onclick="return frmSubmit();"/>
												<liferay-ui:message key="RATEPLANPERIOD_THURSDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="friday">
												<input type="checkbox" id="friday" name="<portlet:namespace/>friday" value="5" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_FRIDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="saturday">
												<input type="checkbox" id="saturday" name="<portlet:namespace/>saturday" value="6" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_SATURDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pb-2" dependson="sunday">
												<input type="checkbox" id="sunday" name="<portlet:namespace/>sunday" value="0" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_SUNDAY" />
										</alepo-core:div>
										<alepo-core:div class="row pt-2">
											<alepo-core:div class="col-md-6 pb-2">
												<alepo-core:button name="selectall" id="buttonSelectAll" class="btn btn-outline-secondary" onclick="javascript:funselectall();" languageKey="ALL" />
											</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2 px-4">	
												<alepo-core:button name="selectnone" id="buttonSelectNone" class="btn btn-outline-secondary" onclick="javascript:funselectnone();" languageKey="NONE" />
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
			<alepo-core:div class="taglib-search-iterator">
				<alepo-core:div class="row">
					<alepo-core:div class="col-md-4 pb-2" dependson="fieldList">
						<b><alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/></b>
						<br>
						<select id="fieldList" name="<portlet:namespace/>fieldList" size="8" class="bankstodeduct mulsel-ht h100" style="width: 280px;" multiple="multiple">		
						</select>
					</alepo-core:div>
					<alepo-core:div class="col-md-3 px-5 pt-3 actions">
                     <button id="add-button" type="button" class="btn-add banksToDeduct" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList">
                     <i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ADD_SELECTED" />
                     </button><br/>
                     <br/>
                     <button type="button" class="btn-remove delete-button" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList">
                     <i class="fa-solid fa-minus btn-icon"></i><liferay-ui:message key="REMOVE_DATA" />
                     </button>
					</alepo-core:div>
					<alepo-core:div class="col-md-4 pb-2" dependson="banksToDeduct">
						<b><alepo-core:message key="Selected Banks"/></b>
						<br>
						<select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" class="bankstodeductformRPP mulsel-ht h100" size="8" style="width: 280px;" multiple="multiple">
						</select>
					</alepo-core:div>
					<alepo-core:div class="col-md-1 pt-2">
<%-- 						<img src="<%=ctxPath %>/images/Up.png" class="btn-up" to="<portlet:namespace/>banksToDeduct"/> --%>
						<i class="btn-up fa-regular fa-circle-up iconssize" to="<portlet:namespace/>banksToDeduct"></i>
						<br/>
						<br/>
<%-- 						<img src="<%=ctxPath %>/images/Down.png" class="btn-down" to="<portlet:namespace/>banksToDeduct"/> --%>
						<i class="btn-down fa-regular fa-circle-down iconssize" to="<portlet:namespace/>banksToDeduct"></i>			
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</fieldset>
		<fieldset>
			<legend><label>
				<alepo-core:message key="RATEPLANPERIOD_USAGERATE" /></label>
			</legend>
			<alepo-core:div class="taglib-search-iterator" >
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<alepo-core:div>
							<alepo-core:div class="row pb-2"> 
									<label><alepo-core:message key="RATEPLAN_CHARGINGMONETARYBALANCE"/></label>
									<br/>
							</alepo-core:div>
							<alepo-core:div class="row" dependson="rate">
								<alepo-core:div class="col-md-3 pb-2">
								<alepo-core:div class="row pt-1">
									<input type="radio" name="ratespecifiedas"  
										onclick="chkchargingMonetaryBalance('flatRateRadioRatePlanPeriodAdd', 'callRateRadioRatePlanPeriodAdd', 'ratePlanPeriodRateAdd', 'ratePlanPeriodRatedisplayunitAdd', 'ratePlanPeriodCallrateAdd', 'enablePulseRatingInPeriod', 'pulseUnitInPeriod'); convertPulseUnitInPeriod();"  
										class="flatRateRadioRatePlanPeriodAdd" value="1"/>&nbsp;&nbsp;
									<b for="ratePlanPeriodRateAdd"><alepo-core:message key="RATEPLAN_FLATRATE"/></b>
								</alepo-core:div>
								</alepo-core:div>
								<alepo-core:div class="col-md-9 pb-2">
									<div>
										<input type="checkbox" id="enablePulseRatingInPeriod" onchange="javascript:callEnablePluseRatingInPeriod()" />
										<input type="hidden" name="enablePulseRating" class="enablePulseRatingInPeriod" value="0"/>
										<b><alepo-core:message key="ENABLE_PULSE_RATING" /></b>
									</div>
									<br/>
									<alepo-core:div class="row px-3 pt-2 pb-2">
									<alepo-core:span><b>${currencySymbol}&nbsp; </b></alepo-core:span>
									<input id="rate1" type="text" name="<portlet:namespace/>rate"  style="width: 50px;" class="ratePlanPeriodRateAdd">&nbsp;
									<b>/</b>&nbsp;
									<input id="pulseUnitInPeriod" type="text" style="width: 100px;" class="number" value="1">&nbsp;
									<input type="hidden" name="pulseUnit" class="pulseUnitInPeriod number" value="1" value="0">
									<alepo-core:select name="rateDisplayUnit" id="rateDisplayUnitInPeriod" style="width: 120px;" class="ratePlanPeriodRatedisplayunitAdd"> 
									<%	if(serviceUnittype.contains("Volume")) 
										{
											for(Entry v: volumeObjMap.entrySet()) 
											{
												if(v.getValue().toString().equalsIgnoreCase("KB")) 
												{ 	%>
													<option value='<%=v.getKey()%>'><%=v.getValue()%></option> 
									<%			}
											}
										} 	%>
									<%	if(serviceUnittype.contains("Time"))
										{
											for(Entry t: timeObjMap.entrySet())
											{
												if(t.getValue().toString().equalsIgnoreCase("Minute") || t.getValue().toString().equalsIgnoreCase("Sec"))
												{	%>
													<option value='<%=t.getKey()%>'><%=t.getValue()%></option>
									<%			}
											}
										}	%>
									<%	if(serviceUnittype.contains("Event")) { %>
											<option value="5">Event</option>
									<%	} %>
									</alepo-core:select>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div  class="row showhidecallrates">
								<alepo-core:div class="col-md-3 pb-2" dependson="ratespecifiedas">
									<alepo-core:div class="row pt-1">
									<input type="radio" name="ratespecifiedas"  
										onclick="chkchargingMonetaryBalance('flatRateRadioRatePlanPeriodAdd', 'callRateRadioRatePlanPeriodAdd', 'ratePlanPeriodRateAdd', 'ratePlanPeriodRatedisplayunitAdd', 'ratePlanPeriodCallrateAdd', 'enablePulseRatingInPeriod', 'pulseUnitInPeriod')"  
										class="callRateRadioRatePlanPeriodAdd" value="2"/>&nbsp;&nbsp;
									<b><alepo-core:message key="RATEPLAN_CALLRATENAME" /> </b>	
									</alepo-core:div>			
								</alepo-core:div>
								<alepo-core:div class="col-md-9 pb-2" dependson="zoneRateID1">
										<alepo-core:select name="zoneRateID" id="zoneRateID1" onChange="hideShowLink()" class="ratePlanPeriodCallrateAdd" >
											<option value="0">None</option>
											<c:forEach items="${listZoneRateNamesRPP}" var="zoneRateNamesRPP">
												<option value="${zoneRateNamesRPP.zoneRateID}">${zoneRateNamesRPP.zoneRateName}</option>
											</c:forEach>
										</alepo-core:select>
										<span id="callRateV1iewLink">
											<a href="#" onClick="javascript:getCallRateUrl();" ><liferay-ui:message key="VIEW"/></a>
										</span>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-3 pb-2" dependson="ratespecifiedas">									
									<label for="ratePlanPeriodRatequeryAdd"><alepo-core:message key="RATEPLAN_RATEQUERY"/></label>
								</alepo-core:div>
								<alepo-core:div class="col-md-9 pb-2" dependson="rateQuery">
									<textarea id="rateQueryId1" name="rateQuery" class="ratePlanPeriodRatequeryAdd selectQueryOnly" value=""></textarea>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</fieldset>

	    <div class="actions alepo-card-footer mx-2">
			<button id="save-button" type="submit" onclick="return frmSubmitCheck(); chkSelectedBanksRPP();"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE" />
			</button>
	 		<alepo-core:button id="reset-button" languageKey="RESET" onclick="resetForm('alepo-rateplanperiod-fm');" iconClass="fa-solid fa-arrows-rotate btn-outline-icon" />
			<alepo-core:button id="cancel-button" class="cancel-button" iconClass="fa-solid fa-xmark btn-outline-icon" languageKey="CANCEL" onclick="Liferay.Popup.close(this);" /> 
		</div>
</form>
</alepo-core:div>