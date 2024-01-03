<%@ include file="../init.jsp"%>
<%!
	long millis=System.currentTimeMillis();
%>
<%
	
	String strutsPath = "/ase/affiliates_view";
	PortletURL viewAffiliateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewAffiliateURL.setWindowState(LiferayWindowState.NORMAL);
	viewAffiliateURL.setParameter("mvcPath", strutsPath);
	viewAffiliateURL.setParameter("CMD", "form");

	
	PortletURL getAffiliateHierarchy = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getAffiliateHierarchy.setWindowState(LiferayWindowState.NORMAL);
	getAffiliateHierarchy.setParameter("mvcPath", strutsPath);
	getAffiliateHierarchy.setParameter("CMD", "getAffiliateHierarchy");
	
%>
<head>
	<link rel="stylesheet" href="<%=ctxPath%>/css/tree/demo.css?t=<%=millis %>" type="text/css">
	<link rel="stylesheet" href="<%=ctxPath%>/css/tree/zTreeStyle/zTreeStyle.css?t=<%=millis %>" type="text/css">
	<script type="text/javascript" src="<%=ctxPath%>/js/tree/jquery.ztree.core.js?t=<%=millis %>"></script>
	<script type="text/javascript" src="<%=ctxPath%>/js/tree/jquery.ztree.excheck.js?t=<%=millis %>"></script>
	<script type="text/javascript" src="<%=ctxPath%>/js/tree/jquery.ztree.exedit.js?t=<%=millis %>"></script>
	<script type="text/javascript">
	var treeObj;
		var setting = {
			view: {
				//showIcon: showIconForTree
				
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
				onDblClick: showAffiliate,
				onExpand : loadChilds
			}
		};
		function showIconForTree(treeId, treeNode) {
			console.log('treeNode',treeNode.name, ' node',treeNode.level);
			return treeNode.level!=0;
		};
		
		function loadAffiliateHierarchy(){
			$.ajax({
				type: "POST",
				url: '<%=getAffiliateHierarchy.toString()%>',
				dataType: 'json',
				data: {'affiliateIndex':'<%=LiferayExtensionHelper.getLoggedInAffiliateIndex()%>'},
				beforeSend: function()
				{
					//console.log('beforeSend:');
				},
				success: function(data)
				{
					//console.log('data.additional.additional',data.additional.additional);
					var zNodes = jQuery.parseJSON(data.additional.additional);
					$.fn.zTree.init($("#treeDemo"), setting, zNodes);
					 treeObj = $.fn.zTree.getZTreeObj("treeDemo");
					treeObj.expandAll(false);
				},
				error: function(data)
				{
					console.log('error:',data);
					$.fn.zTree.init($("#treeDemo"), setting, []);
					 treeObj = $.fn.zTree.getZTreeObj("treeDemo");
				}
			});	
		}
		
		function showAffiliate(event, treeId, treeNode) {
		    var URL = "<%=viewAffiliateURL%>&recId="+treeNode.id;	
			window.location = URL;
		}

function loadChilds(event, treeId, treeNode)
{	
	if(!treeNode.isParent)
	{
		return;
	}
     $.ajax({
				type: "POST",
				url: '<%=getAffiliateHierarchy.toString()%>',
				dataType: 'json',
				data: {'affiliateIndex':treeNode.id},
				beforeSend: function()
				{				
				},
				success: function(data)
				{					
					var zNodes = jQuery.parseJSON(data.additional.additional);
					treeObj.removeChildNodes(treeNode);		
					var newNodes = treeObj.addNodes(treeNode,0,zNodes[0].children);					
				},
				error: function(data)
				{
					console.log('error:',data);					
				}
			});	
}		
		$(document).ready(function(){
			loadAffiliateHierarchy();
		});
	</script>
</head>
<div class="affiliatetree">
	<div class="zTreeDemoBackground left">
	<ul id="treeDemo" class="ztree"></ul>
	</div>
</div>