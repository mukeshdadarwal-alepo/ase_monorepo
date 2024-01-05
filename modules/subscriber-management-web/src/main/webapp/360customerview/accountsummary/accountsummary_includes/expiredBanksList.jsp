<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@ include file="../../../init.jsp"%>
<%@include file="banktypes.js.jsp" %>
<%
	Log logger=LogFactoryUtil.getLog("expiredServicesList.jsp");
	String userIndex = (String) request.getParameter("recId");
%>
<script type="text/javascript">
   var  userIndex="<%=userIndex%>";
	var oTableExpiredBanks;
	var toExport = false;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableExpiredBanks = jQuery('#alepo-expiredbanks-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "actionURL", "value": '<%=actionURL%>' },
						{ "name": "plns", "value": '<%=plns%>' },
						{ "name" : "appFilter", "value": 'table.bi.crmSystemId:'+userIndex},
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId", "value": "expiredBanks.list"}
						);
					jQuery.getJSON( sSource, aoData, function (json) { 
						fnCallback(json);
					} );
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 4, "dsc" ]],
			"aoColumnDefs": [
								{"sName" : "table.bt.bankName" ,"bVisible": true, "bSortable": true,"aTargets": [0]},			
								{"sName" : "table.bt.isSharedBank", "bVisible": true, "bSortable": true , "aTargets": [1],
								"fnRender": function ( oObj ) {
										if(oObj.aData[1] == 1) {
											return '<img src="<%=ctxPath%>/html/images/group.png" />';
										} else {
											return '';
										}
									}
								},
								{"sName" : "table.bt.bankCategory" ,"bVisible": false, "bSortable": true,"aTargets": [2]},
								{"sName" : "table.bi.balance" ,"bVisible": true, "bSortable": true,"aTargets": [3],
								"fnRender": function ( oObj ) {
										if((oObj.aData[6] != null) || (oObj.aData[6] != "")) {
											if(oObj.aData[6] == "0") {
												var isNegative = false;
												if((oObj.aData[3] != null) || (oObj.aData[3] != "") || (oObj.aData[3] != 0)) {
													var convertedValue = "";
													var objValue = 0;
													var categoryValue = getCategoryValue(oObj.aData[2]);
													objValue = parseFloat(oObj.aData[3]);
													if(parseFloat(objValue) < 0) {
														isNegative = true;
														objValue = parseFloat(objValue) * (-1);
													}
													convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
													var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
													if(oObj.aData[2] == "1") {
														return objValue;
														//setValueBank(objValue, count);
														//count++;
													}
													if(isNegative == true) {
														return "-"+convertedValue + " " +unitValue;
													} else {
														return convertedValue + " " +unitValue;
													}
												} else {
													return "0";
												}
											} else if (oObj.aData[6] == "1"){
												return "Unlimited";
											}
										} else {
											return "";
										}
									}
								},
								{"sName" : "table.bi.accumulatedusage" ,"bVisible": true, "bSortable": true,"aTargets": [4],
								"fnRender": function ( oObj ) {
										if((oObj.aData[6] != null) || (oObj.aData[6] != "")) {
											if(oObj.aData[6] == "0") {
												var isNegative = false;
												if((oObj.aData[4] != null) || (oObj.aData[4] != "") || (oObj.aData[4] != 0)) {
													var convertedValue = "";
													var objValue = 0;
													var categoryValue = getCategoryValue(oObj.aData[2]);
													objValue = parseFloat(oObj.aData[4]);
													if(parseFloat(objValue) < 0) {
														isNegative = true;
														objValue = parseFloat(objValue) * (-1);
													}
													convertedValue = convertSmallUnitToBigUnit(categoryValue, parseFloat(objValue));
													var unitValue = getBankTypeUnitAndValue(categoryValue)[0];
													if(oObj.aData[2] == "1") {
														return objValue;
														
														//setValueBank(objValue, count);
														//count++;
													}
													if(isNegative == true) {
														return "-"+convertedValue + " " +unitValue;
													} else {
														return convertedValue + " " +unitValue;
													}
												} else {
													return "0";
												}
											} else if (oObj.aData[6] == "1"){
												return "Unlimited";
											}
										} else {
											return "";
										}
									}
								},
								{"sName" : "[d]table.bi.validityDate", "bVisible": true, "bSortable": true , "aTargets": [5],
									"fnRender": function ( oObj ) {									
		                				return toDateTimeFormat(oObj.aData[5]);
									}
								},
								{"sName" : "table.bi.isUnlimitedBank" ,"bVisible": false, "bSortable": true,"aTargets": [6]}
				     		]
		});
	});
	

</script>
<fieldset>
	
<form id="alepo-expiredbanks-list" name="<portlet:namespace/>fm" action=""
	method="post">

	<table id="alepo-expiredbanks-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="BANK_NAME" /></th>
				<th><liferay-ui:message key="SHARED_BANK" /></th>
				<th><liferay-ui:message key="BANK_CATEGORY" /></th>
				<th><liferay-ui:message key="CUSTOMER_DETAILS_BALANCE" /></th>
				<th><liferay-ui:message key="ACCUMULATE_USAGE" /></th>
				<th><liferay-ui:message key="SUBSCRIPTIONS_EXPIRYDATE" /></th>
				<th><liferay-ui:message key="UNLIMITED" /></th>
				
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
</fieldset>
	<hr/>
	<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">