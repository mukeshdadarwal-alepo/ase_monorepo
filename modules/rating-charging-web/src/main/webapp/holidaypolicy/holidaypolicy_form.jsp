<jsp:directive.include file="../init.jsp" />

<%	
	HolidayPolicy holidayPolicy = null ; 
	long recId = GetterUtil.getLong(request.getParameter("recId"));
	
	actionURL.setParameter("Entity", HolidayPolicy.class.getName());
	
	if(recId == 0L)
	{
	    actionURL.setParameter("CMD", "addHolidayPolicy");
		holidayPolicy = HolidayPolicyLocalServiceUtil.createHolidayPolicy(recId);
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
	    $("#holidayPolicyIndex").val(holidayPolicyIndex);
	    $('.add-button').removeAttr("disabled");
	    $("#holidayPolicyName").attr('readonly','readonly');
	    jQuery("label[for='holidayPolicy']").html($("#holidayPolicyName").val());
	    oTablePublicHolidays.draw(true);
	}
</script>

<div class="card">
    <form id="alepo-holidaypolicy-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
    <input type="hidden"  id="holidayPolicyIndex" name="<portlet:namespace/>holidayPolicyIndex" value="${holidayPolicy.holidayPolicyIndex}" />
    <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="HOLIDAY_POLICY"/></h4>
    <div class="colapse-section">
        <div class="alepo-card-body border-bottom card-border-color">
            <div class="row px-4 taglib-search-iterator">
                <alepo-core:div class="col-md-6 pb-2" dependson="holidayPolicyName">
                    <div class="row">
                        <label><alepo-core:message key="HOLIDAY_POLICY_NAME" dependson="holidayPolicyName"/></label>
                    </div>
                    <div class="row">
						<alepo-core:input type="text" id="holidayPolicyName" name="holidayPolicyName"  size="39" value="${holidayPolicy.holidayPolicyName}" maxlength="32"  class=""/>
                    </div>
                </alepo-core:div>
                <alepo-core:div dependson="description" class="col-md-6 pb-2">
                    <div class="row">
						<label><alepo-core:message key="HOLIDAY_POLICY_DESCRIPTION" dependson="description"/></label>
                    </div>
                    <div class="row">
                       	<alepo-core:textarea name="description" maxlength="64" class="" >${holidayPolicy.description}</alepo-core:textarea>
                    </div>
                </alepo-core:div>
              </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <%if(recId == 0L){%>
					<alepo-core:submit id="save-button"  languageKey="SAVE" class="add-button" dependson="save-holidaypolicy-button"/>
					<button type="button" id="reset-button" onclick="resetForm('alepo-holidaypolicy-fm');">
                      <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
                    </button>
				<%}else {%>
					<button type="submit" id="save-button" class="add-button" dependson="update-holidaypolicy-button">
                      <i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key="UPDATE"/>
                    </button>
				<%} %>
					<button type="button" class="cancel-button" onclick="navigateToListPage()">
                      <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/>
                    </button>
        </div>
    </div>
    </form>
</div>
<div class="taglib-search-iterator">
<alepo-core:div class="row">
	<alepo-core:div class="col-md-12 pb-2">
		<%if(recId != 0L){%>
			<b><liferay-ui:message key="HOLIDAY_POLICY_NAME" /> </b>:&nbsp;<label><%=holidayPolicy.getHolidayPolicyName()%></label>
		<%}else{%>
			<b><liferay-ui:message key="HOLIDAY_POLICY_NAME" /> </b>:&nbsp;<label for="holidayPolicy"></label>
		<%}%>
	</alepo-core:div>
</alepo-core:div>
</div>
<div class="colapse-section">
	 <jsp:include page="/publicholidays/publicholidays_list.jsp"></jsp:include>
</div>