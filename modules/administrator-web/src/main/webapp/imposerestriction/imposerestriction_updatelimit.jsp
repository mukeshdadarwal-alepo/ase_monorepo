<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"/>
<jsp:directive.page import="com.alepo.product.ase.model.OperationLimits"/>
<jsp:directive.include file="../init.jsp"/>

<%
	actionURL.setParameter("struts_action", "/ase/imposerestriction_view");
	actionURL.setParameter("CMD", "updateRoleLimit");
	
	long operationLimitIndex = GetterUtil.getLong(request.getParameter("operationLimitIndex"));
	
	
	Map<Long, String> applicationRoleMap = RoleBasedAccessUtility.getInstance().getRoleMap();
	OperationLimits operationLimits = OperationLimitsLocalServiceUtil.getOperationLimits(operationLimitIndex);
	
	String applyLimitForLabel = "SYSTEM_USER";
	long roleIndex = 0L;
	if(operationLimits.getApplyLimitFor() == 1)
	{
	    applyLimitForLabel = "CUSTOMER";
	}
	else
	{
	    roleIndex = operationLimits.getRoleId();
	}
	
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("operationLimitIndex", operationLimits.getOperationLimitIndex());
	request.setAttribute("operationsEventIndex", operationLimits.getOperationsEventIndex());
	request.setAttribute("limitConfiguration", operationLimits.getLimitConfiguration());
	request.setAttribute("applyLimitFor", operationLimits.getApplyLimitFor());
	request.setAttribute("applyLimitForLabel", applyLimitForLabel);
	request.setAttribute("limitType", operationLimits.getLimitType());
	request.setAttribute("description", operationLimits.getDescription());
	request.setAttribute("roleId", operationLimits.getRoleId());
	request.setAttribute("roleName", applicationRoleMap.get(operationLimits.getRoleId()));
 %>
 
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-operationLimit-fm', false, true);
		onLoadConfiguration();
		setApplyLimitType();
		$(".description").val("");
		$(".description").val("${description}");
	});

	function onLoadConfiguration()
	{
		var limitType = "${limitType}";
		if(limitType === '0')
		{
			$('#notAllowed').attr('checked', true);
			$("#limitConfiguration").val("");
			chkLimits('#notAllowed');
		}
		else if(limitType === '1')
		{
			$('#alwaysAllow').attr('checked', true);
			$("#limitConfiguration").val("");
			chkLimits('#alwaysAllow');
		}
		else if(limitType === '2')
		{
			$('#limitBased').attr('checked', true);
			$("#limitConfiguration").val("${limitConfiguration}");
			chkLimits('#limitBased');
			loadLimitConfiguration();
		}
	}

	function loadLimitConfiguration()
	{
		var limitConfig = '${limitConfiguration}';
		if(limitConfig !== "")
		{
			var configArray = limitConfig.split(",");
			if(Array.isArray(configArray) && configArray.length > 0)
			{
				var p = 0;
				for(p = 0; p < configArray.length; p++)
				{
					var configVal = configArray[p];
					var propVal = configVal.split("-");
					var attribute = propVal[0];
					switch (attribute) {
						case 'DAY':
							$("#dailyLimitVal").val(propVal[1]);
							break;
						case 'WEEK':
							$("#weeklyLimitVal").val(propVal[1]);
							break;
						case 'MONTH':
							$("#monthlyLimitVal").val(propVal[1]);
							break;
						case 'YEAR':
							$("#yearlyLimitVal").val(propVal[1]);
							break;
					}
				}
				 
			}
		}
	}
	
	function chkLimits(i)
	{
		var limitTypeConfig = "${applyLimitFor}";
		if($(i).val() == 0) {
			clearLimitValues();
			$(".limitTable").hide();
		} else if($(i).val() == 1) {
			clearLimitValues();
			$(".limitTable").hide();
		} else if($(i).val() == 2) {
			$(".limitTable").show();
			clearLimitValues();
			if(limitTypeConfig == 1) {
				$(".yearLimitTR").hide();
			} else {
				$(".yearLimitTR").show();
			}
		}
	}
	
	function clearLimitValues()
	{
		$("#dailyLimitVal").val("");
		$("#weeklyLimitVal").val("");
		$("#monthlyLimitVal").val("");
		$("#yearlyLimitVal").val("");
		$("#limitConfiguration").val("");
	}
	
	function chkLimitconfigEdit()
	{
		var fadeOutValue = 5000;
		var limitVal = $("input[name='<portlet:namespace/>limitType']:checked").val();
		var flag = true;
		
		if(limitVal == 2)
		{
			var dayValue = 0, weekValue = 0, monthValue = 0, yearValue = 0;
			var property = ["Day", "Week", "Month", "Year"];
			var htmlElementIdArray = ["dailyLimitVal", "weeklyLimitVal", "monthlyLimitVal", "yearlyLimitVal"];
			var propertyValueArray = [0, 0, 0, 0];
			var filledPositionArray = [];
			
			var i;
			for (i = 0; i < htmlElementIdArray.length; i++) {
				var tempVal = $("#" + htmlElementIdArray[i]).val();
				if(tempVal !== "" && parseInt(tempVal) > 0) {
					filledPositionArray.push(i);
					propertyValueArray[i] = parseInt(tempVal);
				}
			}
			if(Array.isArray(filledPositionArray) && filledPositionArray.length === 0) {
				$('#alepo-operationLimit-fm').before('<span class="response portlet-msg-error"> ' 
					+ '<b>Misconfiguration for operation limit.</b>' 
					+ '<br>Value 0 is not allowed.' 
					+ '<br>Enter limit value greater than 0 to set operation limit for Day/Week/Month/Year./>' 
					+ '</span>');
				$('.response').fadeOut(fadeOutValue);
				flag = false;
			}
			
			if(Array.isArray(filledPositionArray) && filledPositionArray.length === 1)
			{
				flag = true;
			}
			else
			{
				var j = 0, jIndex = 0, arrFirstVal = 0, arrSecondVal = 0;
				var wrongConfig = false;
				for(j = 0; j < filledPositionArray.length; j++)
				{
					var firstIndex = filledPositionArray[j];
					arrFirstVal = propertyValueArray[firstIndex];
					if((j + 1) < filledPositionArray.length)
					{
						var secondIndex = filledPositionArray[j + 1];
						arrSecondVal = propertyValueArray[secondIndex];
						if(arrFirstVal > arrSecondVal)
						{
							jIndex = firstIndex;
							wrongConfig = true;
							break;
						}
					}
				}
				if(wrongConfig)
				{
					var configProp1 = property[filledPositionArray[jIndex]];
					var configProp2 = property[filledPositionArray[jIndex + 1]];
					$('#alepo-operationLimit-fm').before('<span class="response portlet-msg-error"> ' 
							+ '<b>Misconfiguration for operation limit.</b>' 
							+ '<br>Wrong limit configuration between ' + configProp1 + ' & ' + configProp2 + '</span>');
					$('.response').fadeOut(fadeOutValue);
					flag = false;
				}
			}
			if(flag)
			{		   
				var configValue = [];
				var k = 0;
				for(k = 0; k < filledPositionArray.length; k++)
				{
					switch (filledPositionArray[k]) {
						case 0:
							configValue.push("DAY-" + propertyValueArray[0]);
							break;
						case 1:
							configValue.push("WEEK-" + propertyValueArray[1]);
							break;
						case 2:
							configValue.push("MONTH-" + propertyValueArray[2]);
							break;
						case 3:
							configValue.push("YEAR-" + propertyValueArray[3]);
							break;
					}
				}
				$("#limitConfiguration").val(configValue);
			}
		}
		else if(limitVal == 0 || limitVal == 1) {
			flag = true;
		} else {
			$('#alepo-operationLimit-fm').before('<span class="response portlet-msg-error"><b> Select Limit for Role </b></span>');
			flag = false;
		}
		return flag;
	}
	
	function onSuccessExecute(data)
	{
		oTableOperationLimits.fnDraw(true);
		$(".updateOperationLimit").hide();
		$(".roleConfigReset").click();
	}
	
	function setApplyLimitType()
	{
		var applyLimit = "${applyLimitFor}";
		var limitValForType = $("input[name='<portlet:namespace/>limitType']:checked").val();
		if(applyLimit == 1)
		{
			$(".systemUserRoleTR").hide();
			$(".yearLimitTR").hide();
			$('label[for="limitForCustomer"]').show();
			$('label[for="limitForRole"]').hide();
		}
		else
		{
			$(".systemUserRoleTR").show();
			$('label[for="limitForRole"]').show();
			$('label[for="limitForCustomer"]').hide();
			if(limitValForType == 2)
			{
				$(".yearLimitTR").show();
			}
		}
	}
	
</script>
<fieldset>
	<form id="alepo-operationLimit-fm" name="fm" action="${actionURL}" method="POST">
		<input type="hidden" id="operationLimitIndex" value="${operationLimitIndex}" name="<portlet:namespace/>operationLimitIndex" />
		<input type="hidden" id="operationEventIndex" value="${operationsEventIndex}" name="<portlet:namespace/>operationsEventIndex" />
		<input type="hidden" id="applyLimitFor" value="${applyLimitFor}" name="<portlet:namespace/>applyLimitFor" />
		<input type="hidden" id="roleId" value="${roleId}" name="<portlet:namespace/>roleId" />
		<input type="hidden" id="limitConfiguration" value="" name="<portlet:namespace/>limitConfiguration" />
		
		<table class="taglib-search-iterator">
			<alepo-core:tr>
				<alepo-core:td>
					<label style="margin-left:50px;"><alepo-core:message key="APPLY_LIMIT_FOR"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<label style="text-align:left;"><alepo-core:message key="${applyLimitForLabel}"/></label>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr class="systemUserRoleTR">
				<alepo-core:td>
					<label><alepo-core:message key="SYSTEM_USER_ROLE"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<label style="text-align:left;">${roleName}</label>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td colspan="2"> 
					<br/>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td rowspan="3" style="vertical-align: top;">
					<label style="vertical-align: top;" for="limitForRole"><alepo-core:message key="ROLE"/></label>
					<label style="vertical-align: top;" for="limitForCustomer"><alepo-core:message key="CUSTOMER"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<input type="radio" id="notAllowed" value="0" onclick="chkLimits(this)" name="<portlet:namespace/>limitType">
					<label style="display:inline;vertical-align: top;">
						<alepo-core:message key="IS_NOT_PERMITTED_TO_PERFORM_THIS_OPERATION"/>
					</label>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<input type="radio" id="alwaysAllow" value="1" onclick="chkLimits(this)" name="<portlet:namespace/>limitType"> 
					<label style="display:inline;vertical-align: top;margin-right:50px;">
						<alepo-core:message key="CAN_PERFORM_THIS_OPERATION_ANY_NUMBER_OF_TIMES"/>
					</label>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<input type="radio" id="limitBased" value="2"  onclick="chkLimits(this)" name="<portlet:namespace/>limitType">
					<label style="display:inline;vertical-align: top;">
						<alepo-core:message key="CAN_PERFORM_THIS_OPERATIONS_WITH_LIMITS"/>
					</label>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td colspan="2"> 
					<br/>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr class="limitTable">
				<alepo-core:td><label><alepo-core:message key="LIMIT_PER_DAY"/></label></alepo-core:td>
				<alepo-core:td> 
					<alepo-core:input type="text" id="dailyLimitVal" class="digits" name="dailyLimitVal"/> 
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr class="limitTable">
				<alepo-core:td><label><alepo-core:message key="LIMIT_PER_WEEK"/></label></alepo-core:td>
				<alepo-core:td> 
					<alepo-core:input type="text" id="weeklyLimitVal" class="digits" name="weeklyLimitVal"/> 
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr class="limitTable">
				<alepo-core:td><label><alepo-core:message key="LIMIT_PER_MONTH"/></label></alepo-core:td>
				<alepo-core:td> 
					<alepo-core:input type="text" id="monthlyLimitVal" class="digits" name="monthlyLimitVal"/> 
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr class="limitTable yearLimitTR">
				<alepo-core:td><label><alepo-core:message key="LIMIT_PER_YEAR"/></label></alepo-core:td>
				<alepo-core:td> 
					<alepo-core:input type="text" id="yearlyLimitVal" class="digits" name="yearlyLimitVal"/> 
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="description">
				<alepo-core:td style="vertical-align: top;">
					<label><alepo-core:message key="DESCRIPTION" dependson="description"/></label>
				</alepo-core:td>
				<alepo-core:td colspan="2" style="display: inline-block; margin-right: 4em;">
					<alepo-core:textarea name="description" class="description" maxlength="510" dependson="description" cols="10" rows="1">
					</alepo-core:textarea>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input class="update-button updateOperationLimit" type="submit" onclick=" return chkLimitconfigEdit()" value="<alepo-core:message key="Update" />" /> 
			<input class="roleConfigReset reset-button" type="reset" value="<alepo-core:message key="Reset" />" />
			<input type="button"  class="cancel-button" value="<alepo-core:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
		</div>
	</form>
</fieldset>