<%@page import="com.alepo.product.ase.service.LogPathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.LogPath"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@ include file="../init.jsp"%>
<%
 	int recId = Integer.parseInt(request.getParameter("recId"));
	LogPath record = LogPathLocalServiceUtil.getLogPath(recId);	
/* 	int nodeId = Integer.parseInt(request.getParameter("nodeId"));
	ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);	
 */
 
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("CMD", "showlogs");
	actionURL.setParameter("recId",request.getParameter("recId"));
	actionURL.setParameter("nodeId",request.getParameter("nodeId"));
	
	ResourceURL serverProcessingPath = renderResponse.createResourceURL();
	serverProcessingPath.setParameter("struts_action", strutsActionPath);
	serverProcessingPath.setParameter("CMD", "showlogfolder");	
	serverProcessingPath.setParameter("recId",request.getParameter("recId"));
	serverProcessingPath.setParameter("nodeId",request.getParameter("nodeId"));
	
	
	PortletURL showlogs =renderResponse.createRenderURL();
	showlogs.setParameter("CMD", "showlog");
	showlogs.setParameter("recId",request.getParameter("recId"));
	showlogs.setParameter("nodeId",request.getParameter("nodeId"));
	showlogs.setParameter("global","0");
 %>	
<div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_PATH_IDENTIFIER" /></label><%= record.getPathName()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_FOLDERPATH" /></label><%= record.getPath()%></p>
</div>
<br />
<div class="accordion">
<h5 class="portlet-msg-accordian">
	<a href="#"><liferay-ui:message key="Log File List" /></a>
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
							<liferay-ui:message key="NODETYPES_FILE_NAME" />
						</th>						
						<th>
							<liferay-ui:message key="NODETYPES_LENGTH" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_PATH" /> 
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_VIEW_FILE" />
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
			"sAjaxSource": '<%=serverProcessingPath%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {		
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "filename"  , "aTargets": [0], "bSortable": false},
								{"sName" : "length"  , "aTargets": [1], "bSortable": false,"bVisible": true},		
								{"sName" : "path"  , "aTargets": [2], "bSortable": false,"bVisible": false},		
								{"sName" : "view"  , "aTargets": [3], "bSortable": false,
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="button" value="View File" onClick=\'return loadLogs("'+oObj.aData[0]+'")\'>';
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
function loadLogs(path){
	return loadContents('<%=showlogs%>&filePath='+path);
}
</script>