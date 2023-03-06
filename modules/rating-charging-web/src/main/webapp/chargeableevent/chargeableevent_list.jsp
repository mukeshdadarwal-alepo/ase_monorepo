<%@ include file="../init.jsp"%>

<%@page import="org.json.JSONObject"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>

<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>

<%@ include file="chargeableevent.js.jsp"%>

<%
    String strutsPath = "/ase/chargeableevent_action";

    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "deleteEvent");
    actionURL.setParameter("formName", "chargeableEventForm");
    actionURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    
    String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
    
    PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action", strutsPath);
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recIdValue");
    editURL.setParameter("formName", "chargeableEventForm");
    editURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    editURL.setWindowState(LiferayWindowState.NORMAL);
    
    PortletURL addURL = renderResponse.createRenderURL();
    addURL.setParameter("struts_action", strutsPath);
    addURL.setParameter("CMD", "form");
    addURL.setParameter("formName", "chargeableEventForm");
    addURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    addURL.setWindowState(LiferayWindowState.NORMAL);
    
    PortletURL changePriorityURL = renderResponse.createRenderURL();
    changePriorityURL.setParameter("struts_action", strutsPath);
    changePriorityURL.setParameter("CMD", "changepriority");
    changePriorityURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    changePriorityURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    
    PortletURL viewURL = renderResponse.createRenderURL();
	viewURL.setParameter("struts_action", strutsPath);
	viewURL.setParameter("CMD", "popup");
	viewURL.setWindowState(LiferayWindowState.POP_UP);
	
	JSONObject jsonObj = new JSONObject(interfaceValues);
%>

<script type="text/javascript">
	
    function createURL(eventName)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue",eventName);
		window.location=url;
		return url;
	}
	var oTableChargeableEvent="";
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		oTableChargeableEvent = jQuery('#alepo-chargeableevent-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$('#delete-button').css('display','none');
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "chargeableevent.list"},
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
				$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchChargeableEvent','#alepo-chargeableevent-list');
						}
						else{
							hideSearch('#searchChargeableEvent','#alepo-chargeableevent-list');
						}
						fnCallback(json);
					}
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'C<"clear">lfrtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.chargeableEvent.chargeableEventIndex", "bSortable": false,"bVisible": false, "aTargets": [0]},
								{"sName" : "table.chargeableEvent.EventName","bVisible": true, "bSortable": true , "aTargets": [1],
										"fnRender": function ( oObj ) {
										return '<a href="javascript: ;;" onclick="createURL(' + oObj.aData[0] + ');">' + oObj.aData[1] + '</a>';
									}
								},
								{"sName" : "table.chargeableEvent.ApplicationInterface i1", "bSortable": false,"bVisible": false, "aTargets": [2]},
								{"sName" : "table.chargeableEvent.ApplicationInterface i2",  "bSortable": false , "aTargets": [3],
										"fnRender": function ( oObj ) {
										return applicationInterface.get(oObj.aData[3]);
									}
								},
								{"sName" : "table.chargeableEvent.EventDescription", "bSortable": false, "aTargets": [4],
								        "fnRender": function (oObj) {
										 return '<div style="word-wrap: break-word; width: 200px" >'+oObj.aData[4]+'</div>';
										}      
								},
								{"sName" : "table.chargeableEvent.isActive",  "bVisible": false, "bSortable": true ,"aTargets": [5],
										"fnRender": function ( oObj ) {
										return (oObj.aData[5]=='0' ? "No":"Yes");
									}
								},
								{"sName" : "table.chargeableEvent.Command", "bSortable": false ,"bVisible": false, "aTargets": [6]},
								{"sName" : "table.chargeableEvent.Priority", "bSortable": true , "aTargets": [7]},
								{"sName" : "table.chargeableEvent.Service s1", "bSortable": false ,"aTargets": [8],
										"fnRender": function ( oObj ) {
										if(oObj.aData[2]==4)
											return gppService.get(oObj.aData[8]);
										else if(oObj.aData[2]==5)
											return textService.get(oObj.aData[8]);
									}
								},
								{"sName" : "table.chargeableEvent.Direction", "bSortable": false ,"bVisible": false, "aTargets": [9],
										"fnRender": function ( oObj ) {
										return directionValue.get(oObj.aData[9]);
									}
								},
								{"sName" : "table.chargeableEvent.MessageType", "bSortable": false ,"bVisible": false, "aTargets": [10],
										"fnRender": function ( oObj ) {
										if(oObj.aData[15]==3)
											return mmsMessageTypeValue.get(oObj.aData[10]);
										else if(oObj.aData[15]==4)
											return smsMessageTypeValue.get(oObj.aData[10]);
										else
											return '';
									}
								},
								{"sName" : "table.chargeableEvent.MessageClass", "bSortable": false ,"bVisible": false, "aTargets": [11],
										"fnRender": function ( oObj ) {
										return messageClassValue.get(oObj.aData[11]);
									}
								},
								{"sName" : "table.chargeableEvent.DestCategory", "bSortable": false , "aTargets": [12],
										"fnRender": function ( oObj ) {
										return destCategory.get(oObj.aData[12]);
									}
								},
								{"sName" : "table.chargeableEvent.SubscriberLocation", "bSortable": false , "aTargets": [13],
										"fnRender": function ( oObj ) {
										return subscriberLocation.get(oObj.aData[13]);
									}
								},
								{"sName" : "table.chargeableEvent.ChargingEventLabel", "bSortable": false , "aTargets": [14]},
								{"sName" : "table.chargeableEvent.Service", "bSortable": false ,"bVisible": false,"aTargets": [15]},
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [16],
									 "fnRender": function ( oObj ) {
										var checkboxHtml ='<input type="checkbox" name="deleteItem" onclick="checkAllRev(this);" value="'+(oObj.aData[0])+'"  />';
                  						return checkboxHtml;
									}
				                }
				     		]
		});
	});
	
	function onSuccessExecute(data){
		oTableChargeableEvent.fnDraw(true);
	}
	
	function onfailureExecute(){
		oTableChargeableEvent.fnDraw(true);
	}
</script>
<form id="alepo-chargeableevent-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<input id="add-button" type="Button" value="<liferay-ui:message key="CHARGEABLEEVENT_ADD_EVENTCHANGE"/>" onClick="location.href='<%=addURL.toString()%>'" />
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchChargeableEvent','#alepo-chargeableevent-list');" />
	<input id="changepriority-button" class="update-button" type="Button" value="<liferay-ui:message key="CHARGEABLEEVENT_CHANGE_PRIORITY"/>" onClick="javascript:popup('Change Priority','<%=changePriorityURL %>',800,800);" />
	<input class="view-button"  type="Button" value="<liferay-ui:message key="VIEW_LUA_FILE"/>"  onClick="javascript:modalPopup('View LUA','<%=viewURL.toString()%>');"  />
	<input id="delete-button" type="Button" class="delete-button" value="<liferay-ui:message key="CHARGEABLEEVENT_DELETE_EVENTCHANGE"/>" 
		onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableChargeableEvent,'#alepo-chargeableevent-list','','json');" style="display: none;" />
		
	<br/>
	<br/>
	<table id="alepo-chargeableevent-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="CHARGEABLEEVENT_EVENT_INDEX" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_NAME" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_APPLICATIONINTERFACE" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_APPLICATIONINTERFACE" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_EVENTDESCRIPTION" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_ISACTIVE" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_COMMAND" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_PRIORITY" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_SERVICE" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_DIRECTION" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_MESSAGETYPE" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_MESSAGECLASS" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_DESTCATEGORY" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_SUBSCRIBERLOCATION" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_CHARGINGEVENTLABEL" /></th>
			<th><liferay-ui:message key="CHARGEABLEEVENT_SERVICE" /></th>				
			<th><%=checkBox1%></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="7" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</form>