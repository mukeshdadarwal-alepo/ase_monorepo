<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
	
<%@ include file="../../../init.jsp"%>
<%@include file="banktypes.js.jsp" %>

<%
	String userIndex = (String) request.getParameter("recId");
%>

<script type="text/javascript">
   var  userIndex="<%=userIndex%>";
	var oTableRecurringGiftTransfer;
	var toExport = false;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableRecurringGiftTransfer = jQuery('#alepo-recurringgifttransfer-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "actionURL", "value": '<%=actionURL%>' },
						{ "name": "plns", "value": '<%=plns%>' },
						{ "name" : "appFilter", "value": 'table.rgt.gifterSubscriberIndex:'+userIndex},
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId", "value": "recurringgifttransferdetails.list"}
						);
					jQuery.getJSON( sSource, aoData, function (json) { 
						fnCallback(json);
					} );
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
      "aaSorting": [[ 0, "dsc" ]],
			"aoColumnDefs": [
								{"sName" : "table.ur.userId" ,"bVisible": true, "bSortable": true,"aTargets": [0]},
								{"sName" : "table.scf.configValue" ,"bVisible": true, "bSortable": true,"aTargets": [1]},
								{"sName" : "table.bts.bankName" ,"bVisible": true, "bSortable": true,"aTargets": [2]},
                {"sName" : "table.rgt.amountToTransfer" ,"bVisible": true, "bSortable": true,"aTargets": [3],
                "fnRender": function ( oObj ) {	
                return oObj.aData[3]+" "+oObj.aData[4];
                  }
                },
                {"sName" : "table.rgt.unit" ,"bVisible": true, "bSortable": true,"aTargets": [4],
                "fnRender": function ( oObj ) {
                  return ""
                  }  
                }
                                                
							]
		});
	});
								
			
			
			
</script>
<fieldset>
	
<form id="alepo-recurringgifttransfer-list" name="<portlet:namespace/>fm" action=""
	method="post">

	<table id="alepo-recurringgifttransfer-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="Giftee_Id" /></th>
				<th><liferay-ui:message key="Bank_Types" /></th>
				<th><liferay-ui:message key="Bank_Names" /></th>
        <th><liferay-ui:message key="Amount_Transfered" /></th>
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





