<%@ include file="../init.jsp"%>
<%
ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil.getConfNodeType(Integer.parseInt(request.getParameter("nodeType")));	

PortletURL viewNodes = renderResponse.createRenderURL();
viewNodes.setWindowState(LiferayWindowState.POP_UP);
viewNodes.setParameter("CMD", "nodelistview");
viewNodes.setParameter("nodeType", ""+nodeType.getRecId());
viewNodes.setParameter("mvcPath", "/nodetypes/nodelistview.jsp");

PortletURL viewLogs = renderResponse.createRenderURL();
viewLogs.setWindowState(LiferayWindowState.POP_UP);
viewLogs.setParameter("CMD", "logslistview");
viewLogs.setParameter("nodeType", ""+nodeType.getRecId());
viewLogs.setParameter("mvcPath", "/nodetypes/logslistview.jsp");

PortletURL viewConfig = renderResponse.createRenderURL();
viewConfig.setWindowState(LiferayWindowState.POP_UP);
viewConfig.setParameter("CMD", "conffilelistview");
viewConfig.setParameter("nodeType", ""+nodeType.getRecId());
viewConfig.setParameter("global", "1");
viewConfig.setParameter("mvcPath", "/nodetypes/conffilelistview.jsp");

PortletURL viewNodeStatus = renderResponse.createRenderURL();
viewNodeStatus.setWindowState(LiferayWindowState.POP_UP);
viewNodeStatus.setParameter("CMD", "nodesstatus");
viewNodeStatus.setParameter("nodeType", ""+nodeType.getRecId());
viewNodeStatus.setParameter("global", "1");
viewNodeStatus.setParameter("mvcPath", "/nodetypes/nodesstatus.jsp");

 PortletURL manageOps = renderResponse.createRenderURL();
 manageOps.setWindowState(LiferayWindowState.POP_UP);
 manageOps.setParameter("CMD", "manageops");
 manageOps.setParameter("nodeType", ""+nodeType.getRecId());
 manageOps.setParameter("global", "1");
 manageOps.setParameter("mvcPath", "/nodetypes/operations.jsp");
 

 PortletURL traceLogs = renderResponse.createRenderURL();
 traceLogs.setWindowState(LiferayWindowState.POP_UP);
 traceLogs.setParameter("CMD", "traceLogs");
 traceLogs.setParameter("nodeType", ""+nodeType.getRecId());
 traceLogs.setParameter("global", "1");
 traceLogs.setParameter("mvcPath", "/nodetypes/traceLogs.jsp");

%>
<div>
	<span class="portlet-title"><%=nodeType.getTypeName()%></span>
	<p style="padding-top: 10px"><%=nodeType.getDescription()%></p>
</div>
<div id="customstatusdiv" style="display:none"></div>
		<legend><label><liferay-ui:message key="NODETYPES_CONTROLS" /></label></legend>
		<%-- <div class="conficon">
			<a href="#" onClick="return modalPopup('Add Node','<%=addNodes%>',500,250)">
				<img src="<%=ctxPath %>/images/icon.png" />
					Add Node
			</a>
		</div> --%>
		<div class="conficon" <%=getDisplay("managenodes") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodes%>')">
				<img src="<%=ctxPath %>/images/managenode.png" />
					<label>Manage Nodes</label>
			</a>
		</div>
		<div class="conficon" <%=getDisplay("managelogs") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewLogs%>')">
				<img src="<%=ctxPath %>/images/managelogfile.png" />
					<label>Manage Log Files</label>
			</a>
		</div>			
		
		<div class="conficon" <%=getDisplay("configmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewConfig%>')">
				<img src="<%=ctxPath %>/images/manageconf.png" />
					<label>Manage Config Files</label>
			</a>
		</div>	
		
		<div class="conficon" <%=getDisplay("nodestatus") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodeStatus%>')">
				<img src="<%=ctxPath %>/images/nodestatusimg.png" />
					<label>Nodes Status</label>
			</a>
		</div>	
		
		
		
		<div class="conficon" <%=getDisplay("operationmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=manageOps%>')">
				<img src="<%=ctxPath %>/images/manageops.png" />
					<label>Manage Operations</label>
			</a>
		</div>
		<% if(nodeType.getTypeName().equals("AAACluster") || nodeType.getTypeName().equals("OCS Cluster")){ %>
			<div class="conficon" <%=getDisplay("tracelog") %>>
				<a href="#" onClick="return loadNodeContents('<%=traceLogs%>')">
					<img src="<%=ctxPath %>/images/tracelogicon.png" />
						<label>Trace Logs</label>
				</a>
			</div>
	 		<%}%>
	   <div style="clear:both"></div>
<br>
<div id="nodeInnerContents">
</div>
<script>
jQuery(document).ready(function(){
	$('.conficon a').click(function(){ console.log($(this));
		$('.conficon').removeClass('selected');
		$(this).closest('.conficon').addClass('selected');
	});
});
</script>
