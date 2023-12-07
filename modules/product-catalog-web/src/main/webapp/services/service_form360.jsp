<jsp:directive.page  import="com.alepo.product.ase.model.Services"/>
<jsp:directive.page  import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page isELIgnored="false"/>
<%@ include file="../init.jsp"%>
<%  
	String strutsPath = "/ase/services_action";
    PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "form");
	addURL.setParameter("ENTITY",Services.class.getName());
	addURL.setWindowState(LiferayWindowState.EXCLUSIVE);	
%>
<script src="${pageContext.request.contextPath}/html/js/service_helper.js?<%=new Date()%>"></script>
<script>
    jQuery(document).ready(function(){
    	loadTabs("servicetabs");
	});
	
</script>




<div class="customtabs">
	<div id="servicetabs">
		<ul>
			<li><a id='servicetabs-1' href="<%=addURL%>" ><alepo-core:message key='GENERAL'/></a></li>
			<li style="display:none"><a id='servicetabs-3' ><alepo-core:message key='SERVICE_PARAMETER'/></a></li>
			<li style="display:none"><a id='servicetabs-2' ><alepo-core:message key='SERVICE_OPTION'/></a></li>
		</ul>
	</div>
</div>