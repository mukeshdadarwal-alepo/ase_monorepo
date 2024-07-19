<%@ include file="../init.jsp"%>

<%@taglib uri="http://www.alepo.com/core" prefix="alepo"%>

<%
	PortletURL serviceOptionFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	serviceOptionFormURL.setParameter("mvcPath","/serviceOptions/servicecost_include_form.jsp");
	serviceOptionFormURL.setWindowState(LiferayWindowState.POP_UP);
	serviceOptionFormURL.setParameter("CMD","updateInclude");
	serviceOptionFormURL.setParameter("recId","recIdValue");
	serviceOptionFormURL.setParameter("serviceName",request.getParameter("serviceName"));
	serviceOptionFormURL.setParameter("serviceIndex",request.getParameter("serviceIndex"));
	serviceOptionFormURL.setParameter("mode", "update");
	
	PortletURL planIncludeFormURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	planIncludeFormURL.setParameter("mvcPath","/serviceOptions/servicecost_plan_include_form.jsp");
	planIncludeFormURL.setParameter("CMD","planInclude");
	planIncludeFormURL.setParameter("serviceIndex",request.getParameter("serviceIndex"));	
	planIncludeFormURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL overrideviewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	overrideviewURL.setParameter("mvcPath","/serviceparameters/override_list.jsp");
	overrideviewURL.setParameter("CMD","overrideview"); 
	overrideviewURL.setWindowState(LiferayWindowState.POP_UP);
	overrideviewURL.setParameter("serviceIndex",request.getParameter("serviceIndex"));
	
	PortletURL feeAndChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	feeAndChargesURL.setParameter("mvcPath","/serviceOptions/servicecost_fee.jsp");
	feeAndChargesURL.setParameter("CMD","feeAndCharge"); 
	feeAndChargesURL.setWindowState(LiferayWindowState.POP_UP);
	feeAndChargesURL.setParameter("serviceIndex",request.getParameter("serviceIndex"));
	feeAndChargesURL.setParameter("serviceOptionIndex","serviceOptionIndexValue");
	feeAndChargesURL.setParameter("serviceOptionName","serviceOptionNameValue");
	
	PortletURL contractSpecificChargesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	contractSpecificChargesURL.setParameter("mvcPath","/serviceOptions/servicecost_contract_specific.jsp");
	contractSpecificChargesURL.setParameter("CMD", "contractSpecificCharges"); 
	contractSpecificChargesURL.setWindowState(LiferayWindowState.POP_UP);
	contractSpecificChargesURL.setParameter("serviceIndex", request.getParameter("serviceIndex"));
	contractSpecificChargesURL.setParameter("serviceOptionIndex", "serviceOptionIndexValue");
	contractSpecificChargesURL.setParameter("serviceOptionName", "serviceOptionNameValue");
	
	actionURL.setParameter("CMD", "updateServiceOption");
	actionURL.setParameter("ENTITY",ServiceOptions.class.getName());
	actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
	
	String requestFromPlanServiceAsssoication=renderRequest.getParameter("plan360");
	

%>
<script type="text/javascript">
 jQuery(document).ready(function(){
	var actionURL = '<%=actionURL%>'; 
	document.getElementById('alepo-servicecost-fm').action = actionURL;
	$('#alepo-servicecost-fm').on('submit', function() {
        if($('#alepo-tabs').offsetParent().length == 0) {
            var newActionUrl = $(this).attr('action');
            newActionUrl = newActionUrl.replace("updateServiceOption","createServiceOption");
            $(this).attr('action', newActionUrl);
        }
        return true;
    });
   	makeAjaxSubmit('alepo-servicecost-fm', false, true);
	});

function onSuccessExecute(data)	{
	$('.feeTypes').attr("disabled", "disabled");
	if(data.statusCode == 0){
	$("#alepo-liferay-tabs").remove();
	$("#alepo-tabs").remove();
    var newHtml = `
    <div id="alepo-tabs">
        <ul>
            <li style="display:none"><a id='tab-1' href=""><alepo:message key='GENERAL'/></a></li>
            <li style="display:none"><a id='tab-4' href="" ><alepo:message key='FEES_AND_CHARGES'/></a></li>
            <li style="display:none"><a id='tab-5' href=""><alepo:message key='Contract Specific Charges'/></a></li>
            <li style="display:none"><a id='tab-3' href="<%=overrideviewURL%>" ><alepo:message key='OPTION_PARAMETERS'/></a></li>
            <li style="display:none"><a id='tab-2' href="<%=planIncludeFormURL%>" ><alepo:message key='AVAILABLE_WITH_PLAN'/></a></li>
        </ul>
    </div>`;
    
    document.getElementById('customtabs').innerHTML = newHtml;
	var url="<%= serviceOptionFormURL%>";
	url=url.replace("recIdValue",data.entity.ServiceOptionIndex);
	$('#tab-1').attr( "href", url );
	$('#serviceName').html($('#serviceNameId').text());	
	$('#serviceIndex').val(data.entity.ServiceIndex);
	serOptName=data.entity.ServiceOptionName;
	$('#serviceOptionIndex').val(data.entity.ServiceOptionIndex);
	$('#serviceOptionName').html(serOptName);
	$("#tab-1").html();
	$('#ServiceOptionNameup').html("Option name: "+serOptName);
	$("#alepo-tabs li").show();
	var newActionUrl ='<%=actionURL%>'; 
	newActionUrl=newActionUrl.replace("createServiceOption","updateServiceOption");
	document.getElementById('alepo-servicecost-fm').action = newActionUrl;
	var feeAndChargesURL="<%=feeAndChargesURL%>";
	feeAndChargesURL=feeAndChargesURL.replace("serviceIndexValue",data.entity.ServiceIndex);
	feeAndChargesURL=feeAndChargesURL.replace("serviceOptionIndexValue",data.entity.ServiceOptionIndex);
	feeAndChargesURL=feeAndChargesURL.replace("serviceOptionNameValue",serOptName);
	$('#tab-4').attr( "href", feeAndChargesURL );

	var contractSpecificChargesURL = '<%=contractSpecificChargesURL%>';
	contractSpecificChargesURL = contractSpecificChargesURL.replace("serviceIndexValue", data.entity.ServiceIndex);
	contractSpecificChargesURL = contractSpecificChargesURL.replace("serviceOptionIndexValue", data.entity.ServiceOptionIndex);
	contractSpecificChargesURL = contractSpecificChargesURL.replace("serviceOptionNameValue", serOptName);
	$('#tab-5').attr( "href", contractSpecificChargesURL);

	// if request from plan 360 tab then hide tab 2 and tab 3
    <%if(requestFromPlanServiceAsssoication!=null){%>
         $("#tab-2").hide();
         $("#tab-3").hide();
    <%}%>
	jQuery( "#alepo-tabs" ).tabs({});
	try{
		oTablePlanServicesCost.draw(true);
	}catch( err ){ }
}else{
	$('#showHideParamsList').hide();
}

}
    
</script>

<label id="ServiceOptionNameup"></label>	
<input type="hidden" id="serviceNameValueForOption" value="<%=request.getParameter("serviceName")%>"/>
<input type="hidden" id="serviceIndexForOption" value="<%=request.getParameter("serviceIndex")%>"/>
<form id="alepo-servicecost-fm" name="<portlet:namespace/>fm"  method="POST">
	<div id="customtabs" ></div>
<div class="customtabs card">
	
	<alepo-core:div  id="alepo-liferay-tabs">
		<liferay-ui:tabs names="GENERAL," param="recId" refresh="false" >
			<liferay-ui:section>
					<alepo-core:div class="container-fluid px-4">
						<% 
						request.setAttribute("ENTITY", ServiceOptions.class.getName());
						request.setAttribute("serviceIndex", request.getParameter("serviceIndex"));
						request.setAttribute("isOptionAddEvent","1");
						request.setAttribute("mode","update");
						request.setAttribute("CMD","form");
						%>
						<jsp:include page="/serviceOptions/servicescost_form.jsp"/>
					</alepo-core:div>
			</liferay-ui:section>
		</liferay-ui:tabs>
	</alepo-core:div>
</div>
</form>