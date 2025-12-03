<%@include file="../init.jsp"%>

<%

List<EventType> eventType = EventTypeLocalServiceUtil.getEventTypes(0,EventTypeLocalServiceUtil.getEventTypesCount());
Map<String, String> eventTypeMap = new HashMap<String, String>();
for(EventType et: eventType) {
	String key = String.valueOf(et.getEventtypeid());
	String value = et.getTypename();
	eventTypeMap.put(key,value);
}

	String strutsPath = "/notify/event_action";
	actionURL.setParameter("mvcPath", "/events/event_view.jsp");
	actionURL.setParameter("CMD", "deleteNotificationEvent");
	actionURL.setParameter("ENTITY", Event.class.getName());

	
	
  StringBuilder templatePath = new StringBuilder(); 
  templatePath.append(renderResponse.createResourceURL()+"&");
  templatePath.append("iDisplayLength=1&");
  templatePath.append("modelClass="+Event.class.getName()+"&");    
  templatePath.append("sColumns=EVENTNAME%2CEVENTTYPE%2CSENTFROM%2CSUBJECT%2CAFTERSC%2CBEFORESC%2CCONTENTS%2Ccustom1%2Ccustom2%2Ccustom3%2Ccustom4%2CISUPDATABLEBYCUSTOMER%2CDISPLAYNAME%2CEVENTCATEGORY%2CEVENTINDEX&");    
  templatePath.append("appFilter=eventname:");
  
  
  
  StringBuilder templatePath1 = new StringBuilder(); 
  templatePath1.append(renderResponse.createResourceURL()+"&");
  templatePath1.append("iDisplayLength=1&");
  templatePath1.append("modelClass="+EventType.class.getName()+"&");    
  templatePath1.append("sColumns=eventtypeid%2Chtmlcontents%2Cfieldconfig&");    
  templatePath1.append("appFilter=eventtypeid:");
  
%>

<script type="text/javascript">

jQuery(document).ready(function() {
	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
}); 
var scheduledEvents =new Array();
<%
List<SchedulerRequestNotification> scheduledEvents = NotificationSchedulerFactory.getInstance().getScheduledEvents();
	for (SchedulerRequestNotification sReq : scheduledEvents)
                {
			org.json.JSONObject json = new org.json.JSONObject(sReq.getMessageBodyMap());
                    String eventId= (String)json.get("EventId");
%>
			scheduledEvents.push('<%=eventId%>');
<%	} %>

var titleLength = '';

<%
	String inAppNotificationTitleLength = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","InAppNotificationTitleLength");
	if (inAppNotificationTitleLength == null || inAppNotificationTitleLength.isEmpty()) {
		inAppNotificationTitleLength = "1000";
	}
%>
	titleLength = <%=inAppNotificationTitleLength%>;

	jQuery(document).ready(function() {	
		jQuery("#eventtype").change(function(){
				loadFieldInfo(jQuery(this).val());
		});
	});
	var tinymceid = 'contents';
	function editEvent(id){
		var path = '<%=templatePath%>'+id;
		jQuery.getJSON( path, null, function (json) { 	
			
			//var path1 = '<%=templatePath1%>'+json.aaData[0][1];
			//jQuery.getJSON( path1, null, function (json1) {
				//alert(json1.aaData[0][2]);
				//var obj = jQuery.parseJSON(json1.aaData[0][2]);
				//alert(obj.From.label)
				loadFieldInfo(json.aaData[0][1]);			
				jQuery("input[name=<portlet:namespace/>eventname]").attr('readonly','readonly');
				jQuery("select[name=<portlet:namespace/>eventtype]").val(json.aaData[0][1]);				
				jQuery("select[name=<portlet:namespace/>eventtype]").css("display","none").next().html("<input type='text' class='form-control' readonly='readonly' value='"+jQuery("select[name=<portlet:namespace/>eventtype] :selected").text()+"' />");				
				
				
				jQuery("input[name=<portlet:namespace/>eventname]").val(json.aaData[0][0]);
				jQuery("input[name=<portlet:namespace/>sentfrom]").val(json.aaData[0][2]);
				jQuery("input[name=<portlet:namespace/>subject]").val(json.aaData[0][3]);
				jQuery("input[name=<portlet:namespace/>custom1]").val(json.aaData[0][7]);
				jQuery("input[name=<portlet:namespace/>custom2]").val(json.aaData[0][8]);
				jQuery("input[name=<portlet:namespace/>custom3]").val(json.aaData[0][9]);
				jQuery("input[name=<portlet:namespace/>eventindex]").val(json.aaData[0][14]);
				
				validateNitificationPreferences(json);			   
				if(json.aaData[0][1] == 17 && json.aaData[0][10] != null)
				{
					jQuery("input[name=<portlet:namespace/>custom4]").val(json.aaData[0][10]);
				}
				 jQuery("input[name=<portlet:namespace/>beforesc]").val(json.aaData[0][5]);
				 jQuery("#<portlet:namespace/>beforescdiv").html(json.aaData[0][5]);
				 
				 jQuery("input[name=<portlet:namespace/>aftersc]").val(json.aaData[0][4]);
				 jQuery("#<portlet:namespace/>afterscdiv").html(json.aaData[0][4]);
				if($("#eventtype option:selected").attr("htmlEnable")==1){
						tinyMCE.execCommand('mceAddControl', false, tinymceid);								        
				}else{
					 if (tinyMCE.get(tinymceid)) {
				            tinyMCE.execCommand('mceRemoveControl', false, tinymceid); 
				     }	        
				}
				if (!tinyMCE.get(tinymceid)) {  					
					jQuery("textarea[name=<portlet:namespace/>contents]").val(json.aaData[0][6]);
				}else{
					tinyMCE.activeEditor.setContent(json.aaData[0][6]);
				}
				jQuery("input[type=submit]",$("#event-fm")).val("Update");
				jQuery("input[name=<portlet:namespace/>CMD]").val('updateNotificationEvent');
			//});
				 if ($("#eventtype").val() === 'email') {
				      $('#fromText').addClass('email');
				      $('#custom1').addClass('email');
				    } else {
				      $('#fromText').removeClass('email');
				      $('#custom1').removeClass('email');
				    }
			
			
		});
		return false;
		
	}
	
	function validateNitificationPreferences(json){
		if(eventTypesSupported.get($("#eventtype option:selected").text()))
		{			
			setDisplayForNotPreferences("");
			jQuery("input[name=<portlet:namespace/>isUpdatableByCustomer_checkBox]").attr('checked',("true"===json.aaData[0][11]));				
			jQuery("input[name=<portlet:namespace/>isUpdatableByCustomer]").val(json.aaData[0][11]);
			jQuery("input[name=<portlet:namespace/>displayName]").val(json.aaData[0][12]);
			jQuery("select[name=<portlet:namespace/>eventCategory]").val(json.aaData[0][13]);
		}
		else
		{
			setDisplayForNotPreferences("none");
		}
	}
	
	function loadFieldInfo(val){
		var isInAppEvent = false;
		if (22 == val) {
			isInAppEvent = true;
		}
		var path = '<%=templatePath1%>'+val;
		jQuery.getJSON( path, null, function (json) {
			var obj;
			try{
				obj = jQuery.parseJSON(json.aaData[0][2]);
			}catch(e){
				var temp = json.aaData[0][2];
				if (/\,(?=\s*?[\}\]])/.test(temp)) {
					// Remove trailing comma
					temp = temp.replace(/\,(?=\s*?[\}\]])/, '');
				}
				temp = temp.replace(/'/g, '"');
				obj = JSON.parse(temp);
			}
			jQuery(".fromLable").html(Liferay.Language.get(obj.from.label).replace(/_/g, " "));
	        jQuery(".subjectLable").html(Liferay.Language.get(obj.subject.label).replace(/_/g, " "));
	        jQuery(".contentsLable").html(Liferay.Language.get(obj.contents.label).replace(/_/g, " "));
	        jQuery(".custom1Field").html(Liferay.Language.get(obj.custom1.label).replace(/_/g, " "));
	        jQuery(".custom2Field").html(Liferay.Language.get(obj.custom2.label).replace(/_/g, " "));
	        jQuery(".custom3Field").html(Liferay.Language.get(obj.custom3.label).replace(/_/g, " "));
	  
			if(obj.from.enable !== 1) {
				jQuery("#fromField").hide();
			}
			else {
				jQuery("#fromField").show();
				if (isInAppEvent == true) {
					jQuery("#fromText").attr("required", true);
					jQuery("#fromText").attr("maxchars", titleLength);
		            jQuery("#fromText").attr("placeholder", Liferay.Language.get("Notification_Title").replace(/_/g, " "));
				} else {
					jQuery("#fromText").attr("required", false);
					jQuery("#fromText").removeAttr("maxchars");
					jQuery("#fromText").attr("placeholder", "");
				}
			}

			if(obj.subject.enable !== 1)
				jQuery("#subjectField").hide();
			else 
				jQuery("#subjectField").show();
			
			if(obj.contents.enable !== 1) {
				jQuery("#contentsField").hide();
			}
			else {
				jQuery("#contentsField").show();
			}
			
			if(obj.custom1.enable !== 1)
				jQuery("#custom1Field").hide();
			else {
				jQuery("#custom1Field").show();	
				if (isInAppEvent == true) {
					jQuery("#custom1").attr("required", true);
		            jQuery("#custom1").attr("placeholder", Liferay.Language.get("Notification_Redirect_URL").replace(/_/g, " "));

				} else {
					jQuery("#custom1").attr("required", false);
					jQuery("#custom1").attr("placeholder", "");
				}
			}
			
			if(obj.custom2.enable !== 1)
				jQuery("#custom2Field").hide();
			else {
				jQuery("#custom2Field").show();
				if (isInAppEvent == true) {
					jQuery("#custom2").attr("required", true);
		            jQuery("#custom2").attr("placeholder", Liferay.Language.get("Notification_Icon_Image_Path").replace(/_/g, " "));
				} else {
					jQuery("#custom2").attr("required", false);
					jQuery("#custom2").attr("placeholder", "");
				}
			}
			
			if(obj.custom3.enable !== 1)
				jQuery("#custom3Field").hide();
			else {
				jQuery("#custom3Field").show();				
			}
			
			if (obj.custom4 != null && obj.custom4.enable == 1) 
			{
				jQuery("#custom4Field").show();
	            jQuery(".custom4Field").html(Liferay.Language.get(obj.custom4.label).replace(/_/g, " "));
				if (jQuery("#custom4").val() == null || jQuery("#custom4").val() == "") 
				{
					if(obj.custom4.defaultValue !=null){
						jQuery(".custom4Field").html(Liferay.Language.get(obj.custom4.label));	
					}else{
						jQuery("#custom4").val(0);
					}
				}
			} 
			else 
			{
				jQuery("#custom4Field").hide();
				jQuery("#custom4").val("");
			}
		});
		
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableEvent"	
	datatableColumns="checkbox,
	table.event.eventname,
	table.event.sentfrom,
	table.eventtype.typeName,
	table.event.eventindex,
	"
	searchColumns="
		table.event.eventname,
		table.eventtype.EVENTTYPEID"
	queryId="notification.event_list" 	
	languageKeyPrefix="EVENT"
	sortedColumnIndex="0,1"
	aaSorting="[[ 0, 'asc' ]]"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="false"
	addVisible="false"
	hiddenColumnsIndex="4"
	entityClass="<%=Event.class.getName()%>">

	<searchColumnValues columnName="table.eventtype.EVENTTYPEID">
			[multiselect]<%=SearchCriteriasHelper.getCriteriaByMap(eventTypeMap, true)%> 
	</searchColumnValues>
	
	<fnrender columnIndex="1">
			return '<a href=\'#\' onclick=\'return editEvent("'+row['eventname']+'")\' >'+row['eventname']+'</a>';
 	</fnrender>
 	
 	<fnrender columnIndex="0">
 			var checkboxHtml ='-';
			if(!($.inArray(row['eventname'],scheduledEvents) > -1)){						
			 checkboxHtml ='<input type="checkbox" name="deleteItem" value="'+ row['eventindex'] + '" onClick="checkAllRev(\'deleteItem\',\'check\',\'oTableEvent_delete-button\',\'oTableEvent-table\');" />';
           	}

           	return checkboxHtml;
 	</fnrender>

	<actionHTML>
			<button id="deleteButton" type="button" class="delete-button oTableEvent_delete-button float-right" onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', oTableEvent, 'oTableEvent-list', '', 'json');" style="display: none;">
                <i class="fa-regular fa-trash-can btn-icon" aria-hidden="true"></i>
                <liferay-ui:message key="EVENT_DELETE"/>
            </button>
	</actionHTML> 
	
</alepo-datatable:datatable>	
<style>
.card{
	border-radius: 15px 15px 15px 15px !important;
}
</style>
