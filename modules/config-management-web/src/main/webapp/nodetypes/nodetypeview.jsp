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

/* PortletURL addConfig = renderResponse.createRenderURL();
addConfig.setWindowState(LiferayWindowState.POP_UP);
addConfig.setParameter("CMD", "addconfig");
addConfig.setParameter("nodeType", ""+nodeType.getRecId()); */

%>
<div>
	<span class="portlet-title"><%=nodeType.getTypeName()%></span>
	<p style="padding-top: 10px"><%=nodeType.getDescription()%></p>
</div>
<br />
<div id="customstatusdiv" style="display:none"></div>
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_CONTROLS" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">
		<%-- <div class="conficon">
			<a href="#" onClick="return addContentsPopup('Add Node','<%=addNodes%>',500,250)">
				<img src="<%=ctxPath %>/images/icon.png" />
					Add Node
			</a>
		</div> --%>
		<div class="conficon" <%=getDisplay("managenodes") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodes%>')">
				<img src="<%=ctxPath %>/images/nodeicon.png" />
					Manage Nodes
			</a>
		</div>
		<div class="conficon" <%=getDisplay("managelogs") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewLogs%>')">
				<img src="<%=ctxPath %>/images/logfileicon.png" />
					Manage Log Files
			</a>
		</div>			
		
		<div class="conficon" <%=getDisplay("configmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewConfig%>')">
				<img src="<%=ctxPath %>/images/configfileicon.png" />
					Manage Config Files
			</a>
		</div>	
		
		<div class="conficon" <%=getDisplay("nodestatus") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodeStatus%>')">
				<img src="<%=ctxPath %>/images/nodestatusicon.png" />
					Nodes Status
			</a>
		</div>	
		
		
		
		<div class="conficon" <%=getDisplay("operationmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=manageOps%>')">
				<img src="<%=ctxPath %>/images/operationicon.png" />
					Manage Operations
			</a>
		</div>
		<% if(nodeType.getTypeName().equals("AAACluster") || nodeType.getTypeName().equals("OCS Cluster")){ %>
			<div class="conficon" <%=getDisplay("tracelog") %>>
				<a href="#" onClick="return loadNodeContents('<%=traceLogs%>')">
					<img src="<%=ctxPath %>/images/operationicon1.png" />
						Trace Logs
				</a>
			</div>
		<%}%>
	   <div style="clear:both"></div>
	</div>
</div>
<script>
jQuery(document).ready(function(){
createAccordian();
});
</script>
<div id="nodeInnerContents">
</div>

