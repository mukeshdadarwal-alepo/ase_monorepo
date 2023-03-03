<jsp:directive.page import="com.alepo.product.ase.service.persistence.RatePlanPeriodPK"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.include file="../init.jsp"/>
<jsp:directive.include file="../js/bankstoDeductSelect.jsp"/>
<jsp:include page="ratePlanPeriod.js.jsp"></jsp:include>


<%
	String strutsActionPath = "/ase/rateplanperiod_action";
	String usageSectionCodeIndex = "";
	int sunday = 0, monday = 0, tuesday = 0, wednesday = 0, thursday = 0, friday = 0, saturday = 0;
	
	String rateplanindex = request.getParameter("recId");
	RatePlan ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(Long.parseLong(rateplanindex));
	String serviceUnittype = ratePlanObj.getServiceUnitType();
	String ratePlanName = ratePlanObj.getName();
	List<HolidayPolicy> holidayPolicyList = HolidayPolicyLocalServiceUtil.getHolidayPolicies(0, HolidayPolicyLocalServiceUtil.getHolidayPoliciesCount());
	List<ZoneRateNames> listZoneRateNamesRPP = ZoneRateNamesLocalServiceUtil.getZoneRateNameses(0, ZoneRateNamesLocalServiceUtil.getZoneRateNamesesCount());
	
	Map<String, String> timeObjMap = ConfUtil.getInstance().getKeyValues("[Time]", "Message.properties");
	Map<String, String> volumeObjMap = ConfUtil.getInstance().getKeyValues("[Volume]", "Message.properties");
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	actionURL.setParameter("struts_action", strutsActionPath);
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
	

	String callRatePortlet = "voicerates_WAR_ratingcharging5231";
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	long callRatePLID = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), callRatePortlet);
	
	PortletURL callRateURL = PortletURLFactoryUtil.create(httpRequest, callRatePortlet, callRatePLID, PortletRequest.RENDER_PHASE);
	callRateURL.setParameter("CMD", "form");
	callRateURL.setParameter("mode", "fromRatePlan");
	callRateURL.setParameter("recId", "recIdValue");
	callRateURL.setParameter("struts_action","/ase/voiceratenames_action");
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
		oTableRatePlanPeriod.fnDraw(true);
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
		popup('Call Rate', url);
	}
</script>
<form id="alepo-rateplanperiod-fm" name="fm" action="${actionURL}" method="POST" >
	<input type="hidden" value="${serviceUnittype}" class="serviceUnitTypeUpdate">
	<input type="hidden" name="<portlet:namespace/>ratePlanIndex" value="<%=rateplanindex %>">
	<input type="hidden" id="ratePeriodSpecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="" />
	<fieldset>
		<legend>
			 <alepo-core:message key="RATEPLANPERIOD"/>
		</legend>
		<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr valign="top">
				<alepo-core:td>
					<table>
						<alepo-core:tr>
							<alepo-core:td>
								<label>Rate Plan Name</label>
							</alepo-core:td>
							<alepo-core:td><b>${ratePlanName}</b></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="holidayPolicyIndex">
							<alepo-core:td >
								<label><alepo-core:message key="RATEPLANPERIOD_HOLIDAYPOLICYINDEX" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="holidayPolicyIndex" id="holidayPolicyIndex" style="width: 170px;" onchange="enableDisableDaysOfWeekSection();">
									<option value="0">Regular Days</option>
									<c:forEach items="${holidayPolicyList}" var="holidayPolicy">
										<option	value="${holidayPolicy.holidayPolicyIndex}">${holidayPolicy.holidayPolicyName}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>	
						<alepo-core:tr dependson="startTime">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLANPERIOD_START_TIME" /></label>
							</alepo-core:td>
							<alepo-core:td>
								
								<alepo-core:select name="s_hourTime" id="s_hourTime" onchange="setStartTime()" style="min-width: 50px; width:30px;">
								<%	for (int i = 0; i <= 24; i++) {	%>
								<%		if (i < 10) {	%>
											<%="<option value=" + i + ">0" + i + " </option>"%>
								<%		} else { %>
											<%="<option value=" + i + ">" + i + " </option>"%>
								<%		}
									}	%>
								</alepo-core:select>
								hrs &nbsp;&nbsp;&nbsp;
								<alepo-core:select name="s_minuteTime" style="min-width: 50px; width:30px;" id="s_minuteTime" onchange="setStartTime()">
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
							</alepo-core:td>
						</alepo-core:tr>		
						<alepo-core:tr dependson="endTime">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLANPERIOD_END_TIME" /></label>
							</alepo-core:td>
							<alepo-core:td>
								
								<alepo-core:select name="e_hourTime" style="min-width: 50px; width:30px;" id="e_hourTime" onchange="setEndTime()">
								<%	for (int i = 0; i <= 24; i++) {	%>
								<%		if (i < 10) {	%>
											<%="<option value=" + i + ">0" + i + " </option>"%>
								<%		} else { %>
											<%="<option value=" + i + ">" + i + " </option>"%>
								<%		} 
									} %>
								</alepo-core:select>
								hrs &nbsp;&nbsp;&nbsp;
								<alepo-core:select name="s_minuteTime" style="min-width: 50px; width:30px;" id="e_minuteTime" onchange="setEndTime()">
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
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="usageSectionCode">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_USAGESECTIONCODE" /></label> 
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="usageSectionCode" id="usageSectionCode" style="width: 170px;">
									<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
										<option value="${entryusageSectionCode.key}">${entryusageSectionCode.value}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>			
					</table>
				</alepo-core:td>
				<alepo-core:td>
					<table>
						<alepo-core:tr >
							<alepo-core:td>
								<fieldset>
									<legend>
										<alepo-core:message key="RATEPLANPERIOD_DAYS_IN_WEEK" />
									</legend>
									<table class="taglib-search-iterator">
										<alepo-core:tr dependson="monday">
											<alepo-core:td>
												<input type="checkbox" id="monday" name="<portlet:namespace/>monday" value="1"  onclick="return frmSubmit();"/>
												<liferay-ui:message key="RATEPLANPERIOD_MONDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr dependson="tuesday">
											<alepo-core:td>
												<input type="checkbox" id="tuesday" name="<portlet:namespace/>tuesday" value="2"  onclick="return frmSubmit();"/>
												<liferay-ui:message key="RATEPLANPERIOD_TUESDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr dependson="wednesday">
											<alepo-core:td>
												<input type="checkbox" id="wednesday" name="<portlet:namespace/>wednesday" value="3" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_WEDNESDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr dependson="thursday">
											<alepo-core:td>
												<input type="checkbox" id="thursday" name="<portlet:namespace/>thursday" value="4" onclick="return frmSubmit();"/>
												<liferay-ui:message key="RATEPLANPERIOD_THURSDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr dependson="friday">
											<alepo-core:td>
												<input type="checkbox" id="friday" name="<portlet:namespace/>friday" value="5" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_FRIDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr dependson="saturday">
											<alepo-core:td>
												<input type="checkbox" id="saturday" name="<portlet:namespace/>saturday" value="6" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_SATURDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr dependson="sunday">
											<alepo-core:td>
												<input type="checkbox" id="sunday" name="<portlet:namespace/>sunday" value="0" onclick="return frmSubmit();" />
												<liferay-ui:message key="RATEPLANPERIOD_SUNDAY" />
											</alepo-core:td>
										</alepo-core:tr>
										<alepo-core:tr>
											<alepo-core:td>
												<alepo-core:button name="selectall" id="buttonSelectAll" onclick="javascript:funselectall();" languageKey="ALL" />
												&nbsp;
												<alepo-core:button name="selectnone" id="buttonSelectNone" onclick="javascript:funselectnone();" languageKey="NONE" />
											</alepo-core:td>
										</alepo-core:tr>
									</table>
								</fieldset>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>	
		<fieldset>
			<legend>
				<alepo-core:message key="RATEPLAN_BANKSTODEDUCT" />
			</legend>
			<table class="taglib-search-iterator" width="100%">
				<alepo-core:tr>
					<alepo-core:td dependson="fieldList">
						<b><alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/></b>
						<br>
						<select id="fieldList" name="<portlet:namespace/>fieldList" size="8" class="bankstodeduct" style="width: 280px;" multiple="multiple">		
						</select>
					</alepo-core:td>
					<alepo-core:td>
						<input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/>
						<br/>
						<input style="width:90px;" id="add-button" type="button" value="<liferay-ui:message key="ADD_SELECTED" />&nbsp;&gt;&gt;" class="btn-add" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><br/>
						<br/>
						<input style="width:90px;" type="button" value="&lt;&lt;&nbsp;<liferay-ui:message key="REMOVE_DATA" />" class="btn-remove delete-button" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList">
					</alepo-core:td>
					<alepo-core:td dependson="banksToDeduct">
						<b><alepo-core:message key="Selected Banks"/></b>
						<br>
						<select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" class="bankstodeductformRPP" size="8" style="width: 280px;" multiple="multiple">
						</select>
					</alepo-core:td>
					<alepo-core:td align="center">
						<img src="<%=ctxPath %>/html/images/Up.png" class="btn-up" to="<portlet:namespace/>banksToDeduct"/>
						<br/>
						<br/>
						<img src="<%=ctxPath %>/html/images/Down.png" class="btn-down" to="<portlet:namespace/>banksToDeduct"/>			
					</alepo-core:td>
				</alepo-core:tr>
			</table>
		</fieldset>
		<fieldset>
			<legend>
				<alepo-core:message key="RATEPLANPERIOD_USAGERATE" />
			</legend>
			<table class="taglib-search-iterator" width="100%" >
				<alepo-core:tr>
					<alepo-core:td colspan="2">
						<table>
							<alepo-core:tr> 
								<alepo-core:td colspan="3"> 
									<h4><alepo-core:message key="RATEPLAN_CHARGINGMONETARYBALANCE"/></h4>
									<br/>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="rate">
								<alepo-core:td valign="top" colspan="2">
									<input type="radio" name="ratespecifiedas"  
										onclick="chkchargingMonetaryBalance('flatRateRadioRatePlanPeriodAdd', 'callRateRadioRatePlanPeriodAdd', 'ratePlanPeriodRateAdd', 'ratePlanPeriodRatedisplayunitAdd', 'ratePlanPeriodCallrateAdd', 'enablePulseRatingInPeriod', 'pulseUnitInPeriod'); convertPulseUnitInPeriod();"  
										class="flatRateRadioRatePlanPeriodAdd" value="1"/>
									<b for="ratePlanPeriodRateAdd"><alepo-core:message key="RATEPLAN_FLATRATE"/></b>
								</alepo-core:td>
								<alepo-core:td>
									<div>
										<input type="checkbox" id="enablePulseRatingInPeriod" onchange="javascript:callEnablePluseRatingInPeriod()" />
										<input type="hidden" name="enablePulseRating" class="enablePulseRatingInPeriod" value="0"/>
										<b><alepo-core:message key="ENABLE_PULSE_RATING" /></b>
									</div>
									<br/>
									<alepo-core:span><b>${currencySymbol}&nbsp; </b></alepo-core:span>
									<input id="rate1" type="text" name="<portlet:namespace/>rate"  style="width: 50px;" class="ratePlanPeriodRateAdd">
									<b>/</b>
									<input id="pulseUnitInPeriod" type="text" style="width: 100px;" class="number" value="1">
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
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr class="showhidecallrates">
								<alepo-core:td valign="top" colspan="2" dependson="ratespecifiedas">
									<input type="radio" name="ratespecifiedas"  
										onclick="chkchargingMonetaryBalance('flatRateRadioRatePlanPeriodAdd', 'callRateRadioRatePlanPeriodAdd', 'ratePlanPeriodRateAdd', 'ratePlanPeriodRatedisplayunitAdd', 'ratePlanPeriodCallrateAdd', 'enablePulseRatingInPeriod', 'pulseUnitInPeriod')"  
										class="callRateRadioRatePlanPeriodAdd" value="2"/>
									<b><alepo-core:message key="RATEPLAN_CALLRATENAME" /> </b>				
								</alepo-core:td>
								<alepo-core:td dependson="zoneRateID1">
										<alepo-core:select name="zoneRateID" id="zoneRateID1" onChange="hideShowLink()" style="width: 170px;" class="ratePlanPeriodCallrateAdd" >
											<option value="0">None</option>
											<c:forEach items="${listZoneRateNamesRPP}" var="zoneRateNamesRPP">
												<option value="${zoneRateNamesRPP.zoneRateID}">${zoneRateNamesRPP.zoneRateName}</option>
											</c:forEach>
										</alepo-core:select>
										<span id="callRateV1iewLink">
											<a href="#" onClick="javascript:getCallRateUrl();" ><liferay-ui:message key="VIEW"/></a>
										</span>
									</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td valign="top" colspan="2"  dependson="ratespecifiedas">									
									<label for="ratePlanPeriodRatequeryAdd"><alepo-core:message key="RATEPLAN_RATEQUERY"/></label>
								</alepo-core:td>
								<alepo-core:td dependson="rateQuery">
									<textarea id="rateQueryId1" name="rateQuery" style="width: 300px; height: 48px;" class="ratePlanPeriodRatequeryAdd selectQueryOnly" value=""></textarea>
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
		</fieldset>
		<hr/>
		<br/>
	    <div class="actions">
			<input id="save-button" type="submit" value="<liferay-ui:message key="SAVE" />" onclick="return frmSubmitCheck(); chkSelectedBanksRPP();"/>
	 		<alepo-core:button id="reset-button" languageKey="RESET" onclick="resetForm('alepo-rateplanperiod-fm');" />
			<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="Liferay.Popup.close(this);" /> 
		</div>
	</fieldset>
</form>