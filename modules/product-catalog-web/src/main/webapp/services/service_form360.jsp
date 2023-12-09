<%@ include file="../init.jsp"%>
<%  
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/services/services_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("ENTITY",Services.class.getName());
	addURL.setWindowState(LiferayWindowState.POP_UP);	
%>
<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>
<script type="text/javascript">
    jQuery(document).ready(function(){
    	loadTabs("alepo-tabs");
	});
	
</script>

<div class="customtabs">
	<div id="alepo-tabs">
		<ul>
			<li><a id='servicetabs-1' href="<%=addURL%>" ><alepo-core:message key='GENERAL'/></a></li>
			<li style="display:none"><a id='servicetabs-3' href=""><alepo-core:message key='SERVICE_PARAMETER'/></a></li>
			<li style="display:none"><a id='servicetabs-2' href=""><alepo-core:message key='SERVICE_OPTION'/></a></li>
		</ul>
	</div>
</div>