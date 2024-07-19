<%@ include file="../init.jsp" %>

<%
	String eventType=ParamUtil.getString(request, "eventType");
	String pushVariables="appFilter=table.eventtype.TYPENAME:" +eventType;	
	String subscriberIndex = ParamUtil.getString(request, "subscriberIndex");
	String queryToProcess = "select SELECT_CLAUSE from  event join eventtype on event.EVENTTYPE= eventtype.EVENTTYPEID left join UserNotificationPreferences on event.EVENTNAME = UserNotificationPreferences.EVENTNAME and  UserNotificationPreferences.USERINDEX="+subscriberIndex+" where isUpdatableByCustomer =1  and WHERE_CLAUSE";
	String tableIdentifier = "oTableUserNotificationPreferences_"+eventType;
	Map<String, String> map = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationCategories");
    map.remove("");
	map.remove("All");
	
	PortletURL updatePreferencesURL =  PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
    updatePreferencesURL.setParameter("CMD","updateNotificationPreferences");   	
%>

<script type="text/javascript">

var updatePreferencesURL = '';
var subscriberIndex = '';

	 jQuery(document).ready(function(){        
		 updatePreferencesURL = '<%=updatePreferencesURL%>';
		 subscriberIndex = '<%=subscriberIndex%>';		 		 
		 TableToolsInit.oFeatures.bCsv=false;		
		 var parentEle = $("#oTableUserNotificationPreferences_<%=eventType%>-table .results-header input[name=check]").parent();
		 var checkALLHTML = parentEle.html();
		 var checkALLSlider = '<label class="switch">'
		 checkALLSlider += checkALLHTML;
		 checkALLSlider += '<div class="slider round"></div></label>';
		 parentEle.html(checkALLSlider);         
         validateSelectAll('<%=eventType%>');		 
	});	
	
	function validateSelectAll(eventType)
	{
		setTimeout(function(){ 
		var tableId = '#oTableUserNotificationPreferences_'+eventType+'-table';				
       checkAllRev($(tableId),eventType+'');
		}, 	1000);		
	}
		
		function UpdateNotificationPreferences(eventType)
		{
			$('#processing_'+eventType).addClass('processing');				
			var eventsTodelete = '';
			var eventsToAdd= '';
			var  name = 'input[name='+eventType+'_deleteItem]';
			var formId = '#oTableUserNotificationPreferences_'+eventType+'-list';		  
			$(formId+' '+name).each(function (index) {
				var eventName = $(this).val();
				if($(this).attr('isNotificationEnabled')=== 'false' && $(this).attr('checked'))
				{
				  eventsTodelete += eventName+",";
				}
				else if($(this).attr('isNotificationEnabled')=== 'true' && !$(this).attr('checked'))
				{
					eventsToAdd += eventName+",";
				}			  
			});
			if(eventsTodelete === '' && eventsToAdd === '')
			{
				alert('No change in notification preferences to update');
				$('#processing_'+eventType).removeClass('processing');					
				return;
			}			
		    var updateNotPreferencesURL =updatePreferencesURL+'&subscriberIndex='+subscriberIndex+'&eventsTodelete='+eventsTodelete+'&eventsToAdd='+eventsToAdd;
			executeUpdateRequest(updateNotPreferencesURL,formId,eventType);
		}

	function executeUpdateRequest(updatePreferencesURL,formId,eventType)
	{
		var searchIdentifier = '#oTableUserNotificationPreferences_'+eventType+'-search';	
		$.ajax({
				type: "POST",
				dataType: "json",
				url: updatePreferencesURL,				
				beforeSend: function(){						
				},
				success: function(json)
				{
					console.log(json);
					var msgString='<span class="response ';
					$('#processing_'+eventType).removeClass('processing');					
					if(json.statusCode == "0")
					{	
				         msgString +='portlet-msg-success"> ';
					}
					else
					{			
				       msgString+='portlet-msg-error"> ';					  	                
					} 
					msgString+=json.statusText+'</span>';					
					$(formId).before(msgString);								
					$(searchIdentifier+" .reset-button").click();
					$('.response').fadeOut(10000);															
				},
				error: function(data)
				{
					$('#processing_'+eventType).removeClass('processing');		
					var msgString='<span class="response portlet-msg-error">'+data.statusText+'</span>';
					$(formId).before(msgString);					
				},				
			}); 
	}

</script>

         <alepo-datatable:datatable tableIdentifier="<%=tableIdentifier%>"
	datatableColumns="
	checkbox,
	table.event.eventName,
	table.event.displayName,
	table.event.eventCategory,
	table.UserNotificationPreferences.USERINDEX"
	searchColumns="table.event.displayName,
	table.event.eventCategory"
	entityClass="<%=SubscriberNotificationPreferences.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	queryId="<%=queryToProcess%>"
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="UserNotificationPreferences"
	hiddenColumnsIndex="1,3,4" addVisible="false"  deleteVisible="false" >
	<searchColumnCriterias columnName="table.event.displayName">
	 eq=Is,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.event.eventCategory">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.event.eventCategory">
			   <%=SearchCriteriasHelper.getCriteriaByMap(map, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="5">        
		if(row['eventCategory'] === '') 
		{
			return '<label class="switch">		
				<input type="checkbox" name="<%=eventType%>_deleteItem"  onclick="checkAllRev(this,\'<%=eventType%>\');" isNotificationEnabled="true" checked value='+row['eventName']+' >
			  <div class="slider round"></div></label>';
						
			
		}else{
			return '<label class="switch">		
				<input type="checkbox" name="<%=eventType%>_deleteItem" onclick="checkAllRev(this,\'<%=eventType%>\');" isNotificationEnabled="false" value='+row['eventName']+' >
			  <div class="slider round"></div></label>';
		}			
	</fnrender>	
	
</alepo-datatable:datatable>
<div class="actions_<%=eventType%>" >
<span id="processing_<%=eventType%>">&nbsp;</span>
<hr>
<br>
<button type="submit" class="update-button" style="float:right;" onClick="UpdateNotificationPreferences('<%=eventType%>');"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE"/>
</button>
<button type="button" class="cancel-button" style="float:right;" onclick="Liferay.Popup.close(this);" name="popup-close"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
</button>
</div>