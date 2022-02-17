<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.theme.PortletDisplay"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page
	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="java.util.regex.Matcher"%>
<%@page import="java.util.regex.Pattern"%>
<%@ include file="../init.jsp"%>
<%

ConfNode node = ConfNodeLocalServiceUtil
			.getConfNode(Integer.parseInt(request
					.getParameter("nodeId")));	

ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType()); 



HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
PortletDisplay portletDislay = themeDisplay.getPortletDisplay();
String portletId = portletDislay.getId();
long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);


PortletURL viewConfig = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewConfig.setParameter("p_p_state","exclusive");
viewConfig.setParameter("CMD", "conffilelistview");
viewConfig.setParameter("nodeType", ""+node.getRecId());
viewConfig.setParameter("global", "0");

PortletURL viewOperation = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewOperation.setParameter("p_p_state","exclusive");
viewOperation.setParameter("CMD", "manageops");
viewOperation.setParameter("nodeType", ""+node.getRecId());
viewOperation.setParameter("global", "0");

PortletURL probeUrl = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
probeUrl.setParameter("p_p_state","exclusive");
probeUrl.setParameter("CMD", "showprobe");
probeUrl.setParameter("nodeId", ""+node.getRecId());

PortletURL versionUrl = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
versionUrl.setParameter("p_p_state","exclusive");
versionUrl.setParameter("CMD", "showversion");
versionUrl.setParameter("nodeId", ""+node.getRecId());
viewOperation.setParameter("global", "0");

PortletURL viewNodeStatus = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewNodeStatus.setParameter("p_p_state","exclusive");
viewNodeStatus.setParameter("CMD", "nodesstatus");
viewNodeStatus.setParameter("nodeType", ""+node.getRecId());
viewNodeStatus.setParameter("global", "0");

PortletURL licenceUrl = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
licenceUrl.setParameter("p_p_state","exclusive");
licenceUrl.setParameter("CMD", "showlicence");
licenceUrl.setParameter("nodeType", ""+node.getRecId());
licenceUrl.setParameter("global", "0");

PortletURL viewtraceLogs = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
 viewtraceLogs.setParameter("p_p_state","exclusive");
 viewtraceLogs.setParameter("CMD", "traceLogs");
 viewtraceLogs.setParameter("nodeType", ""+node.getRecId());
 viewtraceLogs.setParameter("global", "0");

%>
<div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_NODE_HOST" /></label><%=node.getHost()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_JMX" /></label><%= node.getJmxUri()%></p>
</div>
<br />
<div id="customstatusdiv" style="display:none"></div>
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_CONTROLS" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">
		<% if(nodeType.getParams().contains("NODESERVER")){ %>
		<div class="conficon" <%=getDisplay("versioninfo") %>>
			<a href="#" onClick="return loadContents('<%=versionUrl%>')">
				<img src="<%=ctxPath %>/html/images/versionicon.png" />
					<liferay-ui:message key="NODETYPES_VERSION_INFO" />
			</a>
		</div>			
		<% } %>			
		<% if(nodeType.getParams().contains("LICENCE")){ %>
		<div class="conficon" <%=getDisplay("showlicense") %>>
			<a href="#" onClick="return loadContents('<%=licenceUrl%>')">
				<img src="<%=ctxPath %>/html/images/licenceicon.png" />
					<liferay-ui:message key="NODETYPES_LICENSE_INFO" />
			</a>
		</div>			
		<% } %>			
		<% if(nodeType.getParams().contains("PROBE")){ %>
		<div class="conficon" <%=getDisplay("systeminfo") %>>
			<a href="#" onClick="openDialog('<%=probeUrl%>','System Information')">
				<img src="<%=ctxPath %>/html/images/systeminfo.png" />
					<liferay-ui:message key="NODETYPES_SYSTEM_INFO" />
			</a>
		</div>			
		<% } %>
		<div class="conficon" <%=getDisplay("configmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewConfig%>')">
				<img src="<%=ctxPath %>/html/images/configfileicon.png" />
					<liferay-ui:message key="NODETYPES_MANAGE_CONFIG_FILES" />
			</a>
		</div>	
			<div class="conficon" <%=getDisplay("nodestatus") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodeStatus%>')">
				<img src="<%=ctxPath %>/html/images/nodestatusicon.png" />
					<liferay-ui:message key="NODETYPES_NODE_STATUS" />
			</a>
		</div>			
		<div class="conficon" <%=getDisplay("operationmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewOperation%>')">
				<img src="<%=ctxPath %>/html/images/operationicon.png" />
					<liferay-ui:message key="NODETYPES_MANAGE_OPERATIONS" />
			</a>
		</div>
		<% if(nodeType.getTypeName().equals("AAACluster") || nodeType.getTypeName().equals("OCS Cluster")){ %>
		<div class="conficon" <%=getDisplay("tracelog") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewtraceLogs%>')">
				<img src="<%=ctxPath %>/html/images/operationicon1.png" />
				<liferay-ui:message key="NODETYPES_TRACE_LOGS" />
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

function openDialog(url,title){
	var windowWidth = $(window).width(); //retrieve current window width
	var windowHeight = $(window).height(); //retrieve current window height
	var width = "width="+(windowWidth-100)+"px,height="+(windowHeight-100)+"px";
	window.open(url,title,width).focus();	
}

</script>
<div id="nodeInnerContents">

</div>

