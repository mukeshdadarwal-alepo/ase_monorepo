<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"/>
<jsp:directive.page import="com.alepo.product.ase.model.OperationLimits"/>
<jsp:directive.include file="../init.jsp"/>

<%
	actionURL.setParameter("struts_action", "/ase/imposerestriction_view");
	actionURL.setParameter("ENTITY", OperationLimits.class.getName());
	actionURL.setParameter("CMD", "addRoleLimit");
	
	String roleRequestName = GetterUtil.getString(request.getParameter("roleName"));
	Map<Long, String> applicationRoleMap = RoleBasedAccessUtility.getInstance().getRoleMap();
%>
 
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-operationLimit-fm', true, true);
		setApplyLimitType();
		$(".description").val("");
	});

	function chkLimits(i)
	{
		var limitTypeConfig = $(".applyLimitFor").val();
		if($(i).val() == 0) {
			clearLimitValues();
			$(".limitTable").hide();
		} else if($(i).val() == 1) {
			clearLimitValues();
			$(".limitTable").hide();
		} else if($(i).val() ==2) {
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
	
	function chkLimitconfig()
	{
		var fadeOutValue = 5000;
		var limitVal = $("input[name='<portlet:namespace/>limitType']:checked").val();
		var flag = true;
		var applyLimit = $(".applyLimitFor").val();
		if(applyLimit == 1) {
			$("#roleId").val("");
		} else {
			$("#roleId").val($("#systemRole").val());
		}
		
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
		$(".saveOperationLimit").hide();
		$(".roleConfigReset").click();
	}
	
	function setApplyLimitType()
	{
		var forSystemUser = "operationsEventIndex,applyLimitFor,roleId";
		var forCustomer = "operationsEventIndex,applyLimitFor";
		var applyLimit = $(".applyLimitFor").val();
		var limitValForType = $("input[name='limit']:checked").val();
		if(applyLimit == 1)
		{
			$(".systemUserRoleTR").hide();
			$(".yearLimitTR").hide();
			$('label[for="limitForCustomer"]').show();
			$('label[for="limitForRole"]').hide();
			$("#compositeUniqueCheckColumns").val(forCustomer);
			$("#roleId").val("");
		}
		else
		{
			$(".systemUserRoleTR").show();
			$('label[for="limitForRole"]').show();
			$('label[for="limitForCustomer"]').hide();
			$("#compositeUniqueCheckColumns").val(forSystemUser);
			$("#roleId").val($("#systemRole").val());
			if(limitValForType == 2)
			{
				$(".yearLimitTR").show();
			}
		}
	}
</script>
<fieldset>
	<form id="alepo-operationLimit-fm" action="<%=actionURL%>" method="POST">
		<input type="hidden" id="operationEventIndex" value="<%=ParamUtil.getString(request, "operationEventIndex") %>" class="number" name="<portlet:namespace/>operationsEventIndex" />
		<input type="hidden" id="limitConfiguration" value="" name="<portlet:namespace/>limitConfiguration" />
		<input type="hidden" id="compositeUniqueCheckColumns" value="" name="<portlet:namespace/>compositeUniqueCheckColumns" />
		<input type="hidden" id="roleId" value="" name="<portlet:namespace/>roleId" />
		
		<table class="taglib-search-iterator">
			<alepo-core:tr dependson="applyLimitFor">
				<alepo-core:td>
					<label style="margin-left:50px;"><alepo-core:message key="APPLY_LIMIT_FOR" dependson="applyLimitFor"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:select name="applyLimitFor" class="applyLimitFor" id="applyLimitFor" onChange="setApplyLimitType(this)" dependson="applyLimitFor">
						<option value="0"><alepo-core:message key="SYSTEM_USER"/></option>
						<option value="1"><alepo-core:message key="CUSTOMER"/></option>
					</alepo-core:select>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr class="systemUserRoleTR">
				<alepo-core:td>
					<label><alepo-core:message key="SYSTEM_USER_ROLE"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:select name="systemRole" id="systemRole" class="systemRole">
				<%	for (Long roleId : applicationRoleMap.keySet()) 
					{
				    	if(!("API".equalsIgnoreCase(applicationRoleMap.get(roleId))))
				    	{
				%>
							<option value="<%=roleId %>"><%=applicationRoleMap.get(roleId)%></option>
				<%		}
					} %>
					</alepo-core:select>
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
					<input type="radio" id="limitBased" checked="checked" value="2"  onclick="chkLimits(this)" name="<portlet:namespace/>limitType">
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
			<input type="submit" class="save-button saveOperationLimit" onclick=" return chkLimitconfig()" value="<alepo-core:message key="Save" />" /> 
			<input class="roleConfigReset reset-button" type="Reset" value="<alepo-core:message key="Reset" />" />
			<input type="button" class="cancel-button" value="<alepo-core:message key="CANCEL" />" onclick="Liferay.Popup.close(this);">
		</div>
	</form>
</fieldset>