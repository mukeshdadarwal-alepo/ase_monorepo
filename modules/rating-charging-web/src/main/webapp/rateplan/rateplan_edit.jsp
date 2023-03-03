<%@page import="com.alepo.product.ase.utils.RatingChargingUtils"%>
<jsp:directive.page isELIgnored="false"/>
<%@include file="../init.jsp"%>

<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.math.MathContext"%>
<%@page import="java.math.BigDecimal"%>

<%@page import="org.apache.commons.lang.StringUtils"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<jsp:directive.page import="com.alepo.product.ase.service.persistence.RatePlanPeriodPK"/>
<%@page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.RatePlanLocalServiceUtil"%>
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.RatePlan"/>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.BankTypes"%>

<%@include file="../js/bankstoDeductSelect.jsp"%>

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
	
	String strutsActionPath = "/ase/rateplan_action";
	

	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", RatePlan.class.getName());
	actionURL.setParameter("CMD", "updateRatePlan");
	
	if(mode.equals("clone")){
		actionURL.setParameter("CMD","cloneRatePlan");
		actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
	}
	
	renderURL.setParameter("struts_action", "/ase/rateplan_action");
	renderURL.setParameter("CMD", "view");
	
	String callRatePortlet = "voicerates_WAR_ratingcharging5231";
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	long callRatePLID = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), callRatePortlet);
	
	PortletURL callRateURL = PortletURLFactoryUtil.create(httpRequest, callRatePortlet, callRatePLID, PortletRequest.RENDER_PHASE);
	callRateURL.setParameter("CMD", "form");
	callRateURL.setParameter("mode", "fromRatePlan");
	callRateURL.setParameter("recId", "recIdValue");
	callRateURL.setParameter("struts_action", "/ase/voiceratenames_action");
	callRateURL.setWindowState(LiferayWindowState.POP_UP);
	
	List<Object> ratePlanPeriodList = RatePlanPeriodLocalServiceUtil.dynamicQuery(DynamicQueryFactoryUtil.forClass(RatePlanPeriod.class)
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
	cloneRatePlan.setParameter("struts_action", strutsActionPath);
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
<style type="text/css">
	.highlight {
		background-color:#C0CFE3;
		display:inline-block;
		width: 1000px;
	}
</style>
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
			String strutsPath = "/ase/rateplan_action";
			PortletURL pRateGroupURL = renderResponse.createRenderURL();
			pRateGroupURL.setWindowState(WindowState.NORMAL);
			pRateGroupURL.setParameter("struts_action", strutsPath);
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
		popup('Call Rate', url);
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
</script>
<form id="alepo-rateplan-updatefm" name="<portlet:namespace/>updatefm" action="${actionURL}" method="POST">
	<fieldset>
		<legend>
	 		<alepo-core:message key="RATEPLAN"/>
	 	</legend>
		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="ratingGroupIdentifier, serviceIdentifier" />
		<input type="hidden" id="ratePlanIndex" name="ratePlanIndex" value ="${ratePlan.ratePlanIndex}"/>
		<input type="hidden" id="ratePlanIndexForClone" name="ratePlanIndexForClone" value ="${ratePlan.ratePlanIndex}"/>
		<input type="hidden" id="ratespecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="<%= ratePlanPeriod != null ? ratePlanPeriod.getRatespecifiedas() : 0 %>" />
		<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr>	
				<alepo-core:td>
					<table width="100%">
						<alepo-core:tr dependson="name">	 
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_NAME" dependson="name"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" name="name" id="ratePlanName" value ="${ratePlan.name}" maxchars="56" dependson="name"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="description">
							<alepo-core:td>
								<label><alepo-core:message key="RATEGROUP_DESCRIPTION"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<textarea name="description" value ="${ratePlan.description}" maxchars="255" ><%=ratePlan.getDescription()%></textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="ratingGroupIdentifier">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_RATINGIDENTIFIER"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" id="ratingGroupIdentifier" name="ratingGroupIdentifier" value ="${ratePlan.ratingGroupIdentifier}"   class="number"  maxchars="11"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="serviceIdentifier">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_SERVICEIDENTIFIER"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" id="serviceIdentifier" name="serviceIdentifier" value ="${ratePlan.serviceIdentifier}" class="number"  maxchars="11"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="ratingMethod">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_RATINGMETHDO" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="ratingMethod" class="ratingMethodEdit" onchange="showRating('ratingMethodEdit', 'banksToDeductEdit','ratePlanRatequeryAdd');">
									<option value="0" <c:out value="${ratePlan.ratingMethod == 0 ?'selected':''}" />>None. No usage rating </option>
									<option value="1" <c:out value="${ratePlan.ratingMethod == 1 ?'selected':''}" />>Timeband based rate </option>
									<option value="2" <c:out value="${ratePlan.ratingMethod == 2 ?'selected':''}" />>Non Timeband based rate </option>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td>
					<table  width="100%">
						<alepo-core:tr style="display:none">
							<alepo-core:td >
								<label><alepo-core:message key="RATEPLAN_ACTIVE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="checkbox" name="isActive" value="1" checked />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="serviceUnitType">	
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_SERVICEUNITTYPE" /> </label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="serviceUnitType"  id="" style="width: 170px;" onchange="chkOptions('serviceUnitTypeUpdate', 'quotaUnitUpdate', 'banksToDeductEdit', 'banksToDeductEdit1')" class="serviceUnitTypeUpdate">
									<c:forEach items="${serviceUnitTypeMap}" var="entryserviceUnitType">
										<option value="${entryserviceUnitType.key}" <c:out value="${serviceUnitType == entryserviceUnitType.key ? 'selected' : ''}" />>${entryserviceUnitType.value}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td colspan="2">
								<h3><alepo-core:message key="RATEPLAN_RESERVATIONQUOTAS"/></h3>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="quota">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_QUOTA" dependson="quota"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" name="quota" value ="${convertedQuota}" id="quotaValue" style="width: 81px;"  maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quota"/>
								<alepo-core:select name="quotaUnit" id="quotaUnitId" style="width: 78px;" class="quotaUnitUpdate"> 
								<%  if(serviceUnitType.equals("Time")) { %> 
										<option <%=(qunit == 0 ) ? "selected" : "" %> value="0">Hour </option>
										<option <%=(qunit == 1 ) ? "selected" : "" %> value="1">Minute </option>
										<option <%=(qunit == 2 ) ? "selected" : "" %> value="2">Sec </option>
								<%	} else if(serviceUnitType.equals("Uplink Volume") || serviceUnitType.equals("Total Volume") || serviceUnitType.equals("Downlink Volume")) { %>
										<option <%=(qunit == 3 ) ? "selected" : "" %> value="3">KB </option>
										<option <%=(qunit == 4 ) ? "selected" : "" %> value="4">MB </option>
								<%	} else if(serviceUnitType.equals("Event")) { %>
										<option <%=(qunit == 5 ) ? "selected" : "" %> value="5">Event </option>
								<%	} %>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="quotaThreshold">
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_QUOTATHRESHOLD" dependson="quotaThreshold"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" name="quotaThreshold" value ="${convertedQuotaThreshold}" id="quotaThresholdValue" style="width: 81px;" maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quotaThreshold"/>
								<alepo-core:select name="quotaThresholdUnit" id="quotaThresholdUnitId" style="width: 78px;" class="quotaUnitUpdate">
								<%	if(serviceUnitType.equals("Time")) { %> 
										<option <%=(qtunit == 0 ) ? "selected" : ""%> value="0">Hour </option>
										<option <%=(qtunit == 1 ) ? "selected" : ""%> value="1">Minute </option>
										<option <%=(qtunit == 2 ) ? "selected" : ""%> value="2">Sec </option>
								<%	} else if(serviceUnitType.equals("Uplink Volume") || serviceUnitType.equals("Total Volume") || serviceUnitType.equals("Downlink Volume")) { %>
										<option <%=(qtunit == 3 ) ? "selected" : ""%> value="3">KB </option>
										<option <%=(qtunit == 4 ) ? "selected" : ""%> value="4">MB </option>
								<%	} else if(serviceUnitType.equals("Event")) { %>
										<option <%=(qtunit == 5 ) ? "selected" : ""%> value="5">Event </option>
								<%	} %>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr>
				<alepo-core:td colspan="2">
					<div class="nontimebandbasedsection">
						<fieldset>
							<legend>
								<alepo-core:message key="RATEPLAN_NONTIMEBASED"/>
							</legend>
							<table>
								<alepo-core:tr dependson="usageSectionCode">	
									<alepo-core:td>
										<label><alepo-core:message key="RATEPLAN_USAGESECTIONCODE" /></label>
									</alepo-core:td>
									<alepo-core:td>
										<alepo-core:select name="usageSectionCode"  id="usageSectionCode" style="width: 121px;">
											<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
												<option value="${entryusageSectionCode.key}" <c:out value="${usageSectionCodeIndex == entryusageSectionCode.key?'selected':''}" />>${entryusageSectionCode.value}</option>
											</c:forEach>
										</alepo-core:select>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr>
									<alepo-core:td dependson="fieldList">
										<alepo-core:span class="serviceUnitType">
											<label><alepo-core:message key="RATEPLAN_BANKSTODEDUCT" dependson="serviceUnitType"/></label>
										</alepo-core:span>
										<br>
										<select id="fieldList" name="<portlet:namespace/>fieldList" size="8" class="banksToDeductEdit" style="width: 280px;" multiple="multiple">
										<%	String tempBankList = "";
											List<String> bankOptions = new ArrayList(); 
											if(ratePlanPeriod != null)
											{
												tempBankList = ratePlanPeriod.getBanksToDeduct();
												bankOptions = Arrays.asList(tempBankList.split(","));
											}
											for (BankTypes obBankTypes : activeBankList)
											{
								        		if(ratePlan.getServiceUnitType().contains("Volume"))
								            	{
								             		if(obBankTypes.getServiceUnitType().contains("Volume") || obBankTypes.getServiceUnitType().equals("Money"))
								             		{
								             			if(!bankOptions.contains(String.valueOf(obBankTypes.getBankTypeIndex())))
								             			{
									%>
															<option <%=(bankOptions.contains(bankOptions))?"selected" : "" %> value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
									<%					}
								             		}
								             	}
								            	else
								            	{
										        	if(obBankTypes.getServiceUnitType().equals(ratePlan.getServiceUnitType()) || obBankTypes.getServiceUnitType().equals("Money"))
										        	{
										             	if(!bankOptions.contains(String.valueOf(obBankTypes.getBankTypeIndex())))
										             	{
									%>
															<option <%=(bankOptions.contains(bankOptions))? "selected" : "" %> value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
									<%					}
										             }
										        }
									        }	%>
										</select>
										
									</alepo-core:td>
									<alepo-core:td>
										<input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/><br/>
										<input style="width:90px;" id="add-button" type="button" value="<liferay-ui:message key="ADD_SELECTED" />&nbsp;&gt;&gt;" class="btn-add" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><br/><br/>
										<input style="width:90px;" type="button" value="&lt;&lt;&nbsp;<liferay-ui:message key="REMOVE_DATA" />" class="btn-remove delete-button" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"></alepo-core:td>
									<alepo-core:td dependson="banksToDeduct">
										<label><liferay-ui:message key="SELECTED_BANK"/></label>
										<br>
										<select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" class="banksToDeductEdit1" size="8" style="width: 280px;" multiple="multiple">
										<%	String tempBankList = "";
											String[] selectdeBankOpeions = {}; 
											if(ratePlanPeriod != null)
											{
												tempBankList = ratePlanPeriod.getBanksToDeduct();
												selectdeBankOpeions = tempBankList.split(",");
											}
											for (String bankIndex : selectdeBankOpeions)
											{		
												if(!StringUtils.isEmpty(bankIndex))
												{
													BankTypes obBankTypes1 = BankTypesLocalServiceUtil.getBankTypes(new Long(bankIndex));
										%>
													<option selected value="<%=obBankTypes1.getBankTypeIndex()%>"><%=obBankTypes1.getBankName()%></option>
										<%		}
											}	%>
										</select>
									</alepo-core:td>
									<alepo-core:td>
										<img src="<%=ctxPath %>/html/images/Up.png" class="btn-up" to="<portlet:namespace/>banksToDeduct"/>
										<br/>
										<br/>
										<img src="<%=ctxPath %>/html/images/Down.png" class="btn-down" to="<portlet:namespace/>banksToDeduct"/>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
							<table>
								<alepo-core:tr>
									<alepo-core:td colspan="2">
									    <br/>
										<h4><alepo-core:message key="RATEPLAN_CHARGINGMONETARYBALANCE"/></h4>
										<br/>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr dependson="rate">
									<alepo-core:td valign="top" colspan="2">
										<label for="ratePlanRateUpdate"><liferay-ui:message key="RATEPLAN_FLATRATE"/>
										<input type="radio" name="ratespecifiedas" <%=ratePlanPeriod != null ? (ratePlanPeriod.getRatespecifiedas() == 1 ? "checked" : "") : "checked" %> 
											onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanUpdate', 'callRateRadioRatePlanUpdate', 'ratePlanRateUpdate', 'ratePlanRatedisplayunitUpdate', 'ratePlanCallrateUpdate', 'enablePulseRating', 'pulseUnit'); setEnableRatePlanPluseRatingEditValue();" 
											class="flatRateRadioRatePlanUpdate" value="1"/>
										</label>
									</alepo-core:td>
									<alepo-core:td>
										<div>
											<input type="hidden" name="<portlet:namespace/>enablePulseRating" class="enablePulseRating" value="<%= ratePlanPeriod != null ? ratePlanPeriod.getEnablePulseRating() : 0%>"/>
											<label><alepo-core:message key="ENABLE_PULSE_RATING" /><input type="checkbox" id="enablePulseRating" onchange="javascript:callEnablePluseRating()" <%=ratePlanPeriod != null ? (ratePlanPeriod.getEnablePulseRating() == 1 ? "checked" : "") : "" %>/>
											</label>
										</div>
										<br/>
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
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr class="showhidecallratesedit">
									<alepo-core:td valign="top" colspan="2" dependson="ratespecifiedas">
										<label><liferay-ui:message key="RATEPLAN_CALLRATENAME" />
										<input type="radio" name="ratespecifiedas" <%=ratePlanPeriod != null ? (ratePlanPeriod.getRatespecifiedas() == 2 ? "checked" : "") : "" %> 
											onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanUpdate', 'callRateRadioRatePlanUpdate', 'ratePlanRateUpdate', 'ratePlanRatedisplayunitUpdate', 'ratePlanCallrateUpdate', 'enablePulseRating', 'pulseUnit')" 
											class="callRateRadioRatePlanUpdate" value="2"/>
										</label>
									</alepo-core:td>
									<alepo-core:td dependson="zoneRateID">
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
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr>
									<alepo-core:td valign="top" colspan="2" dependson="ratespecifiedas">
										<label for="ratePlanRatequeryUpdate"><liferay-ui:message key="RATEPLAN_RATEQUERY"/></label>
									</alepo-core:td>
									<alepo-core:td dependson="rateQuery"> 
										<textarea id="rateQueryId" name="<portlet:namespace/>rateQuery" style="width: 300px; height: 48px;" 
										class="ratePlanRatequeryUpdate selectQueryOnly"><%=ratePlanPeriod != null ? ratePlanPeriod.getRateQuery() : ""%></textarea>
									</alepo-core:td>
								</alepo-core:tr>
							</table>
						</fieldset>
					</div>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<table>
			<alepo-core:tr id="advancedSearchOptionsLink" >
				<alepo-core:td colspan="2">
					<a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');jQuery('.content').show(); return false;"><liferay-ui:message key="RATEPLAN_SHOWADVANCEDOPTIONS" /></a>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr id="advancedSearchOptions" style="display: none;">
				<alepo-core:td colspan="2">
					<br/>
					<hr/><a class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');jQuery('.content').hide();;return false;"><liferay-ui:message key="RATEPLAN_HIDEADVANCEDOPTIONS" /></a>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<div class="content">
			<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr>	
				<alepo-core:td width="50%">
			<table class="taglib-search-iterator">
				<alepo-core:tr>
					<alepo-core:td colspan="2">
						<h4><alepo-core:message key="RATEPLAN_BALANCEEXHAUSTIONACTION"/></h4>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="balanceexpiryaction">
					<alepo-core:td>
						<label><liferay-ui:message key="RATEPLAN_TERMINATESESSION" /></label>
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" name="<portlet:namespace/>balanceexpiryaction"  class="terminatesessionRBUpdate" <%=ratePlan.getBalanceexpiryaction() == 0 ? "checked" : "" %> 
							onclick="chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')"  
							checked value="0"/>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="balanceexpiryaction">
					<alepo-core:td>
						<label><liferay-ui:message key="RATEPLAN_REDIRECT" /></label>
					</alepo-core:td>
					<alepo-core:td>
						<input type="radio" name="<portlet:namespace/>balanceexpiryaction" <%=ratePlan.getBalanceexpiryaction() == 1 ? "checked" : "" %> 
							onclick="chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')"  
							class="redirectRBUpdate" value="1"/>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="redirectAddressType">
					<alepo-core:td>
						<label><alepo-core:message key="RATEPLAN_REDIRECTADDRESSTYPE" /></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:select name="redirectAddressType"  class="redirectAddressTypeUpdate">
							<c:forEach items="${redirectAddressTypeMap}" var="entryredirectAddressType">
								<option value="${entryredirectAddressType.key}" <c:out value="${redirectAddressTypeIndex == entryredirectAddressType.key?'selected':''}" />>${entryredirectAddressType.value}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="redirectAddress">
					<alepo-core:td>
						<label for="redirectAddress"><alepo-core:message key="RATEPLAN_REDIRECTADDRESS"/></label>
					</alepo-core:td>
					<alepo-core:td >
						<input type="text" name="<portlet:namespace/>redirectAddress"  value ="${ratePlan.redirectAddress}"  maxchars="255" class="redirectAddress">
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr  dependson="balanceexpiryaction">
					<alepo-core:td>
						<label><liferay-ui:message key="RATEPLAN_RESTRICTEDACCESS" /></label><br/>
					</alepo-core:td>
					<alepo-core:td >
						<input type="radio" name="<portlet:namespace/>balanceexpiryaction" <%= ratePlan.getBalanceexpiryaction() == 2 ? "checked" : "" %>  
							onclick="chkBalanceExpiryActionCommon('terminatesessionRBUpdate', 'redirectRBUpdate', 'restrictedaccessRBUpdate', 'redirectAddressTypeUpdate', 'redirectAddressUpdate', 'rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')"  
							class="restrictedaccessRBUpdate" value="2"/>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="restrictionFilterRule">
					<alepo-core:td >
						<label for="rRuleUpdate"><liferay-ui:message key="RATEPLAN_RESTRICTIONFILTERRULE" /><input type="radio" name="restrictedaccess" class="rRuleRBUpdate" 
							onclick="chkRuleID('rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')" />	</label>
					</alepo-core:td>
					<alepo-core:td>
						<textarea name="<portlet:namespace/>restrictionFilterRule" maxchars="4000" class="rRuleUpdate">
						<%=ratePlan.getRestrictionFilterRule() %></textarea>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="restrictionFilterID">
					<alepo-core:td>
						<label for="rIdUpdate"><liferay-ui:message key="RATEPLAN_RESTRICTIONFILTERID" /><input type="radio" name="restrictedaccess" class="rIdRBUpdate"  
							onclick="chkRuleID('rRuleRBUpdate', 'rIdRBUpdate', 'rRuleUpdate', 'rIdUpdate')" /></label>
					</alepo-core:td>
					<alepo-core:td >
						<input type="text" name="<portlet:namespace/>restrictionFilterID" value="${ratePlan.restrictionFilterID}" style="width: 170px;" 
						maxchars="255" class="rId">
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			</alepo-core:td>
			<alepo-core:td width="50%">
			</alepo-core:td>
			</alepo-core:tr>
			</table>
		</div>
	<br/>
	<hr/>
	<br/>
		<div class="actions">
		<%if (mode.equals("clone")){%>
			<alepo-core:submit id="update-button" onclick="return chkSelectedBanks();" languageKey="CLONE" dependson="update"/>	
			<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="goRatePlanListPage()" />
		<%}else{ %>
			<alepo-core:submit id="update-button" onclick="return chkSelectedBanks();" languageKey="UPDATE" dependson="update"/>
			 <input id="clone-button" class="save-button" type="button" value='<alepo-core:message key="CLONE" />' onclick="return modalPopup('<liferay-ui:message key="RATEPLAN_CLONE" />','<%=cloneRatePlan%>');"/>
			<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="goRatePlanListPage()" />
		<%} %> 
		</div>
	</fieldset>
</form>
<% if(ratePlanIndex != 0L && ratePlan.getRatingMethod() == 1) { %>
	<div class="showhidelist"> 
		<br/>
		<jsp:include page="../rateplanperiod/rateplanperiod_list.jsp"></jsp:include>
	</div>
<% } %>