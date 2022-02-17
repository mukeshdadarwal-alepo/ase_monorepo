<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.ConfOperations"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/confmanage_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "opsdelete"); 
actionURL.setParameter("ENTITY", ConfOperations.class.getName());
actionURL.setParameter("nodeType", request.getParameter("nodeType"));
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";


PortletURL addOps = renderResponse.createRenderURL();
addOps.setWindowState(LiferayWindowState.POP_UP);
addOps.setParameter("CMD", "addops");
addOps.setParameter("ENTITY", ConfOperations.class.getName());
addOps.setParameter("nodeType", request.getParameter("nodeType"));

String globalValue = GetterUtil.getString(request.getParameter("global"));
addOps.setParameter("global",globalValue);

%>
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_MANAGE_OPERATIONS" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">			
		<div class="contents contact-form">
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="colapse-section">	
			
				<input type="button" onClick="return addContentsPopup('Add Operation','<%=addOps %>',500,250)" value="Add Operation" />
				
				<input type="button" id="delete-button" style="display:none" value='Delete' onclick="javascript: confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableevent,'#alepo-nodes-list','','json');loadTreeView();">
		    	<br/>
		    	<br/>
			
			<table id="alepo-nodes-table" class="display">
				<thead>
					<tr class="portlet-section-header results-header">
						<th>
							<liferay-ui:message key="NODETYPES_OPERATION_ID" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_OPERATION_NAME" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_TYPE" />
						</th>										
						<th width="1">
							<center><%=checkBox2%></center>
						</th>				
					</tr>
				</thead>
				<tbody>
					<tr>
						<td colspan="2" class="dataTables_empty">
							Loading data from server
						</td>
					</tr>
				</tbody>
			</table>
			</div>
		</form>	
	</div>
	   <div style="clear:both"></div>
	</div>
</div>
<script>
jQuery(document).ready(function(){
	createAccordian();
});

var searchColumns='';
var searchValues='';
var searchConditions='';
	var oTableevent	;
	jQuery(document).ready(function() {			
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableevent = jQuery('#alepo-nodes-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				jQuery("#delete-button").css('display', 'none');
				aoData.push( 
						{ 
							"name": "modelClass", "value": '<%=ConfOperations.class.getName()%>'	
						});	
				aoData.push( 
						{ 
							"name": "appFilter", "value" : 'nodeType:<%=request.getParameter("nodeType")%>,isGlobal:<%=request.getParameter("global")%>' 						
						});			
				
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "recId"  , "aTargets": [0],"bVisible": true},
								{"sName" : "operationName"  , "aTargets": [1],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<a href="#" onclick="return showEditPopup('+oObj.aData[0]+')">'+oObj.aData[1]+' </a>';
	              						return checkboxHtml;
										}
								},								
								{"sName" : "operationType"  ,"aTargets":[2]},								
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [3],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="checkbox" onclick="checkAllRev(this);"  value="'+oObj.aData[0]+'" name="deleteItem">';
                  						return checkboxHtml;
									}
								}
				     		]
		});
	});	
	
function showEditPopup(id){
	var url = '<%=addOps%>';
	addContentsPopup('Update Operation',url+"&recId="+id,500,250);
}
</script>