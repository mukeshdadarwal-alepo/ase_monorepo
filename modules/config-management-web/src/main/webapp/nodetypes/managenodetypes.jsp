
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%><%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "delete"); 
actionURL.setParameter("ENTITY", ConfNodeType.class.getName()); 
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";


PortletURL addNodeType = renderResponse.createRenderURL();
addNodeType.setWindowState(LiferayWindowState.POP_UP);
addNodeType.setParameter("CMD", "addnodetype");

%>
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_MANAGE_NODE_TYPES" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">
			<div class="contents contact-form">
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="colapse-section">		
				
				
			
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
							<liferay-ui:message key="NODETYPES_CLUSTER_NAME" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_PARAMS" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_INSTALLATION_PATH" />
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
	<br />
		
	</div>
</div>

<script>
	jQuery(document).ready(function() {
		createAccordian();
	});
</script>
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
							"name": "modelClass", "value": '<%=ConfNodeType.class.getName()%>'						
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
								{"sName" : "typeName"  , "aTargets": [2],"bVisible": true,									
									"fnRender": function ( oObj ) {
										var a =  '<a href="#" onclick="return showEditPopup('+oObj.aData[0]+')">'+oObj.aData[2]+' </a>';
	              						return a;
									}},				
								{"sName" : "params"  , "aTargets": [3],"bVisible": true},				
								{"sName" : "installationPath"  , "aTargets": [4],"bVisible": true}											
																
				     		]
		});
	});	
	function showEditPopup(id){
		var url = '<%=addNodeType%>';
		addContentsPopup('Update Cluster Info',url+"&recId="+id,600,350);
	}
	</script>