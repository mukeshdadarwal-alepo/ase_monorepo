<%@ include file="../init.jsp"%>

<%
PortletURL addtrace = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);

addtrace.setWindowState(LiferayWindowState.POP_UP);
addtrace.setParameter("mvcPath", "/nodetypes/addtrace.jsp");
addtrace.setParameter("CMD", "addtrace");
addtrace.setParameter("ENTITY", TraceConfigurations.class.getName());
addtrace.setParameter("nodeType", request.getParameter("nodeType"));
addtrace.setParameter("global", request.getParameter("global"));


PortletURL showlogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
showlogs.setParameter("mvcPath", "/nodetypes/showlog.jsp");
showlogs.setParameter("CMD", "showlog");
showlogs.setParameter("nodeId",request.getParameter("nodeType"));
showlogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp



PortletURL showTracelogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
showTracelogs.setWindowState(LiferayWindowState.POP_UP);
showTracelogs.setParameter("mvcPath", "/nodetypes/showTracelogs.jsp");
showTracelogs.setParameter("CMD", "showTracelogs");
showTracelogs.setParameter("nodeId",request.getParameter("nodeType"));
showTracelogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp


PortletURL EnableTrace = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
EnableTrace.setParameter("CMD", "enabletrace");
EnableTrace.setParameter("ENTITY", TraceConfigurations.class.getName());
EnableTrace.setParameter("nodeType", request.getParameter("nodeType"));
EnableTrace.setParameter("commandName", "EnableTrace");
EnableTrace.setParameter("global", request.getParameter("global"));
//out.println(request.getParameter("global"));
//out.print(EnableTrace);

PortletURL DisableTrace = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
DisableTrace.setParameter("CMD", "disabletrace");
DisableTrace.setParameter("ENTITY", TraceConfigurations.class.getName());
DisableTrace.setParameter("nodeType", request.getParameter("nodeType"));
DisableTrace.setParameter("commandName", "DisableTrace");
DisableTrace.setParameter("global", request.getParameter("global"));


 PortletURL traceLogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
 traceLogs.setWindowState(LiferayWindowState.POP_UP);
 traceLogs.setParameter("mvcPath", "/nodetypes/traceLogs.jsp");
 traceLogs.setParameter("CMD", "traceLogs");
 traceLogs.setParameter("nodeType", request.getParameter("nodeType"));
 traceLogs.setParameter("global", "1");

PortletURL showClusterlogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
showClusterlogs.setParameter("mvcPath", "/nodetypes/confnodes_list.jsp");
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

DynamicQuery query = LogPathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("path").eq(OCS_HOME));
                      
                            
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


function loadLogs(path){
	return loadContents('<%=showTracelogs%>&IsTraceLog=1&traceInstace='+path);
	
}

function loadClusterLogs(path){	
	modalPopup('View Logs','<%=showClusterlogs%>&IsTraceLog=1&filePath='+path,700,600);
}


function Trace(data){

	var recid = data.split(":") // Delimiter is a string
	if(recid[3] === "false" || recid[3] === "0"){
		var url='<%=EnableTrace.toString()%>';
		url = url + "&recId=" + recid[0];
		javascript: Enabletrace('EnableTrace',data, url,oTableTraceConfigurationsList,'#alepo-nodes-list','','json');loadTreeView();
	}
	else{
		var url='<%=DisableTrace.toString()%>';
		url = url + "&recId=" + recid[0];		
		javascript: Disabletrace('DisableTrace',data, url,oTableTraceConfigurationsList,'#alepo-nodes-list','','json');loadTreeView();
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
							$(boundary).find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
							
							return true;
						},
						success:    function(data) {
							if(isSucceeded(data.statusCode))
							{
								$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
								oTable.draw(true);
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
							$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing...</h3>' });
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
							oTable.draw(false);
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
							$(boundary).find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
							
							return true;
						},
						success:    function(data) {
							if(isSucceeded(data.statusCode))
							{
								$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
								oTable.draw(true);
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
							$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing...</h3>' });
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
							oTable.draw(false);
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
function traceLogPushfunction(formId, data){
	data['appFilter']='table.TraceConfigurations.nodeType:<%=request.getParameter("nodeType")%>,table.TraceConfigurations.isGlobal:<%=request.getParameter("global")%>';
}
function openAddButton(){
    modalPopup('Add Trace', '<%=addtrace.toString()%>',550,300);
}
function editURL(row){
	var popupURL = '<%=addtrace%>';
		popupURL = popupURL+'&recId='+row['recId'];
	return '<a href="#" onclick="return modalPopup( \'Update Trace Logs\',\''+popupURL+'\' , 550 , 300)">'+row['attributeName']+' </a>';
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableTraceConfigurationsList"
	datatableColumns="
		checkBox,
		table.TraceConfigurations.recId,
		table.TraceConfigurations.attributeName,
		table.TraceConfigurations.attributeValue,
		view,
		table.TraceConfigurations.fileName,
		trace,
		table.TraceConfigurations.TraceFlag,
		attributeName1"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="TraceConfigurations.list"
	languageKeyPrefix="NODETYPES_TRACE_LOGS"
	entityClass="<%=TraceConfigurations.class.getName() %>"
	hiddenColumnsIndex="5,7,8"
	addVisible="false"
	addMvcPath="/nodetypes/addtrace.jsp"
	updateMvcPath="/nodetypes/addtrace.jsp"
	deleteKeyColumnIndex="1"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	beforecallbackfunction="traceLogPushfunction"
	deleteCMD="deletetrace"
	addUpdateWithPopup="true"
	linkColumnIndex="2"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="2">
		return editURL(row);                  						
	</fnrender>
	
	<fnrender columnIndex="4">
		<%if(request.getParameter("global").equals("1")){ %>
			var checkboxHtml =  '<button type="button" class="clone-button btn btn-outline-primary" onClick='return loadClusterLogs("'+row['fileName']+'")'><i class="fa-solid fa-eye btn-icon"></i><liferay-ui:message key="VIEW_LOGS"/>
			</button>';
		<%}else{ %>
			var checkboxHtml =  '<button type="button" class="clone-button btn btn-outline-primary" onClick='return loadLogs("'+row['fileName']+'")'><i class="fa-solid fa-eye btn-icon"></i><liferay-ui:message key="VIEW_LOGS"/>
			</button>';	
		<%} %>
		return checkboxHtml;
	</fnrender>
	<fnrender columnIndex="6">
	
		if(row['TraceFlag'] == "false" || row['TraceFlag'] == "0") {
			var checkboxHtml = `<button type="button" class="clone-button btn btn-outline-primary" name="Tracecmd" onClick='Trace("${row['recId']}:${escape(row['attributeValue'])}:${escape(row['fileName'])}:${row['TraceFlag']}:${row['attributeName1']}")'>
				<i class="fa-solid fa-play btn-icon"></i><liferay-ui:message key="ENABLE_TRACE"/>
			</button>`;
		}
		else {
			var checkboxHtml = `<button type="button" class="clone-button btn btn-outline-primary" name="Tracecmd" onClick='Trace("${row['recId']}:${escape(row['attributeValue'])}:${escape(row['fileName'])}:${row['TraceFlag']}:${row['attributeName1']}")'>
				<i class="fa-solid fa-stop btn-icon"></i><liferay-ui:message key="DISABLE_TRACE"/>
			</button>`;
		}
	    return checkboxHtml;
										
	</fnrender>	
	<actionHTML>
        <alepo-core:button id="add-button" class="add-button float-right" iconClass="fa-solid fa-plus btn-icon" languageKey="Add Trace" onClick="openAddButton();"/>
    </actionHTML>
	
	  
</alepo-datatable:datatable>