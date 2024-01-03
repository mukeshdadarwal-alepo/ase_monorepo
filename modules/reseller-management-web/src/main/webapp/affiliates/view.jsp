<%@ include file="../init.jsp"%>
<%

	String strutsPath = "/ase/affiliates_view";
	PortletURL viewAffiliateHierarchyURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewAffiliateHierarchyURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	viewAffiliateHierarchyURL.setParameter("mvcPath", "/affiliates/affiliate_hierarchy.jsp");
	viewAffiliateHierarchyURL.setParameter("CMD", "hierarchy");
	
%>
<head>
	<script type="text/javascript">
	
		$(document).ready(function(){
			displayAffiliateHierarchy();
		});
		
		function displayAffiliateHierarchy()
		{
			displayPage('<%=viewAffiliateHierarchyURL%>');
		}
	</script>
	
</head>
<body>
	<table class="taglib-search-iterator">
		<tr>
			<td style="width: 20%"></td>
			<td style="width: 20%"></td>
			<td style="width: 20%"></td>
			<td style="width: 20%"></td>
			<td style="width: 20%"></td>
		</tr>
		<tr>
			<td style="float:right;">
				<input class="reset-button" type="button" value="Refresh" onclick="displayAffiliateHierarchy();" style="width: 232px;margin-left: 0px;margin-bottom: -11px;Background-image:none!important;">
				<div id="content-panel"></div>
			</td>
			<td colspan="4" style="vertical-align: top;">
				<div class="colapse-section"><jsp:include page="affiliates_list.jsp"></jsp:include></div>
			</td>
		</tr>
	</table>
</body>