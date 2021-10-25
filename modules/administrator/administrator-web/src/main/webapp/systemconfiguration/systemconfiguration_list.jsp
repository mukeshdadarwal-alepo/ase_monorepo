
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayPortletURL"%>
<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@ include file="../init.jsp"%>

<%

	String strutsPath = "/ase/systemconfiguration_action";
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setWindowState(LiferayWindowState.POP_UP);
	//
	PortletURL popupListURL = renderResponse.createRenderURL();
	popupListURL.setParameter("mvcPath", "/systemconfiguration/popup_systemconfiguration_list.jsp");
	popupListURL.setParameter("CMD", "form");
	popupListURL.setWindowState(LiferayWindowState.POP_UP);
	//
	
	PortletURL auiPopupListURL = renderResponse.createRenderURL();
	auiPopupListURL.setParameter("mvcPath", "/systemconfiguration/aui_systemconfiguration_list.jsp");
	auiPopupListURL.setParameter("CMD", "form");
	auiPopupListURL.setWindowState(LiferayWindowState.POP_UP);
	//
	long plidGuest = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true,
				"systemconfiguration_WAR_administrator");
	LiferayPortletURL renderOtherModulePortletURL =
		PortletURLFactoryUtil.create(request, "systemconfiguration_WAR_administrator", plidGuest, PortletRequest.RENDER_PHASE);
	renderOtherModulePortletURL.setParameter("mvcPath", "/systemconfiguration/view.jsp");
	renderOtherModulePortletURL.setParameter("CMD", "form");
	renderOtherModulePortletURL.setWindowState(LiferayWindowState.POP_UP);
	//
	
	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("struts_action", strutsPath);
	editURL.setParameter("CMD", "edit");
	editURL.setParameter("recId", "recId_value");
	editURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	//
	PortletURL cloneURL = renderResponse.createRenderURL();
	cloneURL.setParameter("struts_action", strutsPath);
	cloneURL.setParameter("CMD", "clone");
	cloneURL.setParameter("recId", "recId_value");
	cloneURL.setWindowState(LiferayWindowState.EXCLUSIVE);

	PortletURL groupURL = renderResponse.createRenderURL();
	groupURL.setParameter("mvcPath", "/systemconfiguration/systemconfiguration_form.jsp");
	groupURL.setParameter("CMD", "groupconfiguration");
	groupURL.setWindowState(LiferayWindowState.POP_UP);
	

	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "systemConguration.list");
%>
<script type="text/javascript" defer>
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
		var renderURL = '<%=editURL.toString()%>';
		renderURL.replace("recId_value", dataValue);
		var popup_url=renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Update\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ displayValue + "</a>";
	}
	function returnCloneURL(dataValue, displayValue)
	{
		var renderURL = '<%=cloneURL.toString()%>';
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
    oTableSystemConfiguration.fnClose( nTr );
}
else
{
   /* Open this row */
   id.src = "/o/wintersky-theme/images/arrows/01_minus.png";
   var aData = oTableSystemConfiguration.fnGetData( nTr );
   oTableSystemConfiguration.fnOpen( nTr, fnFormatSystemConfigurationDetails(aData), 'details');
}
}

	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		console.log(' list form In console log of the alepo-systemconfiguration-list',jQuery);
		hideSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');
		//TableToolsInit.sSwfPath = swfPath;
		//TableToolsInit.oFeatures.bPrint = false;
		//TableToolsInit.oFeatures.bCopy = false;
		//TableToolsInit.oFeatures.bXls = false;
		oTableSystemConfiguration = jQuery('#alepo-systemconfiguration-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$("#delete-button").css('display', 'none');
				var search = getSearchCriteria('searchSystemConfiguration');
				console.log('search:',search);
				console.log('searchColumns:',searchColumns,' searchValues:',searchValues,' searchConditions:',searchConditions);
				aoData.push( { "name": "searchColumns", "value": searchColumns},
							 { "name": "searchValues", 	"value": searchValues},
							 { "name": "searchConditions", "value": searchConditions}
                             );
				console.log('aoData',aoData);
				console.log('Before $.ajax :', jQuery.ajax);
				jQuery.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						console.log('json 2 ',json);
						console.log('json stringify ',JSON.stringify( json));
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
	modalPopup('Update','<%=groupURL%>&configGroup='+configGroup);
	event.stopPropagation();
	return false;
}
function modalPopup(title, url) {

	console.log('modalPopup:', title, url);
	
	Liferay.Util.openWindow(
			{
				cssClass: 'aoc-pub-lightbox',
	          	align: Liferay.Util.Window.ALIGN_CENTER,
	          	toolbars: false,
	          	resizable: false,
	          	modal: true,
				title: title,
				uri: url
			}
		);

}
</script>
<aui:script use="aui-modal,aui-overlay-manager">
A.one("#<portlet:namespace />openDiv").on('click',function(event){
	var dialog = new A.Modal({
		title: "AUI Modal Popup Title",
		bodyContent: A.one("#my-content-div").html(),
		headerContent: 'AUI Modal Heading',
		centered: true,
		modal: true,
		height: 200,
		width:300,
		render: '#my-content-div',
		close: true
	});
	dialog.render();
});
</aui:script>
<form id="alepo-systemconfiguration-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
<fieldset>
	<legend>
			<liferay-ui:message key="SYSTEM_CONFIGURATION" />
		</legend>
		<div class="actions">
			<input id="add-button" TYPE="button" value="<liferay-ui:message key="ADD_SYSTEM_CONFIGURATION"/>"
				onClick="modalPopup('<liferay-ui:message key="ADD_SYSTEM_CONFIGURATION"/>','<%=addURL%>');" />
			<input class="search-button" type="button"	value="<liferay-ui:message key="SHOW_FILTERS"/>"
				onClick="toggleSearch('#searchSystemConfiguration','#alepo-systemconfiguration-list');" />
			
			<input id="popup-list-button" TYPE="button" value="<liferay-ui:message key="POPUP_LIST"/>"
				onClick="modalPopup('<liferay-ui:message key="POPUP_LIST"/>','<%=popupListURL%>');" />
				
			<input id="aui-popup-list-button" TYPE="button" value="<liferay-ui:message key="AUI_POPUP_LIST"/>"
				onClick="modalPopup('<liferay-ui:message key="AUI_POPUP_LIST"/>','<%=auiPopupListURL%>');" />		
				
			<input id="other-portlet-portlet-button" TYPE="button" value="<liferay-ui:message key="OTHER_MODULE_PORTLET"/>"
				onClick="modalPopup('<liferay-ui:message key="OTHER_MODULE_PORTLET"/>','<%=renderOtherModulePortletURL%>');" />	
			<br>	
			<aui:button id="openDiv" value="Open Popup Using Modal Dialog" />
			<br>
			<div id="my-content-div">
				<div>
					DIVContent Is Rendered In The AUI Modal Popup.
				</div>
			</div>	
		</div>
		<%-- <alepo-core:input  name='pointer'/>
		<select name="demo">
			<option value=""> Select </option>
		</select>
		<textarea name="description"> </textarea> --%>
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