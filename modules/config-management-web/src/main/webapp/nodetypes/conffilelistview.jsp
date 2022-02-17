<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.model.ConfFilePath"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "deletedependentcheck"); 
actionURL.setParameter("ENTITY", ConfFilePath.class.getName()); 
actionURL.setParameter("DEPENDENTDELETEENTITIES",Configurations.class.getName()+","+"confPathId");
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";

PortletURL addConfig = renderResponse.createRenderURL();
addConfig.setWindowState(LiferayWindowState.POP_UP);
addConfig.setParameter("CMD", "addconfig");
addConfig.setParameter("nodeType", request.getParameter("nodeType"));
addConfig.setParameter("global", request.getParameter("global"));
%>

<div class="accordion">
<h5 class="portlet-msg-accordian">
	<a href="#"><liferay-ui:message key="NODETYPES_CONFIGURATION_FILELIST" /></a>
</h5>
<div class="ui-accordion ui-accordion-content ui-widget-content">
	<div class="contents contact-form">
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="colapse-section">	
			
				<input type="button" onClick="return addContentsPopup('Add Configuration File','<%=addConfig%>',500,250)" value="Add Config File" />
				
				<input type="button" id="delete-button" style="display:none" value='Delete' onclick="javascript: confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableevent,'#alepo-nodes-list','','json');loadTreeView();">
		    	<br/>
		    	<br/>
			
			<table id="alepo-nodes-table" class="display">
				<thead>
					<tr class="portlet-section-header results-header">
						<th>
							<liferay-ui:message key="NODETYPES_RECORDID" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_PATHNAME" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_FULLPATH" />
						</th>	
						<th>
							<liferay-ui:message key="NODETYPES_ISHIDDEN" />
						</th>
											
						<th>
							<center><%=checkBox2%></center>
						</th>	
						<th>
							<liferay-ui:message key="NODETYPES_ISSPECIAL" />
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
							"name": "modelClass", "value": '<%=ConfFilePath.class.getName()%>'						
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
								{"sName" : "pathName"  , "aTargets": [1],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<a href="#" onclick="return showEditPopup('+oObj.aData[0]+')">'+oObj.aData[1]+' </a>';
	              						return checkboxHtml;
										}
								},								
								{"sName" : "path"  , "aTargets": [2]},		
								{"sName" : "isHidden" , "bSortable": false, "aTargets": [3],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  'No';
										if(oObj.aData[3]=="1")checkboxHtml="Yes";
                  						return checkboxHtml;
									}
								},	
																
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [4],
									"fnRender": function ( oObj ) {
										var checkboxHtml = ''; 
										if(oObj.aData[5]=="0")
											checkboxHtml = '<input type="checkbox" onclick="checkAllRev(this);"  value="'+oObj.aData[0]+'" name="deleteItem">';
                  						return checkboxHtml;
									}
								},
								{"sName" : "isSpecial"  ,"bSortable": false, "bVisible": false,"aTargets": [5],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  'No';
										if(oObj.aData[5]=="1")checkboxHtml="Yes";
                  						return checkboxHtml;
									}
								}
				     		]
		});
	});	
	
</script>
<script>
jQuery(document).ready(function(){
	createAccordian();
});
function showEditPopup(id){
	var url = '<%=addConfig%>';
	addContentsPopup('Update Config File Info',url+"&recId="+id,500,250);
}
</script>