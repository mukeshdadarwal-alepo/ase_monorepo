
<%@ include file="../init.jsp"%>
<%
    String subscriberIndex = ParamUtil.getString(request, "subscriberIndex");
	
	PortletURL updatePreferencesURL =  PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
    updatePreferencesURL.setParameter("mvcPath", "/360customerview/accountsummary/changepassword.jsp");
    updatePreferencesURL.setParameter("CMD","updateNotificationPreferences");
	
	PortletURL fetchPreferencesURL =  PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
    fetchPreferencesURL.setParameter("mvcPath", "/360customerview/accountsummary/changepassword.jsp");
    fetchPreferencesURL.setParameter("CMD","fetchPromotionalNotPreferences");
    fetchPreferencesURL.setParameter("subscriberIndex",subscriberIndex);	
	
	
%>
<script type="text/javascript">

var subscriberIndex = '';
var updatePreferencesURL = '';
var category='';
jQuery(document).ready(function() {
	subscriberIndex = '<%=subscriberIndex%>';	
     updatePreferencesURL = '<%=updatePreferencesURL%>';	 
     loadTable()
	 validateSelectAllC('Campaign');	 
});

function validateSelectAllC(eventType)
	{
		setTimeout(function(){ 
		var tableId = '#CampaignPreferences_MAUTIC-table';				
       checkAllRev($(tableId),eventType+'');
		}, 	2000);		
	}
	
function loadTable()
{	
				TableToolsInit.sSwfPath = swfPath;
				TableToolsInit.oFeatures.bCopy = false;
		  		TableToolsInit.oFeatures.bXls =  false;
				TableToolsInit.oFeatures.bPrint = false;
				TableToolsInit.oFeatures.bCsv =  false; 
				oTableCampaignPreferences = jQuery('#CampaignPreferences_MAUTIC-table').dataTable({
					"bProcessing": true,
					"bServerSide": true,
					"sAjaxSource": '<%=fetchPreferencesURL%>',
					"fnServerData": function ( sSource, aoData, fnCallback ) {						
						jQuery.post( sSource, aoData, function (json) {
                            jsonResultSet = processResultSet(json);							
							fnCallback(jsonResultSet);
						} );
					},
					"sPaginationType": "full_numbers",
					"sDom": 'lCTrRtip',
					"bAutoWidth": false,
					"aaSorting": [[ 0, "asc" ]],
					"aoColumnDefs": [
										{"sName" : "channel.name" , "bVisible": true, "bSortable": false, "aTargets": [0]},
										{"sName" : "channel.preferences" , "bVisible": true, "bSortable": false, "aTargets": [1], 
											"fnRender": function ( oObj ) {
												if(row[1] === true) 
												{													
													return '<label class="switch"><input type="checkbox" name="Campaign_deleteItem"  onclick="checkAllRev(this,\'Campaign\');" isNotificationEnabled="true" checked value='+row[0]+' category="'+category+'" ><div class="slider round"></div></label>';
									
												}else{
													return '<label class="switch"><input type="checkbox" name="Campaign_deleteItem" onclick="checkAllRev(this,\'Campaign\');" isNotificationEnabled="false" value='+row[0]+' category="'+category+'" ><div class="slider round"></div></label>';
												}			
												
											}
										}										
										
						     		]
				});
}

function processResultSet(jsonResponse)
{
    var response = JSON.parse(jsonResponse);
	var jsonR = '{}';
	var jsonResultSet = JSON.parse(jsonR);
	if(response["statusCode"] != "0")
	{
		jsonResultSet["aaData"]=[];
		jsonResultSet["iTotalRecords"]=0;
		jsonResultSet["iTotalDisplayRecords"]=0;
		jsonResultSet["actual_records"]=0;		
		jsonResultSet["sEcho"]=1;        
		return jsonResultSet;
	}
		var preferences = response["additional"]["mauticPreferences"];
		var aaData =[];
		var index =0;
		for(var ch in preferences)
		{			
			var prefs = JSON.parse(preferences[ch]);
			var data =[];
			data[0] =prefs["channel"];
			data[1] =prefs["isNotificationEnabled"];			
            category =prefs["category"];			
			aaData[index]=data;
			index++;
		}
		jsonResultSet["aaData"]=aaData;
		jsonResultSet["iTotalRecords"]=aaData.length;
		jsonResultSet["iTotalDisplayRecords"]=aaData.length;
		jsonResultSet["actual_records"]=aaData.length;		
		jsonResultSet["sEcho"]=1;  		
	return jsonResultSet;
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
					}
					else
					{			
				       msgString+='portlet-msg-error"> ';					  	                
					} 
					msgString+=json.statusText+'</span>';					
					$(tableId).before(msgString);
					$(".actions_Campaign").attr("style","display:none;");	
					$('.response').fadeOut(10000);						
				},
				error: function(data)
				{
					$('#processing_Campaign').removeClass('processing');		
					var msgString='<span class="response portlet-msg-error">'+data.statusText+'</span>';
					$(tableId).before(msgString);
					$(".actions_Campaign").attr("style","display:none;");	
				},				
			}); 
	}

</script>


<fieldset>
		<legend>List</legend>	
<form id="CampaignPreferences_MAUTIC-list" method="post">		
<table id="CampaignPreferences_MAUTIC-table" class="display"> 
	<thead> 
		<tr class="portlet-section-header results-header">			
			<th class="sorting_disabled">Channel</th> 				
			<th class="sorting_disabled"><label class="switch"><input type="checkbox" name="check" onclick="checkAll(this);"><div class="slider round"></div></label></th>		
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="5" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</form>
</fieldset>
<div class="actions_Campaign" >
<span id="processing_Campaign">&nbsp;</span>
<hr>
<br>
<input class="update-button" type="submit" style="float:right;" value="Update" onClick="UpdateMauticNotificationPreferences();" />
<input type="button" id="Campaign_Cancel" class="cancel-button" style="float:right;" value="Cancel" onclick="Liferay.Popup.close(this);" name="popup-close"/>
</div>
