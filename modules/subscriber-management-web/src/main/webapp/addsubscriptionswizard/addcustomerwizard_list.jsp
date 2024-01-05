<%@page import="java.util.Map.Entry"%>
<%@page import="com.alepo.utils.UIHelper"%>
<%@page import="javax.portlet.PortletURL"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.model.Layout"%>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.include file="../init.jsp" />
<%
    PortletURL postRequest = renderResponse.createActionURL();
    postRequest.setParameter("struts_action","/ase/addcustomerwizard_action");
    postRequest.setWindowState(LiferayWindowState.EXCLUSIVE);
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
    <portlet:param name="struts_action" value="/ase/customerdetails_action"/>
    <portlet:param name="CMD" value="addSubscriptionService"/>
    <portlet:param name="subscriberId" value="<%=subscriber.getSubscriberId() %>"/>
    <portlet:param name="productName" value="<%=subscriber.getProductName() %>"/>
    <portlet:param name="isPurchaseRequest" value="true"/>
</portlet:actionURL>



<script type="text/javascript" src="/wintersky-theme/third-party/smartwizard/js/jquery.smartWizard.js?<%=currentTime%>"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/html/js/js_wizard/smartWizard_custom.js?<%=currentTime%>"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/html/js/js_wizard/wizard_custom.js?<%=currentTime%>"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/html/js/js_wizard/custom.js?<%=currentTime%>"></script>

<style type="text/css">		
@import "<%=ctxPath%>/html/css/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css/css_wizard/wizard_custom.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css/css_wizard/togglebutton.css?<%=currentTime%>";
</style>
<style>
.swMain ul.anchor li a{
	width: 240px;
}
</style>
<script type="text/javascript">
    var plidVal='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231")%>';
    var planMap = {};
    var postRequest="<%=postRequest%>";
    function renderURL() {
	<%
		String pName = "customerview_WAR_subscribermanagement5231";
		long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
		PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("struts_action", "/ase/customerview_action");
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
		$('.buttonCancel').click(function(){
			window.location=renderURL();
			
		});
    });
</script>	
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<form id="releaseId" action="${actionURLajx}" method="Post">
    <table class='taglib-search-iterator'>
        <alepo-core:tr>
            <alepo-core:td>
                <!-- Tabs -->
                <alepo-core:div id="wizard" class="swMain">
                    <ul>
                        <li>
                            <a href="#step-1" id="step1" >
                                <b style="font-size:13px;padding-left:45px;" >
                                    <alepo-core:message key="CUSTOMER_INFORMATION" />
                                </b>
                            </a>
                        </li>
                        <li>
                            <a href="#step-2" id="step2" >
                                <b style="font-size:13px;padding-left:45px;" >
                                    <alepo-core:message key="SUBSCRIPTION_INFORMATION" />
                                </b>
                            </a>
                        </li>
                        <li>
                            <a href="#step-3" id="step3" >
                                <b style="font-size:13px;padding-left:45px;" >
                                    <alepo-core:message key="CONFIRM_DETAILS" />
                                </b>
                            </a>
                        </li>
                    </ul>
                    <alepo-core:div class="stepContainer" style="width:99%;">
                        <alepo-core:div id="step-1" style="width: 99%;">
                            <h2 class="StepTitle">
                                <alepo-core:message key="CUSTOMER_INFORMATION" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addsubscriptionswizard/customer_info.jsp" />
                            </fieldset>
                        </alepo-core:div>
                        <alepo-core:div id="step-2" style="width: 99%;">
                            <h2 class="StepTitle">
                                <alepo-core:message key="ACCOUNT_INFORMATION" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addsubscriptionswizard/product_details.jsp" />
                            </fieldset>
                        </alepo-core:div>
                        <alepo-core:div id="step-3" style="width: 99%;">
                            <h2 class="StepTitle">
                                <alepo-core:message key="CONFIRM_SUBSCRIPTION_INFORMATION" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addsubscriptionswizard/confirm_subscription_details.jsp" />
                            </fieldset>
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
                <!-- End SmartWizard Content -->
            </alepo-core:td>
        </alepo-core:tr>
    </table>
</form>
<script type="text/javascript">
$(document).ready(function() {
	var subscriberMap = new Map();
	var subscriberDetailMap = new Map();
	<%
	Map<String, Object> subscriberMap=UIHelper.getObjectPropertiesAsMap(subscriber);
	for(Entry<String, Object> entrySet:subscriberMap.entrySet()){
	%>
		//console.log('<%=entrySet.getKey()%>','<%=entrySet.getValue()%>');
		$('.'+'<%=entrySet.getKey()%>').html('<%=entrySet.getValue()%>');
		subscriberMap.set('<%=entrySet.getKey()%>','<%=entrySet.getValue()%>');
	<%
	}
	
	Map<String, Object> subscriberDetailMap=UIHelper.getObjectPropertiesAsMap(subscriberDetail);
	
	for(Entry<String, Object> entrySet:subscriberDetailMap.entrySet()){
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

function leaveAStepCallback(obj, context)
{		
	 $selectedTab = $(">div:visible:first",$(".stepContainer.content"));	
	 var isValid =true;       
	 //console.log('$selectedTab : ',$selectedTab);
	 $selectedTab.find(':input:not("[type=checkbox]")').each(function (i, item) {
		var result = validator.check(item);
		   
		if ((result !=null && result == false) && !validator.element(item)){
                 	isValid = false;
		}
        
	});
	 var serviceSelected=false;
	 var count=0;
	 $selectedTab.find('input:checkbox:visible').each(function (i, item) {
        //console.log('Checking for checkboxes : ',i, ' item : ',$(item).attr('checked'));
        count++
        if($(item).attr('checked')){
        	console.log('Counting checkboxes',serviceSelected);
        	serviceSelected=true;
        }
	});
	 //console.log('serviceSelected',serviceSelected);
	 if(count>0 && !serviceSelected){
		 isValid=false;
	 }
	 
	 if(isValid)
	 {
		 if(context.toStep==3){
			 var serviceHtml='<table class="taglib-search-iterator" width="100%" style="white-space: nowrap;">'+
				'<tr><td width="25%" style="width:25%">&nbsp;</td>'+
				'<td width="25%" style="padding-left: 8px;width=25%"><label>Plan</label></td>'+
				'<td width="25%" style="width:25%"><span class="productName">'+$('#productName').val()+'</span></td>'+
				'<td width="25%" style="width:25%">&nbsp;</td></tr>';

				$('#service-renderer [type=radio]').each(function(){
					if($(this).is(":checked")){
						//console.log('Selected Service Option ',$(this).attr('optionname'));
						var serviceName=$(this).attr('optionname').split('@')[0];
						var optionName=$(this).attr('optionname').split('@')[1];
						serviceHtml+='<tr><td colspan="4"><hr></td></tr><tr style="border-bottom: 1px solid #aaa;">'+
										'<td><label>Service</label></td>'+
										'<td>'+serviceName+'</td>'+
										'<td><label>Option</label></td>'+
										'<td>'+optionName+'</td>'+
										'</tr>';
						var optionElementName=$(this).attr('name');
						
						$('#service-renderer [name=parameterName_'+optionElementName+']').each(function(){
							
							//console.log('parameterName name',$(this).val() , ' displayType : ',$(this).attr('displayType'));
							if($(this).attr('displayType')!=4){
								serviceHtml+='<tr><td>&nbsp;</td>'+
												'<td style="text-align:right;">'+$(this).val()+' </td>'+
												'<td>'+$('[name=parameterValue_'+optionElementName+'_'+$(this).val()+']').val() +'</td>'+
												'<td>&nbsp;</td></tr>';
							}
						});
					}
				});
				serviceHtml +="<tr><td colspan='4'><hr></td></tr></table>";
				//console.log('serviceHtml:',serviceHtml);
				$("#serviceview").html(serviceHtml);
	 	}
	 }	 
 	return isValid;
}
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