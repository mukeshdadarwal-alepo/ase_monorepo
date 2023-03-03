<%@page import="com.alepo.se.crm.rc.utils.tools.ajax.RateReferenceTableSQLAjaxProcessor"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%
	String strutsPath = "/ase/ratereferencetable_view";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "delete");
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	ResourceURL url = renderResponse.createResourceURL();
	url.setParameter("struts_action", strutsPath);
	url.setParameter("processorType",RateReferenceTableSQLAjaxProcessor.class.getName());
	url.setParameter("queryId","RATEREFERENCETABLE_IMPORT.LIST");
	url.setParameter("BLOCK_MODE","true");
%>
<alepo-core:help name="contentRates-guide"></alepo-core:help>
<script type="text/javascript">
	function addtableName(param, url, oTable, resultId, message, type)
	{
		url = url + "&rateReferenceTableName=" + encodeURIComponent($(".tableName").val());
		confirmDelRecords(param, url, oTable,resultId,message, type); 
	}

	var oTableRateReferenceImport="";
	var discountWindow="";
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		oTableRateReferenceImport = jQuery('#alepo-ratereferenceimport-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=url%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$('#delete-button').css('display','none');
				aoData.push( 
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions},
						{ "name": "rateReferenceTableName", 	"value": $(".tableName").val()}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.servicecategoryindex","bVisible": false, "bSortable": true , "aTargets": [0]},								
								{"sName" : "table.category", "bSortable": false, "aTargets": [1]},
								{"sName" : "table.contentlabel", "bSortable": false, "aTargets": [2]},
								{"sName" : "table.description" , "bSortable": false,  "aTargets": [3]},
								{"sName" : "table.rate" , "bSortable": false,  "aTargets": [4]},								
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [5],
									 "fnRender": function ( oObj ) {
          						 		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
         							}
				                }
				     		]
		});
	});

</script>
<div id="resultDiv"></div>
<form id="alepo-ratereferenceimport-list" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="post">	
	<fieldset>
		<legend><liferay-ui:message key="RATE_REFERENCE_IMPORT_LIST" /></legend>
		<table class="taglib-search-iterator">
			<tr style="display: none">			
				<td>
					<b><liferay-ui:message key="RATE_REFERENCE_TABLE_NAME" /> </b>:&nbsp; <input type="text" name="<portlet:namespace/>rateReferenceTableName" readonly="readonly" class="tableName">
				</td>			
			</tr>
		</table>
		<input id="delete-button" type="Button" value="<liferay-ui:message key="RATE_REFERENCE_IMPORT_DELETE"/>"
				onClick="javascript:addtableName('delmultiple', '<%=actionURL.toString()%>', oTableRateReferenceImport,'','','json');"
				style="display: none;" />
		<br />
		<br />
		<table id="alepo-ratereferenceimport-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="RATE_REFERENCE_IMPORT_INDEX" /></th>
					<th><liferay-ui:message key="RATE_REFERENCE_IMPORT_CATEGORY" /></th>
					<th><liferay-ui:message key="RATE_REFERENCE_IMPORT_CONTENT_LABEL" /></th>					
					<th><liferay-ui:message key="RATE_REFERENCE_IMPORT_DESCRIPTION"/></th>
					<th><liferay-ui:message key="RATE_REFERENCE_IMPORT_RATE"/></th>
					<th><%=checkBox1%></th>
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
	</fieldset>
</form>