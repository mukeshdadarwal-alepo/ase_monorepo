











<%@ include file="../init.jsp"%>
<%
    PortletURL postRequest = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    postRequest.setParameter("mvcPath", "/addcustomerwizard/addcustomerwizard_list.jsp");
    postRequest.setWindowState(LiferayWindowState.POP_UP);
    Long subscriberIndex=ParamUtil.getLong(request,"subscriberIndex");
    //
    Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
    SubscriberDetail subscriberDetail=SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
    Plan plan=PlanLocalServiceUtil.getPlan(subscriber.getProductIndex());
    
    request.setAttribute("subscriber", subscriber);
    request.setAttribute("subscriberDetail", subscriberDetail);
    request.setAttribute("plan", plan);
    request.setAttribute("productName", plan.getPlanName());
    request.setAttribute("productDescription", plan.getDescription());
    request.setAttribute("productIndex", plan.getPlanIndex());
    request.setAttribute("subscriberIndex", subscriberIndex);
    Date currentTime=new Date();
%>
<portlet:actionURL var="actionURLajx">
    <portlet:param name="CMD" value="addSubscriptionService"/>
    <portlet:param name="subscriberId" value="<%=subscriber.getSubscriberId() %>"/>
    <portlet:param name="productName" value="<%=subscriber.getProductName() %>"/>
    <portlet:param name="isPurchaseRequest" value="true"/>
</portlet:actionURL>

  <!-- Include SmartWizard CSS -->
    <link href="<%=request.getContextPath()%>/css/smartwizard/demo.css?<%=currentTime%>" rel="stylesheet" type="text/css" />
    <link href="<%=request.getContextPath()%>/css/smartwizard/smart_wizard_all.min.css?<%=currentTime%>" rel="stylesheet" type="text/css" />

	<!-- Include SmartWizard JavaScript source -->
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/jquery.smartWizard.min.js?<%=currentTime%>"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/subscription_custom.js?<%=currentTime%>"></script>
    <script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/demo.js?<%=currentTime%>"></script>
    <script type="text/javascript" src="<%=request.getContextPath()%>/js/js_wizard/custom.js?<%=currentTime%>"></script>

<script type="text/javascript">
	function onCancel() {
	    var stepInfo = $('#smartwizard').smartWizard("getStepInfo");
	    if(stepInfo.currentStep != 0){
	    $('#smartwizard').smartWizard("reset");
	    document.getElementById("releaseId").reset();
	    $('#smartwizard').smartWizard("goToStep", 0);
	    }else{
	    	window.location=renderURL();
	    }
	}
    jQuery(document).ready(function() {
    	onRefresh();
    	makeAjaxSubmit('releaseId', false, true);
    });
    var plidVal='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement")%>';
    var planMap = {};
    var postRequest="<%=postRequest%>";
    function renderURL() {
	<%
		String pName = "customerview_WAR_subscribermanagement";
		long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
		PortletURL pUsersURL = 	PortletURLFactoryUtil.create(request,  pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
		pUsersURL.setParameter("CMD", "view");
	%>
		var url = '<%=pUsersURL%>' + 
					'&userIndex=' +  <%=subscriberIndex%>  + 
					'&_' + '<%=pName%>' + 
					'_recId=' + <%=subscriberIndex%> + 
					'&userId='+'<%=subscriber.getSubscriberId()%>'+  
					'&refreshTime=<%=currentTime%>';
					console.log("uds",url);
		return url;
}
    $(document).ready(function() {
    	var flag=true;
    	jQuery.validator.addMethod("waiverDepositAmount", function(value,element){
    		var items = document.getElementsByClassName("waiverDepositAmount");
    		for (var i=0; i<items.length; i++) 
    		{
    			var waiverAmount = parseFloat($(items[i]).val());
    			var eleId = $(element).attr("id");
    			var itemId = $(items[i]).attr("id");
    			if(eleId === itemId)
    			{
    				var actualDepositeItems = document.getElementsByClassName("actualDepositAmount");
    				if(waiverAmount !== "NaN")
    				{
    					var depositAmount = parseFloat($(actualDepositeItems[i]).val());
    					if(waiverAmount > depositAmount) 
    						flag=false;
    					else 
    						flag=true;
    				}
    			}
    		}
    		return flag;
    	}, "Amount cannot exceed the actual deposit fee.");
    });
</script>
<style type="text/css">
    @import "<%=ctxPath%>/css/css_wizard/togglebutton.css?<%=currentTime%>";
    @import "<%=ctxPath%>/js/tagsinput/tagsinput.css?t=<%=currentTime%>";
</style>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<form id="releaseId" action="${actionURLajx}" method="Post">
		    <!-- SmartWizard html -->
		    <div id="smartwizard">
		        <ul class="nav nav-progress">
		            <li class="nav-item">
		              <a class="nav-link" href="#step-1">
		                <div class="num">1</div>
		               <alepo-core:message key="CUSTOMER_INFORMATION" />
		              </a>
		            </li>
		            <li class="nav-item">
		              <a class="nav-link" href="#step-2">
		                <span class="num">2</span>
		                <alepo-core:message key="SUBSCRIPTION_INFORMATION" />
		              </a>
		            </li>
		            <li class="nav-item">
		              <a class="nav-link" href="#step-3">
		                <span class="num">3</span>
		                <alepo-core:message key="CONFIRM_DETAILS" />
		              </a>
		            </li>
		        </ul>

		        <div class="tab-content">

		          <div id="step-1" class="tab-pane" role="tabpanel" aria-labelledby="step-1">
		              <fieldset id="form-1" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		                <jsp:include page="/addsubscriptionswizard/customer_info.jsp" />
		              </fieldset>
		          </div>

		          <div id="step-2" class="tab-pane" role="tabpanel" aria-labelledby="step-2">
		            <fieldset id="form-2" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		               <jsp:include page="/addsubscriptionswizard/product_details.jsp" />
		            </fieldset>
		          </div>
		          <div id="step-3" class="tab-pane" role="tabpanel" aria-labelledby="step-3">
		            <fieldset id="form-3" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		               <jsp:include page="/addsubscriptionswizard/confirm_subscription_details.jsp" />
		            </fieldset>
		          </div>
		        </div>
		        <div class="progress">
		          <div class="progress-bar" role="progressbar" style="width: 0%" aria-valuenow="33" aria-valuemin="0" aria-valuemax="100"></div>
		        </div>
		    </div>
	    </form>

<script type="text/javascript">
$(document).ready(function() {
	var subscriberMap = new Map();
	var subscriberDetailMap = new Map();
	<%
	Map<String, Object> subscriberMap=UIHelper.getObjectPropertiesAsMap(subscriber);
	for(Map.Entry<String, Object> entrySet:subscriberMap.entrySet()){
	%>
		//console.log('<%=entrySet.getKey()%>','<%=entrySet.getValue()%>');
		$('.'+'<%=entrySet.getKey()%>').html('<%=entrySet.getValue()%>');
		subscriberMap.set('<%=entrySet.getKey()%>','<%=entrySet.getValue()%>');
	<%
	}
	
	Map<String, Object> subscriberDetailMap=UIHelper.getObjectPropertiesAsMap(subscriberDetail);
	
	for(Map.Entry<String, Object> entrySet:subscriberDetailMap.entrySet()){
	%>
		//console.log('<%=entrySet.getKey()%>','<%=entrySet.getValue()%>');
		$('.'+'<%=entrySet.getKey()%>').html('<%=entrySet.getValue()%>');
		subscriberDetailMap.set('<%=entrySet.getKey()%>','<%=entrySet.getValue()%>');
	<%
	}
	%>
	$('.cityzip').html(subscriberDetailMap.get('city')+' '+subscriberDetailMap.get('zip'));
	var date=subscriberDetailMap.get('dateOfBirth');
	date = Date.parse(date);
	date = toOnlyDateFormat(date);
	$('.dateOfBirth').html(date);
	
});


function onSuccessExecute(data) {
	try {
        var successText=data.statusText;
		$(".portlet-msg-success").html(successText); 
		$(".processingdiv", $('#releaseId').find('.actionBar')).remove();
		$("a", $('#releaseId').find('.actionBar')).show();
		$(".buttonCancel").click();
		var url = getUser360User(data.additional.subscriberIndex,data.additional.subscriberId);
		url = url +"&userId="+data.additional.subscriberId+"&userIndex="+data.additional.subscriberIndex;
		window.location =url;
	} catch (err) {
		$(".processingdiv", $('#releaseId').find('.actionBar')).remove();
		$("a", $('#releaseId').find('.actionBar')).show();
	}
}
</script>