<jsp:directive.page isELIgnored="false"/>
<%@include file="../init.jsp"%>

<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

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
	final Log logger = LogFactoryUtil.getLog("rateplan_form.jsp");
	String mode = request.getParameter("CMD");
	String strutsActionPath = "/ase/rateplan_action";

	String callRatePortlet = "voicerates_WAR_ratingcharging5231";
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	long callRatePLID = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), callRatePortlet);

	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", RatePlan.class.getName());	
	actionURL.setParameter("CMD", "addRatePlan");
	
	renderURL.setParameter("struts_action", "/ase/rateplan_action");
	renderURL.setParameter("CMD", "view");
	
	PortletURL callRateURL = PortletURLFactoryUtil.create(httpRequest, callRatePortlet, callRatePLID, PortletRequest.RENDER_PHASE);
	callRateURL.setParameter("CMD", "form");
	callRateURL.setParameter("mode", "fromRatePlan");
	callRateURL.setParameter("recId", "recIdValue");
	callRateURL.setParameter("struts_action","/ase/voiceratenames_action");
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
<style type="text/css">
	.highlight{
		background-color:#C0CFE3;
		display:inline-block;
		width: 1000px;
	}
</style>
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
</script>

<form id="alepo-rateplan-fm" name="fm" action="${actionURL}" method="POST" >
	<fieldset>
		<legend>
	 		<alepo-core:message key="RATEPLAN"/>
	 	</legend>
		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="name, ratingGroupIdentifier, serviceIdentifier" />
		<input type="hidden" id="ratespecifiedasValue" name="<portlet:namespace/>ratespecifiedas" value="" />
		
		<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr>	
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator" >
						<alepo-core:tr dependson="name">
							<alepo-core:td  width="50%">
								<label><alepo-core:message key="RATEPLAN_NAME" dependson="name"/></label>
							</alepo-core:td>
							<alepo-core:td  width="50%">
								<alepo-core:input type="text" name="name" value="" size="39" maxchars="56" dependson="name"/>
								<input type="hidden" name="ratePlanIndex" value =""/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="description">						
							<alepo-core:td>
								<label><alepo-core:message key="RATEGROUP_DESCRIPTION"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<textarea name="description" value ="" maxchars="255" ></textarea>
							</alepo-core:td>								
						</alepo-core:tr>
						<alepo-core:tr dependson="ratingGroupIdentifier">					
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_RATINGIDENTIFIER"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" name="ratingGroupIdentifier" size="39" value =""   class="number"  maxchars="11"/>
							</alepo-core:td>					
						</alepo-core:tr>
						<alepo-core:tr dependson="serviceIdentifier">						
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_SERVICEIDENTIFIER"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" name="serviceIdentifier"  size="39"  value ="" class="number"  maxchars="11"/>
							</alepo-core:td>			
						</alepo-core:tr>
						<alepo-core:tr>
			 				<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_RATINGMETHDO" /></label>
							 </alepo-core:td>
							<alepo-core:td>
									<alepo-core:select name="ratingMethod" class="ratingMethod" onchange="showRating('ratingMethod', 'banksToDeduct');">
										<option value="0">None. No usage rating </option>
										<option value="1">Timeband based rate </option>
										<option value="2">Non Timeband based rate </option>
									</alepo-core:select>
							</alepo-core:td>
					</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator" >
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
								<alepo-core:select name="serviceUnitType"  id="" style="width: 170px;" onchange="chkOptions('serviceunittypeAdd', 'quotaUnitForm', 'banksTodeduct', 'banksTodeduct1')" class="serviceunittypeAdd">
									<c:forEach items="${serviceUnitTypeMap}" var="entryserviceUnitType">
										<option value="${entryserviceUnitType.key}">${entryserviceUnitType.value}</option>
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
								<alepo-core:input type="text" name="quota" value ="0" id="quotaValue"  style="width: 81px;"  maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quota"/>
								<alepo-core:select name="quotaUnit" id="quotaUnitId" style="width: 78px;" class="quotaUnitForm"> 
								</alepo-core:select>
							</alepo-core:td>				
						</alepo-core:tr>			
						<alepo-core:tr dependson="quotaThreshold">				
							<alepo-core:td>
								<label><alepo-core:message key="RATEPLAN_QUOTATHRESHOLD" dependson="quotaThreshold"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" name="quotaThreshold" value ="0" id="quotaThresholdValue" style="width: 81px;"  maxchars="20" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" dependson="quotaThreshold" />
								<alepo-core:select name="quotaThresholdUnit" id="quotaThresholdUnitId" style="width: 78px;" class="quotaUnitForm"> 
								</alepo-core:select>
							</alepo-core:td>		
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<table class="taglib-search-iterator" width="100%" align="center">	
			<alepo-core:tr>
				<alepo-core:td width="9%">
				</alepo-core:td>		
				<alepo-core:td width="91%">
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
										<alepo-core:select name="usageSectionCode"  id="usageSectionCode" style="width: 150px;">
											<c:forEach items="${usageChargeMap}" var="entryusageSectionCode">
												<option value="${entryusageSectionCode.key}">${entryusageSectionCode.value}</option>
											</c:forEach>
										</alepo-core:select>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr >
									<alepo-core:td dependson="fieldList" >
										<alepo-core:span class="serviceUnitType"><label><alepo-core:message key="RATEPLAN_BANKSTODEDUCT" dependson="serviceUnitType"/></label></alepo-core:span>
									  <br/>
										<select id="fieldList" name="<portlet:namespace/>fieldList" size="8" style="width: 280px;" multiple="multiple" class="banksTodeduct">
										</select>
									</alepo-core:td>
									<alepo-core:td >
										<input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/><br/>
										<input id="add-button" style="width:90px;" type="button" value="<liferay-ui:message key="ADD_SELECTED" />&nbsp;&gt;&gt;" class="btn-add" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"><br/><br/>
										<input  style="width:90px;" type="button" value="&lt;&lt;&nbsp;<liferay-ui:message key="REMOVE_DATA" />" class="btn-remove delete-button" to="<portlet:namespace/>banksToDeduct" from="<portlet:namespace/>fieldList"></alepo-core:td>
									<alepo-core:td dependson="banksToDeduct" >
										<label><liferay-ui:message key="SELECTED_BANK"/></label>
									<br/>
										<select id="banksToDeduct" name="<portlet:namespace/>banksToDeduct" class="banksTodeduct1" size="8" style="width: 280px;" multiple="multiple">
										</select>
									</alepo-core:td>
									<alepo-core:td >
										<img src="<%=ctxPath %>/html/images/Up.png" class="btn-up" to="<portlet:namespace/>banksToDeduct"/>
										<br/>
										<br/>
										<img src="<%=ctxPath %>/html/images/Down.png" class="btn-down" to="<portlet:namespace/>banksToDeduct"/>			
									</alepo-core:td>
								</alepo-core:tr>
							</table>
							<table>
								<alepo-core:tr>
									<alepo-core:td colspan="3">
									    <br/>
										<h4><alepo-core:message key="RATEPLAN_CHARGINGMONETARYBALANCE"/></h4>
										<br/>
									</alepo-core:td>				
								</alepo-core:tr>
								<alepo-core:tr dependson="rate">
									<alepo-core:td valign="top" colspan="2">										
										<label for="ratePlanRateAdd"><alepo-core:message key="RATEPLAN_FLATRATE"/><input type="radio" name="ratespecifiedas"   
											onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanAdd', 'callRateRadioRatePlanAdd', 'ratePlanRateAdd', 'ratePlanRatedisplayunitAdd', 'ratePlanCallrateAdd', 'enablePulseRating', 'pulseUnit'); convertPulseUnit();" 
											class="flatRateRadioRatePlanAdd" value="1"/></label>
									</alepo-core:td>
									<alepo-core:td>
										<div>											
											<input type="hidden" name="<portlet:namespace/>enablePulseRating" class="enablePulseRating" value="0"/>
											<label><alepo-core:message key="ENABLE_PULSE_RATING" /><input type="checkbox" id="enablePulseRating" onchange="javascript:callEnablePluseRating()"/></label>
										</div>
										<br/>
										<alepo-core:span><b>${currencySymbol}&nbsp; </b></alepo-core:span>
										<input id="rate" type="text" name="rate" style="width: 100px;" class="ratePlanRateAdd number">
										<b>/</b>
										<input id="pulseUnit" type="text" style="width: 100px;" class="number"  value="1">
										<input type="hidden" name="<portlet:namespace/>pulseUnit" class="pulseUnit number" value="1">
										<select name="<portlet:namespace/>rateDisplayUnit" style="width: 120px;" id="rateDisplayUnit" class="ratePlanRatedisplayunitAdd quotaUnitForm1"> 
										</select>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr class="showhidecallratesedit">
									<alepo-core:td valign="top" colspan="2" dependson="ratespecifiedas">										
										<label for="ratePlanCallrateAdd"><alepo-core:message key="RATEPLAN_CALLRATENAME" />
											<input type="radio" name="ratespecifiedas"  
											onclick="chkchargingMonetaryBalanceCommon('flatRateRadioRatePlanAdd', 'callRateRadioRatePlanAdd', 'ratePlanRateAdd', 'ratePlanRatedisplayunitAdd', 'ratePlanCallrateAdd', 'enablePulseRating', 'pulseUnit')" 
											class="callRateRadioRatePlanAdd" value="2"/></label>
									</alepo-core:td>
									<alepo-core:td dependson="zoneRateID">
										<alepo-core:select name="zoneRateID"  id="zoneRateID" style="width: 170px;" onChange="hideView(this.value)">
											<option value="0">None</option>
											<c:forEach items="${listZoneRateNames}" var="zoneRateNames">
												<option value="${zoneRateNames.zoneRateID}">${zoneRateNames.zoneRateName}</option>
											</c:forEach>
										</alepo-core:select>
										<span id="view">
											<a href="#" onClick="javascript:getcallRateUrl();" ><liferay-ui:message key="VIEW"/></a>
										</span>
									</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr>
									<alepo-core:td valign="top" colspan="2" dependson="ratespecifiedas">										
										<label for="ratePlanRatequeryAdd" ><alepo-core:message key="RATEPLAN_RATEQUERY"/></label>
									</alepo-core:td>
									<alepo-core:td dependson="rateQuery">
										<textarea id="rateQueryId" name="rateQuery" style="width: 300px; height: 48px;" class="ratePlanRatequeryAdd selectQueryOnly" ></textarea>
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
				<alepo-core:td colspan="3">
					<a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');jQuery('.content').show(); return false;"><liferay-ui:message key="RATEPLAN_SHOWADVANCEDOPTIONS" /></a>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr id="advancedSearchOptions" style="display: none;">
				<alepo-core:td colspan="3">
					<br/>
					<hr/><a class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');jQuery('.content').hide();;return false;"><liferay-ui:message key="RATEPLAN_HIDEADVANCEDOPTIONS" /></a>				
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<div class="content">
		<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr>	
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator" >			
						<alepo-core:tr>
							<alepo-core:td width="50%" >
								<h4><alepo-core:message key="RATEPLAN_BALANCEEXHAUSTIONACTION"/></h4>
							</alepo-core:td>
							<alepo-core:td  width="50%">
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="balanceexpiryaction">
							<alepo-core:td>						
								<label><alepo-core:message key="RATEPLAN_TERMINATESESSION" /> 	</label>
							</alepo-core:td>		
							<alepo-core:td>						
								<input type="radio" name="<portlet:namespace/>balanceexpiryaction"  class="terminatesessionRB" 
								onclick="chkBalanceExpiryActionCommon('terminatesessionRB', 'redirectRB', 'restrictedaccessRB', 'redirectAddressType', 'redirectAddress', 'rRuleRB', 'rIdRB', 'rRule', 'rId');" 
								checked value="0"/>							
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
								<alepo-core:td>	<br/></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="balanceexpiryaction">
							<alepo-core:td>						
								<label><alepo-core:message key="RATEPLAN_REDIRECT" /></label>
							</alepo-core:td>
							<alepo-core:td>						
								<input type="radio" name="<portlet:namespace/>balanceexpiryaction" class="redirectRB"   
									onclick="chkBalanceExpiryActionCommon('terminatesessionRB', 'redirectRB', 'restrictedaccessRB', 'redirectAddressType', 'redirectAddress', 'rRuleRB', 'rIdRB', 'rRule', 'rId')"
									value="1"/>						
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="redirectAddressType">					
							<alepo-core:td>
								
							</alepo-core:td>
							<alepo-core:td>
								<b><alepo-core:message key="RATEPLAN_REDIRECTADDRESSTYPE" /></b><br/>
								<alepo-core:select name="redirectAddressType"  id="redirectAddressType"  class="redirectAddressType">
									<c:forEach items="${redirectAddressTypeMap}" var="entryredirectAddressType">
										<option value="${entryredirectAddressType.key}">${entryredirectAddressType.value}</option>
									</c:forEach>
								</alepo-core:select>	
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="redirectAddress">					
							<alepo-core:td>
								
							</alepo-core:td>
							<alepo-core:td>
								<b for="redirectAddress"><alepo-core:message key="RATEPLAN_REDIRECTADDRESS"/></b><br/>
								<input type="text" name="<portlet:namespace/>redirectAddress"  value =""  maxchars="255" class="redirectAddress">
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
								<alepo-core:td>	<br/></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="balanceexpiryaction">
							<alepo-core:td>						
								<label><alepo-core:message key="RATEPLAN_RESTRICTEDACCESS" /></label>
							</alepo-core:td>
							<alepo-core:td>						
								<input type="radio" name="<portlet:namespace/>balanceexpiryaction"  class="restrictedaccessRB" 
									onclick="chkBalanceExpiryActionCommon('terminatesessionRB', 'redirectRB', 'restrictedaccessRB', 'redirectAddressType', 'redirectAddress', 'rRuleRB', 'rIdRB', 'rRule', 'rId')"
									value="2"/>
							</alepo-core:td>
		
						</alepo-core:tr>
						<alepo-core:tr dependson="restrictionFilterRule">					
							<alepo-core:td>						
							</alepo-core:td>
							<alepo-core:td>
								<input type="radio" name="restrictedaccess" class="rRuleRB" onclick="chkRuleID('rRuleRB', 'rIdRB', 'rRule', 'rId')" /> 
								<b for="rRule"><alepo-core:message key="RATEPLAN_RESTRICTIONFILTERRULE" /> 		
								</b><br/>
								<textarea name="<portlet:namespace/>restrictionFilterRule" value="" maxchars="4000"  class="rRule" ></textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="restrictionFilterID">
							<alepo-core:td>						
							</alepo-core:td>
							<alepo-core:td>
								<input type="radio" name="restrictedaccess" class="rIdRB" onclick="chkRuleID('rRuleRB', 'rIdRB', 'rRule', 'rId')" />	
								<b for="rId"><alepo-core:message key="RATEPLAN_RESTRICTIONFILTERID" /></b><br/>
								<input type="text" name="<portlet:namespace/>restrictionFilterID" value="" maxchars="255"  class="rId">
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator" >
					</table>
				</alepo-core:td>
			</alepo-core:tr>	
		</table>
		</div>
	<br/>
	<hr/>
	<br/>
		<div class="actions">
			<alepo-core:submit id="save-button" onclick="return chkSelectedBanks();" languageKey="SAVE" dependson="save"/>	
			<alepo-core:button id="reset-button" onclick="resetRatePlanForm()" languageKey="RESET" />
			<alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onclick="goRatePlanListPage()" /> 
		</div>
	</fieldset>
</form>