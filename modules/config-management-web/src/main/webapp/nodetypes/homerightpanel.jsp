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
<div class="container-fluid px-0">
	<div class="px-0" id="treecontents">
		<div class="addButton col-md-12">	
			<div style="display:none">							
				<button type="button" id="manage-license-button" class="btn btn-outline-secondary" onclick="return loadContents('<%=manageLicense%>')">
				<liferay-ui:message key="MANAGE_LICENSE"/>
				</button>
			</div>
			<div>							
				<button type="button" id="manage-clusters-button" class="btn btn-outline-secondary" onclick="return loadContents('<%=manageNode%>')">
			    <liferay-ui:message key="MANAGE_CLUSTER"/>
				</button>
			</div>
		</div>
		<div style="clear:both;"></div>
		<div class="statuspane col-md-12">
		<div class="accordion" id="alepo-users-accordion">
			<%
				for(ConfNodeType nodetype : nodetypes){
								    
				// get Nodes
				DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(nodetype.getRecId()));
				List nodes = ConfNodeLocalServiceUtil.dynamicQuery(query);										
			%>	
			<div class="card" >
				<div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapse-<%=nodetype.getTypeName() %>" aria-expanded="true">     
						<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapse-<%=nodetype.getTypeName() %>">
							<%=nodetype.getTypeName() %>
						</a>
				</div>
				<div id="collapse-<%=nodetype.getTypeName() %>" class="collapse show" data-parent="#alepo-users-accordion">
					<div class="card-body">
						<div class="row">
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
								<script>
									jQuery(document).ready(function() {
									getStatus(<%=node.getRecId()%>);												
									});
								</script>
							</div>
							<% } }else{ %>
                             <label><liferay-ui:message key="NODETYPES_NO_NODE" /></label>
                             <% } %>
                             <div style="clear:both"></div>
						</div>
					</div>
				</div>
			</div>
			<% } %>
		</div>
		</div>
		<div style="clear:both"></div>
	</div>
</div>
<style>
.card, .card-horizontal {
    margin-bottom:10px !important;
}
</style>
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
	    padding-top: 30px;
	    padding-right: 20px;
	    padding-bottom: 5px;
	    padding-left: 0px;
	}
	.ui-accordion-content{
		height: 85px;
	}
</style>
