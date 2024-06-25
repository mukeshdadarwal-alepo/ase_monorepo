<jsp:directive.include file="../init.jsp" />
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>

<% 	
	String date = "";
	String holidayDate= ""; 
	long holidayPolicyIndex =0L;
	HolidayPolicy holidayPolicy = null;
	PublicHolidays publicHolidaysObj = null;
	
	holidayPolicyIndex = GetterUtil.getLong(request.getParameter("recordId"));
	holidayPolicy = HolidayPolicyLocalServiceUtil.getHolidayPolicy(holidayPolicyIndex);
	
	long recordId = GetterUtil.getLong(request.getParameter("recId"));

	actionURL.setParameter("ENTITY", PublicHolidays.class.getName());
	
	if(recordId == 0L)
	{
	    publicHolidaysObj = PublicHolidaysLocalServiceUtil.createPublicHolidays(recordId);
	    actionURL.setParameter("CMD", "addPublicHolidays");
	}
	else
	{
	    publicHolidaysObj = PublicHolidaysLocalServiceUtil.getPublicHolidays(recordId);
	    actionURL.setParameter("CMD", "updatePublicHolidays");
	}
	
	if(publicHolidaysObj.getHolidayDate()!= null){
	    date = DateUtil.getDate(publicHolidaysObj.getHolidayDate(), AjaxHelper.getAlepoDateFormat(), Locale.getDefault());
	}
	request.setAttribute("holidayPolicy", holidayPolicy);
	request.setAttribute("publicHolidaysObj", publicHolidaysObj);
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("date", date);
%>
<script>
	jQuery(document).ready(function()
	{
		makeAjaxSubmit("alepo-publicholidays-fm", false, true);	
		
		$(".datePicker").datepicker({
			showButtonPanel : true,
			changeMonth : true,
			changeYear : true,
			dateFormat : calendarDateFormat,
			buttonImageOnly: false,
			changeYear: true, 
	        yearRange: "1900:2100",
			minDate: new Date(),
		});
	});

</script>
<div class="container-fluid">
    <form id="alepo-publicholidays-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">	
	<input type="hidden" name="<portlet:namespace/>publicHolidayIndex" value="<%=publicHolidaysObj.getPublicHolidayIndex()%>">
    <div class="colapse-section">
            <div class="row px-4 taglib-search-iterator">
                <alepo-core:div dependson="holidayPolicyIndex" class="col-sm-12 pb-2">
                    <div class="row">
                        <label><alepo-core:message key="HOLIDAY_POLICY_NAME" dependson="holidayPolicyIndex"/></label> : 
						<input  id="holidayPolicyIndexHidden" type="hidden" name="holidayPolicyIndex" value="${holidayPolicy.holidayPolicyIndex}"/>
						${holidayPolicy.holidayPolicyName}
                    </div>
                </alepo-core:div>
                <alepo-core:div dependson="holidayTitle" class="col-sm-6 pb-2">
                    <div class="row">
						<label><alepo-core:message key="PUBLICHOLIDAY_TITLE" dependson="holidayTitle"/></label>
                    </div>
                    <div class="row">
                       	<alepo-core:input type="text" name="holidayTitle" value="${publicHolidaysObj.holidayTitle}"></alepo-core:input>
                    </div>
                </alepo-core:div>
               <alepo-core:div dependson="holidayDate" class="col-sm-6 pb-2">
                    <div class="row">
						<label><alepo-core:message key="PUBLICHOLIDAY_DATE" dependson="holidayDate"/></label>
                    </div>
                    <div class="row">
                       	<alepo-core:input type="text" name="holidayDate" readonly="readonly" size="20" id="holidayDate"  class="datePicker" value="${date}"></alepo-core:input> 
                    </div>
                </alepo-core:div>
        	</div>
        <br>
        <div class="actions alepo-card-footer pt-3 mr-0 pr-0">
           <%if(recordId == 0L){%>
				<button type="submit" id="save-button" class="add-button" dependson="save-publicholidays-button">
                  <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/>
                </button>
				<button type="button" id="reset-button" onclick="resetForm('alepo-publicholidays-fm');">
                  <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
                </button>
			<% }else {%>
				<button type="submit" id="save-button" class="add-button" dependson="update-publicholidays-button">
                  <i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key="UPDATE"/>
                </button>
			<%} %>
				<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);">
                  <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
                </button>
        </div>
    </div>
    </form>
</div>