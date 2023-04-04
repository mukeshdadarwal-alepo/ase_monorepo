<jsp:directive.include file="../init.jsp" />

<%	Log logger = LogFactoryUtil.getLog("holidaypolicy_form.jsp");
	HolidayPolicy holidayPolicy = null ; 
	long recId = GetterUtil.getLong(request.getParameter("recId"));
	
	logger.info("RecordIDDDDDDDD" +recId);
	
	actionURL.setParameter("Entity", HolidayPolicy.class.getName());
	renderURL.setParameter("mvcPath", "/holidaypolicy/holidaypolicy_list.jsp");
	
	if(recId == 0L)
	{
	    actionURL.setParameter("CMD", "addHolidayPolicy");
		holidayPolicy = HolidayPolicyLocalServiceUtil.createHolidayPolicy(recId);
		logger.debug("holidayPolicy is " +holidayPolicy);
	}	
	else
	{
	    actionURL.setParameter("CMD", "updateHolidayPolicy");
		holidayPolicy = HolidayPolicyLocalServiceUtil.getHolidayPolicy(recId);
	}
	request.setAttribute("holidayPolicy", holidayPolicy);
%>

<script type="text/javascript">
 	var recId = "<%=recId%>"
	jQuery(document).ready(function()
	{
		if(recId != 0)
	 	{
			$("#holidayPolicyName").attr('readonly','readonly');
	 	}
		makeAjaxSubmit("alepo-holidaypolicy-fm", false, true);	
	});
		
	function navigateToListPage()
	{
		location.href='<%=renderURL.toString()%>';
	}

	function onSuccessExecute(data) 
	{
		$('#reset-button').hide();
		var holidayPolicyIndex = data.entity.HolidayPolicyIndex;
	    $("#holidayPolicyIndexId").val(holidayPolicyIndex);
	    $('.add-button').removeAttr("disabled");
	    $("#holidayPolicyName").attr('readonly','readonly');
	    jQuery("label[for='holidayPolicy']").html($("#holidayPolicyName").val());
	    oTablePublicHolidays.fnDraw(true);
	}
</script>

<form id="alepo-holidaypolicy-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<input type="hidden"  id="holidayPolicyIndex" name="<portlet:namespace/>holidayPolicyIndex" value="${holidayPolicy.holidayPolicyIndex}" />
	<fieldset>
		<legend> <big><liferay-ui:message key="HOLIDAY_POLICY"/> </big> </legend>
			<div class="colapse-section">
				<table class="taglib-search-iterator" width="90%">
					<alepo-core:tr dependson="holidayPolicyName">
						<alepo-core:td >
							<label><alepo-core:message key="HOLIDAY_POLICY_NAME" dependson="holidayPolicyName"/></label>
						</alepo-core:td>
						<alepo-core:td style="display: inline-block; margin-right: 72em;">
							<alepo-core:input type="text" id="holidayPolicyName" name="holidayPolicyName"  size="39" value="${holidayPolicy.holidayPolicyName}" maxlength="32"  class=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="description">
						<alepo-core:td>
							<label><alepo-core:message key="HOLIDAY_POLICY_DESCRIPTION" dependson="description"/></label>
						</alepo-core:td>
						<alepo-core:td style="display: inline-block; margin-right: 72em;">
							<alepo-core:textarea name="description" maxlength="64" class="" >${holidayPolicy.description}</alepo-core:textarea>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
				<br />
				<hr>
				<br />
				<div class="actions">
					
				<%if(recId == 0L){%>
					<alepo-core:submit id="save-button"  languageKey="SAVE" class="add-button" dependson="save-holidaypolicy-button"/>
					<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />" onclick="resetForm('alepo-holidaypolicy-fm');" />
				<%}else {%>
					<alepo-core:submit id="save-button"  languageKey="UPDATE" class="add-button" dependson="update-holidaypolicy-button"/>
				<%} %>
					<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="navigateToListPage()"/>
				</div>
				
		</div>
	</fieldset>
</form>
<table class="taglib-search-iterator">
	<alepo-core:tr>
		<alepo-core:td>
		<%if(recId != 0L){%>
			&nbsp;&nbsp;<b><liferay-ui:message key="HOLIDAY_POLICY_NAME" /> </b>:&nbsp;<label><%=holidayPolicy.getHolidayPolicyName()%></label>
		<%}else{%>
			&nbsp;&nbsp;<b><liferay-ui:message key="HOLIDAY_POLICY_NAME" /> </b>:&nbsp;<label for="holidayPolicy"></label>
		<%}%>
		</alepo-core:td>
	</alepo-core:tr>
</table>
<input type="hidden" id="holidayPolicyIndexId" value="${holidayPolicy.holidayPolicyIndex}"/>
<fieldset>
	 <div class="colapse-section">
	 	//TODO:CRM - publicholidays/publicholidays_list.jsp portlet to be included
		 <%
		 holidayPolicy = HolidayPolicyLocalServiceUtil.getHolidayPolicy(1L);
		 %>
		 HolidayPolicyNameXXXZZZ : <%=holidayPolicy.getHolidayPolicyName() %>
	 </div>
</fieldset>