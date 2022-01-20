<%@page import="com.alepo.product.ase.model.Event"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>


<%
	//added ajax specific code
	String strutsActionPath = "/notify/scheduler_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("CMD", "AddUpdateJob");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	List eventNames =null;
	DynamicQuery query1 =DynamicQueryFactoryUtil.forClass(EventType.class).add(PropertyFactoryUtil.forName("typename").eq("SCHEDULER"));
	List eventypes = EventTypeLocalServiceUtil.dynamicQuery(query1);
	if(eventypes!=null && eventypes.size()>0){
		int eventId = ((EventType)eventypes.get(0)).getEventtypeid();
		DynamicQuery query2 = DynamicQueryFactoryUtil.forClass(Event.class).add(PropertyFactoryUtil.forName("eventtype").eq(eventId));
		eventNames = EventLocalServiceUtil.dynamicQuery(query2.addOrder(OrderFactoryUtil.asc("eventname")));
	}
	
	String portletId = "CronBuilder_WAR_notification5231";
	long plidVal = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
	
	String schedularViewPortletId = "SchedulerView_WAR_notification5231";
	long schedularPlidVal = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), schedularViewPortletId);
%>
<script type="text/javascript">
	// Ajax function for duplicacy check
	jQuery(document).ready(function() {		
		makeAjaxSubmit('scheduler-fm',true,true);
	});
	
	function onSuccessExecute(data){		
		oTableevent.fnDraw(false);
	}
	
	function validateDate(formId){
		if($('#' + formId).valid()){
			var currentDate=new Date();
			var currentTime = Math.floor(currentDate.getTime()/1000);
			var startDateVal = Math.floor(Date.parse($('[name=<portlet:namespace/>startDate]', '#'+formId).val()).getTime()/1000);
			var endDateVal = Math.floor(Date.parse($('[name=<portlet:namespace/>endDate]', '#'+formId).val()).getTime()/1000);
			if(endDateVal <= startDateVal)
			{
				alert("Expiration Date should be greater than Start Date");
				return false;
			}
			else
			{
				return true;
			}
		}
		return false;
	}
	function resetPrevField(field){
		$(field).prev().prev().val("");
	}
	function viewBuildPopup(){
		popup('Build Cron Expression','<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidVal %>" 
					portletName="CronBuilder_WAR_notification5231">
						<liferay-portlet:param name="struts_action" value="/notify/cronbuilder_action" />
						<liferay-portlet:param name="popupMode" value="true"/>
						<liferay-portlet:param name="assignField" value="[name=_SchedulerView_WAR_notification5231_cronText]"/>						
					</liferay-portlet:renderURL >');
	}
	function viewHelpPopup(){
		popup('Help','<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=schedularPlidVal %>" 
				portletName="SchedulerView_WAR_notification5231">
					<liferay-portlet:param name="struts_action" value="/notify/cronbuilder_action" />
					<liferay-portlet:param name="CMD" value="help" />
					<liferay-portlet:param name="popupMode" value="true"/>
				</liferay-portlet:renderURL >');
}
</script> 
	

	

<form id="scheduler-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<legend><liferay-ui:message key="EVENT_SCHEDULE_ACTIONS" /></legend>	
	<br/>
	<table class="taglib-search-iterator" width="60%">
		<tr>
			<td width="100"><label><liferay-ui:message key="EVENT"/><font color="red">*</font></label></td>
			<td>
				<select name="<portlet:namespace/>eventName" class="required">
					<option value="">-- Select --</option>
					<%
						if(eventNames!=null){
						    for(Object eventObj :eventNames){
						        Event event = (Event)eventObj;
					%>
						<option value="<%=event.getEventname()%>"><%=event.getEventname()%></option>
					<%}} %>
				</select>		
			</td>
		</tr>	
		
		<tr>
			<td><label><liferay-ui:message key="CRON_TEXT"/><font color="red">*</font></label></td>
			<td>
				<input type="text" name="<portlet:namespace/>cronText" size="20"  class="required">
				<input type="button" value="Build" onclick='viewBuildPopup();	return false;' /> 
				<input type="button" value="Help" onclick='viewHelpPopup();	return false;' /> 
			</td>
		</tr>			
		<tr>
			<td><label><liferay-ui:message key="START_DATE"/><font color="red">*</font></label></td>
			<td><input type="text" size="20" class="dateTime required" readonly="readonly"  name="<portlet:namespace/>startDate" size="15"><a href="#" onclick="resetPrevField(this)">Clear</></a></td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="END_DATE"/><font color="red">*</font></label></td>
			<td><input type="text" size="20" class="dateTime required" readonly="readonly" name="<portlet:namespace/>endDate" size="15"><a href="#" onclick="resetPrevField(this)">Clear</></a></td>
		</tr>		
	</table>
	<br/>
	<hr/>
	<br/>
	<div class="actions">
		<input type="submit" class="save-button" value="Save" onclick="return validateDate('scheduler-fm');"/>
		<input type="hidden" id="eventtypeid" name="<portlet:namespace/>jobName" value="" />
		<input id="reset-button" type="reset" value="Reset">
	</div>
			
</form>



