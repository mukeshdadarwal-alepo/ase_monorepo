<%@include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>

<%
    String strutsPath = "/ase/tieredtariffpolicy_action";
	int countColumn = 0;
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
	Map<String, String> serviceUnitTypeValue = ConfUtil.getInstance().getKeyValues("[serviceunittype]","admin.conf");

	actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "deleteTieredTariffPolicy");
    actionURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
    
    PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action", strutsPath);
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recId_value");
    editURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
    editURL.setWindowState(WindowState.NORMAL);
    
    PortletURL addURL = renderResponse.createRenderURL();
    addURL.setParameter("struts_action", strutsPath);
    addURL.setParameter("CMD", "form");
%>
<script type="text/javascript">
	var serviceUnitType = new Map();
	<%	for(Object key : serviceUnitTypeValue.keySet().toArray()) { %>
			serviceUnitType.set('<%=key%>','<%= serviceUnitTypeValue.get(key)%>');
	<% } %>
	
	function getEditUrl(pKey)
	{
		var url = "<%=editURL%>";
		url = url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}

	function navigateToAddPage()
	{
		location.href='<%=addURL.toString()%>';
	}

	function deleteTieredTariffPolicy()
	{
		javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableTieredTariffPolicy,'#alepo-tieredtariffpolicy-list','Deleting this records will Delete associated Tiered Tariff Periods!! Are you sure you want to delete records?','json');
	}
	var oTableTieredTariffPolicy;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls =   false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableTieredTariffPolicy = jQuery('#alepo-tieredtariffpolicy-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$("#delete-button").css('display', 'none');
				getSearchCriteria('searchTieredTariffPolicy');
				aoData.push( 
						{ "name": "actionURL", "value": '<%=actionURL%>' },
						{ "name": "plns", "value": '<%=plns%>' },
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "TIEREDTARIFFPOLICY.LIST"},
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions},
						{ "name" : "appFilter", "value": 'table.tieredtariffpolicy.IsPCRF:'+0}
						);
					jQuery.getJSON( sSource, aoData, function (json) { 
						fnCallback(json);
					} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.tieredtariffpolicy.tieredtariffpolicyIndex" , "bVisible": false, "bSortable": false, "aTargets": [<%=countColumn++%>]},
								
								{"sName" : "table.tieredtariffpolicy.name" ,  "aTargets": [<%=countColumn++%>],
										"fnRender": function ( oObj ) {
										return '<a href="#" onclick=getEditUrl("'+oObj.aData[0]+'") >'+oObj.aData[1]+'</a>';
									 }
								},
								{"sName" : "table.tieredtariffpolicy.description" ,  "aTargets": [<%=countColumn++%>],
								        "fnRender": function(oObj){
										 return '<div style= "word-wrap: break-word; width: 200px">'+oObj.aData[2]+'</div>'
										}
								},
								{"sName" : "table.tieredtariffpolicy.accumulation" , "bSortable": false, "aTargets": [<%=countColumn++%>],
										"fnRender": function ( oObj ) {
										return (oObj.aData[3]=="0") ? "Period Based" : (oObj.aData[3]=="1")? "Session Based" :"";
									 }
								},
								{"sName" : "table.tieredtariffpolicy.serviceidentifier" ,"bVisible": false, "bSortable": false, "aTargets": [<%=countColumn++%>]},
								{"sName" : "table.tieredtariffpolicy.ratinggroupidentifier" ,"bVisible": false, "bSortable": false, "aTargets": [<%=countColumn++%>]},
								{"sName" : "table.tieredtariffpolicy.usageaccumulator" ,"bVisible": false, "bSortable": false, "aTargets": [<%=countColumn++%>]},
								{"sName" : "table.tieredtariffpolicy.serviceUnitType" ,"bVisible": false, "bSortable": false, "aTargets": [<%=countColumn++%>],
										"fnRender": function ( oObj ) {
											return serviceUnitType.get(oObj.aData[7]);
											}
										},
								
				                {"sName" : "checkBox" , "bSortable": false, "aTargets": [<%=countColumn++%>],
										"fnRender": function ( oObj ) {
												return checkboxHtml ='<input type="checkbox" name="deleteItem" alt="'+$(oObj.aData[1]).text()+'"  onclick="checkAllRev(this);" value="'+(oObj.aData[0])+'"  />';
										}
								}
				     		]
		});
	});
</script>

<form id="alepo-tieredtariffpolicy-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<alepo-core:button id="add-button"  onClick="navigateToAddPage();" class="add-button" languageKey="TIEREDTARIFFPOLICY_ADD_TIERED_TARRIF_POLICY" dependson="add-tieredtariffpolicy-button"/>
	<alepo-core:button id="delete-button"  languageKey="TIEREDTARIFFPOLICY_DELETE_TIERED_TARRIF_POLICY" class="delete-button" onClick="deleteTieredTariffPolicy();" style="display: none;" />
	<br />
	<br />
	<table id="alepo-tieredtariffpolicy-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_TIME_BILLING_META_GROUPS_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_DESCRIPTION" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_NON_ACCUMULATED" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_SERVICEIDETIFIER" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_RATINGIDENTIFIER" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_USAGEACCUMULATOR" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFFPOLICY_SERVICEUNITTYPE" />
				</th>
				<th>
					<liferay-ui:message key="SELECT_ALL" />
					<br />
					<%=checkBox1%>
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
</form>