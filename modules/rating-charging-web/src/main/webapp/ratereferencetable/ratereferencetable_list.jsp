<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>

<%
	String strutsPath = "/ase/ratereferencetable_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY", RateReferenceTables.class
			.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='"
			+ "checkAll(this);'/>";
%>

<script type="text/javascript">

    function renderURL(name, index){
		<%PortletURL pRateGroupURL = renderResponse.createRenderURL();
			pRateGroupURL.setWindowState(WindowState.NORMAL);
			pRateGroupURL.setParameter("struts_action", strutsPath);
			pRateGroupURL.setParameter("CMD", "edit");
			//pRateGroupURL.setParameter("recId", index);%>
		var url = '<%=pRateGroupURL%>' + 					
					'&' + 'recId=' + index;
		return '<a href="' + url + '">' + name + '</a>'
	}
	function addImportLink(tableIndex){
	
		<%
			PortletURL importURL = renderResponse.createRenderURL();
			importURL.setParameter("struts_action", "/ase/ratereferencetable_action");
			importURL.setParameter("CMD", "form");
		%>
		var url = '<%=importURL%>' + "&" + '<%=plns%>' + "recordId="+tableIndex;
	
		return url;
	}
	
	var oTableRateReferenceTable="";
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
		oTableRateReferenceTable = jQuery('#alepo-ratereferencetable-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$('#delete-button').css('display','none');
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "ratereferencetable.list"},
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions}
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
								{"sName" : "table.ratereferencetables.rateReferenceTableIndex","bVisible": false, "bSortable": true , "aTargets": [0]},
								{"sName" : "table.ratereferencetables.referenceTableName", "bSortable": false, "aTargets": [1]},
								{"sName" : "table.ratereferencetables.description", "bSortable": false, "aTargets": [2]},
								{"sName" : "Import" , "bSortable": false,
          						 	"fnRender": function ( oObj ) {
          						 	return '<a href="'+addImportLink(oObj.aData[0])+'">Import</a>';
          						
         						}, "aTargets": [3]},									
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [4],
									 "fnRender": function ( oObj ) {
          						 		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
         							}
				                }
				     		]
		});
	});
	
	function onSuccessExecute(data){
		oTableRateReferenceTable.fnDraw(true);
	}
</script>
<div id="resultDiv"></div>
<form id="alepo-ratereferencetable-list" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="post">	
	<fieldset>
		<legend>
			<liferay-ui:message key="RATE_REFERENCE_TABLE_LIST" />
		</legend>
	<%if(isShowable("deleteReference")){ %>	
		<input id="delete-button" type="Button"
			value="<liferay-ui:message key="RATE_REFERENCE_TABLE_DELETE"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', oTableRateReferenceTable,'','Deleting this Record will Delete Data present in the Table!! Are you sure you want to delete Records?','json');"
			style="display: none;" />
	<%} %>
		<br />
		<br />
		<table id="alepo-ratereferencetable-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th>
						<liferay-ui:message key="RATE_REFERENCE_TABLE_INDEX" />
					</th>
					<th>
						<liferay-ui:message key="RATE_REFERENCE_TABLE_NAME" />
					</th>
					<th>
						<liferay-ui:message key="RATE_REFERENCE_TABLE_DESCRIPTION" />
					</th>
					<th>
						<liferay-ui:message key="IMPORT"/>
					</th>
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