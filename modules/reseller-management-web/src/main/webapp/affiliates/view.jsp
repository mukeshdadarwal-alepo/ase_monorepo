<%@ include file="../init.jsp"%>
<%

	String strutsPath = "/ase/affiliates_view";
	PortletURL viewAffiliateHierarchyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewAffiliateHierarchyURL.setWindowState(LiferayWindowState.POP_UP);
	viewAffiliateHierarchyURL.setParameter("mvcPath", "/affiliates/affiliate_hierarchy.jsp");
	viewAffiliateHierarchyURL.setParameter("CMD", "hierarchy");
	
%>

<script type="text/javascript">
	
	$(document).ready(function(){
		displayAffiliateHierarchy();
	});
	
	function displayAffiliateHierarchy()
	{
		displayPage('<%=viewAffiliateHierarchyURL%>');
	}
</script>	
	
<div class="card">
	<div class="alepo-card-body card-border-color card-body">
		<div>
				<div class="row">
				   <div class="col-md-2 pb-2">
						<input class="reset-button" type="button" value="Refresh" onclick="displayAffiliateHierarchy();" style="width:94%">
						<div class="card">
							<div class="alepo-card-body card-border-color card-body">
								<div id="content-panel"></div>
							</div>
						</div>
					</div>
				   <div class="col-md-10 pb-2">
					  <div class="colapse-section">
						 <jsp:include page="affiliates_list.jsp"></jsp:include>
					  </div>
				   </div>
				</div>
		</div>
	</div>
</div>
