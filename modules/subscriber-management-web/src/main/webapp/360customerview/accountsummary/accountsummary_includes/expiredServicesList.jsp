<%@ include file="../../../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>

<%
	Log logger=LogFactoryUtil.getLog("expiredServicesList.jsp");
	String userIndex = (String) request.getParameter("recId");
	String userId="";
	Subscriber users = null;
	if(userIndex!=null)
	{
			users =SubscriberLocalServiceUtil.getSubscriber(new Long(userIndex));
			userId = users.getSubscriberId();
			logger.info("UserId : "+ userId);
	}
	String strutsPath = "/ase/managedaddonservices_action";
	PortletURL updateURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateURL.setParameter("userIndex",userIndex);
	updateURL.setParameter("subscriberId",userId);
	updateURL.setParameter("mvcPath","/managedaddonservices/managedaddonservices_form.jsp");
	updateURL.setParameter("CMD","form");
	updateURL.setParameter("Name","serviceName");
	updateURL.setParameter("OptionName","serviceOptionName");
	updateURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	updateURL.setParameter("expiredServiceCall","true");
	updateURL.setParameter("Operation","Update");
	SubscriberState currentState = users.getState();
%>
<script type="text/javascript">
	var oTableExpiredServices;
	var toExport = false;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableExpiredServices = jQuery('#alepo-expiredservices-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "actionURL", "value": '<%=actionURL%>' },
						{ "name": "plns", "value": '<%=plns%>' },
						{ "name" : "appFilter", "value": 'table.servicestransactions.userIndex:'  + '<%=userIndex%>' },
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "expiredServices.list"}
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
		                				return toDateTimeFormat(row[8]);
									}
								},
								
								{"sName" : "table.serviceoptions.purchaseOption", "bVisible": false,  "bSortable": false , "aTargets": [9]},
								{"sName" : "table.servicesTransactions.ServiceTransactionIndex", "bVisible": false, "bSortable": false , "aTargets": [10]},
								{"sName" : "table.[d]servicestransactions.enddate" ,"bSortable": true,  "bVisible": true,"aTargets": [11],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[11]);
									}
								},	
								{"sName" : "Update" , "bVisible": true, "bSortable": true , "aTargets": [12],
									"fnRender": function ( oObj ) 
          						 	{
          						 		var actionString = "";
          						 	<%	if(currentState != SubscriberState.FINALIZED) { %>
          						 			if(row[9] != 3)
          						 			{
          						 		  		
													actionString+= "<a href='#' onclick=\"addParamToUpdateLink('"+row[0]+"','"+row[1]+"','"+row[10]+"');\">Update</a>";
	          						 			
	          						 		}
	          						 <%	} %>
          						 		return actionString;	
         							}
         						}
				     		]
		});
	});
	function addParamToUpdateLink(serviceName,serviceOptionName,stIndex)
	{
		var url='<%=updateURL%>';
		url=url.replace("serviceName",serviceName);
		url=url.replace("serviceOptionName",serviceOptionName);
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		modalPopup('Update Services',url,"500","400");
		return url;
	}

</script>
<form id="alepo-expiredservices-list" name="<portlet:namespace/>fm" action=""
	method="post">
	<fieldset>
	<table id="alepo-expiredservices-table" class="display">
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
					<liferay-ui:message key="SERVICECOST_PURCHASE_OPTION" />
				</th>
				<th>
					<liferay-ui:message key="SERVICES_SERVICE_TRANSACTION_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="SUBSCRIPTIONS_EXPIRYDATE" />
				</th>
				<th>
					<liferay-ui:message key="ACTIONS" />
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