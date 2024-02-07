
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ include file="../init.jsp"%>
<%
long timeStamp=new Date().getTime();
	String inventoryRepositoryTableIdentifier = request.getParameter("inventoryTableIdentifier");
	PortletURL tab1Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab1Url.setParameter("CMD","quantityBased");
	tab1Url.setParameter("mvcPath","/inventoryrepository/quantityBasedTransfer.jsp");
	tab1Url.setParameter("inventoryTableIdentifier",inventoryRepositoryTableIdentifier);
	tab1Url.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL tab2Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab2Url.setParameter("CMD","fileBased");
	tab2Url.setParameter("mvcPath","/inventoryrepository/inventorybulktransfer_form.jsp");
	tab2Url.setParameter("inventoryTableIdentifier",inventoryRepositoryTableIdentifier);
	tab2Url.setWindowState(LiferayWindowState.POP_UP); 
%>

<script type="text/javascript" src="<%=ctxPath%>/js/inventoryrepository.js?t=<%=timeStamp%>">
</script>
<script type="text/javascript">
	jQuery(document).ready(function(){
		loadTabs("alepo-tabs");


	});
</script>

<alepo-core:div  id="alepo-liferay-tabs">
		<liferay-ui:tabs names="SHOW_ADVANCED_TRANFER_OPTIONS,File_Based_Transfer"   refresh="false" >
			<liferay-ui:section>
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/inventoryrepository/quantityBasedTransfer.jsp"/>
					</alepo-core:div>
			</liferay-ui:section>
			<liferay-ui:section>
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/inventoryrepository/inventorybulktransfer_form.jsp"/>
					</alepo-core:div>
			</liferay-ui:section>
		</liferay-ui:tabs>
	</alepo-core:div>