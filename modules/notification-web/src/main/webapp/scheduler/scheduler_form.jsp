<%@ include file="../init.jsp" %>
<%
	//added ajax specific code
	String strutsActionPath = "/notify/scheduler_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("CMD", "AddUpdateJob");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	List eventNames =null;
	DynamicQuery query1 = EventTypeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("typename").eq("SCHEDULER"));
	List eventypes = EventTypeLocalServiceUtil.dynamicQuery(query1);
	if(eventypes!=null && eventypes.size()>0){
		int eventId = ((EventType)eventypes.get(0)).getEventtypeid();
		DynamicQuery query2 = EventLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("eventtype").eq(eventId));
		eventNames = EventLocalServiceUtil.dynamicQuery(query2.addOrder(OrderFactoryUtil.asc("eventname")));
	}
	
	String cronPortletId = "CronBuilder_WAR_notification";
	long plidVal = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), cronPortletId);
	
	PortletURL cronBuilderRenderURL = renderResponse.createRenderURL();
	cronBuilderRenderURL.setWindowState(LiferayWindowState.POP_UP);
	cronBuilderRenderURL.setParameter("plid", String.valueOf(plidVal));
	cronBuilderRenderURL.setParameter("portletName", cronPortletId);
	cronBuilderRenderURL.setParameter("mvcPath", "/cronbuilder/cronbuilder_view.jsp");
	cronBuilderRenderURL.setParameter("popupMode", "true");
	cronBuilderRenderURL.setParameter("assignField", "[name=_SchedulerView_WAR_notification_cronText]");
	
	String schedularViewPortletId = "SchedulerView_WAR_notification";
	long schedularPlidVal = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), schedularViewPortletId);
	
	PortletURL helpPopupRenderURL = renderResponse.createRenderURL();
	helpPopupRenderURL.setWindowState(LiferayWindowState.POP_UP);
	helpPopupRenderURL.setParameter("mvcPath", "/scheduler/scheduler_help.jsp");
	helpPopupRenderURL.setParameter("popupMode", "true");
	helpPopupRenderURL.setParameter("CMD", "help");
	
%>
<script type="text/javascript">
	// Ajax function for duplicacy check
	jQuery(document).ready(function() {		
		makeAjaxSubmit('scheduler-fm',true,true);
		
		// Force datetime picker initialization for scheduler form
		initializeDateTimePickers();
	});
	
	function initializeDateTimePickers() {
		// Ensure scheduler form always uses datetime picker with time support
		jQuery('#scheduler-fm .dateTime').each(function() {
			var $this = jQuery(this);
			
			// Remove any existing datepicker/datetimepicker
			if ($this.hasClass('hasDatepicker')) {
				$this.datepicker('destroy');
			}
			
			// Initialize as datetime picker with time support
			$this.datetimepicker({
				showButtonPanel: true,
				dateFormat: calendarDateFormat,
				buttonImageOnly: false,
				yearRange: "1900:2100",
				onSelect: function(selectedDate) {
					if (selectedDate != "") {
						const currentDate = new Date();
						const $this = jQuery(this);
						var hour = jQuery('.ui-datepicker .dateimepicker-hour :selected').val() || currentDate.getHours();
						var minutes = jQuery('.ui-datepicker .dateimepicker-minuts :selected').val() || currentDate.getMinutes();
						var seconds = jQuery('.ui-datepicker .dateimepicker-second :selected').val() || currentDate.getSeconds();

						var clickedElement = event.target;
						var dataHandlerValue = clickedElement.getAttribute('data-handler');

						if (dataHandlerValue && dataHandlerValue === 'today') {
							hour = currentDate.getHours();
							minutes = currentDate.getMinutes();
							seconds = currentDate.getSeconds();
						}

						var hourString = hour.toString().padStart(2, '0');
						var minString = minutes.toString().padStart(2, '0');
						var secondString = seconds.toString().padStart(2, '0');

						jQuery('.ui-datepicker .dateimepicker-hour').val(hourString);
						jQuery('.ui-datepicker .dateimepicker-minuts').val(minString);
						jQuery('.ui-datepicker .dateimepicker-second').val(secondString);
						var time = hourString + ":" + minString + ":" + secondString;
						var fullDateTime = selectedDate + " " + time;

						// Update input value
						$this.val(fullDateTime);
						$this.attr('value', fullDateTime);
						$this.trigger('change');
					} else {
						jQuery(this).val("").attr('value', '');
					}
				},
				onClose: function(selectedDate, inst) {
					const $this = jQuery(this);
					setTimeout(() => {
						$this.datetimepicker('hide');
						$this.blur();
					}, 10);
				}
			});
		});
	}
	
	function onSuccessExecute(data){		
		oTableScheduler.draw(true);
	}
	
	function validateDate(formId){
		if($('#' + formId).valid()){
			var startDateStr = $('[name="<portlet:namespace/>startDate"]', '#'+formId).val();
			var endDateStr = $('[name="<portlet:namespace/>endDate"]', '#'+formId).val();
			
			if(startDateStr && endDateStr) {
				var startDateVal = Math.floor(new Date(startDateStr).getTime()/1000);
				var endDateVal = Math.floor(new Date(endDateStr).getTime()/1000);
				if(endDateVal <= startDateVal)
				{
					alert("Expiration Date should be greater than Start Date");
					return false;
				}
			}
			return true;
		}
		return false;
	}
	function resetPrevField(field){
		$(field).prev().val("");
	}
	function viewBuildPopup(){
		modalPopup("<liferay-ui:message key='Build_Cron_Expression'/>","<%=cronBuilderRenderURL.toString()%>", 850, 700, 'cronDialog');
	}
	function viewHelpPopup(){
		modalPopup("<liferay-ui:message key='PaymentGatewayConfig_HelpHeading'/>","<%=helpPopupRenderURL.toString()%>", 750, 700, 'helpDialog');
	}
</script> 

<div class="card">
<form id="scheduler-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="EVENT_SCHEDULE_ACTIONS" /></h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="EVENT"/><font color="red">*</font></label>
				</div>
				<div class="row">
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
				</div>
			</div>
			<div class="col-md-12 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="CRON_TEXT"/><font color="red">*</font></label>
				</div>
				<div class="row">
					<div class="col-md-6 px-0">
						<input type="text" name="<portlet:namespace/>cronText" size="20"  class="required">
					</div>
					<div class="col-md-1 px-0">
					<button class="edit-button" type="submit" onclick="viewBuildPopup();return false;"><i class="fa-sharp-duotone fa-solid fa-gear btn-icon"></i><liferay-ui:message key="BUILD" />
						</button>
					</div>
					<div class="col-md-1 px-0">
						<button class="edit-button" type="submit" onclick="viewHelpPopup();return false;"><i class="fa-solid fa-circle-info btn-icon"></i><liferay-ui:message key="PaymentGatewayConfig_HelpHeading" />
						</button>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="START_DATE"/><font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" size="20" class="dateTime required" readonly="readonly"  name="<portlet:namespace/>startDate" size="15"><a class="pt-2" href="#" onclick="resetPrevField(this)"><alepo-core:message key="CLEAR" /></a>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="END_DATE"/><font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" size="20" class="dateTime required" readonly="readonly" name="<portlet:namespace/>endDate" size="15"><a class="pt-2" href="#" onclick="resetPrevField(this)"><alepo-core:message key="CLEAR" /></a>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer mx-2">
		<button class="save-button" type="submit" onclick="return validateDate('scheduler-fm');"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
		</button>
		<input type="hidden" id="eventtypeid" name="<portlet:namespace/>jobName" value="" />
		<button id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
		</button>
	</div>
</form>
</div>
	

