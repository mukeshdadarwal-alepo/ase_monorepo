<%@include file="../init.jsp"%>
<%  
            
    StringBuilder templatePath = new StringBuilder(ctxPath); 
    templatePath.append("/notificationlogs/notification_contents.jsp?");    
    templatePath.append("nfid=");
    String eventTypeSearch="=All";
    List<EventType> list =EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
	for (EventType type : list){
		eventTypeSearch +=","+type.getEventtypeid()+"="+type.getTypename();
	}
%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.xml2json.js?12111111"></script>
<style>
.multiSelect{
	display: inline;
    width: 235px;
}
</style>

<alepo-datatable:datatable tableIdentifier="otablenotificationlogs"
	datatableColumns="
		checkbox,
		table.notifications.notificationId,
		table.notifications.eventName,
		[d]table.notifications.createdDate,	
		[d]table.notifications.lastProcessDate,	
		table.notifications.responseCode,	
		table.notifications.responseString,	
		table.notifications.retryCount,	
		viewcontents"	
	searchColumns="
		table.notifications.notificationId,
		table.notifications.eventName,
		table.notifications.eventTypeIndex,
		[d]table.notifications.createdDate,
		table.notifications.responseCode"		
	languageKeyPrefix="SCHEDULER"
	addUpdateWithPopup="false"
	sortedColumnIndex="3"
	aaSorting="[[ 3, 'desc' ]]"	
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=NotificationObj.class.getName() %>"
	queryId="notification.logs_list"
	hiddenColumnsIndex="4,7"
	addVisible="false"
	deleteVisible="true"
	deleteKeyColumnIndex="1"
	deleteCMD="deleteNotificationLogs"
	dataColumnToAddDefaultDateSearch="table.notifications.createdDate">
	<fnrender columnIndex="5">
		if(data == 102){
			return "Success";
		}else if(data == 100){
			return "Failed";
		}else{
			return "Pending";
		}
	</fnrender>
	<fnrender columnIndex="8">
		var link ='<button id="save-button" class="btn btn-primary" type="button"  onclick="return viewContents(\''+row['notificationId']+'\')"><i class="fa-solid fa-eye btn-icon"></i><liferay-ui:message key="VIEW_CONTENTS" />
		</button>';
  	  return link;
    </fnrender>
    <fnrender columnIndex="2">
		return data;
    </fnrender>
	<searchColumnValues columnName="table.notifications.eventTypeIndex">
		[multiselect]<%=eventTypeSearch %>
	</searchColumnValues>
</alepo-datatable:datatable>
<script>
jQuery(document).ready(function() {	
	$( "#dialog" ).dialog({
	    autoOpen: false,          
	    width:600,
	    model:true   
	});
	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
});	
function viewContents(nfId){
var contentUrl ='<%=templatePath%>';
contentUrl =contentUrl+nfId;
$.getJSON(contentUrl,function(data){
	if(data.contents !=null ||data.contents !=""){
		var contentsObj = $.xml2json(data.contents);
		var colData = contentsObj.column;
		var htmlContent = "<fieldset><legend>Request Details</legend><table class='taglib-search-iterator'>";
		var arrayLength = colData.length;
		var dataItems;
		for (var i = 0; i < arrayLength; i++) {
			if(colData[i].column_name =="dataItems"){
				dataItems = colData[i].column_value.dataItem;
			}else{
				htmlContent +="<tr>";
				htmlContent +="<td>"+Liferay.Language.get(colData[i].column_name)+"</td>";
				htmlContent +="<td>"+colData[i].column_value+"</td>";
				htmlContent +="</tr>";			
			}   
		}
		htmlContent +="<tr>";
		htmlContent +="<td colspan=2><b>Data Items</b></td>";
		htmlContent +="</tr>";	
		arrayLength = dataItems.length;
		for (var i = 0; i < arrayLength; i++) {			
				htmlContent +="<tr>";
				htmlContent +="<td>"+Liferay.Language.get(dataItems[i].key)+"</td>";
				htmlContent +="<td>"+dataItems[i].value+"</td>";
				htmlContent +="</tr>";					
		}
		htmlContent +="</table></fieldset>";
		$("#nfcontents").html(htmlContent);	
		$( "#dialog" ).dialog( "open" );	
	}else{
		alert("Error while fetching contents for notification id : "+nfId);
	}
});
return false;
}
function closeDialog(elem){
	$( "#dialog" ).dialog( "close" );
}
</script>
<div id="dialog" title="Notification Contents">	
    <div style="background:#FFF;border:#ddd 1px solid;">
		<div   id="nfcontents" style="padding:10px"></div>		
	</div>
    <div class="actions alepo-card-footer p-3 mx-2 float-right">
		<button type="button" onclick="return closeDialog(this)" class="btn btn-outline-secondary" id="cancel-button">
			<i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		</button>
	</div>
</div>