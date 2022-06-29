<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.ExportTemplate"%>
<%@ include file="../init.jsp" %>
<%
	String strutsPath = "/querybuilder/querybuilder_action";
	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("struts_action", strutsPath);
	editURL.setParameter("CMD", "editform");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("ENTITY",ExportTemplate.class.getName());
	editURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY",ExportTemplate.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	 
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "form");
	addURL.setParameter("recId", "recIdValue");
	
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("queryId", "exportTemplate.list");
	resourceURL.setParameter("BLOCK_MODE", "true");
	
%>

<%@page import="javax.portlet.ResourceURL"%><script>
  function createURL(templateIndex)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue",templateIndex);
		//alert(url);
		z=modalPopup('Update ExportTemplate',url);
	    return z;
	}

 function addForm(){
 	window.location = "<%=addURL%>";
 
 }
	var oTable;
	var searchColumns='table.customstatus';
	var searchValues=''+$("#status").val();
	var searchConditions=''+$("#statusCheck").val();
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		$('#delete-button').css('display', 'none');
		oTable = jQuery('#alepo-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var ssearch = getSearchCriteria('searchInventoryRepository');
				aoData.push( 
						{ "name": "searchColumns", 		"value": ssearch['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": ssearch['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": ssearch['SEARCH_CONDITIONS']}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.exporttemplate.templateIndex", "bVisible": false, "bSortable": false,  "aTargets": [0]},
								{"sName" : "table.exporttemplate.templateName", "bVisible": true, "bSortable": false ,"aTargets": [1],
									"fnRender": function ( oObj ) {
										return '<a href="javascript: ;;" onclick="createURL(' + oObj.aData[0] + ');">' + oObj.aData[1] + '</a>';
									}
								
								},
								{"sName" : "table.exporttemplate.templateDescription", "bVisible": true, "bSortable": true,  "aTargets": [2]},
								{"sName" : "table.USER_.userId", "bVisible": true, "bSortable": true,  "aTargets": [3]},
								{"sName" : "[d]table.exporttemplate.lastUpdatedOn", "bVisible": true, "bSortable": true,  "aTargets": [4]},
								
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [5],
									 "fnRender": function ( oObj ) {
          						 		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
         							}
				                }
				     		]
		});
	});
	
	
	
	
</script>
<form id="alepo-list" name="<portlet:namespace/>fm" action="<%=""%>"
	method="post">
	<br/><br/>
	
	<input id="add-button" type="Button"
		value="<liferay-ui:message key="ADD_TEMPLATE"/>"
		onClick="addForm()" />
	
	<input id="delete-button" type="Button" value="<liferay-ui:message key="DELETE_TEMPLATE"/>" 
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', oTable,'','','json');" 
			style="display: none;"
		/>	
	<br/><br/>
<table id="alepo-table" class="display">
	<thead> 
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="TEMPLATE_INDEX" /></th> 
			<th><liferay-ui:message key="TEMPLATE_NAME" /></th> 
			<th><liferay-ui:message key="DESCRIPTION" /></th> 
			<th><liferay-ui:message key="QUERY_BUILDER_CREATEDBY" /></th> 
			<th><liferay-ui:message key="QUERY_BUILDER_LAST_UPDATED_ON" /></th> 
			<th><%=checkBox1%></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="11" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</form>
