<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.include file="../init.jsp" />
<%
    PortletURL postRequest = renderResponse.createActionURL();
    postRequest.setParameter("struts_action","/ase/addcustomerwizard_action");
    postRequest.setWindowState(LiferayWindowState.EXCLUSIVE);
    Date currentTime=new Date();
%>
<portlet:actionURL var="actionURLajx">
    <portlet:param name="struts_action" value="/ase/customerdetails_action"/>
    <portlet:param name="CMD" value="addSubscriber"/>
</portlet:actionURL>

<script type="text/javascript" src="/wintersky-theme/third-party/smartwizard/js/jquery.smartWizard.js?<%=currentTime%>"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/html/js/js_wizard/smartWizard_custom.js?<%=currentTime%>"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/html/js/js_wizard/wizard_custom.js?<%=currentTime%>"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/html/js/js_wizard/custom.js?<%=currentTime%>"></script>
<script type="text/javascript" src="<%=ctxPath %>/html/js/tagsinput/tagsinput.js?t=<%=currentTime%>"></script>

<style type="text/css">		
@import "<%=ctxPath%>/html/css/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css/css_wizard/wizard_custom.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css/css_wizard/togglebutton.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/js/tagsinput/tagsinput.css?t=<%=currentTime%>";
</style>
<style>
.swMain ul.anchor li a{
	width: 240px;
}
.service-renderer-div{
	height: 350px; 
	overflow-y: scroll;
}
</style>
<script type="text/javascript">
    var plidVal='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231")%>';
    var planMap = {};
    var postRequest="<%=postRequest%>";
    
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
                                    <alepo-core:message key="ACCOUNT_INFORMATION" />
                                </b>
                            </a>
                        </li>
                        <li>
                            <a href="#step-4" id="step4" >
                                <b style="font-size:13px;padding-left:45px;" >
                                    <alepo-core:message key="ADDITIONAL_DETAILS" />
                                </b>
                            </a>
                        </li>
                        <li>
                            <a href="#step-5" id="step5" >
                                <b style="font-size:13px;padding-left:45px;" >
                                    <alepo-core:message key="CONFIRM_DETAILS" />
                                </b>
                            </a>
                        </li>
                    </ul>
                    <alepo-core:div class="stepContainer" style="width:99%;">
                        <alepo-core:div id="step-1">
                            <h2 class="StepTitle">
                                <alepo-core:message key="CUSTOMER_INFORMATION" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addcustomerwizard/customer_info.jsp" />
                            </fieldset>
                        </alepo-core:div>
                        <alepo-core:div id="step-2">
                            <h2 class="StepTitle">
                                <alepo-core:message key="SUBSCRIPTION_INFORMATION" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addcustomerwizard/product_details.jsp" />
                            </fieldset>
                        </alepo-core:div>
                        <alepo-core:div id="step-3">
                            <h2 class="StepTitle">
                                <alepo-core:message key="ACCOUNT_INFORMATION" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addcustomerwizard/subscription_info.jsp" />
                            </fieldset>
                        </alepo-core:div>
                        <alepo-core:div id="step-4">
                            <h2 class="StepTitle">
                                <alepo-core:message key="ADDITIONAL_DETAILS" />
                            </h2>
                            <fieldset>
                                <jsp:include page="/html/addcustomerwizard/additional_details.jsp" />
                            </fieldset>
                        </alepo-core:div>
                        <alepo-core:div id="step-5">
                            <fieldset style="border:none;padding:0px;">
                                <jsp:include page="/html/addcustomerwizard/confirmDetails.jsp" />
                            </fieldset>
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
                <!-- End SmartWizard Content -->
            </alepo-core:td>
        </alepo-core:tr>
    </table>
</form>
