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

<div class="container">
  <div class="row">
  	 <div class="col col-lg-3 resize left">
		<div id="treeview">
		</div>
    </div>
    <div class="col col-lg-9 resize right">
		<jsp:include page="/nodetypes/homerightpanel.jsp"></jsp:include>
    </div>
  </div>
</div>
<div style="display:none" id="loadingDiv">
	<div style="padding-top:150px;text-align:center;color:#666"><img src="<%=ctxPath %>/images/loading.gif" /> <br /><br /><br />Loading Contents, Please Wait....</div>
</div>
<script>
	jQuery(function($) {
		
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
		height: fit-content !important;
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
	.ui-widget-content a {
	    color: #007fff !important;
	}
	
	.container{
		border-radius: 5px;
		border: 1px solid #678;
	}
	.resize {
	    overflow: auto;
	}
	
	.left {
	    border: 1px solid #678;
	    display: inline;
	    float: left;
	}
	
	.right {
	    border: 1px solid #678;
	    display: inline;
	    float: left;
	}
	.portlet-borderless .portlet-content {
	    padding: 0rem !important;
	}
</style>