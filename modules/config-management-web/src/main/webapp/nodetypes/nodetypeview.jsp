<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="com.liferay.portal.theme.PortletDisplay"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page
	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@ include file="../init.jsp"%>
<%

HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
PortletDisplay portletDislay = themeDisplay.getPortletDisplay();
String portletId = portletDislay.getId();

ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil
			.getConfNodeType(Integer.parseInt(request
					.getParameter("nodeType")));	
long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);

PortletURL viewNodes = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewNodes.setParameter("p_p_state","exclusive");
viewNodes.setParameter("CMD", "nodelistview");
viewNodes.setParameter("nodeType", ""+nodeType.getRecId());



PortletURL viewLogs = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewLogs.setParameter("p_p_state","exclusive");
viewLogs.setParameter("CMD", "logslistview");
viewLogs.setParameter("nodeType", ""+nodeType.getRecId());

PortletURL viewConfig = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewConfig.setParameter("p_p_state","exclusive");
viewConfig.setParameter("CMD", "conffilelistview");
viewConfig.setParameter("nodeType", ""+nodeType.getRecId());
viewConfig.setParameter("global", "1");


PortletURL viewNodeStatus = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
viewNodeStatus.setParameter("p_p_state","exclusive");
viewNodeStatus.setParameter("CMD", "nodesstatus");
viewNodeStatus.setParameter("nodeType", ""+nodeType.getRecId());
viewNodeStatus.setParameter("global", "1");

 PortletURL manageOps = renderResponse.createRenderURL();
 manageOps.setWindowState(LiferayWindowState.EXCLUSIVE);
 manageOps.setParameter("CMD", "manageops");
 manageOps.setParameter("nodeType", ""+nodeType.getRecId());
 manageOps.setParameter("global", "1");

 PortletURL traceLogs = renderResponse.createRenderURL();
 traceLogs.setWindowState(LiferayWindowState.EXCLUSIVE);
 traceLogs.setParameter("CMD", "traceLogs");
 traceLogs.setParameter("nodeType", ""+nodeType.getRecId());
 traceLogs.setParameter("global", "1");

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
				<img src="<%=ctxPath %>/html/images/icon.png" />
					Add Node
			</a>
		</div> --%>
		<div class="conficon" <%=getDisplay("managenodes") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodes%>')">
				<img src="<%=ctxPath %>/html/images/nodeicon.png" />
					Manage Nodes
			</a>
		</div>
		<div class="conficon" <%=getDisplay("managelogs") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewLogs%>')">
				<img src="<%=ctxPath %>/html/images/logfileicon.png" />
					Manage Log Files
			</a>
		</div>			
		
		<div class="conficon" <%=getDisplay("configmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewConfig%>')">
				<img src="<%=ctxPath %>/html/images/configfileicon.png" />
					Manage Config Files
			</a>
		</div>	
		
		<div class="conficon" <%=getDisplay("nodestatus") %>>
			<a href="#" onClick="return loadNodeContents('<%=viewNodeStatus%>')">
				<img src="<%=ctxPath %>/html/images/nodestatusicon.png" />
					Nodes Status
			</a>
		</div>	
		
		
		
		<div class="conficon" <%=getDisplay("operationmanage") %>>
			<a href="#" onClick="return loadNodeContents('<%=manageOps%>')">
				<img src="<%=ctxPath %>/html/images/operationicon.png" />
					Manage Operations
			</a>
		</div>
		<% if(nodeType.getTypeName().equals("AAACluster") || nodeType.getTypeName().equals("OCS Cluster")){ %>
			<div class="conficon" <%=getDisplay("tracelog") %>>
				<a href="#" onClick="return loadNodeContents('<%=traceLogs%>')">
					<img src="<%=ctxPath %>/html/images/operationicon1.png" />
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

