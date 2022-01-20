<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@include file="../init.jsp"%>
<alepo-core:help name="messages-guide"/>
<%  
            
    StringBuilder templatePath = new StringBuilder(ctxPath); 
    templatePath.append("/html/notification_contents.jsp?");    
    templatePath.append("nfid=");
    String eventTypeSearch="=All";
    List<EventType> list =EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
	for (EventType type : list){
		eventTypeSearch +=","+type.getEventtypeid()+"="+type.getTypename();
	}
%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/jquery.xml2json.js?12111111"></script>
<style>
.multiSelect{
	display: inline;
    width: 235px;
}
</style>

<alepo-datatable:datatable tableIdentifier="otablenotificationlogs"
	datatableColumns="
		table.notifications.notificationId,
		table.notifications.eventName,
		[d]table.notifications.createdDate,	
		[d]table.notifications.lastProcessDate,	
		table.notifications.responseCode,	
		table.notifications.responseString,	
		table.notifications.retryCount,	
		viewcontents,			
		checkbox"	
	searchColumns="
		table.notifications.notificationId,
		table.notifications.eventName,
		table.notifications.eventTypeIndex,
		[d]table.notifications.createdDate,
		table.notifications.responseCode"		
	languageKeyPrefix="SCHEDULER"
	addUpdateWithPopup="false"
	aaSorting="[[ 2, 'desc' ]]"	
	entityClass="<%=NotificationObj.class.getName() %>"
	queryId="notification.logs_list"
	hidddenColumnsIndex="3,6"
	addVisible="false"
	deleteCMD="deleteNotificationLogs"
	dataColumnToAddDefaultDateSerach="table.notifications.createdDate"
	>
	<fnrender columnIndex="4">
		if(oObj.aData[4] == 102){
			return "Success";
		}else if(oObj.aData[4] == 100){
			return "Failed";
		}else{
			return "Pending";
		}
	</fnrender>
	<fnrender columnIndex="7">
		var link =  '<input type="button" value="View Contents" onclick="return viewContents(\''+oObj.aData[0]+'\')"/>';
  	  return link;
    </fnrender>
    <fnrender columnIndex="1">
		return oObj.aData[1];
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
		height:355,
	    model:true   
	});
});	
function viewContents(nfId){
var contentUrl ='<%=templatePath%>';
contentUrl =contentUrl+nfId;
$.getJSON(contentUrl,function(data){
	if(data.contents !=null ||data.contents !=""){
		var contentsObj = $.xml2json(data.contents);
		var colData = contentsObj.column;
		var htmlContent = "<fieldset><legend>Request Details</legend><table class='taglib-search-iterator' width='90%'>";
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
    <div style="background:#FFF;border:#ddd 1px solid;width:95%">
		<div   id="nfcontents" style="padding:10px  10px 0 10px;height:242px;overflow:auto;"></div>		
	</div>
    <p style="padding:10px 10px 10px 0;"> 
		<input type="button" onclick="return closeDialog(this)" value="Cancel" id="cancel-button" />
	</p>
</div>