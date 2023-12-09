<%@ include file="../init.jsp"%>

<%@taglib uri="http://www.alepo.com/core" prefix="alepo"%>

<%
	PortletURL serviceOptionFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	serviceOptionFormURL.setParameter("mvcPath","/serviceOptions/servicescost_form.jsp");
	serviceOptionFormURL.setParameter("CMD","form");
	serviceOptionFormURL.setParameter("ENTITY",ServiceOptions.class.getName());
	serviceOptionFormURL.setWindowState(LiferayWindowState.POP_UP);
	serviceOptionFormURL.setParameter("serviceName","serviceNameValue");
	serviceOptionFormURL.setParameter("serviceIndex","serviceIndexValue");
	serviceOptionFormURL.setParameter("isOptionAddEvent","1");
	PortletURL planIncludeFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	planIncludeFormURL.setParameter("mvcPath","/serviceOptions/servicecost_plan_include_form.jsp");
	planIncludeFormURL.setParameter("CMD","planInclude");
	planIncludeFormURL.setParameter("serviceIndex","serviceIndexValue");	
	planIncludeFormURL.setWindowState(LiferayWindowState.POP_UP);
	PortletURL overrideviewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	overrideviewURL.setParameter("mvcPath","/serviceparameters/override_list.jsp");
	overrideviewURL.setParameter("CMD","overrideview"); 
	overrideviewURL.setWindowState(LiferayWindowState.POP_UP);
	overrideviewURL.setParameter("serviceIndex","serviceIndexValue");
	
	PortletURL feeAndChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	feeAndChargesURL.setParameter("mvcPath","/serviceOptions/servicecost_fee.jsp");
	feeAndChargesURL.setParameter("CMD","feeAndCharge"); 
	feeAndChargesURL.setWindowState(LiferayWindowState.POP_UP);
	feeAndChargesURL.setParameter("serviceIndex","serviceIndexValue");
	feeAndChargesURL.setParameter("serviceOptionIndex","serviceOptionIndexValue");
	feeAndChargesURL.setParameter("serviceOptionName","serviceOptionNameValue");
	
	PortletURL contractSpecificChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	contractSpecificChargesURL.setParameter("mvcPath","/ase/servicescost_action");
	contractSpecificChargesURL.setParameter("CMD", "contractSpecificCharges"); 
	contractSpecificChargesURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	contractSpecificChargesURL.setParameter("serviceIndex", "serviceIndexValue");
	contractSpecificChargesURL.setParameter("serviceOptionIndex", "serviceOptionIndexValue");
	contractSpecificChargesURL.setParameter("serviceOptionName", "serviceOptionNameValue");
	
	actionURL.setParameter("mvcPath","/ase/servicescost_action");
	actionURL.setParameter("CMD", "createServiceOption");
	actionURL.setParameter("ENTITY",ServiceOptions.class.getName());
	actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
	
	String requestFromPlanServiceAsssoication=renderRequest.getParameter("plan360");
	

%>
<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>
<script>

function onSuccessExecute(data)	{
	$('.feeTypes').attr("disabled", "disabled");
	if(data.statusCode == 0){
	$('#serviceName').html($('#serviceNameId').text());	
	$('#serviceIndex').val(data.entity.ServiceIndex);
	serOptName=data.entity.ServiceOptionName;
	$('#serviceOptionIndex').val(data.entity.ServiceOptionIndex);
	$('#serviceOptionName').html(serOptName);
	$("#tab-1").html();
	$('#ServiceOptionNameup').html("Option name: "+serOptName);
	$("#alepo-tabs li").show();
	var feeAndChargesURL="<%=feeAndChargesURL%>";
	feeAndChargesURL=feeAndChargesURL.replace("serviceIndexValue",$('#serviceIndex').val());
	feeAndChargesURL=feeAndChargesURL.replace("serviceOptionIndexValue",$('#serviceOptionIndex').val());
	feeAndChargesURL=feeAndChargesURL.replace("serviceOptionNameValue",serOptName);
	$('#tab-4').attr( "href", feeAndChargesURL );
			var contractSpecificChargesURL = '<%=contractSpecificChargesURL%>';
			contractSpecificChargesURL = contractSpecificChargesURL.replace("serviceIndexValue", $('#serviceIndex').val());
			contractSpecificChargesURL = contractSpecificChargesURL.replace("serviceOptionIndexValue", $('#serviceOptionIndex').val());
			contractSpecificChargesURL = contractSpecificChargesURL.replace("serviceOptionNameValue", serOptName);
			
			$('#tab-5').attr( "href", contractSpecificChargesURL);
	// if request from plan 360 tab then hide tab 2 and tab 3
    <%if(requestFromPlanServiceAsssoication!=null){%>
         $("#tab-2").hide();
         $("#tab-3").hide();
    <%}%>
	try{
		oTablePlanServicesCost.draw(true);
	}catch( err ){ }
	afferServiceOptionAdded(data);
}else{
	$('#showHideParamsList').hide();
}
oTableServiceParameters.draw(false);

}

    jQuery(document).ready(function(){
    	makeAjaxSubmit('alepo-servicecost-fm', false, true);
    	 var url="<%= serviceOptionFormURL%>";
 		url=url.replace("serviceNameValue",$('#serviceNameValueForOption').html());
 		url=url.replace("serviceIndexValue",$('#serviceIndexForOption').val());
 		$('#tab-1').attr( "href", url );
 		var overrideURL="<%=overrideviewURL%>";
 		overrideURL=overrideURL.replace("serviceIndexValue",$('#serviceIndexForOption').val());
 		$('#tab-3').attr( "href", overrideURL );
 		var planIncludeFormURL="<%=planIncludeFormURL%>";
 		planIncludeFormURL=planIncludeFormURL.replace("serviceIndexValue",$('#serviceIndexForOption').val());
 		$('#tab-2').attr( "href", planIncludeFormURL );
 		$('#tab-4').attr( "href", "" );
 		
 		// this click function change the cmd of add url to update when fee and chargers tab loaded 
 		$('#tab-4').click(function(){
 			var url='<%=actionURL%>';
 			url=url.replace("createServiceOption","updateServiceOption");
			$("#alepo-servicecost-fm").attr("action", url);
		});
		$('#tab-5').click(function(){
			var url='<%=actionURL%>';
			url = url.replace("createServiceOption", "updateServiceOption");
			$("#alepo-servicecost-fm").attr("action", url);
 		});
 		loadTabs("alepo-tabs");
	});
    
</script>
<label id="ServiceOptionNameup"></label>	
<input type="hidden" id="serviceNameValueForOption" value="<%=request.getParameter("serviceName")%>"/>
<input type="hidden" id="serviceIndexForOption" value="<%=request.getParameter("serviceIndex")%>"/>
<form id="alepo-servicecost-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
<div class="customtabs">
	<div id="alepo-tabs">
		<ul>
			<li><a id='tab-1'><alepo:message key='GENERAL'/></a></li>
			<li style="display:none"><a id='tab-4'  ><alepo:message key='FEES_AND_CHARGES'/></a></li>
			<li style="display:none"><a id='tab-5'><alepo:message key='Contract Specific Charges'/></a></li>
			<li style="display:none"><a id='tab-3'  ><alepo:message key='OPTION_PARAMETERS'/></a></li>
			<li style="display:none"><a id='tab-2'  ><alepo:message key='AVAILABLE_WITH_PLAN'/></a></li>
		</ul>
	</div>
</div>
</form>