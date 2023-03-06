<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@ include file="../init.jsp"%>
<%
	String recordId = "", name = "";
	String mode = request.getParameter("CMD");
	PortletURL editURL = renderResponse.createRenderURL();

	recordId = GetterUtil.getString(request.getParameter("recId"));
	
	TieredTariffPolicy objTieredTariffPolicy = null;
	
	if(StringUtils.isNotEmpty(recordId))
	{
		objTieredTariffPolicy = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicy(new Long(recordId));
	}
	
	if (mode != null && !(mode.equals("form")))
	{
		name = objTieredTariffPolicy.getName();
	}
	String strutsPath = "/ase/tieredtariff_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD","deleteTieredTariff");
	actionURL.setParameter("ENTITY",TieredTariff.class.getName());
	
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	editURL.setParameter("struts_action", strutsPath);
	editURL.setParameter("CMD","tieredtariffedit");
	editURL.setParameter("recId","recId_value");
	editURL.setParameter("tieredTariffPolicyIndex",recordId);
	editURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD","tieredtariffform");
	addURL.setParameter("tieredTariffPolicyIndex","recordId");
	addURL.setWindowState(LiferayWindowState.POP_UP);
%>

<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>

<%@page import="org.apache.commons.lang.StringUtils"%><script type="text/javascript">
   function returnRenderURL(recId,timeOnline, unit)
	{
		var tier;
        if (unit == 4)
        {
            tier = timeOnline / (1024.0 * 1024);
        }
        else if (unit == 3)
        {
            tier = timeOnline / (1024.0);
        }
        else if (unit == 0)
        {
            tier = timeOnline / 3600;
        }
        else if (unit == 1)
        {
            tier = timeOnline / 60;
        }
        else if (unit == 5)
        {
            tier = parseInt(timeOnline);
        }
        else{
        	tier = parseInt(timeOnline);
        }
		var renderURL = '<%=editURL.toString()%>';
		renderURL.replace("recId_value", recId);
		var popup_url = renderURL.replace("recId_value", recId);
		var return_url = 'onclick="modalPopup(\'Details\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ tier+ "</a>";
	}

	function getValue()
	{
		var recId = "<%= recordId %>";
		if(recId == "" || recId == "-1") 
		{
			recId =$("#tieredTariffPolicyIndex").val();
			if(recId == null || recId == "")
			{
				return -1;
			}
		}
		return recId;		
	}
	
	function addRecIdtoUrl()
	{
		var url = "<%= addURL %>";
		url = url.replace("recordId",$("#tieredTariffPolicyIndex").val());
		popup('Add Tier', url, 350, 200);
	}
	var oTableTieredTariff;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableTieredTariff = jQuery('#alepo-tieredtarrif-table').dataTable({
			"bProcessing": true,
			"bFilter": false,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var tieredTariffPolicyIndex = getValue();
				$("#delete-button").css('display', 'none');
				searchColumns='table.tieredtariff.tieredTariffPolicyIndex';searchConditions='eq';searchValues=tieredTariffPolicyIndex;
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "TIEREDTARIFF.LIST"},
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions}
						);
					jQuery.getJSON( sSource, aoData, function (json) { 
						fnCallback(json);
					} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.tieredtariff.tieredTariffIndex" ,"bVisible": false,"bSortable": false, "aTargets": [0]},
								{"sName" : "table.tieredtariffpolicy.name" , "bVisible": true,"bSortable": false, "aTargets": [1]},
								{"sName" : "table.tieredtariff.tier" ,  "aTargets": [2],
									"fnRender": function( oObj ) {
										return returnRenderURL(oObj.aData[0],oObj.aData[2],oObj.aData[3]);
									}
								},
								{"sName" : "table.tieredtariff.tierUnit" ,"bSortable": false,"bSortable": false, "aTargets": [3],
									"fnRender": function( oObj ) {
										if(oObj.aData[3]==0)
										{
											return 'Hours';
										}else if(oObj.aData[3]==1){
											return 'Minutes';
										}else if(oObj.aData[3]==2){
											return 'Seconds';
										}else if(oObj.aData[3]==3){
											return 'KB';
										}else if(oObj.aData[3]==4){
											return 'MB';
										}else if(oObj.aData[3]==5){
											return 'Event';
										
										}
									}},
								{"sName" : "table.rateplan.name as ratePlanName" ,"bSortable": false, "aTargets": [4]},
								{"sName" : "table.tieredtariff.fixedCharge" , "bSortable": false, "aTargets": [5]},
				                {"sName" : "checkBox" , "bSortable": false, "aTargets": [6],
				                "fnRender": function( oObj ) {
										return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
									}
				                }
				     		]
		});
		
	});
</script>
<alepo-core:help name="tieredTariffs-guide"/>
<form id="alepo-tieredtariff-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<table class="taglib-search-iterator">
		<tr>
			<td>
				<b><liferay-ui:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" /></b> &nbsp;<label id="name"> <%=name%></label>
				<input type="hidden" id="tieredTariffPolicyIndex" value="<%= recordId %>" />
			</td>
		</tr>
	</table>
	<br/>
		<input id="add-button" type="Button"  <%= (mode.equals("form")) ? "disabled=\"disabled\"" :"" %> 
			value="<liferay-ui:message key="TIEREDTARIFF_ADD_TIERED_TARRIF"/>" onClick="addRecIdtoUrl();" />
		<input id="delete-button" type="Button" class="delete-button"
			value="<liferay-ui:message key="TIEREDTARIFF_DELETE_TIERED_TARRIF"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', oTableTieredTariff,'#alepo-tieredtariff-list','','json');"
			style="display: none;" />
	<br/>
	<br/>
	<table id="alepo-tieredtarrif-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="TIEREDTARIFF_TIERED_TARIFF_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFF_TIERED_TARIFF_POLICY_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFF_TIME_ONLINE" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFF_TIER_UNIT" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFF_RATE_PLAN" />
				</th>
				<th>
					<liferay-ui:message key="TIEREDTARIFF_FIXED_CHARGE" />
				</th>
				<th><liferay-ui:message key="SELECT_ALL"/><br/><%=checkBox1%></th>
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