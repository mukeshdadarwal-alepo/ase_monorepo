<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.se.workflow.utils.AjaxHelper" />
<jsp:directive.page import="com.alepo.se.crm.rc.model.PublicHolidays" />
<jsp:directive.page import="com.alepo.se.crm.rc.service.PublicHolidaysLocalServiceUtil" />
<jsp:directive.page import="com.alepo.se.crm.rc.model.HolidayPolicy" />
<jsp:directive.page import="com.alepo.se.crm.rc.service.HolidayPolicyLocalServiceUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.liferay.portal.kernel.util.DateUtil" />
<jsp:directive.page import="java.util.Date" />

<% 	
	String date = "";
	String holidayDate= ""; 
	long holidayPolicyIndex =0L;
	HolidayPolicy holidayPolicy = null;
	PublicHolidays publicHolidaysObj = null;
	String strutsPath = "/ase/publicholidays_view";
	
	holidayPolicyIndex = GetterUtil.getLong(request.getParameter("recordId"));
	holidayPolicy = HolidayPolicyLocalServiceUtil.getHolidayPolicy(holidayPolicyIndex);
	
	long recordId = GetterUtil.getLong(request.getParameter("recId"));

	actionURL.setParameter("ENTITY", PublicHolidays.class.getName());
	actionURL.setParameter("struts_action", strutsPath);
	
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
		makeAjaxSubmit("alepo-publicholidays-fm", true, true);	
	});

</script>
<form id="alepo-publicholidays-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">	
	<input type="hidden" name="<portlet:namespace/>publicHolidayIndex" value="<%=publicHolidaysObj.getPublicHolidayIndex()%>">
	<fieldset>
		<div class="colapse-section">
			<table class="taglib-search-iterator" width="90%">
				<alepo-core:tr dependson="holidayPolicyIndex">
					<alepo-core:td>
						<label><alepo-core:message key="HOLIDAY_POLICY_NAME" dependson="holidayPolicyIndex"/></label>
					</alepo-core:td>
					<alepo-core:td>
						<input  id="holidayPolicyIndexHidden" type="hidden" name="holidayPolicyIndex" value="${holidayPolicy.holidayPolicyIndex}"/>
						${holidayPolicy.holidayPolicyName}
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="holidayTitle">
					<alepo-core:td>
						<label><alepo-core:message key="PUBLICHOLIDAY_TITLE" dependson="holidayTitle"/></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="text" name="holidayTitle" value="${publicHolidaysObj.holidayTitle}"></alepo-core:input>
					</alepo-core:td>
				</alepo-core:tr> 
				<alepo-core:tr dependson="holidayDate">
					<alepo-core:td>
						<label><alepo-core:message key="PUBLICHOLIDAY_DATE" dependson="holidayDate"/></label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="text" name="holidayDate" readonly="readonly" size="20" id="holidayDate"  class="dateTime notPastDate" value="${date}"></alepo-core:input> 
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			<br />
			<hr>
			<br />
			<div class="actions">
			<%if(recordId == 0L){%>
				<alepo-core:submit id="save-button"  languageKey="SAVE" class="add-button" dependson="save-publicholidays-button"/>
				<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />" onclick="resetForm('alepo-publicholidays-fm');" />
			<% }else {%>
				<alepo-core:submit id="save-button"  languageKey="UPDATE" class="add-button" dependson="update-publicholidays-button"/>
			<%} %>
				<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
			</div>
		</div>
	</fieldset>
</form>