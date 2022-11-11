<%@ include file="../init.jsp"%>
<%
	PortletURL manageNode = renderResponse.createRenderURL();
	manageNode.setWindowState(LiferayWindowState.POP_UP);
	manageNode.setParameter("CMD", "managenodetype");
	manageNode.setParameter("mvcPath", "/nodetypes/managenodetypes.jsp");
	
	PortletURL manageLicense= renderResponse.createRenderURL();
	manageLicense.setWindowState(LiferayWindowState.POP_UP);
	manageLicense.setParameter("CMD", "manageLicense");
	manageLicense.setParameter("mvcPath", "/nodetypes/managelicense.jsp");
	
	actionURL2.setParameter("struts_action", "/ase/confmanage_action"); 
	actionURL2.setParameter("CMD", "executeOperation"); 
	actionURL2.setParameter("ENTITY", ConfNode.class.getName());
	
	List<ConfNodeType> nodetypes = new ArrayList<>();
	try{
	    
	    nodetypes = ConfNodeTypeLocalServiceUtil.getConfNodeTypes(0, ConfNodeTypeLocalServiceUtil.getConfNodeTypesCount());
	}	catch(RuntimeException e){
	    
	}
%>
<div style="padding: 10px">

	<div id="treecontents" >					
					<div style="min-height: 550px;">	
						<h2 style="font-size:16px;margin:10px 0;float:left;">
								 <liferay-ui:message key="NODETYPES_CONFIG_MANAGEMENT" />
							</h2>
						
						<div class="addButton">	
							<div style="display:none">							
								<input type="button" id="add-button" onclick="return loadContents('<%=manageLicense%>')"value="Manage License"/>
							</div>
							</br>
							<div>							
								<input type="button" id="add-button"onclick="return loadContents('<%=manageNode%>')"value="Manage Clusters"/>
							</div>
						</div>
						<div style="clear:both;"></div>
						
						<br />
						<div>
							<div class="statuspane">
									<div class="accordion1">
							<%
								for(ConfNodeType nodetype : nodetypes){
								    
								 // get Nodes
									DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(nodetype.getRecId()));
									List nodes = ConfNodeLocalServiceUtil.dynamicQuery(query);										
							%>	
								
										<h5 class="portlet-msg-accordian">
											<a href="#"><%=nodetype.getTypeName() %></a>
										</h5>
										<div class="ui-accordion ui-accordion-content ui-widget-content">	
									
											<%
											if(nodes.size() >0){
												for(Object o : nodes){
												    ConfNode node = (ConfNode) o;
											%>
												<div class="nodestatus">
													<div class="statusicon">&nbsp;</div>
														<div class="statusdata">								
																<div style="padding-bottom:5px;"><b><%=node.getHost() %></b></div>
																<div id="statuscont<%=node.getRecId() %>"></div>
															
														</div>
												</div>
												<script>
												jQuery(document).ready(function() {
													getStatus(<%=node.getRecId()%>);												
												});
												</script>
											<% } }else{ %>
												<label><liferay-ui:message key="NODETYPES_NO_NODE" /></label>
											<% } %>
											<div style="clear:both"></div>
									</div>
													
							<% } %>
							</div>		
								</div>
							<div style="clear:both"></div>
						</div>
					</div>
			
	</div>
	
</div>

<script>
	var timerArray = new Array();
	var timerArrayIndex = 0;
	jQuery(document).ready(function() {
		$( "#accordion" ).accordion();
		jQuery(".accordion1").accordion( {
			header : 'h5',
			autoHeight : false,			 
		    alwaysOpen: false		    
		});
		$('.portlet-msg-accordian .head').click(function() {
			$(this).next().toggle('slow');
			return false;
		}).next().hide();
		
	});
	function getStatus(nodeid){
		$("#statuscont"+nodeid).html("<div class='loading_node'>Loading</div>");
		 $.ajax({
			  type: "POST",
			  url: "<%=actionURL2%>",
			  dataType: "json",
			  data:{"nodeid":nodeid,"operationId":'ServerStatus',"fetchIdFromName":"true",'async':'false'},
			  success:function(json){
				if(json.statusCode === "0"){
					$("#statuscont"+nodeid).html(json.STATUS+" &nbsp;&nbsp;<a href='#' onclick='getStatus("+nodeid+");return false;'>Refresh</a>");
					//timerArray[timerArrayIndex++] = setTimeout(function(){getStatus(nodeid);},10000);
				}else{
					$("#statuscont"+nodeid).html("<font color='red'>JMX Agent Not Running</font>"+" &nbsp;&nbsp;<a href='#' onclick='getStatus("+nodeid+");return false;'>Refresh</a>");
				}					  
			  }
		});	
		 
		return "";		
	}
</script>
<style>
	.statuspane{		
		padding:2px;
	}
	.statusicon{
		background:url(<%=ctxPath %>/images/nodestatus.png) no-repeat;
		width:30px;
		height:30px;
		float:left;
		padding-right:5px;
	}
	.nodestatus{
		width:280px;
		float:left;
		border: 1px solid #0b5fff;
		margin:5px;
		padding:10px;
		border-radius: 5px;
	}
	
	div .addButton {
	    padding-top: 50px;
	    padding-right: 20px;
	    padding-bottom: 5px;
	    padding-left: 0px;
	}
	.ui-accordion-content{
		height: 85px;
	}
</style>
