<%@page import="com.alepo.product.ase.model.EventVariables"%>
<%@page import="com.alepo.product.ase.model.Event"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@include file="../init.jsp"%>

<% 
    String strutsPath = "/notify/templatevar_action"; 
    actionURL.setParameter("struts_action", strutsPath); 
    actionURL.setParameter("CMD", "delete"); 
    actionURL.setParameter("ENTITY", EventVariables.class.getName()); 
    String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>"; 
      
   
    StringBuilder templatePath = new StringBuilder(); 
    templatePath.append(renderResponse.createResourceURL()+"&");
    templatePath.append("iDisplayLength=1&");
    templatePath.append("modelClass="+EventVariables.class.getName()+"&");    
    templatePath.append("sColumns=variableName%2CexecuteScript&");    
    templatePath.append("appFilter=variableName:");    
    
            
%>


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
		oTableevent = jQuery('#alepo-event-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "modelClass", "value": '<%=EventVariables.class.getName()%>' }
						);
			
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "variableName"  , "aTargets": [0],"bVisible": false},
								{"sName" : "variableName"  , "aTargets": [1],
									"fnRender": function ( oObj ) {
										var link ='<a href=\'#\' onclick=\'return editVariable("'+oObj.aData[0]+'")\' ><i class="fa-solid fa-pen pr-1"></i>'+oObj.aData[0]+'</a>';
										return link;
									}},
								{"sName" : "executeScript"  , "aTargets": [2],"bVisible": false},
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [3],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="checkbox" onclick="checkAllRev(this);"  value="'+oObj.aData[0]+'" name="deleteItem">';
                  						return checkboxHtml;
									}
								}
				     		]
		});
	});
	
	function editVariable(id){		
		var path = '<%=templatePath%>'+id;
		jQuery.getJSON( path, null, function (json) { 				
			//alert(json.aaData[0][1]);
			jQuery("input[name=<portlet:namespace/>variableName]").val(json.aaData[0][0]);
			jQuery("textarea[name=<portlet:namespace/>executeScript]").val(json.aaData[0][1]);
			jQuery("input[type=submit]").val("Update");
		});
		
		return false;
	}
	function resetTemplateForm(){
		jQuery("input[type=submit]").val("Save");
		$('#variables-fm').resetForm();	    	
		
	}
</script>
<form id="alepo-event-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
	method="post">
	<div class="actions">
		<input type="button" class="delete-button" value='<liferay-ui:message key="DELETE_VARIABLE" />' onclick="javascript: confirmAndDeleteMultiple('<%=actionURL.toString()%>',oTableevent);">
	</div>
	<br/>
	<br/>
	<table id="alepo-event-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="RECORDID" />
				</th>
				<th>
					<liferay-ui:message key="VARIABLENAME" />
				</th>
				<th>
					<liferay-ui:message key="CONTENTS" />
				</th>				
				<th>
					<center><%=checkBox1%></center>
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
</form>