<%@ include file="../init.jsp"%>
<%

	PortletURL viewAffiliateHierarchyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewAffiliateHierarchyURL.setWindowState(LiferayWindowState.POP_UP);
	viewAffiliateHierarchyURL.setParameter("mvcPath", "/affiliates/affiliate_hierarchy.jsp");
	viewAffiliateHierarchyURL.setParameter("CMD", "hierarchy");
	
%>

<script type="text/javascript">
	
	function displayAffiliateHierarchy()
	{
		displayPage('<%=viewAffiliateHierarchyURL%>');
	}
</script>	
	
<div class="card py-2">
	<div class="alepo-card-body card-border-color card-body">
		<div>
				<div class="row">
				   <div class="col-md-2 pb-2">
						<button class="reset-button" type="button" onclick="displayAffiliateHierarchy();" style="width:94%">
						<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i>
						<liferay-ui:message key="REFRESH"></liferay-ui:message>
						</button>
						<div class="colapse-section">
						<div id="hiearchyPage">
						 <jsp:include page="affiliate_hierarchy.jsp"></jsp:include>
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
