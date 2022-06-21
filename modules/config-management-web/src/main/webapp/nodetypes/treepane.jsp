<%@ include file="../init.jsp"%>
<%
	PortletURL pageUrl = renderResponse.createRenderURL();
	pageUrl.setWindowState(LiferayWindowState.POP_UP);
	pageUrl.setParameter("CMD", "nodetypeview");
	pageUrl.setParameter("mvcPath", "/nodetypes/nodetypeview.jsp");
	
	PortletURL nodeUrl = renderResponse.createRenderURL();
	nodeUrl.setWindowState(LiferayWindowState.POP_UP);
	nodeUrl.setParameter("CMD", "nodeview");
	nodeUrl.setParameter("mvcPath", "/nodetypes/nodeview.jsp");
	
	PortletURL cmlogUrl = renderResponse.createRenderURL();
	cmlogUrl.setWindowState(LiferayWindowState.POP_UP);
	cmlogUrl.setParameter("CMD", "showcmlog");
	cmlogUrl.setParameter("mvcPath", "/nodetypes/cmlogs.jsp");
	
	PortletURL showlogs = renderResponse.createRenderURL();
	showlogs.setWindowState(LiferayWindowState.POP_UP);
	showlogs.setParameter("CMD", "showlogfolder");
	showlogs.setParameter("mvcPath", "/nodetypes/showlogfolder.jsp");
	
	PortletURL showconfig = renderResponse.createRenderURL();
	showconfig.setWindowState(LiferayWindowState.POP_UP);
	showconfig.setParameter("CMD", "showconfig");
	showconfig.setParameter("mvcPath", "/nodetypes/showconfig.jsp");

	PortletURL cmHome = renderResponse.createRenderURL();
	cmHome.setWindowState(LiferayWindowState.POP_UP);
	cmHome.setParameter("CMD", "homepanel");
	cmHome.setParameter("mvcPath", "/nodetypes/homerightpanel.jsp");
	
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
		DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
		List nodes = ConfNodeLocalServiceUtil.dynamicQuery(query.addOrder(OrderFactoryUtil.asc("host")));
		
		// get logs
		DynamicQuery query1 = LogPathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
		List logfiles = LogPathLocalServiceUtil.dynamicQuery(query1.addOrder(OrderFactoryUtil.asc("pathName")));
		
		
		// get logs
		DynamicQuery query2 = ConfFilePathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId())).add(PropertyFactoryUtil.forName("isGlobal").eq(1)).add(PropertyFactoryUtil.forName("isHidden").eq(0));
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
							DynamicQuery query3 = ConfFilePathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(node.getRecId())).add(PropertyFactoryUtil.forName("isGlobal").eq(0));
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