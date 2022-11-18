<%@ include file="../init.jsp"%>
<%
ConfNode node = ConfNodeLocalServiceUtil.getConfNode(Integer.parseInt(request.getParameter("nodeId")));	
ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType()); 

PortletURL viewConfig = renderResponse.createRenderURL();
viewConfig.setWindowState(LiferayWindowState.POP_UP);
viewConfig.setParameter("CMD", "conffilelistview");
viewConfig.setParameter("nodeType", ""+node.getRecId());
viewConfig.setParameter("global", "0");
viewConfig.setParameter("mvcPath", "/nodetypes/conffilelistview.jsp");

PortletURL viewOperation = renderResponse.createRenderURL();
viewOperation.setWindowState(LiferayWindowState.POP_UP);
viewOperation.setParameter("CMD", "manageops");
viewOperation.setParameter("nodeType", ""+node.getRecId());
viewOperation.setParameter("global", "0");
viewOperation.setParameter("mvcPath", "/nodetypes/operations.jsp");

PortletURL probeUrl = renderResponse.createRenderURL();
probeUrl.setWindowState(LiferayWindowState.POP_UP);
probeUrl.setParameter("CMD", "showprobe");
probeUrl.setParameter("nodeId", ""+node.getRecId());
probeUrl.setParameter("mvcPath", "/nodetypes/showprobe.jsp");

PortletURL versionUrl = renderResponse.createRenderURL();
versionUrl.setWindowState(LiferayWindowState.POP_UP);
versionUrl.setParameter("CMD", "showversion");
versionUrl.setParameter("nodeId", ""+node.getRecId());
versionUrl.setParameter("mvcPath", "/nodetypes/showversion.jsp");

PortletURL viewNodeStatus = renderResponse.createRenderURL();
viewNodeStatus.setWindowState(LiferayWindowState.POP_UP);
viewNodeStatus.setParameter("CMD", "nodesstatus");
viewNodeStatus.setParameter("nodeType", ""+node.getRecId());
viewNodeStatus.setParameter("global", "0");
viewNodeStatus.setParameter("mvcPath", "/nodetypes/nodesstatus.jsp");

PortletURL licenceUrl = renderResponse.createRenderURL();
licenceUrl.setWindowState(LiferayWindowState.POP_UP);
licenceUrl.setParameter("CMD", "showlicence");
licenceUrl.setParameter("nodeType", ""+node.getRecId());
licenceUrl.setParameter("global", "0");
licenceUrl.setParameter("mvcPath", "/nodetypes/showlicence.jsp");

PortletURL viewtraceLogs = renderResponse.createRenderURL();
 viewtraceLogs.setWindowState(LiferayWindowState.POP_UP);
 viewtraceLogs.setParameter("CMD", "traceLogs");
 viewtraceLogs.setParameter("nodeType", ""+node.getRecId());
 viewtraceLogs.setParameter("global", "0");
 viewtraceLogs.setParameter("mvcPath", "/nodetypes/traceLogs.jsp");
%>
<div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_NODE_HOST" /></label><%=node.getHost()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_JMX" /></label><%= node.getJmxUri()%></p>
</div>
<br />
<div id="customstatusdiv" style="display:none"></div>
	<h5 class="portlet-msg-accordian">
		<label><liferay-ui:message key="NODETYPES_CONTROLS" /></label>
	</h5>
		<% if(nodeType.getParams().contains("NODESERVER")){ %>
		<div class="conficon" <%=getDisplay("versioninfo") %>>
			<a href="#" onClick="return loadContents('<%=versionUrl%>')">
				<img src="<%=ctxPath %>/images/versionicon.png" />
					<liferay-ui:message key="NODETYPES_VERSION_INFO" />
			</a>
		</div>			
		<% } %>			
		<% if(nodeType.getParams().contains("LICENCE")){ %>
		<div class="conficon" <%=getDisplay("showlicense") %>>
			<a href="#" onClick="return loadContents('<%=licenceUrl%>')">
				<img src="<%=ctxPath %>/images/licenceicon.png" />
					<liferay-ui:message key="NODETYPES_LICENSE_INFO" />
			</a>
		</div>			
		<% } %>			
		<% if(nodeType.getParams().contains("PROBE")){ %>
		<div class="conficon" <%=getDisplay("systeminfo") %>>
			<a href="#" onClick="openDialog('<%=probeUrl%>','System Information')">
				<img src="<%=ctxPath %>/images/systeminfo.png" />
					<label><liferay-ui:message key="NODETYPES_SYSTEM_INFO" /></label>
			</a>
		</div>			
		<% } %>
		<div class="conficon" <%=getDisplay("configmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewConfig%>')">
				<img src="<%=ctxPath %>/images/manageconf.png" />
					<label><liferay-ui:message key="NODETYPES_MANAGE_CONFIG_FILES" /></label>
			</a>
		</div>	
			<div class="conficon" <%=getDisplay("nodestatus") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodeStatus%>')">
				<img src="<%=ctxPath %>/images/nodestatusimg.png" />
					<label><liferay-ui:message key="NODETYPES_NODE_STATUS" /></label>
			</a>
		</div>			
		<div class="conficon" <%=getDisplay("operationmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewOperation%>')">
				<img src="<%=ctxPath %>/images/manageops.png" />
					<label><liferay-ui:message key="NODETYPES_MANAGE_OPERATIONS" /></label>
			</a>
		</div>
		<% if(nodeType.getTypeName().equals("AAACluster") || nodeType.getTypeName().equals("OCS Cluster")){ %>
		<div class="conficon" <%=getDisplay("tracelog") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewtraceLogs%>')">
				<img src="<%=ctxPath %>/images/tracelogicon.png" />
				<label><liferay-ui:message key="NODETYPES_TRACE_LOGS" /></label>
			</a>
		</div>
		<%}%>
	   <div style="clear:both"></div>
<script>
jQuery(document).ready(function(){
	$('.conficon a').click(function(){ console.log($(this));
		$('.conficon').removeClass('selected');
		$(this).closest('.conficon').addClass('selected');
	});
});

function openDialog(url,title){
	var windowWidth = $(window).width(); //retrieve current window width
	var windowHeight = $(window).height(); //retrieve current window height
	var width = "width="+(windowWidth-100)+"px,height="+(windowHeight-100)+"px";
	window.open(url,title,width).focus();	
}

</script>
<br>
<div id="nodeInnerContents">

</div>

