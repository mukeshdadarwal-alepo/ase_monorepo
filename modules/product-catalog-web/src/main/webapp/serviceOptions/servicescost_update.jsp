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
	backURL.setParameter("mvcPath","/services/services_update360.jsp");
	backURL.setParameter("CMD", "update360");
	backURL.setParameter("recId", serviceOptions.getServiceIndex()+"");
	if(mode.equals("clone")){
	    backURL.setParameter("cloneSuccessful", "true"); 
	}
	
	PortletURL serviceOptionFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	serviceOptionFormURL.setParameter("mvcPath","/serviceOptions/servicecost_include_form.jsp");
	serviceOptionFormURL.setParameter("CMD","updateInclude");
	serviceOptionFormURL.setParameter("recId", request.getParameter("recId"));
	serviceOptionFormURL.setParameter("mode", mode);
	serviceOptionFormURL.setWindowState(LiferayWindowState.POP_UP);
	
	
	PortletURL planIncludeFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	planIncludeFormURL.setParameter("mvcPath","/serviceOptions/servicecost_plan_include_form.jsp");
	planIncludeFormURL.setParameter("CMD","planInclude");
	planIncludeFormURL.setParameter("serviceIndex",serviceIndex);	
	planIncludeFormURL.setWindowState(LiferayWindowState.POP_UP);

	PortletURL overrideviewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	overrideviewURL.setParameter("mvcPath","/serviceparameters/override_list.jsp");
	overrideviewURL.setParameter("CMD","overrideview"); 
	overrideviewURL.setWindowState(LiferayWindowState.POP_UP);
	overrideviewURL.setParameter("serviceIndex",serviceIndex );
	
    
	PortletURL feeAndChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	feeAndChargesURL.setParameter("mvcPath","/serviceOptions/servicecost_fee.jsp");
	feeAndChargesURL.setParameter("CMD","feeAndCharge"); 
	feeAndChargesURL.setWindowState(LiferayWindowState.POP_UP);
	feeAndChargesURL.setParameter("serviceIndex",serviceIndex);
	feeAndChargesURL.setParameter("serviceOptionIndex",recId);
	feeAndChargesURL.setParameter("serviceOptionName",serviceOptions.getServiceOptionName());
	feeAndChargesURL.setParameter("mode",mode);	
	
	PortletURL contractSpecificChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	contractSpecificChargesURL.setParameter("mvcPath", "/serviceOptions/servicecost_contract_specific.jsp");
	contractSpecificChargesURL.setParameter("CMD", "contractSpecificCharges"); 
	contractSpecificChargesURL.setWindowState(LiferayWindowState.POP_UP);
	contractSpecificChargesURL.setParameter("serviceIndex", serviceIndex);
	contractSpecificChargesURL.setParameter("serviceOptionIndex", recId);
	contractSpecificChargesURL.setParameter("serviceOptionName", serviceOptions.getServiceOptionName());
	contractSpecificChargesURL.setParameter("mode", mode);
	
	String serviceCostAction = "/ase/servicescost_action";
	PortletURL updateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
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
	<%if(mode.equals("clone")){%>
		makeAjaxSubmit('alepo-servicecost-fm', false, true, false, false, true);
	<%}
	else{%>
	    makeAjaxSubmit('alepo-servicecost-fm', false, true);
	<%}
	%>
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

<script>
AUI().use('liferay-loader', function(A) {
    Liferay.Loader.require('frontend-js-tabs-support-web@2.0.0', function(TabsSupport) {
        console.log('TabsSupport module loaded successfully');
    	jQuery("#alepo-tabs").tabs();

        
        if (TabsSupport && TabsSupport.default) {
            var tabsSupport = new TabsSupport.default();
            tabsSupport.init('#alepo-tabs');
        }
    }, function(error) {
        console.error('Failed to load the TabsSupport module:', error);
        // Handle the error appropriately
        Liferay.fire('initFailure', {
            error: error,
            module: 'frontend-js-tabs-support-web@2.0.0'
        });
    });
});
</script>

<form id="alepo-servicecost-fm" name="<portlet:namespace/>fm" action="<%=updateURL%>" method="POST">
<div class="customtabs">
	<div id="alepo-tabs">
		<ul>
			<li><a id='tab-1' href="<%=serviceOptionFormURL%>" ><alepo-core:message key='GENERAL'/></a></li>
			<li><a id='tab-4' href="<%=feeAndChargesURL%>" ><alepo-core:message key='FEES_AND_CHARGES'/></a></li>
			<li><a id='tab-5' href="<%=contractSpecificChargesURL%>"><alepo-core:message key='CONTRACT_SPECIFIC_CHARGES'/></a></li>
			<li ><a id='tab-3' href="<%=overrideviewURL%>" ><alepo-core:message key='OPTION_PARAMETERS'/></a></li>
			<li ><a id='tab-2' href="<%=planIncludeFormURL%>" ><alepo-core:message key='AVAILABLE_WITH_PLAN'/></a></li>
		</ul>
	</div>
</div>
</form>
