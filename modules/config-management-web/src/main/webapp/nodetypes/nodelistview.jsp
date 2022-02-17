<%@page import="com.alepo.product.ase.model.ConfigurationNodes"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page
	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "deletedependentcheck"); 
actionURL.setParameter("ENTITY", ConfNode.class.getName()); 
actionURL.setParameter("DEPENDENTDELETEENTITIES",ConfigurationNodes.class.getName()+",nodeId");
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";


PortletURL addNode = renderResponse.createRenderURL();
addNode.setWindowState(LiferayWindowState.POP_UP);
addNode.setParameter("CMD", "addnode");
addNode.setParameter("nodeType", request.getParameter("nodeType"));

PortletURL cloneNode = renderResponse.createRenderURL();
cloneNode.setWindowState(LiferayWindowState.POP_UP);
cloneNode.setParameter("CMD", "addnode");
cloneNode.setParameter("nodeType", request.getParameter("nodeType"));
cloneNode.setParameter("clone", "1");

%>

<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_NODELIST" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">
		<div class="contents contact-form">
			<form id="alepo-nodes-list" name="<portlet:namespace/>fm"
				action="<%=actionURL%>" method="post">
				<div class="colapse-section">
					<input type="button"
						onClick="return addContentsPopup('Add Node','<%=addNode%>',500,250)"
						value="Add Node" />

					<input type="button" id="delete-button" style="display: none"
						value='Delete'
						onclick="javascript: confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableevent,'#alepo-nodes-list','','json');loadTreeView();">
					<br />
					<br />

					<table id="alepo-nodes-table" class="display">
						<thead>
							<tr class="portlet-section-header results-header">
								<th>
									<liferay-ui:message key="NODETYPES_RECORDID" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_RECORDID" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_HOST" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_PORT" />
								</th>
								<th>
									<liferay-ui:message key="NODETYPES_CLONE" />
								</th>
								<th>
									<center><%=checkBox2%></center>
								</th>
								<th>
									<center>
										<liferay-ui:message key="NODETYPES_IS_MASTER" />
									</center>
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
		<div style="clear: both"></div>
		<br />
	</div>
</div>

<script type="text/javascript">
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
							"name": "modelClass", "value": '<%=ConfNode.class.getName()%>'						
						});
				aoData.push( 
						{ 
							"name": "appFilter", "value" : 'nodeType:<%=request.getParameter("nodeType")%>' 						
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
								{"sName" : "recId"  , "aTargets": [0],"bVisible": false},
								{"sName" : "recId"  , "aTargets": [1],"bVisible": true,
									"fnRender": function ( oObj ) {
										var a =  '<a href="#" onclick="return showEditPopup('+oObj.aData[0]+')">'+oObj.aData[0]+' </a>';
	              						return a;
										}
								},
								{"sName" : "host"  , "aTargets": [2],
									"fnRender": function ( oObj ) {
										var b =  '<a href="#" onclick="return showEditPopup('+oObj.aData[0]+')">'+oObj.aData[2]+' </a>';
	              						return b;
										}
								},	
								{"sName" : "port"  , "aTargets": [3],"bVisible": true},
								{"sName" : "clone"  , "aTargets": [4],
									"fnRender": function ( oObj ) {
										var b =  '<input type="button" onclick="return cloneNodeData('+oObj.aData[0]+')" value="Clone" />';
	              						return b;
										}
								},							
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [5],
									"fnRender": function ( oObj ) {
										var disable = "";
										
										if(oObj.aData[6]==0)										
										return  '<center><input type="checkbox" onclick="checkAllRev(this);"  value="'+oObj.aData[0]+'" name="deleteItem" '+disable+'></center>';
										else
										return "<center>N/A</center>";
                  						
									}
								},
								{"sName" : "isMaster"  , "aTargets": [6],"bVisible": false}
								
				     		]
		});
	});	
	
</script>
<script>
jQuery(document).ready(function(){
	createAccordian();
});
function showEditPopup(id){
	var url = '<%=addNode%>';
	addContentsPopup('Update Node',url+"&recId="+id,500,250);
	return false;
}
function cloneNodeData(id){
	var url = '<%=cloneNode%>';	
	addContentsPopup('Clone Node', url + "&recId=" + id, 500, 250);
	return false;
}
</script>


