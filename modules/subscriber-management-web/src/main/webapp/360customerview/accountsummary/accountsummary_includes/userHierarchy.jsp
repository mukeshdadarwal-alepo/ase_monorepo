<%@ include file="../../../init.jsp"%>
<%!
	long millis=System.currentTimeMillis();
%>
<%
	
	String strutsPath = "/ase/customerdetails_action";
	PortletURL viewUserURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewUserURL.setWindowState(LiferayWindowState.NORMAL);
	viewUserURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
	viewUserURL.setParameter("CMD", "view");

	
	PortletURL getUserHierarchy = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getUserHierarchy.setWindowState(LiferayWindowState.NORMAL);
	getUserHierarchy.setParameter("CMD", "getUserHierarchy");
	String recId = (String) request.getParameter("recId");
	
	SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(new Long(recId));
	int level = subscriberHierarchy.getLevel();
	
	PortletURL loadChildren = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	loadChildren.setWindowState(LiferayWindowState.NORMAL);
	loadChildren.setParameter("CMD", "loadChildSubscribers");
	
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
				onClick: showUser
			}
		};

		
		function loadUserHierarchy(){
			$.ajax({
				type: "POST",
				url: '<%=getUserHierarchy.toString()%>',
				dataType: 'json',
				data: {'subscriberIndex':'<%=recId%>'},
				beforeSend: function()
				{
					//console.log('beforeSend:');
				},
				success: function(data)
				{
					var zNodes = jQuery.parseJSON(data.additional.additional);
					$.fn.zTree.init($("#treeDemo"), setting, zNodes);
					treeObj = $.fn.zTree.getZTreeObj("treeDemo");
					treeObj.expandAll(true);
					// Set Last nodes + sign ON to expand
					var tid = + currentLevel + 1;
					var node = treeObj.getNodeByTId("treeDemo_" + tid);
					treeObj.expandNode(node, false, null, true, null);
				},
				error: function(data)
				{
					console.log('error:',data);
					$.fn.zTree.init($("#treeDemo"), setting, []);
					 treeObj = $.fn.zTree.getZTreeObj("treeDemo");
				}
			});	
		}
		
		function showUser(event, treeId, treeNode) {
			var encodedUserIndex = base64EncodeUTF8(treeNode.userIndex);
			var encodedUserId = base64EncodeUTF8(treeNode.id);
			var url = '<%=viewUserURL%>' + 
					'&userIndex=' +  encodedUserIndex + 
					'&_' + "customerview_WAR_subscribermanagement" + 
					'_recId=' + encodedUserIndex + 
					'&userId=' + encodedUserId + 
					'&refreshTime=<%=millis%>';
			parent.location.href = url;
		}
		
		function loadChilds(event, treeId, treeNode)
		{
			if(!treeNode.isParent)
			{
				return;
			}
			if (currentLevel > treeNode.level) {
				console.log("Cannot expand childrens of parent user");
				return;
			}
			 $.ajax({
						type: "POST",
						url: '<%=loadChildren.toString()%>',
						dataType: 'json',
						data: {'subscriberIndex':treeNode.userIndex},
						beforeSend: function()
						{	
						},
						success: function(data)
						{					
							if(data.additional) {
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
			loadUserHierarchy();
		});
	</script>
</head>
<div class=".affiliatetree">
	<div class="zTreeDemoBackground left">
	<ul id="treeDemo" class="ztree popup-pane"></ul>
	</div>
	<div class="alepo-card-footer mx-2">
		<button type="button" class="cancel-button float-right" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</div>

</div>