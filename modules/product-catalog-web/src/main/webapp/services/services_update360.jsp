<%@ include file="../init.jsp"%>
<% String recId = request.getParameter("recId");
	
	
    Services entityImpl = ServicesLocalServiceUtil.getServices(Long.valueOf(recId)); 
    String service_Name=entityImpl.getServiceName();  
	
	String serviceIndex=request.getParameter("serviceIndex");
	
	PortletURL backToServiceListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	//backToServiceListURL.setParameter("mvcPath","/services/services_list.jsp");
	backToServiceListURL.setParameter("CMD", "list");
	backToServiceListURL.setParameter("recId", recId);
	
	boolean cloneSuccessful = GetterUtil.getBoolean(request.getParameter("cloneSuccessful"),false);
  %>    

 <label id="servicetab">Service: <%=service_Name%></label>
<script>
	
	jQuery(document).ready(function() {	
		if(<%=cloneSuccessful%>)
		{
			showSuccessAlert('', '<liferay-ui:message key="SERVICE_OPTION_CLONE_SUCCESS"/>');
		}
	});
   function getBackUrl(serviceIndex)
	{
		var url="<%= backToServiceListURL %>";
		url=url.replace('recId',serviceIndex);
		
		window.location=url;
		return url;
	}
</script>
<a href="javascript: ;;" style="float:right;" onclick=getBackUrl(); ><liferay-ui:message key="BACK" /></a>
<alepo-core:div  class="card">
	<alepo-core:div  id="alepo-liferay-tabs">
		<liferay-ui:tabs names="GENERAL,SERVICE_PARAMETER,SERVICE_OPTION,"   refresh="false" >
			<liferay-ui:section>
				<alepo-core:div class="card">
				<alepo-core:div class="card-body">
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/services/services_update.jsp"/>
					</alepo-core:div>
				</alepo-core:div>
				</alepo-core:div>
			</liferay-ui:section>
			<liferay-ui:section>
				<alepo-core:div class="card">
				<alepo-core:div class="card-body">
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/serviceparameters/serviceparameters_list.jsp"/>
					</alepo-core:div>
				</alepo-core:div>
				</alepo-core:div>
			</liferay-ui:section>
			<liferay-ui:section>
				<alepo-core:div class="card">
				<alepo-core:div class="card-body">
					<alepo-core:div class="container-fluid px-4">
						<jsp:include page="/serviceOptions/servicescost_list.jsp"/>
					</alepo-core:div>
				</alepo-core:div>	
				</alepo-core:div>
			</liferay-ui:section>
		</liferay-ui:tabs>
	</alepo-core:div>
</alepo-core:div>