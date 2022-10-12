<%@ include file="../init.jsp"%>
<%
PortletURL treePaneUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);

	treePaneUrl.setWindowState(LiferayWindowState.POP_UP);
	treePaneUrl.setParameter("CMD", "treeview");
	treePaneUrl.setParameter("mvcPath", "/nodetypes/treepane.jsp");
	
%>
<%-- <div class="col-md-3">
	<liferay-ui:icon image="subscribe" />

	<span class="ml-2">Subscribe</span>
</div> --%>
<div id="MySplitter">
	<div id="LeftPane">
			<div id="treeview"></div>
	</div>
	<!-- end of #foo -->
	<div id="RightPane">
		<div class="scroll-pane1">
			<jsp:include page="/nodetypes/homerightpanel.jsp"></jsp:include>
		</div>
	</div>
</div>


<script>
	jQuery(function($) {
		$('#MySplitter').width(1200).height(950).split({
			orientation : 'vertical',
			limit : 100,
			position : '15%',
			percent : true
		});
		//createAccordian();
		loadTreeView();
	});
	function loadContents(url){		
		jQuery("#treecontents").html(jQuery("#loadingDiv").html());	
		jQuery.get(url,function(data){			
			jQuery("#treecontents").html(data);
		});
		return false;
	}	
	function loadNodeContents(url){		
		jQuery("#nodeInnerContents").html(jQuery("#loadingDiv").html());		
		jQuery.get(url,function(data){			
			jQuery("#nodeInnerContents").html(data);
		});
		return false;
	}	
	function addContentsPopup(title,url,width,height){	
		popup(title,url,width,height);
		return false;
	}
	function loadTreeView(){
		var url = '<%=treePaneUrl%>';
		jQuery("#treeview").html(jQuery("#loadingDiv").html());
		jQuery.get(url,function(data){			
			jQuery("#treeview").html(data);
		});	
		return false;
	}
</script>
<style>
	.ui-accordion .ui-accordion-content{
		padding: 5px 5px; 
	}
	.conficon{
		float:left;
		margin:5px;		
		width:79px;
		text-align:center;
	}	
	.conficon img{
		margin-bottom:5px;
	}
	.conficon a{
		padding:2px;
	}
.scroll-pane1
{
	width: 100%;
	height: 100%;
	overflow: visible;
}	
</style>
<style>
.portlet-borderless .portlet-content {
    padding: 0rem !important;
}
</style>