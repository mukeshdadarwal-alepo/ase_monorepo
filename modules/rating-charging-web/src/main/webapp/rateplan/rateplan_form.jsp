<%@include file="../init.jsp"%>
<%@include file="../js/bankstoDeductSelect.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<jsp:include page="ratePlan.js.jsp"></jsp:include>

<%
	String mode = request.getParameter("CMD");

	actionURL.setParameter("ENTITY", RatePlan.class.getName());	
	actionURL.setParameter("CMD", "addRatePlan");
	
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/call-rates");
	PortletURL callRateURL = PortletURLFactoryUtil.create(request, "voicerates_WAR_ratingcharging", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	callRateURL.setParameter("CMD", "form");
	callRateURL.setParameter("mode", "fromRatePlan");
	callRateURL.setParameter("recId", "recIdValue");
	callRateURL.setParameter("mvcPath","/voiceratenames/voiceratenames_form.jsp");
	callRateURL.setWindowState(LiferayWindowState.POP_UP);
	
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	List<ZoneRateNames> listZoneRateNames = ZoneRateNamesLocalServiceUtil.getZoneRateNameses(0, ZoneRateNamesLocalServiceUtil.getZoneRateNamesesCount());
	
	request.setAttribute("actionURL", actionURL);
	
	request.setAttribute("serviceUnitTypeMap", ConfUtil.getInstance().getKeyValues("[ServiceUnitType]","admin.conf"));
	request.setAttribute("usageChargeMap", ConfUtil.getInstance().getKeyValues("[UsageCharge]","admin.conf"));
	request.setAttribute("timeObjMap", ConfUtil.getInstance().getKeyValues( "[Time]","admin.conf")); 
	request.setAttribute("volumeObjMap", ConfUtil.getInstance().getKeyValues( "[Volume]","admin.conf")); 
	request.setAttribute("redirectAddressTypeMap", ConfUtil.getInstance().getKeyValues( "[RedirectAddressType]","admin.conf"));
	
	request.setAttribute("currencySymbol", currencySymbol);
	request.setAttribute("listZoneRateNames", listZoneRateNames);
	
%>
<script type="text/javascript">

	jQuery(document).ready(function() 
	{
		$(".restrictionFilterID").attr("disabled","disabled");
		$(".restrictionFilterRule").attr("disabled","disabled");
		$(".redirectAddress").attr("disabled","disabled");
		$(".redirectAddressType").attr("disabled","disabled");
		$(".ratePlanRateAdd").attr("disabled","disabled");
		$(".ratePlanRatedisplayunitAdd").attr("disabled","disabled");
		$(".ratePlanCallrateAdd").attr("disabled","disabled");
		$("#enablePulseRating").attr("disabled", "disabled");
		$("#pulseUnit").attr("disabled", "disabled");
		
		makeAjaxSubmit('alepo-rateplan-fm', false, true);
		
		hideView($('#zoneRateID').val());
	
		//to show time options by default
		chkOptions('serviceunittypeAdd', 'quotaUnitForm','banksTodeduct', 'banksTodeduct1');
	
		//to hide advanced section
		$(".content").hide();
		$(".nontimebandbasedsection").hide();
		convertPulseUnit();
		
		$("#name").change(function(){
		validateRatePlanName();
		});
	});

	function validateRatePlanName()
	{
		var isValid = true;
			var ratePlanName = $("#name").val();
			var isInvalid = /(@|\\|\#|;|:|\/)/.test(ratePlanName);
			if(isInvalid)
			{
				alert("Invalid rateplan name");
				$("#name").val("");
				isValid = false;
			}
			return isValid;
	}
	
	function onSuccessExecute(data)
	{
		var rMethod = $(".ratingMethod").val();
		if(rMethod == 1) 
		{
			var index = data.entity.RatePlanIndex;	
		<%	
			PortletURL pRateGroupURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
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
		var ratevalue =  $(".ratePlanRateAdd").val();
		flag = validateRatePlanName();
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
			$(".banksTodeduct1").find("option").each(function() 
			{
		    	$(this).attr('selected', 'selected');
		    });	
	        var typeOfRatePlan = $('.serviceunittypeAdd').val();
	        var quotaValue = parseInt($("#quotaValue").val());
	        
	        if(quotaValue == 0)
	        {
	        	alert("Value for 'Quota' cannot be zero.");
	        	return false;	
	        }
	        
			var quotaThresholdValue = parseInt($("#quotaThresholdValue").val());
			/*if(quotaThresholdValue == 0)
			{
				alert("Value for 'Quota Threshold' cannot be zero.");
	        	return false;	
			}*/
			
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
		// rateDisplayUnit
		var ratePlanUnit = $("#rateDisplayUnit").val();
		var pulseUnitValue = parseInt($("#pulseUnit").val());
		var convertedPulseUnit = 0;
		
		if($(".flatRateRadioRatePlanAdd").is(':checked'))
		{
			convertedPulseUnit = 1;
		
			//if(pulseUnitValue == 0)
	        //{
	        	//alert("Value for 'Pulse Unit' cannot be zero.");
	        	//return false;
	      //  }
	        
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
        return true;
	}
	
	function goRatePlanListPage()
	{
		location.href='<%=renderURL.toString()%>';
	}
	
	function resetRatePlanForm()
	{
		resetForm('alepo-rateplan-fm');
		$("#quotaThresholdValue").val(0);
		$("#quotaValue").val(0);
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
});
	$(document).ready(function() {
        // Function to handle radio button clicks
        function handleRadioClick(showClass, hideClass) {
            $('.' + showClass).show();
            $('.' + hideClass).hide();
        }

        // Click handler for terminatesessionRBUpdate
        $('.terminatesessionRB').click(function() {
            $('.restrictionFilterRule, .redirectAddressType').hide();
        });

        // Click handler for redirectRBUpdate
        $('.redirectRB').click(function() {
            handleRadioClick('redirectAddressType', 'restrictionFilterRule');
        });

        // Click handler for restrictedaccessRBUpdate
        $('.restrictedaccessRB').click(function() {
            handleRadioClick('restrictionFilterRule', 'redirectAddressType');
        });

        // Initial state setup (assuming terminatesessionRBUpdate is checked by default)
        if ($('.terminatesessionRB').is(':checked')) {
            $('.restrictionFilterRule, .redirectAddressType').hide();
        } else if ($('.redirectRB').is(':checked')) {
            handleRadioClick('redirectAddressType', 'restrictionFilterRule');
        } else if ($('.restrictedaccessRB').is(':checked')) {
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
       <form id="alepo-rateplan-fm" name="fm" action="${actionURL}" method="POST" >
        <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="RATEPLAN"/></h4>
        <input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="name, ratingGroupIdentifier, serviceIdentifier" />
		<input type="hidden" id="ratespecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="" />
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                   <alepo-core:div class="col-md-6 pb-2">
                   		<alepo-core:div class="pb-2" dependson="name">
	                        <div class="row">
	                            <label><alepo-core:message key="RATEPLAN_NAME" dependson="name"/></label>
	                        </div>
	                        <div class="row">
	                            <alepo-core:input type="text" name="name" value="" size="39" maxchars="56" dependson="name"/>
								<input type="hidden" name="ratePlanIndex" value =""/>
	                        </div>
                        </alepo-core:div>
                        <alepo-core:div dependson="ratingGroupIdentifier" class="pb-2">
	                        <div class="row">
	                    		<label><alepo-core:message key="RATEPLAN_RATINGIDENTIFIER"/></label>
							</div>
	                        <div class="row">
	                            <input type="text" name="ratingGroupIdentifier" size="39" value =""   class="number"  maxchars="11"/>
	                        </div>
	                    </alepo-core:div>
	                     <alepo-core:div dependson="serviceIdentifier" class="pb-2">
	                        <div class="row">
	                            <label><alepo-core:message key="RATEPLAN_SERVICEIDENTIFIER"/></label>
	                        </div>
	                        <div class="row">
	                            <input type="text" name="serviceIdentifier"  size="39"  value ="" class="number"  maxchars="11"/>
	                        </div>
	                    </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
	                    <alepo-core:div dependson="description" class="pb-2">
	                        <div class="row">
									<label><alepo-core:message key="RATEGROUP_DESCRIPTION"/></label>
	                        </div>
	                        <div class="row">
	  								<textarea name="description" value ="" maxchars="255" class="h100"></textarea>
	                        </div>
	                    </alepo-core:div>
	                     <alepo-core:div dependson="serviceUnitType" class="pb-2">
	                        <div class="row">
	                            <label><alepo-core:message key="RATEPLAN_SERVICEUNITTYPE" /> </label>
	                        </div>
	                        <div class="row">
	                            <alepo-core:select name="serviceUnitType"  id="" onchange="chkOptions('serviceunittypeAdd', 'quotaUnitForm', 'banksTodeduct', 'banksTodeduct1')" class="serviceunittypeAdd">
										<c:forEach items="${serviceUnitTypeMap}" var="entryserviceUnitType">
											<option value="${entryserviceUnitType.key}">${entryserviceUnitType.value}</option>
										</c:forEach>
								</alepo-core:select>	
	                        </div>
	                    </alepo-core:div>
                    </alepo-core:div>
                     <alepo-core:div class="col-md-6 pb-2">
                        <div class="row">
                            <label><alepo-core:message key="RATEPLAN_RATINGMETHDO" /></label>
                        </div>
                        <div class="row">
                            <alepo-core:select name="ratingMethod" class="ratingMethod" onchange="showRating('ratingMethod', 'banksToDeduct');">
										<option value="0"><alepo-core:message key="NO_USUAGE_RATING" /></option>
										<option value="1"><alepo-core:message key="TIMEBAND_BASE_RATE" /></option>
										<option value="2"><alepo-core:message key="NON_TIMEBAND_BASE_RATE" /></option>
							</alepo-core:select>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div style="display:none" class="col-md-6 pb-2">
                        <div class="row pt-4">
                            <input type="checkbox" name="isActive" value="1" checked />
                            <label><alepo-core:message key="RATEPLAN_ACTIVE" /></label>
                        </div>
                    </alepo-core:div>
					<fieldset style="width:96%">
						<legend>
							<h4><alepo-core:message key="RATEPLAN_RESERVATIONQUOTAS"/></h4>
						</legend>
						<div class="row px-3">
							<alepo-core:div dependson="quota" class="col-md-6 pb-2">
								<div class="row">
									<label><alepo-core:message key="RATEPLAN_QUOTA" dependson="quota"/></label>
								</div>
								<div class="row input-group">
									<alepo-core:input type="text" name="quota" value ="0" id="quotaValue"  maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quota"/>
									<div class="input-group-postpend mr-2">
										<alepo-core:select name="quotaUnit" id="quotaUnitId"  class="quotaUnitForm w-75"> 
										</alepo-core:select>
									</div>
								</div>
							</alepo-core:div>
							<alepo-core:div dependson="quotaThreshold" class="col-md-6 pl-4 pr-0 pb-2">
								<div class="row">
									<label><alepo-core:message key="RATEPLAN_QUOTATHRESHOLD" dependson="quotaThreshold"/></label>
								</div>
								<div class="row input-group">
									<alepo-core:input type="text" name="quotaThreshold" value ="0" id="quotaThresholdValue"  maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quotaThreshold" />
									<div class="input-group-postpend">
										<alepo-core:select name="quotaThresholdUnit" id="quotaThresholdUnitId"  class="quotaUnitForm w-75"> 
										</alepo-core:select>
									</div>
								</div>
							</alepo-core:div>
						</div>
					</fieldset>
                </div>
                <alepo-core:div class="row px-4 taglib-search-iterator nontimebandbasedsection">
                    <fieldset style="width:96%">
						<legend>
							<h4><alepo-core:message key="RATEPLAN_NONTIMEBASED"/></h4>
						</legend>
						<div class="row px-4 pl-8">
                    <alepo-core:div dependson="usageSectionCode" class="col-md-6 pb-2">
                        <div class="row">
                            <label><alepo-core:message key="RATEPLAN_USAGESECTIONCODE" /></label>
                        </div>
                        <div class="row">
                            <alepo-core:select name="usageSectionCode"  id="usageSectionCode" >
								<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
									<option value="${entryusageSectionCode.key}">${entryusageSectionCode.value}</option>
								</c:forEach>
							</alepo-core:select>
                        </div>
                    </alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
					</alepo-core:div>
                     <alepo-core:div dependson="fieldList" class="col-md-4 pb-2">
                        <div class="row">
                            <alepo-core:span class="serviceUnitType"><label><alepo-core:message key="RATEPLAN_BANKSTODEDUCT" dependson="serviceUnitType"/></label></alepo-core:span>
                        </div>
                        <div class="row">
                            <select id="fieldList" name="<portlet:namespace/>fieldList" size="8"  multiple="multiple" class="banksTodeduct mulsel-ht h100">
                            </select>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div  class="actions col-md-2 pb-2">
                        <div class="row pt-4">
                            <input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/><br/>
							<button id="add-button" type="button" class="btn-add" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><i class="fa-solid fa-add btn-icon"></i><liferay-ui:message key="ADD_SELECTED" /></button><br>
                        </div>
                        <div class="row pt-4">
                            <button id="button" type="button" class="btn-remove delete-button" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><i class="fa-solid fa-minus btn-icon"></i><liferay-ui:message key="REMOVE_DATA" /></button><br>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="banksToDeduct" class="col-md-4 pb-2">
                        <div class="row">
                            <label><liferay-ui:message key="SELECTED_BANK"/></label>
                        </div>
                        <div class="row">
                            <select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" class="banksTodeduct1 mulsel-ht h100" size="8" multiple="multiple">
							</select>
                        </div>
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
                    <alepo-core:div class="col-md-4 pb-2" dependson="rate">
                        <div class="row">
                           	<label for="ratePlanRateAdd">
                                <input type="radio" name="ratespecifiedas"   
								onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanAdd', 'callRateRadioRatePlanAdd', 'ratePlanRateAdd', 'ratePlanRatedisplayunitAdd', 'ratePlanCallrateAdd', 'enablePulseRating', 'pulseUnit'); convertPulseUnit();" 
								class="flatRateRadioRatePlanAdd" value="1"/>
                                <alepo-core:message key="RATEPLAN_FLATRATE"/>
                            </label>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-8 pb-2" dependson="rate">
                        <div class="row">
                           <input type="hidden" name="<portlet:namespace/>enablePulseRating" class="enablePulseRating" value="0"/>
						    <label><input type="checkbox" id="enablePulseRating" onchange="javascript:callEnablePluseRating()"/><alepo-core:message key="ENABLE_PULSE_RATING" /></label>
                        </div>
                        <div class="row">
                           <alepo-core:span class="pt-2"><b>${currencySymbol}&nbsp; </b></alepo-core:span>
                           <input id="rate" type="text" name="rate" style="width: 100px;" class="ratePlanRateAdd number">
							<b class="pt-2">/</b>
							<input id="pulseUnit" type="text" style="width: 100px;" class="number"  value="1">
							<input type="hidden" name="<portlet:namespace/>pulseUnit" class="pulseUnit number" value="1">
							<select name="<portlet:namespace/>rateDisplayUnit" style="width: 120px;" id="rateDisplayUnit" class="ratePlanRatedisplayunitAdd quotaUnitForm1"> 
							</select>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-4 pb-2 showhidecallratesedit" dependson="ratespecifiedas" >
                        <div class="row">
                            <label for="ratePlanCallrateAdd"><input type="radio" name="ratespecifiedas"  
								onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanAdd', 'callRateRadioRatePlanAdd', 'ratePlanRateAdd', 'ratePlanRatedisplayunitAdd', 'ratePlanCallrateAdd', 'enablePulseRating', 'pulseUnit')" 
								class="callRateRadioRatePlanAdd" value="2"/>
                            <alepo-core:message key="RATEPLAN_CALLRATENAME" />
							</label>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-8 pb-2 showhidecallratesedit" dependson="zoneRateID" >
                        <div class="row">
                            <alepo-core:select name="zoneRateID"  id="zoneRateID" style="width: 170px;" onChange="hideView(this.value)" class="ratePlanCallrateAdd ml-3">
								<option value="0">None</option>
								<c:forEach items="${listZoneRateNames}" var="zoneRateNames">
									<option value="${zoneRateNames.zoneRateID}">${zoneRateNames.zoneRateName}</option>
								</c:forEach>
							</alepo-core:select>
                            <span id="view">
								<a href="#" onClick="javascript:getcallRateUrl();" ><liferay-ui:message key="VIEW"/></a>
							</span>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="ratespecifiedas" >
                        <div class="row">
                            <label for="ratePlanRatequeryAdd" ><alepo-core:message key="RATEPLAN_RATEQUERY"/></label>
                        </div>
                       <alepo-core:div dependson="rateQuery" class="row">
                            <textarea id="rateQueryId" name="rateQuery" class="ratePlanRatequeryAdd selectQueryOnly" ></textarea>
                        </alepo-core:div>
                    </alepo-core:div>
					<div>
					</fieldset>
                </alepo-core:div>
				<h4 id="showmenu" class=" col-md-12 pb-2 alepo-theme-color" onclick="more(this);"><liferay-ui:message key="RATEPLAN_SHOWADVANCEDOPTIONS" /></h4>
                <alepo-core:div id="showMoreAdd" class="row px-4 taglib-search-iterator content" >
					<fieldset style="width:96%">
						<legend>
							<h4><alepo-core:message key="RATEPLAN_BALANCEEXHAUSTIONACTION"/></h4>
						</legend>
					<div class="row px-4">
                    <alepo-core:div class="col-md-4 pb-2" dependson="balanceexpiryaction">
                        <div class="row">
                            <input type="radio" name="<portlet:namespace/>balanceexpiryaction"  class="terminatesessionRB" 
								onclick="chkBalanceExpiryActionCommon('terminatesessionRB', 'redirectRB', 'restrictedaccessRB', 'redirectAddressType', 'redirectAddress', 'rRuleRB', 'rIdRB', 'rRule', 'rId');" 
								checked value="0"/>	
                            <label><alepo-core:message key="RATEPLAN_TERMINATESESSION" /> 	</label>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div class="col-md-4 pb-2" dependson="balanceexpiryaction">
                        <div class="row">
                            <input type="radio" name="<portlet:namespace/>balanceexpiryaction" class="redirectRB"   
								onclick="chkBalanceExpiryActionCommon('terminatesessionRB', 'redirectRB', 'restrictedaccessRB', 'redirectAddressType', 'redirectAddress', 'rRuleRB', 'rIdRB', 'rRule', 'rId')"
								value="1"/>	
                            <label><alepo-core:message key="RATEPLAN_REDIRECT" /></label>    
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-4 pb-2" dependson="balanceexpiryaction">
                        <div class="row">
                           <input type="radio" name="<portlet:namespace/>balanceexpiryaction"  class="restrictedaccessRB"
                                    onclick="chkBalanceExpiryActionCommon('terminatesessionRB', 'redirectRB', 'restrictedaccessRB', 'redirectAddressType', 'redirectAddress', 'rRuleRB', 'rIdRB', 'rRule', 'rId')"
                                    value="2"/>
                            <label><alepo-core:message key="RATEPLAN_RESTRICTEDACCESS" /></label>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="row col-12 px-0 redirectAddressType" dependson="balanceexpiryaction">
                        <div class="row col-12">
                            <div class="col-md-6">
                                <alepo-core:div dependson="redirectAddressType">
                                    <label><alepo-core:message key="RATEPLAN_REDIRECTADDRESSTYPE" /></label>
                                    <alepo-core:select name="redirectAddressType" id="redirectAddressType" class="form-control redirectAddressType">
                                        <c:forEach items="${redirectAddressTypeMap}" var="entryredirectAddressType">
                                            <option value="${entryredirectAddressType.key}">${entryredirectAddressType.value}</option>
                                        </c:forEach>
                                    </alepo-core:select>
                                </alepo-core:div>
                            </div>
                            <div class="col-md-6">
                                <alepo-core:div dependson="redirectAddress">
                                    <label for="redirectAddress"><alepo-core:message key="RATEPLAN_REDIRECTADDRESS"/></label>
                                    <input type="text" name="<portlet:namespace/>redirectAddress" value="" maxchars="255" class="form-control redirectAddress">
                                </alepo-core:div>
                            </div>
                        </div>
                    </alepo-core:div>

                    <alepo-core:div class="row col-12 px-0 restrictionFilterRule" dependson="restrictionFilterRule">
                        <div class="row col-12">
                            <div class="col-md-6">
                                <alepo-core:div dependson="restrictionFilterRule">
                                    <div class="form-check d-flex">
                                        <input type="radio" name="restrictedaccess" class="mt-2 form-check-input rRuleRB" onclick="chkRuleID('rRuleRB', 'rIdRB', 'rRule', 'rId')" disabled="disabled"/>
                                        <label class="pt-2" for="rRule"><alepo-core:message key="RATEPLAN_RESTRICTIONFILTERRULE" /></label>
                                    </div>
                                    <br>
                                    <textarea name="<portlet:namespace/>restrictionFilterRule" value="" maxchars="4000" class="form-control rRule mt-2" disabled="disabled"></textarea>
                                </alepo-core:div>
                            </div>
                            <div class="col-md-6">
                                <alepo-core:div dependson="restrictionFilterID">
                                    <div class="form-check d-flex">
                                        <input type="radio" name="restrictedaccess" class="mt-2 form-check-input rIdRB" onclick="chkRuleID('rRuleRB', 'rIdRB', 'rRule', 'rId')" disabled="disabled"/>
                                        <label class="pt-2" for="rId"><alepo-core:message key="RATEPLAN_RESTRICTIONFILTERID" /></label>
                                    </div>
                                    <br>
                                    <input type="text" name="<portlet:namespace/>restrictionFilterID" value="" maxchars="255" class="form-control rId mt-2" disabled="disabled">
                                </alepo-core:div>
                            </div>
                        </div>
                    </alepo-core:div>
					</div>
					</fieldset>
                </alepo-core:div>
            </div>
            <div class="actions alepo-card-footer mx-2">
				<alepo-core:submit id="save-button" onclick="return chkSelectedBanks();" languageKey="SAVE" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>	
				<alepo-core:button id="reset-button" onclick="resetRatePlanForm()" languageKey="RESET" iconClass="fa-solid fa-arrows-rotate btn-outline-icon"/>
				<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="goRatePlanListPage()" iconClass="fa-solid fa-xmark btn-outline-icon" /> 
            </div>
        </form>
</div>