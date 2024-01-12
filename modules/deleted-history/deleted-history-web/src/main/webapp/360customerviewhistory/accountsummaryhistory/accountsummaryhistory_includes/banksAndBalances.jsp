<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>

<%@page import="com.alepo.product.ase.service.BankInstancesLocalServiceUtil"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>

<%@page import="java.text.SimpleDateFormat"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="java.util.Date"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.service.BankInstancesHistoryLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BankInstancesHistory"%>

<%@include file="banktypes.js.jsp" %>

<%
	String userId2 = String.valueOf(usersHistoryObject.getUserIndex());
	String userName = String.valueOf(usersHistoryObject.getUserId());
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol1 = constantsMap.get("CurrencySymbol");
	
    double userTotalBalance=usersHistoryObject.getUserPaymentBalance();
    int countColumn=0;
    int countColumns=1;
%>
<script type="text/javascript">
function getIndex(columns,column,index){
	var returnindex = index - (parseInt(columns) - parseInt(column));
	return returnindex;
	}
</script>

<script type="text/javascript">
	var oTablebankInstancesHistory;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTablebankInstancesHistory = jQuery('#alepo-bankInstancesHistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "processorType",    "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",		  "value": "bankinstanceshistory.list"},
						{ "name": "searchColumns", 	  "value": 'table.bi.crmSystemId'},
						{ "name": "searchValues", 	  "value": '<%=userId2%>'},
						{ "name": "DISPLAY_ALL", 	  "value": 'true'},
						{ "name": "searchConditions", "value": 'eq'}
				);
				$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						fnCallback(json);
					}
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"bAutoWidth": false,
			"iDisplayLength" : 6,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.bi.bankInstanceIndex", "bVisible": false, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "table.bt.isSharedBank", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										if(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',1)] == 1) {
											return '<img src="<%=ctxPath%>/html/images/group.png" />';
										} else {
											return '';
										}
									}
								},<%countColumns++;%>
							{"sName" : "table.bt.bankName", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "table.bt.bankCategory", "bVisible": false, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
								{"sName" : "table.bi.balance", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										if((oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] != null) || (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] != "")) {
											if(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] == "0") {
												var isNegative = false;
												if((oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',4)] != null) || (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',4)] != "") || (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',4)] != 0)) {
													var convertedValue = "";
													var objValue = 0;
													var categoryValue = getCategoryValue(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',3)]);
													objValue = parseFloat(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',4)]);
													if(parseFloat(objValue) < 0) {
														isNegative = true;
														objValue = parseFloat(objValue) * (-1);
													}
													convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
													var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
													if(isNegative == true) {
														return "-"+convertedValue + " " +unitValue;
													} else {
														return convertedValue + " " +unitValue;
													}
												} else {
													return "0";
												}
											} else if (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] == "1"){
												return "Unlimited";
											}
										} else {
											return "";
										}
									}
								},<%countColumns++;%>	
								{"sName" : "table.bi.accumulatedusage", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
										if((oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] != null) || (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] != "")) {
											if(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] == "0") {
												var isNegative = false;
												if((oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',5)] != null) || (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',5)] != "") || (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',5)] != 0)) {
													var convertedValue = "";
													var objValue = 0;
													var categoryValue = getCategoryValue(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',3)]);
													objValue = parseFloat(oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',5)]);
													if(parseFloat(objValue) < 0) {
														isNegative = true;
														objValue = parseFloat(objValue) * (-1);
													}
													convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
													var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
													if(isNegative == true) {
														return "-"+convertedValue + " " +unitValue;
													} else {
														return convertedValue + " " +unitValue;
													}
												} else {
													return "0";
												}
											} else if (oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',7)] == "1"){
												return "Unlimited";
											}
										} else {
											return "";
										}
									}
								},<%countColumns++;%>
								{"sName" : "[d]table.bi.validityDate", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>],
									"fnRender": function ( oObj ) {
									 	return toDateTimeFormat((oObj.aData[getIndex('<%=countColumns%>','<%=countColumn%>',6)]));
									}
								},<%countColumns++;%>
								{"sName" : "table.bi.isUnlimitedBank", "bVisible": false, "bSortable": true , "aTargets": [<%=countColumn++%>]}<%countColumns++;%>
								
							]
		});
	});
</script>
<div class="content-tab">
	<h2><label><liferay-ui:message key="BILL_BALANCES_AND_BANK"/></label></h2> 
	<table id="alepo-bankInstancesTotalBalance-table" class="display">
		<tr>
			<td width="50%" nowrap="nowrap">
				<label><liferay-ui:message key="TOTAL_BALANCE"/></label>
			</td>
			<td width="50%" nowrap="nowrap">
				<label for="userTotalBalance" style="display:block;text-align:left"><%=currencySymbol1+" "+userTotalBalance %></label>
			</td>
		</tr>
	</table>
	<table id="alepo-bankInstancesHistory-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="BANKINSTANCEINDEX" /></th>
			<th><liferay-ui:message key="SHARED_BANK" /></th>
			<th><liferay-ui:message key="BANK_NAME"/></th>
			<th><liferay-ui:message key="BANK_CATEGORY"/></th>
			<th><liferay-ui:message key="REMAINING_BALANCE"/></th>
			<th><liferay-ui:message key="ACCUMULATE_USAGE"/></th>
			<th><liferay-ui:message key="BILL_BALANCE_VALIDITY"/></th>
			<th><liferay-ui:message key="UNLIMITED"/></th>
		</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="7" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</div>