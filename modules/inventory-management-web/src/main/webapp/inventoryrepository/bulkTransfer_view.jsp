
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ include file="../init.jsp"%>
<%
long timeStamp=new Date().getTime();
	PortletURL tab1Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab1Url.setParameter("CMD","quantityBased");
	tab1Url.setParameter("mvcPath","/inventoryrepository/quantityBasedTransfer.jsp");
	tab1Url.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL tab2Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab2Url.setParameter("CMD","fileBased");
	tab2Url.setParameter("mvcPath","/inventoryrepository/inventorybulktransfer_form.jsp");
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
				<alepo-core:div class="card">
				<alepo-core:div class="card-body">
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/inventoryrepository/quantityBasedTransfer.jsp"/>
					</alepo-core:div>
				</alepo-core:div>
				</alepo-core:div>
			</liferay-ui:section>
			<liferay-ui:section>
				<alepo-core:div class="card">
				<alepo-core:div class="card-body">
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/inventoryrepository/inventorybulktransfer_form.jsp"/>
					</alepo-core:div>
				</alepo-core:div>
				</alepo-core:div>
			</liferay-ui:section>
		</liferay-ui:tabs>
	</alepo-core:div>


<%-- <div class="alepo-tabs">
	<div id="bulkTransfertabs">
		<ul>			
              <li><a id='tab-1'  href="<%=tab1Url%>"><liferay-ui:message key="SHOW_ADVANCED_TRANFER_OPTIONS"/></a>			  
			  </li>
			        
			<li><a id='tab-2'  href="<%=tab2Url%>"><liferay-ui:message key="File_Based_Transfer"/></a>				
			</li>
			     
		</ul>	
	</div>
</div> --%>