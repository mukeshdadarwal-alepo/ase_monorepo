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


<div class="card">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="NODETYPES_CONFIG_MANAGEMENT" /></h4>
	<div class="alepo-card-body">
		<div class="row px-2">
			<div class="col-md-2 resize left">
				<div id="treeview">
				</div>
			</div>
			<div class="col-md-10 resize right">
				<jsp:include page="/nodetypes/homerightpanel.jsp"></jsp:include>
			</div>
		</div>
	</div>
</div>
<div style="display:none" id="loadingDiv">
	<div style="padding-top:50px;text-align:center;color:#666"><img src="<%=ctxPath %>/images/Alepotheme-loader.gif" /><br /><br />Loading Contents, Please Wait....</div>
</div>
<script>
	jQuery(function($) {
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
	.conficon {
	    float: left;
	    margin: 5px;
	    width: 118px;
	    text-align: center;
	    border: 1px solid #c1c3c5; 
	    height: 120px;
	    border-radius: 5px;
	}
	.conficon img{
		margin:20px;
	}

	.conficon label{
		color: #939393 !important;
	}
	.conficon a{
		padding:2px;
	}
	.conficon.selected{
	    border: 1px solid #ff3d57; 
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
	    min-height: 300px
	}
	
	.left {
	    display: inline;
	    float: left;
	    border-right: 1px solid #c1c3c5;
	}
	
	.right {
	    display: inline;
	    float: left;
	}
	.portlet-borderless .portlet-content {
	    padding: 0rem !important;
	}
	.aleposewrapper form {
	  padding:10px
	}
	.portlet-title {
	  font-weight: 500;
	  font-size: 1rem;
	}
	.portlet-title label{
	    font-weight: 500;
	    font-size: 1rem;
	  }
	
	.portlet-title label::after{
	  content: ": "
	}
		
</style>