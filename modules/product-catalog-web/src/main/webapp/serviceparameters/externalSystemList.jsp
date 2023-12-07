<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.util.tools.ajax.WebServiceTableAjaxProcessor"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@ include file="../init.jsp" %>
<%
	Log logger = LogFactoryUtil.getLog("External System List");
	logger.info("operation >> "+request.getParameter("operation"));
	String eleID=request.getParameter("eleID");
	ResourceURL url = renderResponse.createResourceURL();
	url.setParameter("MODE", "REMOTE");
	url.setParameter("REMOTE_COMMAND", request.getParameter("operation"));
%>
<script type="text/javascript">
		var oTableExternalServiceList;
		var searchColumns='';
		var searchValues='';
		var searchConditions='';	
		jQuery(document).ready(function() {
				TableToolsInit.sSwfPath = swfPath;
				TableToolsInit.oFeatures.bCopy = false;
		  		TableToolsInit.oFeatures.bXls =  false;
				TableToolsInit.oFeatures.bPrint = false;
				TableToolsInit.oFeatures.bCsv =  false; 
				oTableExternalServiceList = jQuery('#alepo-externallist-table').dataTable({
					"bProcessing": true,
					"bServerSide": true,
					"sAjaxSource": '<%=url%>',
					"fnServerData": function ( sSource, aoData, fnCallback ) {
						aoData.push( 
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
					"aaSorting": [[ 1, "asc" ]],
					"aoColumnDefs": [
										{"sName" : "table.groupName" , "bVisible": true, "bSortable": false, "aTargets": [0], 
											"fnRender": function ( oObj ) {
												return '<a href="javascript: ;;" onclick=selectDefaultValue("'+oObj.aData[0]+'") >'+oObj.aData[0]+'</a>';
												jQuery('#groupSelect').append('<option value="'+oObj.aData[0]+'">'+oObj.aData[1]+'</option>');
											}
										},
										{"sName" : "table.groupIndex" , "bVisible": false, "bSortable": false, "aTargets": [1]},
										{"sName" : "table.active" , "bVisible": false, "bSortable": false, "aTargets": [2]}
						     		]
				});
				if('<%=request.getParameter("closeit")%>'=='true'){
					Liferay.Popup.close(this);
				}
	 	});
		function selectDefaultValue(value){
					jQuery('#defaultValue').val(value);
					jQuery('#'+'<%=eleID%>').val(value);
					$('#cancel-button-ext').click();
				}
	</script>
	<fieldset>
		<legend><liferay-ui:message key="EXTERNAL_SYSTEM_LIST" /></legend>
		<table id="alepo-externallist-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th>
						<liferay-ui:message key="ACCESS_PROFILE_TEMPLATE_NAME" />
					</th>
					<th>
						<liferay-ui:message key="ACCESS_PROFILE_TEMPLATE_INDEX" />
					</th>
					<th>
						<liferay-ui:message key="GROUP_ACTIVE" />
					</th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td colspan="3" class="dataTables_empty">
						Loading data from server
					</td>
				</tr>
			</tbody>
		</table>
		<input type="button" class="cancel-button" id="cancel-button-ext" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
	</fieldset>