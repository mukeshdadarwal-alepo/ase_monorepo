<%@page import="com.alepo.product.ase.service.ConfFilePathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfFilePath"%>
<%@page import="com.alepo.product.ase.service.LogPathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.LogPath"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.theme.PortletDisplay"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="java.util.List"%>
<%@page import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%
	//added ajax specific code
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
	PortletDisplay portletDislay = themeDisplay.getPortletDisplay();
	String portletId = portletDislay.getId();
	
	long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
	PortletURL pageUrl = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	pageUrl.setParameter("p_p_state","exclusive");
	pageUrl.setParameter("CMD", "nodetypeview");
	
	
	
	PortletURL nodeUrl = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	nodeUrl.setParameter("p_p_state","exclusive");
	nodeUrl.setParameter("CMD", "nodeview");
	
	PortletURL cmlogUrl = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	cmlogUrl.setParameter("p_p_state","exclusive");
	cmlogUrl.setParameter("CMD", "showcmlog");
	
	PortletURL showlogs = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	showlogs.setParameter("p_p_state","exclusive");
	showlogs.setParameter("CMD", "showlogfolder");
	
	PortletURL showconfig = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	showconfig.setParameter("p_p_state","exclusive");
	showconfig.setParameter("CMD", "showconfig");

	PortletURL cmHome = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	cmHome.setParameter("p_p_state","exclusive");
	cmHome.setParameter("CMD", "homepanel");
	
	
	
	List<ConfNodeType> types = ConfNodeTypeLocalServiceUtil.getConfNodeTypes(0,ConfNodeTypeLocalServiceUtil.getConfNodeTypesCount());
	
%>
<div class="scroll-pane">
<div id="sidetreecontrol"> <a href="?#">Collapse All</a> | <a href="?#">Expand All</a> </div>
  <ul class="filetree" id="tree">
	<li><span class="cmshome"><a href="#" style="margin-left:14px;"  onclick="return loadContents('<%=cmHome%>')">Home</a></span>
							<ul style="display:none">
	<% for(ConfNodeType type:types){
		pageUrl.setParameter("nodeType",""+type.getRecId());
		showconfig.setParameter("nodeType",""+type.getRecId());
				
		// get Nodes
		DynamicQuery query = DynamicQueryFactoryUtil.forClass(ConfNode.class).add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
		List nodes = ConfNodeLocalServiceUtil.dynamicQuery(query.addOrder(OrderFactoryUtil.asc("host")));
		
		// get logs
		DynamicQuery query1 = DynamicQueryFactoryUtil.forClass(LogPath.class).add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
		List logfiles = LogPathLocalServiceUtil.dynamicQuery(query1.addOrder(OrderFactoryUtil.asc("pathName")));
		
		
		// get logs
		DynamicQuery query2 = DynamicQueryFactoryUtil.forClass(ConfFilePath.class).add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId())).add(PropertyFactoryUtil.forName("isGlobal").eq(1)).add(PropertyFactoryUtil.forName("isHidden").eq(0));
		List configfiles = ConfFilePathLocalServiceUtil.dynamicQuery(query2.addOrder(OrderFactoryUtil.asc("pathName")));
		
	%>
		
		<li><span class="nodetype">
			<a href="#" onclick="return loadContents('<%=pageUrl%>')"><%=type.getTypeName() %></a></span>			
				<ul style="display:none">
					<%
						showconfig.setParameter("global", "0");
						for(Object nodeObj :nodes){
							ConfNode node = (ConfNode)nodeObj;		
							nodeUrl.setParameter("nodeId",""+node.getRecId());
							showlogs.setParameter("nodeId",""+node.getRecId());
							showconfig.setParameter("nodeId",""+node.getRecId());
							cmlogUrl.setParameter("nodeId",""+node.getRecId());
							
							
							// get logs
							DynamicQuery query3 = DynamicQueryFactoryUtil.forClass(ConfFilePath.class).add(PropertyFactoryUtil.forName("nodeType").eq(node.getRecId())).add(PropertyFactoryUtil.forName("isGlobal").eq(0));
							List configfilesnode = ConfFilePathLocalServiceUtil.dynamicQuery(query3.addOrder(OrderFactoryUtil.asc("pathName")));
							
					%>		
					<li><span class="node"><a href="#"  onclick="return loadContents('<%=nodeUrl%>')"><%=node.getHost() %></a></span>
							<ul style="display:none">		
								<!-- Log files Node -->							
								<li><span class="folder"><a href="#"  onclick="return false;">Log Files</a></span>
									<ul style="display:none">
										<%
											for(Object logObj :logfiles){
												LogPath log = (LogPath)logObj;	
												showlogs.setParameter("recId",""+log.getRecId());
												
										%>	
										<li><span class="file"><a href="#"  onclick="return loadContents('<%=showlogs%>')"><%=log.getPathName() %></a></span></li>
										<% } %>
									</ul>								
								</li>	
															
								<!-- Config files Node -->
								<li><span class="folder"><a href="#"  onclick="return false;">Configuration Files</a></span>
										<ul style="display:none">
										<%
											for(Object confObj :configfilesnode){
												ConfFilePath conffile = (ConfFilePath)confObj;
												showconfig.setParameter("recId",""+conffile.getRecId());
										%>	
											<li><span class="file"><a href="#"  onclick="return loadContents('<%=showconfig%>')"><%=conffile.getPathName() %></a></span></li>
										<% } %>
										</ul>
								
								</li>	
								<li><span class="cmlogs"><a href="#"  onclick="return loadContents('<%=cmlogUrl%>')" style="margin-left:14px;">CM Change Logs</a></span></li>												
							</ul>						
					</li>
					<% } %>
					<!-- Config files Node -->
					<li><span class="folder"><a href="#"  onclick="return false;">Configuration Files</a></span>
							<ul style="display:none">
							<%
								showconfig.setParameter("nodeTypeId",""+type.getRecId());
								showconfig.setParameter("global", "1");
								for(Object confObj :configfiles){
									ConfFilePath conffile = (ConfFilePath)confObj;
									showconfig.setParameter("recId",""+conffile.getRecId());
							%>	
								<li><span class="file"><a href="#"  onclick="return loadContents('<%=showconfig%>')"><%=conffile.getPathName() %></a></span></li>
							<% } %>
							</ul>
					
					</li>
				</ul>
				</li>	
												
	<% } %>
	</ul>
				</li>	
</ul>

</div>
<script type="text/javascript">
	$(function() {
		$("#tree").treeview({			
			animated: "fast",
			control:"#sidetreecontrol",
			prerendered: false,
			collapsed: true,
			//unique: true,
			persist: "cookie"
		});
		$('.scroll-pane').jScrollPane({
			showArrows: true,
			autoReinitialise: true
		});
		jQuery("#tree a").click(function(){
			jQuery("#tree a").removeClass("treeselected");
			jQuery(this).addClass("treeselected");
			
			for (var i = 0; i <= timerArray.length; i++)
			    clearTimeout(timerArray[i]);
			
			timerArray = new Array();
			timerArrayIndex = 0;
		});
		
	});		
</script>
<style>
	.treeselected{
		background:#647380;
		color:#FFF;
	}
.scroll-pane
{
	width: 100%;
	height: 550px;
	overflow: auto;
}		
</style>