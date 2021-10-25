<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %>
<%@ taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ taglib uri="http://www.alepo.com/tld/core" prefix="alepo-core"%>
<liferay-theme:defineObjects />
<portlet:defineObjects />

<script>
console.log('list console1');
</script>
<script>
console.log('list console2');
</script>
<script type="text/javascript">
	console.log('In popup list $:',$);
	console.log('In popup list jQuery:',jQuery);
</script>

<portlet:renderURL var="editURL" windowState="<%=LiferayWindowState.EXCLUSIVE.toString()%>">
    <portlet:param name="CMD" value="edit" />
    <portlet:param name="recId" value="recId_value" />
</portlet:renderURL>
<portlet:resourceURL var="myResourceURL">
    <portlet:param name="BLOCK_MODE" value="true" />
    <portlet:param name="queryId" value="systemConguration.list" />
</portlet:resourceURL>

<script type="text/javascript">
	var oTableSystemConfiguration11;
	function fnFormatSystemConfigurationDetails(aData )
	{
		var sOut = '';
		sOut += '<table class="taglib-search-iterator" width="90%">';
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="SUBSYSTEM_TYPE" /></label></td><td >' + aData[3] + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="CONGURATION_DESCRIPTION" /></label></td><td >' + aData[9] + '</td>';
		sOut += '</tr>';				
		sOut += '</table>';
		return sOut;
	}
	
	function returnRenderURL(dataValue, displayValue)
	{
		var renderURL = '';
		renderURL.replace("recId_value", dataValue);
		var popup_url=renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Update\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ displayValue + "</a>";
	}
	function returnCloneURL(dataValue, displayValue)
	{
		var renderURL = '';
		renderURL.replace("recId_value", dataValue);
		var popup_url=renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Update\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ displayValue + "</a>";
	}
	
	
	function systemConfigurationDetails(id) 
	{
	var nTr = id.parentNode.parentNode;
	if ( id.src.match('minus') )
	{
	    /* This row is already open - close it */
	    id.src = "/o/wintersky-theme/images/arrows/01_plus.png";
	    oTableSystemConfiguration11.fnClose( nTr );
	}
	else
	{
	   /* Open this row */
	   id.src = "/o/wintersky-theme/images/arrows/01_minus.png";
	   var aData = oTableSystemConfiguration11.fnGetData( nTr );
	   oTableSystemConfiguration11.fnOpen( nTr, fnFormatSystemConfigurationDetails(aData), 'details');
	}
	}

	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	console.log('jQuery in console log')
	jQuery(document).ready(function() {
		
		console.log(' list form In console log of the alepo-systemconfiguration-list');
		//TableToolsInit.sSwfPath = swfPath;
		//TableToolsInit.oFeatures.bPrint = false;
		//TableToolsInit.oFeatures.bCopy = false;
		//TableToolsInit.oFeatures.bXls = false;
		oTableSystemConfiguration11 = jQuery('#alepo-systemconfiguration-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=myResourceURL.toString()%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				console.log( 'sSource', sSource, 'aoData',aoData, 'fnCallback',fnCallback )
				$("#delete-button").css('display', 'none');
				var search = getSearchCriteria('searchSystemConfiguration');
				console.log('search:',search);
				console.log('searchColumns:',searchColumns,' searchValues:',searchValues,' searchConditions:',searchConditions);
				aoData.push( { "name": "searchColumns", "value": searchColumns},
							 { "name": "searchValues", 	"value": searchValues},
							 { "name": "searchConditions", "value": searchConditions}
                             );
				console.log('aoData',aoData);
				console.log('Before jQuery.getJSON :', jQuery);
				console.log('Before $.ajax :', jQuery.ajax);
				var listObj ={"iTotalRecords":11,"actual_records":10,"aaData":[["","1","","3GPP_SystemType","5","GPRS data","text","","Once this configuration is done it identifies the service to be charged by ","0",""],["","1","","3GPP_SystemType","4","SMS","text","","Once this configuration is done it identifies the service to be charged by ","0",""],["","1","","3GPP_SystemType","3","MMS","text","","Once this configuration is done it identifies the service to be charged by ","0",""],["","1","","3GPP_SystemType","2","IMS Message","text","","Once this configuration is done it identifies the service to be charged by ","0",""],["","1","","3GPP_SystemType","1","IMS Call","text","","Once this configuration is done it identifies the service to be charged by ","0",""],["","1","","Accounting","AcctTextFileTemplate","./AcctLog.tpl","text","","","",""],["","1","","Accounting","AcctTextFileName","./Accounting/@y@/@m@/@d@.log","text","","","",""],["","1","","Accounting","AcctTextFileLeaveOpen","0","text","","","",""],["","1","","Accounting","AcctTextFileEnable","2","text","","","",""],["","1","","Accounting","AcctPartitionEnable","0","text","","","",""]],"iTotalDisplayRecords":11,"sEcho":4};
				fnCallback(listObj);
				jQuery.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						console.log('json 2 ',json);
						
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');
						}
						else{
							hideSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');
						}
						fnCallback(json);
					},
					"error":function(error){
						console.log('error',error);
						console.log('json error', JSON.stringify(error));
					}
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"iDisplayLength" : 100,
			"bAutoWidth": false,
			"aaSorting": [[ 4, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/o/wintersky-theme/images/arrows/01_plus.png" onclick="systemConfigurationDetails(this)">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},
								{"sName" : "table.b.subSystemIndex" , "bVisible": false , "bSortable": false , "aTargets":[1]},
								
								{"sName" : "edit" , "bVisible": true , "bSortable": false , "aTargets":[2],
									"fnRender": function( oObj ) {
										
                                                                     if(oObj.aData[1]==1){   
										return returnRenderURL(oObj.aData[1] + ','+ oObj.aData[3] + ','+ oObj.aData[4],'admin');
  										}else if (oObj.aData[1]==2){
										return returnRenderURL(oObj.aData[1] + ','+ oObj.aData[3] + ','+ oObj.aData[4],'wsrc');
										}else if(oObj.aData[1]==3){
										return returnRenderURL(oObj.aData[1] + ','+ oObj.aData[3] + ','+ oObj.aData[4],'dunning');
										}else if(oObj.aData[1]==4){
										return returnRenderURL(oObj.aData[1] + ','+ oObj.aData[3] + ','+ oObj.aData[4],'billing');
										}

									}

                                                        },

								{"sName" : "table.b.configGroup" , "bVisible": true , "bSortable": true , "aTargets": [3]},
								{"sName" : "table.b.configKey" , "bVisible": true , "bSortable": true , "aTargets": [4]},	
								{"sName" : "table.b.configValue" , "bVisible": true , "bSortable": false , "aTargets": [5],
									"fnRender": function ( oObj ) {
										return '<div style="max-width:300px; word-wrap: break-word;">' + oObj.aData[5] + '</div>';
									}
								},
								{"sName" : "table.b.valueType" , "bVisible": false , "bSortable": false , "aTargets": [6]},
								{"sName" : "table.b.listValue" , "bVisible": false , "bSortable": false , "aTargets": [7]},
								{"sName" : "table.b.description" , "bVisible": false , "bSortable": false , "aTargets": [8]},
								{"sName" : "table.b.disabled" , "bVisible": false , "bSortable": true , "aTargets": [9],
									"fnRender": function ( oObj ) {
										if(oObj.aData[9]=='1') return "True";
										else return "False";
									}
								},
								{"sName" : "clone" , "bVisible": true , "bSortable": false , "aTargets": [10],
									"fnRender": function( oObj ) {
										return returnCloneURL(oObj.aData[1] + ','+ oObj.aData[3] + ','+ oObj.aData[4],'Clone');
									}
								}
				     		]
		}).rowGrouping({
			iGroupingColumnIndex: 3,
			bExpandableGrouping:true,
			sGroupLabelPrefix:'<a href="javascript:;;" style="float:right;" onclick="return updateGroup(this)"/><liferay-ui:message key="UPDATE" /></a>'
		});

	});
	
function updateGroup(elem){
	var configGroup = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" />',"");
	modalPopup('Update','&configGroup='+configGroup);
	event.stopPropagation();
	return false;
}
function modalPopup(title, url) {

	console.log('modalPopup:', title, url);
	
	Liferay.Util.openWindow(
			{
				dialog: {
					//cssClass: 'aui-popup-example',
					destroyOnHide: true,
					height: 500,
					width: 500
				},
				dialogIframe: {
					//bodyCssClass: 'custom-css-class'
				},
				title: title,
				uri: url
			}
		);

}
</script>

<form id="alepo-systemconfiguration-list" name="<portlet:namespace/>fm" action="" method="post">
<fieldset>
	<legend>
		<liferay-ui:message key="SYSTEM_CONFIGURATION" />
		</legend>
		<table id="alepo-systemconfiguration-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th></th>
					<th><liferay-ui:message key="CONFIGURATION_INDEX" /></th>
					<th><liferay-ui:message key="SUBSYSTEM_ID" /></th>
					<th><liferay-ui:message key="CONGURATION_GROUP" /></th>
					<th><liferay-ui:message key="CONGURATION_KEY" /></th>
					<th><liferay-ui:message key="CONGURATION_VALUE" /></th>
					<th><liferay-ui:message key="CONGURATION_VALUE_TYPE" /></th>
					<th><liferay-ui:message key="CONGURATION_LIST_VALUE" /></th>
					<th><liferay-ui:message key="CONGURATION_DESCRIPTION" /></th>
					<th><liferay-ui:message key="CONGURATION_DISABLED" /></th>
					<th><liferay-ui:message key="CLONE" /></th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td colspan="9" class="dataTables_empty">Loading data from
						server</td>
				</tr>
			</tbody>
		</table>
	</fieldset>
</form>