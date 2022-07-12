<%@ include file="../init.jsp"%>

<%
PortletURL addtrace = renderResponse.createRenderURL();
addtrace.setWindowState(LiferayWindowState.POP_UP);
addtrace.setParameter("mvcPath", "/nodetypes/addtrace.jsp");
addtrace.setParameter("CMD", "addtrace");
addtrace.setParameter("ENTITY", TraceConfigurations.class.getName());
addtrace.setParameter("nodeType", request.getParameter("nodeType"));

PortletURL showlogs =renderResponse.createRenderURL();
showlogs.setParameter("mvcPath", "/nodetypes/showlog.jsp");
showlogs.setParameter("CMD", "showlog");
showlogs.setParameter("nodeId",request.getParameter("nodeType"));
showlogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp



PortletURL showTracelogs =renderResponse.createRenderURL();
showTracelogs.setWindowState(LiferayWindowState.POP_UP);
showTracelogs.setParameter("mvcPath", "/nodetypes/showTracelogs.jsp");
showTracelogs.setParameter("CMD", "showTracelogs");
showTracelogs.setParameter("nodeId",request.getParameter("nodeType"));
showTracelogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp


PortletURL EnableTrace = renderResponse.createActionURL();
EnableTrace.setParameter("CMD", "enabletrace");
EnableTrace.setParameter("ENTITY", TraceConfigurations.class.getName());
EnableTrace.setParameter("nodeType", request.getParameter("nodeType"));
EnableTrace.setParameter("commandName", "EnableTrace");
EnableTrace.setParameter("global", request.getParameter("global"));
//out.println(request.getParameter("global"));
//out.print(EnableTrace);

PortletURL DisableTrace = renderResponse.createActionURL();
DisableTrace.setParameter("CMD", "disabletrace");
DisableTrace.setParameter("ENTITY", TraceConfigurations.class.getName());
DisableTrace.setParameter("nodeType", request.getParameter("nodeType"));
DisableTrace.setParameter("commandName", "DisableTrace");
DisableTrace.setParameter("global", request.getParameter("global"));


 PortletURL traceLogs = renderResponse.createRenderURL();
 traceLogs.setWindowState(LiferayWindowState.POP_UP);
 traceLogs.setParameter("mvcPath", "/nodetypes/traceLogs.jsp");
 traceLogs.setParameter("CMD", "traceLogs");
 traceLogs.setParameter("nodeType", request.getParameter("nodeType"));
 traceLogs.setParameter("global", "1");

PortletURL showClusterlogs =renderResponse.createRenderURL();
showClusterlogs.setParameter("CMD", "/nodetypes/confnodes_list.jsp");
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

String pushVariables = "appFilter=table.TraceConfigurations.nodeType:"+request.getParameter("nodeType")+",table.TraceConfigurations.isGlobal:"+request.getParameter("global");

%>

<script type="text/javascript">

function onSuccessExecute(data){
	oTableTraceConfigurationsList.draw(true);
}

function traceConfigurationsPushfunction(formId, data){
	data['appFilter']='table.TraceConfigurations.nodeType:<%=request.getParameter("nodeType")%>,table.TraceConfigurations.isGlobal:<%=request.getParameter("global")%>';
}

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
<alepo-datatable:datatable tableIdentifier="oTableTraceConfigurationsList"
	datatableColumns="table.TraceConfigurations.recId,
		table.TraceConfigurations.attributeName,
		table.TraceConfigurations.attributeValue,
		view,
		table.TraceConfigurations.fileName,
		trace,
		table.TraceConfigurations.TraceFlag,
		attributeName1,
		checkBox"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="TraceConfigurations.list"
	languageKeyPrefix="NODETYPES_TRACE_LOGS"
	entityClass="<%=TraceConfigurations.class.getName() %>"
	hidddenColumnsIndex="4,6,7"
	addVisible="true"
	addMvcPath="/nodetypes/addtrace.jsp"
	updateMvcPath="/nodetypes/addtrace.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	beforecallbackfunction="traceConfigurationsPushfunction"
	linkColumnIndex="1">
	<fnrender columnIndex="1">
		var checkboxHtml =  '<a href="#" onclick="return showEditPopup('+row['recId']+')">'+row['attributeName']+' </a>';
	     return checkboxHtml;
	</fnrender>
	
	<fnrender columnIndex="3">
		<%if(request.getParameter("global").equals("1")){ %>
			var checkboxHtml =  '<input type="button" value="View Logs" onClick=\'return loadClusterLogs("'+row['fileName']+'")\'>';
		<%}else{ %>
			var checkboxHtml =  '<input type="button" value="View Logs" onClick=\'return loadLogs("'+row['fileName']+'")\'>';	
		<%} %>
		return checkboxHtml;
	</fnrender>
	<fnrender columnIndex="5">
		if(row['TraceFlag']=="false"){
			var checkboxHtml =  '<input type="button" name="Tracecmd" value="EnableTrace" onClick=\'Trace("'+row['recId']+':'+escape(row['attributeValue'])+':'+escape(row['fileName'])+':'+row['TraceFlag']+':'+row['attributeName1']+'")\'>';
		}
		else{
			var checkboxHtml =  '<input type="button" name="Tracecmd" value="DisableTrace" onClick=\'Trace("'+row['recId']+':'+escape(row['attributeValue'])+':'+escape(row['fileName'])+':'+row['TraceFlag']+':'+row['attributeName1']+'")\'>';	
		}
	    return checkboxHtml;
										
	</fnrender>	
	
	   <fnrender columnIndex="8">
	  	var checkboxHtml =  '<input type="checkbox" name="deleteItem"' +  'value="'+row['recId']+':'+escape(row['attributeValue'])+':'+escape(row['fileName'])+'"' + ' onclick="checkAllRev(this);" />';
		return checkboxHtml;
	   </fnrender>
</alepo-datatable:datatable>
