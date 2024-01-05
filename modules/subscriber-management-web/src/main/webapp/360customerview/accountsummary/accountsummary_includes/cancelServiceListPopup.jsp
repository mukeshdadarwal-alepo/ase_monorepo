<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@ include file="../../../init.jsp"%>
<%
	Log logger=LogFactoryUtil.getLog("cancelServicesListPopup.jsp");
	String userIndex = (String) request.getParameter("recId");
%>
<script type="text/javascript">
	var oTableCanceledServices;
	var toExport = false;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableCanceledServices = jQuery('#alepo-canceledservices-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "actionURL", "value": '<%=actionURL%>' },
						{ "name": "plns", "value": '<%=plns%>' },
						{ "name" : "appFilter", "value": 'table.servicestransactions.userIndex:'  + '<%=userIndex%>' },
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "cancelServices.list"}
						);
					jQuery.getJSON( sSource, aoData, function (json) { 
						fnCallback(json);
					} );
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[9, "dsc" ]],
			"aoColumnDefs": [
			
								{"sName" : "table.services.ServiceName", "bVisible": true, "bSortable": true , "aTargets": [0]},
								{"sName" : "table.services.ServiceDisplayName", "bSortable": false , "bVisible": false, "aTargets": [1]},
								{"sName" : "table.serviceoptions.serviceOptionName", "bVisible": true, "bSortable": true , "aTargets": [2]},
								{"sName" : "table.serviceoptions.serviceOptionDisplayName", "bSortable": false , "bVisible": false, "aTargets": [3]},
								{"sName" : "table.plans.planname" ,"bSortable": true,  "bVisible": true,"aTargets": [4]},
								{"sName" : "table.servicestransactions.inputData1" , "bSortable": true,"aTargets": [5]},
								{"sName" : "table.servicestransactions.inputData2" , "bSortable": true,"aTargets": [6]},
								{"sName" : "table.servicesTransactions.Item" , "bSortable": false,"aTargets": [7]},
								{"sName" : "table.[d]servicestransactions.startdate" ,"bSortable": true,  "bVisible": true,"aTargets": [8],
									"fnRender": function ( oObj ) {									
		                				return toDateTimeFormat(oObj.aData[8]);
									}
								},
								{"sName" : "table.[d]servicestransactions.enddate" ,"bSortable": true,  "bVisible": true,"aTargets": [9],
									"fnRender": function ( oObj ) {									
		                				return toDateTimeFormat(oObj.aData[9]);
										}
								}
															
				     		]
		});
	});
	

</script>
<form  id="alepo-canceledservices-list" name="<portlet:namespace/>fm" action=""
	method="post">
	<fieldset>
	<table id="alepo-canceledservices-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="SERVICES_SERVICE_NAME" />
				</th>
				<th>
					<liferay-ui:message key="services_ServiceDisplayName" />
				</th>
				<th>
					<liferay-ui:message key="SERVICECOST_SERVICEOPTIONNAME" />
				</th>
				<th>
					<liferay-ui:message key="serviceoptions_serviceOptionDisplayName" />
				</th>
				<th>
					<liferay-ui:message key="DATAPASS_NAME" />
				</th>
				<th>
					<liferay-ui:message key="INPUTDATA1" /> / <br/> <liferay-ui:message key="IMSI" />
				</th>
				<th>
					<liferay-ui:message key="INPUTDATA2" /> / <br/> <liferay-ui:message key="MSISDN" />
				</th>
				<th>
					<liferay-ui:message key="ITEM" />
				</th>
				<th>
					<liferay-ui:message key="STARTDATETIME" />
				</th>
				<th>
					<liferay-ui:message key="SUBSCRIPTIONS_EXPIRYDATE" />
				</th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="4" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
	</fieldset>
	<hr/>
	<input  type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
</form>
