
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ include file="../init.jsp"%>
<%
long timeStamp=new Date().getTime();
	PortletURL tab1Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab1Url.setParameter("CMD","quantityBased");
	tab1Url.setParameter("mvcPath","/inventoryrepository/inventoryrepository_form.jsp");
	tab1Url.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL tab2Url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	tab2Url.setParameter("CMD","fileBased");
	tab2Url.setParameter("mvcPath","/inventoryrepository/inventoryrepository_form.jsp");
	tab2Url.setWindowState(LiferayWindowState.POP_UP); 
%>

<script type="text/javascript" src="/inventory-management-5.2.3.1/js/inventoryrepository.js?t=<%=timeStamp %>">
</script>
<script type="text/javascript">
	jQuery(document).ready(function(){
		loadTabs("bulkTransfertabs");
			
	});
</script>

<div class="customtabs">
	<div id="bulkTransfertabs">
		<ul>			
              <li><a id='tab-1'  href="<%=tab1Url%>"><liferay-ui:message key="SHOW_ADVANCED_TRANFER_OPTIONS"/></a>			  
			  </li>
			        
			<li><a id='tab-2'  href="<%=tab2Url%>"><liferay-ui:message key="File_Based_Transfer"/></a>				
			</li>
			     
		</ul>	
	</div>
</div>