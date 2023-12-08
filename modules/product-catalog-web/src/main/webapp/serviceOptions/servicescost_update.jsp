



















<%@ include file="../init.jsp"%>

<%

session.setAttribute("selectedTab","SERVICE_OPTION");
HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
Log logger=LogFactoryUtil.getLog(ServiceOptions.class.getName());

	String serviceName="";
	String service="";
	ServiceOptions serviceOptions=null;
	Services services=null;
	String mode = request.getParameter("CMD");
	String recId = request.getParameter("recId");
	logger.debug("mode::::::"+mode);
	logger.debug("Record Id(serviceOptionindex)  :"+recId);
	
	serviceOptions=ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(recId));
	logger.debug(serviceOptions);
	String serviceIndex=request.getParameter("serviceIndex");
	logger.debug("serviceIndex-----------------"+serviceIndex);
	

	if(serviceIndex != null && !serviceIndex.equalsIgnoreCase("-1"))
	{ 
		 serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	else
	{
		serviceName = request.getParameter("serviceIndex");
		logger.debug("Service Name :"+serviceName);
		List<Object> serviceList=ServicesLocalServiceUtil.dynamicQuery(ServicesLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("serviceName",serviceName)).setProjection(ProjectionFactoryUtil.property("serviceIndex")));
		logger.debug("serviceList : "+serviceList.size());
		if(serviceList.size()!=0)
		{
			serviceIndex=String.valueOf((Long)serviceList.get(0));
			logger.debug("serviceIndex : "+serviceIndex);
		}
	}
   
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath","/ase/services_action");
	backURL.setParameter("CMD", "update360");
	backURL.setParameter("recId", serviceOptions.getServiceIndex()+"");
	backURL.setParameter("commingFromServiceOption", "back");
	
	String strutsPath = "/ase/servicescost_action";
	PortletURL serviceOptionFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	serviceOptionFormURL.setParameter("mvcPath",strutsPath);
	serviceOptionFormURL.setParameter("CMD","updateInclude");
	serviceOptionFormURL.setParameter("recId", request.getParameter("recId"));
	serviceOptionFormURL.setParameter("mode", mode);
	serviceOptionFormURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	
	PortletURL planIncludeFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	planIncludeFormURL.setParameter("mvcPath",strutsPath);
	planIncludeFormURL.setParameter("CMD","planInclude");
	planIncludeFormURL.setParameter("serviceIndex",serviceIndex);	
	planIncludeFormURL.setWindowState(LiferayWindowState.EXCLUSIVE);

	String strutsPath1 = "/ase/services_action";
	PortletURL overrideviewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	overrideviewURL.setParameter("mvcPath",strutsPath1);
	overrideviewURL.setParameter("CMD","overrideview"); 
	overrideviewURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	overrideviewURL.setParameter("serviceIndex",serviceIndex );
	
    
	PortletURL feeAndChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	feeAndChargesURL.setParameter("mvcPath","/ase/servicescost_action");
	feeAndChargesURL.setParameter("CMD","feeAndCharge"); 
	feeAndChargesURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	feeAndChargesURL.setParameter("serviceIndex",serviceIndex);
	feeAndChargesURL.setParameter("serviceOptionIndex",recId);
	feeAndChargesURL.setParameter("serviceOptionName",serviceOptions.getServiceOptionName());
	feeAndChargesURL.setParameter("mode",mode);	
	
	PortletURL contractSpecificChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	contractSpecificChargesURL.setParameter("mvcPath", "/ase/servicescost_action");
	contractSpecificChargesURL.setParameter("CMD", "contractSpecificCharges"); 
	contractSpecificChargesURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	contractSpecificChargesURL.setParameter("serviceIndex", serviceIndex);
	contractSpecificChargesURL.setParameter("serviceOptionIndex", recId);
	contractSpecificChargesURL.setParameter("serviceOptionName", serviceOptions.getServiceOptionName());
	contractSpecificChargesURL.setParameter("mode", mode);
	
	String serviceCostAction = "/ase/servicescost_action";
	PortletURL updateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	updateURL.setParameter("mvcPath",serviceCostAction);	
	updateURL.setParameter("recId",recId);
	updateURL.setParameter("ENTITY",ServiceOptions.class.getName());
	if(mode.equals("update")){
		updateURL.setParameter("CMD","updateServiceOption");
	}
	else if(mode.equals("clone")){
		updateURL.setParameter("CMD","cloneServiceOption");
		updateURL.setParameter("generatePrimaryKey", String.valueOf(true));
		updateURL.setParameter("cloneCost","cloneCost");
	}

%>
<script type="text/javascript">

jQuery(document).ready(function() 
{	
	   makeAjaxSubmit('alepo-servicecost-fm', false, true);
	   
});
function getBackUrl(serviceIndex)
{
	   
		var url="<%= backURL %>";
		
		window.location=url;
		return url;
}

function onSuccessExecute(data)	{
	<%if(mode.equals("clone")){%>
		location.href='<%=backURL.toString()%>'
	<%}%>
	}	


</script>
<label id="ServiceOptionNameup">Option name: <%=serviceOptions.getServiceOptionName()%></label>	

<a href="javascript: ;;" style="float:right;" onclick=getBackUrl(); ><liferay-ui:message key="BACK" /></a>

<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>
<script>
    jQuery(document).ready(function(){
  		$('#tab-1').attr( "href", "<%=serviceOptionFormURL%>" );
 		$('#tab-3').attr( "href", "<%=overrideviewURL%>" );
 		$('#tab-2').attr( "href","<%=planIncludeFormURL%>" );
 		$('#tab-4').attr( "href", "<%=feeAndChargesURL%>"  );
 		$('#tab-5').attr("href", "<%=contractSpecificChargesURL%>");
 		loadTabs("tabs");
		<%if(mode.equals("clone")){%>
			$.blockUI();
			$('#tab-1').click();
			setTimeout(function(){ $('#tab-1').click();$.unblockUI();},1000);
	   <%}%>
	});
	
</script>

<form id="alepo-servicecost-fm" name="<portlet:namespace/>fm" action="<%=updateURL%>" method="POST">
<div class="customtabs">
	<div id="tabs">
		<ul>
			<li><a id='tab-1' ><alepo-core:message key='GENERAL'/></a></li>
			<li ><a id='tab-4'  ><alepo-core:message key='FEES_AND_CHARGES'/></a></li>
			<li><a id='tab-5'><alepo-core:message key='Contract Specific Charges'/></a></li>
			<li ><a id='tab-3'  ><alepo-core:message key='OPTION_PARAMETERS'/></a></li>
			<li ><a id='tab-2'  ><alepo-core:message key='AVAILABLE_WITH_PLAN'/></a></li>
		</ul>
	</div>
</div>
</form>
