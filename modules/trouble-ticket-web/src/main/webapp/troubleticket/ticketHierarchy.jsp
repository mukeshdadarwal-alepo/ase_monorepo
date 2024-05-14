<%@ include file="../init.jsp"%>
<%
	long millis=System.currentTimeMillis();
 %>
 <%
 	PortletURL viewTicketURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewTicketURL.setWindowState(LiferayWindowState.NORMAL);
	viewTicketURL.setParameter("mvcPath", "/troubleticket/troubleticket_edit_accordion.jsp");
	viewTicketURL.setParameter("CMD", "edit");
	
	PortletURL getTicketHierarchy = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getTicketHierarchy.setParameter("CMD", "getTicketHierarchy");
	
	String ticketIndex = request.getParameter("troubleTicketIndex");
	TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(Long.valueOf(ticketIndex));
	int level = ticketHierarchy.getLevel();
	
	PortletURL loadChildTickets = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	loadChildTickets.setParameter("CMD", "loadChildTickets");
%>
<head>
	<link rel="stylesheet" href="<%=ctxPath%>/css/tree/demo.css?t=<%=millis %>" type="text/css">
	<link rel="stylesheet" href="<%=ctxPath%>/css/tree/zTreeStyle/zTreeStyle.css?t=<%=millis %>" type="text/css">
	<script type="text/javascript" src="<%=ctxPath%>/js/tree/jquery.ztree.core.js?t=<%=millis %>"></script>
	<script type="text/javascript" src="<%=ctxPath%>/js/tree/jquery.ztree.excheck.js?t=<%=millis %>"></script>
	<script type="text/javascript" src="<%=ctxPath%>/js/tree/jquery.ztree.exedit.js?t=<%=millis %>"></script>
	<script type="text/javascript">
	var currentLevel = <%=level%>
	var treeObj;
	var setting = {
		view: {
		},
		data: {
			simpleData: {
				enable: true
			}
		},
		async:{
			 enable:true 
		},
		callback: {
			onExpand : loadChilds,
      		onClick : showTickets
		}
	};
	function loadTicketHierarchy(){
		$.ajax({
			type: "POST",
			url: '<%=getTicketHierarchy.toString()%>',
			dataType: 'json',
			data: {'troubleTicketIndex':'<%=ticketIndex%>'},
			beforeSend: function()
			{
				//console.log('beforeSend:');
			},
			success: function(data)
			{
      			var zNodes = jQuery.parseJSON(data.additional.additional);
				if(zNodes.isParent == true){
					$.fn.zTree.init($("#treeDemo"), setting, zNodes);
					treeObj = $.fn.zTree.getZTreeObj("treeDemo");
					// Set Last nodes + sign ON to expand
					var tid = + currentLevel + 1;
					var node = treeObj.getNodeByTId("treeDemo_" + tid);
					treeObj.expandAll(true);
					treeObj.expandNode(node, false, null, true, null);
				}else if(zNodes.isParent == false){
					$("#para").show();
				}
			},
			error: function(data)
			{
				console.log('error:',data);
				$.fn.zTree.init($("#treeDemo"), setting, []);
				treeObj = $.fn.zTree.getZTreeObj("treeDemo");
			}
		});	
	}
	function showTickets(event, treeId, treeNode) {
		console.log(treeNode.tId + ", " + treeNode.name);
	    var url = '<%=viewTicketURL%>' + 
				'&recId=' + treeNode.name +  
				'&refreshTime=<%=millis%>';
		parent.window.location = url;
	}
	function loadChilds(event, treeId, treeNode)
	{
		if(!treeNode.isParent)
		{
			return;
		}
		if (currentLevel > treeNode.level) {
			return;
		}
		 $.ajax({
			type: "POST",
			url: '<%=loadChildTickets.toString()%>',
			dataType: 'json',
			data: {'troubleTicketIndex':treeNode.name},
			beforeSend: function()
			{	
			},
			success: function(data)
			{		
				if(data.additional)
				{
					var zNodes = jQuery.parseJSON(data.additional.additional);
					treeObj.removeChildNodes(treeNode);
					var newNodes = treeObj.addNodes(treeNode, 0, zNodes);
				}
			},
			error: function(data)
			{
				console.log('error:',data);					
			}
		});	
	}
	$(document).ready(function(){
		loadTicketHierarchy();
	});
	</script>
</head>

<div class="container-fluid">
   <div class=".affiliatetree">
      <div class="zTreeDemoBackground left">
         <ul id="treeDemo" class="ztree popup-pane"></ul>
      </div>
      <div id="para" style="display:none"><span class="response portlet-msg-error"><liferay-ui:message key="HIERARCHY_DOES_NOT_EXIST"/></span></div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <input type="button" class="cancel-button float-right" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
      </div>
   </div>
</div>