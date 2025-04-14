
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
	var parentEle = $("#oTableCampaignPreferences-table .results-header input[name=check]").parent();
	 var checkALLSlider = '<label class="switch mb-3">';
	 checkALLSlider += '<input type="checkbox" name="check" onclick="toggleAll(this,\'Campaign\');">';
	 checkALLSlider += '<div class="slider round"></div></label>';
	 parentEle.html(checkALLSlider);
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
	function toggleNotification(checkbox) {
        var isChecked = checkbox.checked;
        var isNotificationEnabled = isChecked ? 'true' : 'false';
        checkbox.setAttribute('isNotificationEnabled', isNotificationEnabled);
    }
	function toggleAll(obj,elementName) {
	    var isChecked = $('input[name=check]').prop('checked');
		$('input[type=checkbox][name="' + elementName + '_deleteItem"]').prop('checked', isChecked).each(function() {
			console.log('Name attribute value:', $(this).attr('name'));
			toggleNotification(this);
		});
	}
	
</script>


 <alepo-datatable:datatable tableIdentifier="oTableCampaignPreferences"
	datatableColumns="
	checkbox,
	channel.name"
	entityClass="<%=SubscriberNotificationPreferences.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=fetchPreferencesURL.toString() %>"
	languageKeyPrefix="UserNotificationPreferences"
	addVisible="false"  deleteVisible="false" aaSorting="[]">
	<fnrender columnIndex="0">
		if(row['checkbox'] === true) 
		{													
			return '<label class="switch">
			<input type="checkbox" name="Campaign_deleteItem"  onclick="checkAllRev(this,\'Campaign\');toggleNotification(this);" isNotificationEnabled="true" checked value='+row['name']+' category="'+category+'" >
			<div class="slider round"></div></label>';
		}else{
			return '<label class="switch">
			<input type="checkbox" name="Campaign_deleteItem" onclick="checkAllRev(this,\'Campaign\');toggleNotification(this);" isNotificationEnabled="false" value='+row['name']+' category="'+category+'" >
			<div class="slider round"></div></label>';
		}	
	</fnrender>
</alepo-datatable:datatable>

<div class="actions_Campaign" >
<span id="processing_Campaign">&nbsp;</span>
<hr>
<br>
<button type="submit" class="update-button" style="float:right;" onClick="UpdateMauticNotificationPreferences();"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE"/>
</button>
<button type="button" id="Campaign_Cancel" class="cancel-button"  style="float:right;" onclick="Liferay.Popup.close(this);" name="popup-close"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
</button>

</div>