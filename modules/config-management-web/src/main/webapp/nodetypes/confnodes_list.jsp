<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.LogPath"%>
<%@page import="com.alepo.product.ase.service.LogPathLocalServiceUtil"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/confmanage_action";
String FileName= request.getParameter("filePath");


PortletURL showlogs =renderResponse.createRenderURL();
showlogs.setParameter("CMD", "showlog");
showlogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp

//Added for new requ on 25-11-14
PortletURL showTracelogs =renderResponse.createRenderURL();
showTracelogs.setParameter("CMD", "showTracelogs");
showTracelogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp

/// Dynamic Query to get log's folder recid.
String OCS_HOME = "";
OCS_HOME=System.getenv("OCS_HOME");
OCS_HOME=OCS_HOME+"/Logs/Trace";
LogPath logpath=null;

DynamicQuery query = DynamicQueryFactoryUtil.forClass(LogPath.class).add(
                            PropertyFactoryUtil.forName("path").eq(OCS_HOME));

                         
                            
List<LogPath> listLogPath = (List) LogPathLocalServiceUtil.dynamicQuery(query);

if (listLogPath != null && listLogPath.size() > 0)
 {
   logpath = listLogPath.get(0);
   showlogs.setParameter("recId",Long.toString(logpath.getRecId()));
   showTracelogs.setParameter("recId",Long.toString(logpath.getRecId()));
}                            

%>
<div class="accordion">
	<!--  <h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_TRACE_LOGS" /></a>
	</h5>-->
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_FOLDERPATH" /></label><%=OCS_HOME%>/<%= FileName%></p>
	<div class="ui-accordion ui-accordion-content ui-widget-content">			
		<div class="contents contact-form">
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="colapse-section">	
		    	<br/>
		    	<br/>
			
			<table id="alepo-nodesList-table" class="display">
				<thead>
					<tr class="portlet-section-header results-header">
						<th>
							<liferay-ui:message key="TRACELOGS_RECORD_ID" />
						</th>			
						<th>
							<liferay-ui:message key="NODETYPES_HOST" />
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
		oTableevent = jQuery('#alepo-nodesList-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {			
				aoData.push( 
						{ 
							"name": "modelClass", "value": '<%=ConfNode.class.getName()%>'	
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
								{"sName" : "host"  , "aTargets": [1],"bVisible": true},
								{"sName" : "view"  , "aTargets": [2], "bSortable": false,
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="button" value="View Logs" id="confnodelist" onClick=\'loadLogs('+oObj.aData[0]+');Liferay.Popup.close(this);\'>';	
	              						return checkboxHtml;
									}
								}								
													
				     		]
		});
	});	
	

function loadLogs(id){
	//return loadContents('<%=showlogs%>&IsTraceLog=1&filePath=<%=FileName%>&nodeId='+id);
	//alert("In confnodelist="+'<%=showTracelogs%>&IsTraceLog=1&traceInstace=<%=FileName%>&nodeId='+id);
	
	loadContents('<%=showTracelogs%>&IsTraceLog=1&traceInstace=<%=FileName%>&nodeId='+id);	
}

</script>