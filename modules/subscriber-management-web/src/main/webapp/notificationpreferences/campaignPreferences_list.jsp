
<%@ include file="../init.jsp"%>
<%
	long timeStamp=new Date().getTime();
    String subscriberIndex = ParamUtil.getString(request, "subscriberIndex");
	
	PortletURL updatePreferencesURL =  PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
    updatePreferencesURL.setParameter("CMD","updateNotificationPreferences");
	
	PortletURL fetchPreferencesURL =  PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
    fetchPreferencesURL.setParameter("CMD","fetchPromotionalNotPreferences");
    fetchPreferencesURL.setParameter("subscriberIndex",subscriberIndex);	
%>
<link href="<%=ctxPath %>/360customerview/css/toggle-switch.css?t=<%=timeStamp %>" rel="stylesheet">
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/notificationpreferences/custom.js?<%=timeStamp %>"></script>
<script type="text/javascript">

var subscriberIndex = '<%=subscriberIndex%>';
var updatePreferencesURL = '<%=updatePreferencesURL%>';
var category='';
jQuery(document).ready(function() {
	 validateSelectAllC('Campaign');	 
});

function validateSelectAllC(eventType)
	{
		setTimeout(function(){ 
		var tableId = '#CampaignPreferences_MAUTIC-table';				
       checkAllRev($(tableId),eventType+'');
		}, 	2000);		
	}
	
function UpdateMauticNotificationPreferences()
{
			$('#processing_Campaign').addClass('processing');							
			var  name = 'input[name=Campaign_deleteItem]';
			var tableId = '#CampaignPreferences_MAUTIC-table';
            var notificationPreferences = [];
			var pos =0;
			$(tableId+' '+name).each(function (index) {
				var channel = $(this).val();
				 var prefs = JSON.parse('{}');
				if($(this).attr('isNotificationEnabled')=== 'false' && $(this).attr('checked'))
				{
				  prefs["isNotificationEnabled"]='true';
				  prefs["category"]=$(this).attr('category');
				  prefs["channel"]=channel;
				  notificationPreferences[pos]=prefs;
				  pos++;
				}
				else if($(this).attr('isNotificationEnabled')=== 'true' && !$(this).attr('checked'))
				{
				  prefs["isNotificationEnabled"]='false';
				  prefs["category"]=$(this).attr('category');
				  prefs["channel"]=channel;
				  notificationPreferences[pos]=prefs;
				  pos++;
				}			  
			});
			if(notificationPreferences.length == 0)
			{
				alert('No change in notification preferences to update');
				$('#processing_Campaign').removeClass('processing');					
				return;
			}			
		    var updateNotPreferencesURL =updatePreferencesURL+'&subscriberIndex='+subscriberIndex+'&mauticPreferences='+JSON.stringify(notificationPreferences);
			executeMauticUpdateRequest(updateNotPreferencesURL);
}

	function executeMauticUpdateRequest(updatePreferencesURL)
	{
		var tableId = '#CampaignPreferences_MAUTIC-list';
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
					$('#processing_Campaign').removeClass('processing');					
					if(json.statusCode == "0")
					{	
				         msgString +='portlet-msg-success"> ';
				         showSuccessAlert(formId, json.statusText);
					}
					else
					{			
						showErrorAlert(formId,data.statusText);				  	                
					} 
					showErrorAlert(formId,data.statusText);
					$(".actions_Campaign").attr("style","display:none;");	
				},
				error: function(data)
				{
					$('#processing_Campaign').removeClass('processing');		
					showErrorAlert(formId,data.statusText);
					$(".actions_Campaign").attr("style","display:none;");	
				},				
			}); 
	}
	
</script>


 <alepo-datatable:datatable tableIdentifier="oTableCampaignPreferences"
	datatableColumns="
	channel.preferences,
	channel.name"
	entityClass="<%=SubscriberNotificationPreferences.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=fetchPreferencesURL.toString() %>"
	languageKeyPrefix="UserNotificationPreferences"
	addVisible="false"  deleteVisible="false" >
	<fnrender columnIndex="0">
		if(row['preferences'] === true) 
		{													
			return '<label class="switch">
			<input type="checkbox" name="Campaign_deleteItem"  onclick="checkAllRev(this,\'Campaign\');toggleNotification(this);" isNotificationEnabled="true" checked value='+row['name']+' category="'+category+'" ><div class="slider round"></div></label>';
		}else{
			return '<label class="switch">
			<input type="checkbox" name="Campaign_deleteItem" onclick="checkAllRev(this,\'Campaign\');toggleNotification(this);" isNotificationEnabled="false" value='+row['name']+' category="'+category+'" ><div class="slider round"></div></label>';
		}	
	</fnrender>
</alepo-datatable:datatable>

<div class="actions_Campaign" >
<span id="processing_Campaign">&nbsp;</span>
<hr>
<br>
<input class="update-button" type="submit" style="float:right;" value="Update" onClick="UpdateMauticNotificationPreferences();" />
<input type="button" id="Campaign_Cancel" class="cancel-button" style="float:right;" value="Cancel" onclick="Liferay.Popup.close(this);" name="popup-close"/>
</div>