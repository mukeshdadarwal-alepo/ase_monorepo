<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.TraceConfigurations"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.LogPath"%>
<%@page import="com.alepo.product.ase.service.LogPathLocalServiceUtil"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/confmanage_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "deletetrace"); 
actionURL.setParameter("ENTITY", TraceConfigurations.class.getName());
actionURL.setParameter("nodeType", request.getParameter("nodeType"));
actionURL.setParameter("commandName", "DisableTrace");
actionURL.setParameter("global", request.getParameter("global"));	
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
//out.print(actionURL);


PortletURL addtrace = renderResponse.createRenderURL();
addtrace.setWindowState(LiferayWindowState.POP_UP);
addtrace.setParameter("CMD", "addtrace");
addtrace.setParameter("ENTITY", TraceConfigurations.class.getName());
addtrace.setParameter("nodeType", request.getParameter("nodeType"));

PortletURL showlogs =renderResponse.createRenderURL();
showlogs.setParameter("CMD", "showlog");
showlogs.setParameter("nodeId",request.getParameter("nodeType"));
showlogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp



PortletURL showTracelogs =renderResponse.createRenderURL();
showTracelogs.setParameter("CMD", "showTracelogs");
showTracelogs.setParameter("nodeId",request.getParameter("nodeType"));
showTracelogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp


PortletURL EnableTrace = renderResponse.createActionURL();
EnableTrace.setParameter("struts_action", strutsPath);
EnableTrace.setParameter("CMD", "enabletrace");
EnableTrace.setParameter("ENTITY", TraceConfigurations.class.getName());
EnableTrace.setParameter("nodeType", request.getParameter("nodeType"));
EnableTrace.setParameter("commandName", "EnableTrace");
EnableTrace.setParameter("global", request.getParameter("global"));
//out.println(request.getParameter("global"));
//out.print(EnableTrace);

PortletURL DisableTrace = renderResponse.createActionURL();
DisableTrace.setParameter("struts_action", strutsPath);
DisableTrace.setParameter("CMD", "disabletrace");
DisableTrace.setParameter("ENTITY", TraceConfigurations.class.getName());
DisableTrace.setParameter("nodeType", request.getParameter("nodeType"));
DisableTrace.setParameter("commandName", "DisableTrace");
DisableTrace.setParameter("global", request.getParameter("global"));


 PortletURL traceLogs = renderResponse.createRenderURL();
 traceLogs.setWindowState(LiferayWindowState.EXCLUSIVE);
 traceLogs.setParameter("CMD", "traceLogs");
 traceLogs.setParameter("nodeType", request.getParameter("nodeType"));
 traceLogs.setParameter("global", "1");

PortletURL showClusterlogs =renderResponse.createRenderURL();
showClusterlogs.setParameter("CMD", "showClusterlogs");
showClusterlogs.setParameter("nodeId",request.getParameter("nodeType"));
showClusterlogs.setParameter("nodeType",request.getParameter("nodeType"));
showClusterlogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp
showClusterlogs.setWindowState(LiferayWindowState.POP_UP);

/// Dynamic Query to get log's folder recid.
String OCS_HOME = "";
OCS_HOME=System.getenv("OCS_HOME");
OCS_HOME=OCS_HOME+"/Logs/Trace";
//out.println(OCS_HOME);

LogPath logpath=null;

DynamicQuery query = DynamicQueryFactoryUtil.forClass(LogPath.class).add(
                            PropertyFactoryUtil.forName("path").eq(OCS_HOME));

                         
                            
List<LogPath> listLogPath = (List) LogPathLocalServiceUtil.dynamicQuery(query);

if (listLogPath != null && listLogPath.size() > 0)
 {
   logpath = listLogPath.get(0);
   //out.println(logpath);
   //operation_.setHostAddress(GetterUtil.getString(confnode.getHostAddress()));
   //out.println(logpath.getRecId());
   showlogs.setParameter("recId",Long.toString(logpath.getRecId()));
   showTracelogs.setParameter("recId",Long.toString(logpath.getRecId()));
   
}                            


String globalValue = GetterUtil.getString(request.getParameter("global"));
addtrace.setParameter("global",globalValue);


%>
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_TRACE_LOGS" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">			
		<div class="contents contact-form">
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="colapse-section">	
				<input type="button" style="height:auto;width:auto" id="add-trace" onClick="return addContentsPopup('Add Trace Instance','<%=addtrace %>',500,250)" value="Add Trace Instance" />
				<input type="button" id="delete-button" style="display:none" value='Delete' onclick="javascript: confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableevent,'#alepo-nodes-list','','json');loadTreeView();">
				<!--<input type="button" id="EnableTrace-button" style="display:none"  value='EnableTrace' onclick="javascript: Enabletrace('EnableTrace', '<%=EnableTrace.toString()%>',oTableevent,'#alepo-nodes-list','','json');loadTreeView();">-->
				<!--<input type="button" id="DisableTrace-button" style="display:none"  value='DisableTrace' onclick="javascript: Disabletrace('DisableTrace', '<%=DisableTrace.toString()%>',oTableevent,'#alepo-nodes-list','','json');loadTreeView();">  -->								
		    	<br/>
		    	<br/>
			
			<table id="alepo-nodes-table" class="display">
				<thead>
					<tr class="portlet-section-header results-header">
						<th>
							<liferay-ui:message key="TRACELOGS_RECORD_ID" />
						</th>
						<th>
							<liferay-ui:message key="TRACELOGS_ATTRIBUTE_NAME" />
						</th>
						<th>
							<liferay-ui:message key="TRACELOGS_ATTRIBUTE_VALUE" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_VIEW_FILE" />
						</th>	
						<th>
							<liferay-ui:message key="TRACELOGS_FILE_NAME" />
						</th>
						<th>
							<liferay-ui:message key="TRACELOGS_CMD" />
						</th>
						<th>
							<liferay-ui:message key="TRACELOGS_FLAG" />
						</th>												
						<th>
							<liferay-ui:message key="TRACELOGS_ATTRIBUTE_NAME" />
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
				//jQuery("#EnableTrace-button").css('display', 'none');
				//jQuery("#DisableTrace-button").css('display', 'none');
				aoData.push( 
						{ 
							"name": "modelClass", "value": '<%=TraceConfigurations.class.getName()%>'	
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
								{"sName" : "attributeName"  ,"aTargets": [1],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<a href="#" onclick="return showEditPopup('+oObj.aData[0]+')">'+oObj.aData[1]+' </a>';
	              						return checkboxHtml;
										}
								},								
								{"sName" : "attributeValue"  ,"aTargets":[2]},				
								{"sName" : "view"  , "aTargets": [3], "bSortable": false,
									"fnRender": function ( oObj ) {
										<%if(request.getParameter("global").equals("1")){%>
										var checkboxHtml =  '<input type="button" value="View Logs" onClick=\'return loadClusterLogs("'+oObj.aData[4]+'")\'>';
										<%}else{%>
										var checkboxHtml =  '<input type="button" value="View Logs" onClick=\'return loadLogs("'+oObj.aData[4]+'")\'>';	
										<%}%>
	              						return checkboxHtml;
										}
								},								
								{"sName" : "fileName"  ,"bVisible": false,"aTargets":[4]},	
								{"sName" : "trace"  , "aTargets": [5], "bSortable": false,
									"fnRender": function ( oObj ) {
										if(oObj.aData[6]=="false"){
											var checkboxHtml =  '<input type="button" name="Tracecmd" value="EnableTrace" onClick=\'Trace("'+oObj.aData[0]+':'+escape(oObj.aData[2])+':'+escape(oObj.aData[4])+':'+oObj.aData[6]+':'+oObj.aData[7]+'")\'>';
										}
										else{
											var checkboxHtml =  '<input type="button" name="Tracecmd" value="DisableTrace" onClick=\'Trace("'+oObj.aData[0]+':'+escape(oObj.aData[2])+':'+escape(oObj.aData[4])+':'+oObj.aData[6]+':'+oObj.aData[7]+'")\'>';	
										}
	              						return checkboxHtml;
										}
								},
								{"sName" : "TraceFlag" ,"bVisible": false,"aTargets":[6]},	
								{"sName" : "attributeName" ,"bVisible": false ,"aTargets":[7]},																
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [8],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="checkbox" name="deleteItem"' +  'value="'+oObj.aData[0]+':'+escape(oObj.aData[2])+':'+escape(oObj.aData[4])+'"' + ' onclick="checkAllRev(this);" />';
										return checkboxHtml;
									}
								}
								
				     		]
		});
	});	
	
function showEditPopup(id){
	var url = '<%=addtrace%>';
	addContentsPopup('Update Operation',url+"&recId="+id,500,250);
}

function loadLogs(path){
	return loadContents('<%=showTracelogs%>&IsTraceLog=1&traceInstace='+path);
	
}

function loadClusterLogs(path){	
	addContentsPopup('View Log','<%=showClusterlogs%>&IsTraceLog=1&filePath='+path,500,250);
}


function Trace(data){

	var recid = data.split(":") // Delimiter is a string
	if(recid[3] === "false"){
		var url='<%=EnableTrace.toString()%>';
		url = url + "&recId=" + recid[0];
		javascript: Enabletrace('EnableTrace',data, url,oTableevent,'#alepo-nodes-list','','json');loadTreeView();
	}
	else{
		var url='<%=DisableTrace.toString()%>';
		url = url + "&recId=" + recid[0];		
		javascript: Disabletrace('DisableTrace',data, url,oTableevent,'#alepo-nodes-list','','json');loadTreeView();
	}
}

function Enabletrace(param,data, url, oTable, resultId, message, type,elementName, checkBoxName ) {	
	var responseType = 'html'
	if (typeof type != "undefined" && type.length > 0){
		responseType = type;
	}
	if(param == "EnableTrace") {
			if (typeof message != "undefined" && message.length > 0){
				msg = message;
			}
			else{
				msg = "Are you sure you want to EnableTrace?";
			}
			var postData=data;
			
			url = url + "&Tracecmd=" + data;
					
			if(confirm(msg)) {		
				if (responseType=='json'){
					var actionHTML;
					var boundary = $(oTable).parent().parent();
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'json',
						data:postData,
						beforeSend: function(){
							$('.response').remove();
							actionHTML = $(boundary).find('.actions').html();
							$(boundary).find('.actions').html('<span class="processing">&nbsp;</span>');
							
							return true;
						},
						success:    function(data) {
							if(data.statusCode == 0)
							{
								$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
								oTable.fnDraw(true);
								try
					    		{
					    			onSuccessExecute(data);
					    		}
					    		catch(err){
					    		}
					    		
					    		try{
									var onsuccess =  $(resultId).attr("onsuccess");
									if(onsuccess!=null && onsuccess!=undefined && onsuccess!=""){
					    				parent[onsuccess](data);
					    			}
								}catch(err){
									// do nothing
								}
							}
							else
							{
								$(boundary).before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
								if(typeof(onfailureExecute) == "function"){
									onfailureExecute();
								}
							}
							$(boundary).find('.actions').html(actionHTML);
						},
						error: function(data)
						{
							$(boundary).before('<span class="response portlet-msg-error"> Unkown Error </span>');
							$(boundary).find('.actions').html(actionHTML);
							if(typeof(onfailureExecute) == "function"){
								onfailureExecute();
							}
						}
						
					});
				}
				else{
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'html',
						data:postData,
						beforeSend: function(){
							$('.response').remove();
							$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>' });
							return true;
						},
						success: function(result) {
							$(resultId).before(result);
							try{
								var onsuccess =  $(resultId).attr("onsuccess");
								if(onsuccess!=null && onsuccess!=undefined && onsuccess!=""){
				    				parent[onsuccess](data);
				    			}
							}catch(err){
								// do nothing
							}
							oTable.fnDraw(false);
							$.unblockUI();
						},error:function(){
							if(typeof(onfailureExecute) == "function"){
								onfailureExecute();
							}
						}
					});
				}
			}
		} 
}


function Disabletrace(param,data, url, oTable, resultId, message, type,elementName, checkBoxName ) {	
	var responseType = 'html'
	if (typeof type != "undefined" && type.length > 0){
		responseType = type;
	}
	if(param == "DisableTrace") {
			if (typeof message != "undefined" && message.length > 0){
				msg = message;
			}
			else{
				msg = "Are you sure you want to DisableTrace?";
			}
			var postData=data;
			
			url = url + "&Tracecmd=" + data;		
			if(confirm(msg)) {		
				if (responseType=='json'){
					var actionHTML;
					var boundary = $(oTable).parent().parent();
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'json',
						data:postData,
						beforeSend: function(){
							$('.response').remove();
							actionHTML = $(boundary).find('.actions').html();
							$(boundary).find('.actions').html('<span class="processing">&nbsp;</span>');
							
							return true;
						},
						success:    function(data) {
							if(data.statusCode == 0)
							{
								$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
								oTable.fnDraw(true);
								try
					    		{
					    			onSuccessExecute(data);
					    		}
					    		catch(err){
					    		}
					    		
					    		try{
									var onsuccess =  $(resultId).attr("onsuccess");
									if(onsuccess!=null && onsuccess!=undefined && onsuccess!=""){
					    				parent[onsuccess](data);
					    			}
								}catch(err){
									// do nothing
								}
							}
							else
							{
								$(boundary).before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
								if(typeof(onfailureExecute) == "function"){
									onfailureExecute();
								}
							}
							$(boundary).find('.actions').html(actionHTML);
						},
						error: function(data)
						{
							$(boundary).before('<span class="response portlet-msg-error"> Unkown Error </span>');
							$(boundary).find('.actions').html(actionHTML);
							if(typeof(onfailureExecute) == "function"){
								onfailureExecute();
							}
						}
						
					});
				}
				else{
					$.ajax({
						url:  url,
						type: 'POST',
						dataType: 'html',
						data:postData,
						beforeSend: function(){
							$('.response').remove();
							$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Processing...</h3>' });
							return true;
						},
						success: function(result) {
							$(resultId).before(result);
							try{
								var onsuccess =  $(resultId).attr("onsuccess");
								if(onsuccess!=null && onsuccess!=undefined && onsuccess!=""){
				    				parent[onsuccess](data);
				    			}
							}catch(err){
								// do nothing
							}
							oTable.fnDraw(false);
							$.unblockUI();
						},error:function(){
							if(typeof(onfailureExecute) == "function"){
								onfailureExecute();
							}
						}
					});
				}
			}
		} 
}

</script>