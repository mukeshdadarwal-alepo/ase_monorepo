<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.billing.service.InstalmentChargeLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>
<%@page import="com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil" %>

<%
	int SETUP_FEE_CHARGE_TYPE = 11;
	final Log logger = LogFactoryUtil.getLog("changeproductendofperiod_form.jsp");

	String affIndex = null;
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { 
		affIndex = String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
	} 
	
	String userIndex=request.getParameter("userIndex").toString();
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	SubscriberDetail objUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	
	// Check for existing EOP configuration
    List<SwitchProductConfigEOP> existingEOPConfig = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(subscriber.getSubscriberIndex(), "SWITCHPRODUCT_EOP");
    
    // Check for existing Cancel Service EOP configuration
    List<SwitchProductConfigEOP> existingCancelServiceEOPConfig = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(subscriber.getSubscriberIndex(), "CANCELSERVICE_EOP");
	
    if (!existingEOPConfig.isEmpty()) {%>
	    <alepo-core:div class="card">
	    	<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row">
					<label><liferay-ui:message key="EOP_SWITCH_ALREADY_CONFIGURED"/> </label>
				</alepo-core:div>	
			</alepo-core:div>
			<alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
                <alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);"/>
            </alepo-core:div>
	    </alepo-core:div>
    
	<%} else if (!existingCancelServiceEOPConfig.isEmpty()) {%>
	   <alepo-core:div class="card">
	    	<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row">
					<label><liferay-ui:message key="CANCEL_SERVICE_EOP_CONFIGURED"/> </label>
				</alepo-core:div>	
			</alepo-core:div>
			<alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
                <alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);"/>
            </alepo-core:div>
	    </alepo-core:div>
	<%} else {
            
	PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    renderServices.setParameter("CMD", "servicelist");
    renderServices.setParameter("mvcPath", "/addcustomerwizard/servicelist.jsp");
    renderServices.setParameter("subscriberId", subscriber.getSubscriberId());
    renderServices.setParameter("fromChangeProduct", "true");
    renderServices.setWindowState(LiferayWindowState.POP_UP);	
	
	actionURL.setParameter("CMD", "SwitchProductConfigEOP");
	actionURL.setParameter("subscriberIndex", userIndex);	
		
	Map<String, Object> responseMap = new HashMap<String, Object>();
	Map<String, String>[] rowMap = null;
	DelegateContext context = new DelegateContext();
	context.setOperationCode("getProductsListForSwitch");
	context.setValue("origAccountIndex",subscriber.getProductIndex()+"");
	context.setValue("switchType","eop" );
	context.setValue("isAdmin","1" );
	DelegateResponse delegateResponse = DelegateHandler.getInstance()
			.process(context);
	if (delegateResponse.getStatusCode() == 0) {
		if (delegateResponse.getKeyparamMap().size() != 0) {
			responseMap = delegateResponse.getKeyparamMap();
			if (responseMap.containsKey("rowMap")) {
				rowMap = (Map<String, String>[]) responseMap.get("rowMap");
				
			}
		}
	}
	
%>


<script type="text/javascript">
	var planMap = {};
	var selectedProductType;
	var eoprequest;
	jQuery(document).ready(function() {
		makeAjaxSubmit('changeproduct-eop-fm', false, true);
		selectedProductType=$('#productIndex').val();
	    $("#productIndex").change(function() {  
            var serviceViewer = document.getElementById('ServiceViewer');
	        var productName = $(this).find("option:selected").text();
	        var productIndex = $(this).val();
	        if (productIndex != "") {            
	            $.blockUI({ message: "<h2><img src='/o/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
	            $("#avptreepane").html($("#loadingdivcontent").html());
	            $('.productDescription').html(planMap[productIndex]);
	            if (eoprequest != null) {
	                eoprequest.abort();
	            }
	            var ajaxUrl = '<%=renderServices%>&productName=' + encodeURIComponent(productName) + '&productIndex=' + productIndex + '&purchaseMode=1';
	            eoprequest = $.ajax({
	                url: ajaxUrl,
	                type: 'GET',
	                dataType: 'html',
	                success: function(data) {    
	                    $("#ServiceViewer").html(data);
	                    $.unblockUI();
	                    serviceViewer.style.minHeight = '12rem';
	    	    	    serviceViewer.style.display = 'block';
	                },      
	                error: function(jqXHR, textStatus, errorThrown) {
	                    $("#ServiceViewer").html("");
	                    serviceViewer.style.display = 'none';
	                }
	            });
	        }
	        else{
	        	serviceViewer.style.display = 'none';	
	        }
	    });
	});
	function onSuccessExecute(data){
		$('.update-button').css('display','none');
		$('#reload-account-summary').click();
	}
		
</script>
<alepo-core:div class="container-fluid">
<form id="changeproduct-eop-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
	<%if (!existingEOPConfig.isEmpty()){%>
		<div class="note-message">
			<liferay-ui:message key="REPLACE_EXISTING_SWITCH_EOP"/>
		</div>
	<%}%>
	<alepo-core:div class="taglib-search-iterator row px-4" >
		<%
			    long planIndex = subscriber.getProductIndex();
			    long SubscriberIndex = subscriber.getSubscriberIndex();
			    String planName = PlanLocalServiceUtil.getPlanName(planIndex);
				double balanceSetupFee = 0d;
			    List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil
			            .getActiveServiceTransactionsOfSubscriber(SubscriberIndex, planIndex);
			    for (ServicesTransactions servicesTransaction : servicesTransactions)
			    {
			        long ServiceOptionIndex = servicesTransaction.getServiceOptionIndex();
			        List<InstalmentCharge> instalmentCharge = InstalmentChargeLocalServiceUtil.getBalanceSetupFee(SubscriberIndex, planIndex,
			                ServiceOptionIndex, SETUP_FEE_CHARGE_TYPE);
			        balanceSetupFee = 0d;
			        for (InstalmentCharge BalanceSetupFee : instalmentCharge)
			        {
			            if (BalanceSetupFee.getBilled() == 0)
			            {
			                balanceSetupFee = balanceSetupFee + BalanceSetupFee.getCharge();
			            }
			        }
			        ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
			        if (balanceSetupFee > 0d)
			        {	
			%>
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-12 pb-2">Balance setup fee $<alepo-core:span currencyFormat="true" ><%=balanceSetupFee%></alepo-core:span> will be charged for <%=ServiceOptions.getServiceOptionName()%> of <%=planName%> on switching to a new plan
			</alepo-core:div>
			</alepo-core:div>
			<%
			    	}
			    }
			%>
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
	 			<label><liferay-ui:message key="NEXT_PERIOD"/><input type="hidden" name="listType" value="eop"/></label>
				<alepo-core:div class="ml-6">
					<b>(<%=subscriber.getExpiryDate()!=null?(DateUtil.getDate(subscriber.getExpiryDate(),AjaxHelper.getAlepoDateFormat(),Locale.getDefault())):" " %>) Operation for user : <%=subscriber.getSubscriberId() %> </b>
				</alepo-core:div>
			</alepo-core:div>	
		</alepo-core:div>
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
				<label><liferay-ui:message key="OPERATION"/> </label>
				<alepo-core:div class="ml-6 pl-2">
					<span><liferay-ui:message key="CHANGE_PLAN_EOP"/><input type="hidden" name="<portlet:namespace/>onExpireAction" value="1"/></span>
				</alepo-core:div>
			</alepo-core:div>	
		</alepo-core:div>
		
		<alepo-core:div class="col-md-12 pb-2">
			 	<alepo-core:div class="row">
			 		<label><liferay-ui:message key="NEXT_PRODUCT_TYPE"/><font color="red">*</font></label>
			 	</alepo-core:div>
				<alepo-core:div class="row">
					<select id="productIndex" class="required sort"  name="<portlet:namespace/>productIndex"> 
					<option value=""></option>
					<%
					for (int index = 0; (rowMap!=null && index < rowMap.length); index++)
					{
					    Map<String, String> objMap = rowMap[index];
					  %>  
					    <script>
						planMap["<%=objMap.get("planIndex")%>"] ="<%=objMap.get("description") %>";
						</script>
					<%
					    if(affIndex != null && (affIndex.equals(objMap.get("affiliateIndex")) || objMap.get("affiliateIndex").equals("0"))){
					    	//logger.info("plan== " + objMap.get("planName") + " available for affilaite");
						    if(subscriber.getProductName().equalsIgnoreCase(objMap.get("planName"))){
						        continue;
						    }
					%>			
						<option value="<%=objMap.get("planIndex")%>"  <%= (objUserDetails.getNewPlanIndex()!=0 && (objUserDetails.getNewPlanIndex()== Integer.parseInt(objMap.get("planIndex")))) ?"selected":""  %> ><%=objMap.get("planName")%></option>
					<%
					}else if(affIndex == null){	
							//logger.info("in else block");
						    if(subscriber.getProductName().equalsIgnoreCase(objMap.get("planName"))){
						        continue;
						    }
					%>
						<option value="<%=objMap.get("planIndex")%>"  <%= (objUserDetails.getNewPlanIndex()!=0 && (objUserDetails.getNewPlanIndex()== Integer.parseInt(objMap.get("planIndex")))) ?"selected":""  %> ><%=objMap.get("planName")%></option>
					<%}}%>
				</select>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
				<label><liferay-ui:message key="DESCRIPTION"/></label> 
			</alepo-core:div>
			<alepo-core:div class="row">
				<input type="text"  class="productDescription" readonly="readonly" maxchars="750" cols="50" rows="5" />
			</alepo-core:div>
		</alepo-core:div>

		<div id="ruhiTag" class="col-md-12 pb-2 " >
		<div class="row">
		<div id="ServiceViewer">
		</div>
		</div>
		</div>
	
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row"><label><liferay-ui:message key="Comments"/><font color="red">*</font></label> 
			</alepo-core:div>
			<alepo-core:div class="row">
				 <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>

	
	 <alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
		<alepo-core:submit class="update-button" languageKey="UPDATE" iconClass="fa-solid fa-floppy-disk btn-icon" />
		<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
</form>

<div id="loadingdivcontent" style="display:none;">
	<div class="loadingdiv" style="text-align:center">
		<img src="<%=ctxPath%>/images/loading.gif" />
	</div>
</div>

<style type="text/css"> 
	@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css";   
	#ServiceViewer{
		
	}
    #ServiceViewer table th,#ServiceViewer table td{
        padding:4px;    
    }
    #ServiceViewer table tr.header{
        font-weight:bold;
        background:#eee;
        border:#999 1px solid; 
    }
    #ServiceViewer table tr.header td,#ServiceViewer table tr.header th{
        padding:6px;
    }
    
    #ServiceViewer table{
        border:#999 1px solid;
    }
    }
	#main-content{
		position:unset !important;
	}
	.search-button{
		background-color:transparent !important;
	}
	.aleposewrapper .crudform textarea, .aleposewrapper .crudform input[type="text"], .aleposewrapper .crudform input[type="password"], .aleposewrapper .crudform select, .notificationwrapper .crudform textarea, .notificationwrapper .crudform input[type="text"], .notificationwrapper .crudform input[type="password"], .notificationwrapper .crudform select {
    width: 100% !important;
</style>
</alepo-core:div>
<%}%>