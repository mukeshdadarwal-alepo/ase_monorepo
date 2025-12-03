
<%@include file="../init.jsp" %>

<%
PortletURL submitURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
submitURL.setParameter("CMD", "addSubscriber");
submitURL.setParameter("generatePrimaryKey", String.valueOf(true));
submitURL.setWindowState(LiferayWindowState.NORMAL);


PortletURL postRequest = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
postRequest.setWindowState(LiferayWindowState.NORMAL);
long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"subscriberdetails_WAR_subscribermanagement");
String pNameADD = "subscriberdetails_WAR_subscribermanagement";
PortletURL backURL = PortletURLFactoryUtil.create(request,  pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
backURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
Date currentTime=new Date();
%>
<!-- Animate CSS for the css animation support if needed -->

    <!-- Include SmartWizard CSS -->
    <link href="<%=request.getContextPath()%>/css/smartwizard/demo.css?<%=currentTime%>" rel="stylesheet" type="text/css" />
    <link href="<%=request.getContextPath()%>/css/smartwizard/smart_wizard_all.min.css?<%=currentTime%>" rel="stylesheet" type="text/css" />
    
	<!-- Include SmartWizard JavaScript source -->
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/jquery.smartWizard.min.js?<%=currentTime%>"></script>
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/demo.js?<%=currentTime%>"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/custom.js?<%=currentTime%>"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/tagsinput/tagsinput.js?t=<%=currentTime%>"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/js_wizard/wizard_custom.js?<%=currentTime%>"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/js_wizard/custom.js?<%=currentTime%>"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/js/smartwizard/wizard_custom.js?<%=currentTime%>"></script>
	<script type="text/javascript">
			var plidVal='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement")%>';
			var planMap = {};
			var postRequest="<%=postRequest%>";

		jQuery(document).ready(function() {
		    $('.toolbar-bottom').addClass('actions');
		    $('.sw-btn-next').html('Next  <i class="fa-solid fa-angles-right btn-icon"></i>');
            $('.sw-btn-prev').html('<i class="fa-solid fa-angles-left btn-icon"></i> Previous');
			onRefresh();
			makeAjaxSubmit('releaseId', false, true, false, false, true, ['btnFinish']);
		});

		function onCancel() {
            var stepInfo = $('#smartwizard').smartWizard("getStepInfo");
            if(stepInfo.currentStep != 0){
            $('#smartwizard').smartWizard("reset");
            document.getElementById("releaseId").reset();
            resetTagsComponent();
            $('#smartwizard').smartWizard("goToStep", 1);
            $('.sw-btn-next').html('Next  <i class="fa-solid fa-angles-right btn-icon"></i>');
            $('.sw-btn-prev').html('<i class="fa-solid fa-angles-left btn-icon"></i> Previous');
            }else{
                location.href='<%=backURL.toString()%>';
            }
        }
	</script>	
    <style type="text/css">
    @import "<%=ctxPath%>/css/css_wizard/togglebutton.css?<%=currentTime%>";
    @import "<%=ctxPath%>/js/tagsinput/tagsinput.css?t=<%=currentTime%>";
    </style>
		<form id="releaseId" action="<%=submitURL%>" method="POST">
		    <!-- SmartWizard html -->
		    <div id="smartwizard">
		        <ul class="nav nav-progress">
		            <li class="nav-item">
		              <a class="nav-link" href="#step-1">
		                <div class="num">1</div>
		               <span class="wiz-head">
		                <alepo-core:message key="CUSTOMER_INFORMATION" />
		               </span>
		              </a>
		            </li>
		            <li class="nav-item">
		              <a class="nav-link" href="#step-2">
		                <span class="num">2</span>
		                <span class="wiz-head wiz-head-pos">
		                    <alepo-core:message key="SUBSCRIPTION_INFORMATION" />
		                </span>
		              </a>
		            </li>
		            <li class="nav-item">
		              <a class="nav-link" href="#step-3">
		                <span class="num">3</span>
		                <span class="wiz-head">
		                    <alepo-core:message key="ACCOUNT_INFORMATION" />
		                </span>
		              </a>
		            </li>
		            <li class="nav-item">
		              <a class="nav-link " href="#step-4">
		                <span class="num">4</span>
		                <span class="wiz-head">
		                    <alepo-core:message key="ADDITIONAL_DETAILS" />
		                </span>
		              </a>
		            </li>
		            
		            <li class="nav-item">
		              <a class="nav-link " href="#step-5">
		                <span class="num">5</span>
		                <span class="wiz-head">
		                    <alepo-core:message key="CONFIRM_DETAILS" />
		                </span>
		              </a>
		            </li>
		        </ul>
		
		        <div class="tab-content">
		
		          <div id="step-1" class="tab-pane" role="tabpanel" aria-labelledby="step-1">
		              <fieldset id="form-1" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		                <jsp:include page="/addcustomerwizard/customer_info.jsp" />
		              </fieldset>
		          </div>
		          
		          <div id="step-2" class="tab-pane" role="tabpanel" aria-labelledby="step-2">
		            <fieldset id="form-2" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		              <jsp:include page="/addcustomerwizard/product_details.jsp" />
		            </fieldset>
		          </div>
		          <div id="step-3" class="tab-pane" role="tabpanel" aria-labelledby="step-3">
		            <fieldset id="form-3" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		              <jsp:include page="/addcustomerwizard/subscription_info.jsp" />
		            </fieldset>  
		          </div>
		          <div id="step-4" class="tab-pane" role="tabpanel" aria-labelledby="step-4">
		            <fieldset id="form-4" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
		               <jsp:include page="/addcustomerwizard/additional_details.jsp" />
					</fieldset>	              
		          </div>
		          
		          <div id="step-5" class="tab-pane" role="tabpanel" aria-labelledby="step-5">
			         <fieldset id="form-5" class="row row-cols-1 ms-5 me-5 needs-validation no-show" novalidate>
						<jsp:include page="/addcustomerwizard/confirmDetails.jsp" />	
		              </fieldset>
		         </div>
		         
		        </div>
		    </div>
	    </form>