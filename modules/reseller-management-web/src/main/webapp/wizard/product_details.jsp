





































<jsp:directive.include file="../init.jsp" />
<%
	PortletURL postRequest = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	postRequest.setParameter("mvcPath","/ase/affiliates_view");
	postRequest.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	
	//
    HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	long renderServicesPLID=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "addcustomerwizard_WAR_subscribermanagement5231");
	PortletURL renderServices = PortletURLFactoryUtil.create(httpRequest ,"addcustomerwizard_WAR_subscribermanagement5231", renderServicesPLID ,PortletRequest.RENDER_PHASE);
	renderServices.setParameter("p_p_state","exclusive");
	renderServices.setWindowState(LiferayWindowState.EXCLUSIVE);
	renderServices.setParameter("mvcPath","/ase/addcustomerwizard_action");
	renderServices.setParameter("CMD","serviceoptionslist");
	renderServices.setParameter("fromAddSubscriber","true");
		
    Log logger = LogFactoryUtil.getLog("Product_details.jsp");
	List<StockTransferPolicy> globalStockTransferPolicy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyByAffiliate(0l); 
	
	List<AirTimeReversalPolicy> reversalPolicies = AirTimeReversalPolicyLocalServiceUtil.getAirTimeReversalPolicies(0, 100);
	
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
%>
<input id="renderServices" type="hidden" value="<%=renderServices%>"/>
<table class="taglib-search-iterator">
    <alepo-core:tr>
		<alepo-core:td>
			<label for="transferPolicy"><alepo-core:message key="STOCK_TRANSFER_POLICY"/><font color="red">*</font></label>
		</alepo-core:td>
		<alepo-core:td>
			<alepo-core:select id="transferPolicy" name="stockTransferPolicyName">
				<option value="">--select policy--</option> 
			<%for(StockTransferPolicy globalPolicy:globalStockTransferPolicy){%>
				<option value='<%=globalPolicy.getStockTransferPolicyName()%>'><%=globalPolicy.getStockTransferPolicyName()%></option>
			<%}%>
			</alepo-core:select>
		</alepo-core:td>
		<alepo-core:td>
			<label for="reversalPolicy"><alepo-core:message key="REVERSAL_POLICY"/></label>
		</alepo-core:td>
		<alepo-core:td>
			<alepo-core:select id="reversalPolicy" name="airtimereversalpolicyindex">
				<option value="0">--select policy--</option> 
			<%for(AirTimeReversalPolicy reversalPolicy:reversalPolicies){%>
				<option value='<%=reversalPolicy.getAirtimeReversalPolicyIndex()%>'><%=reversalPolicy.getPolicyName()%></option>
			<%}%>
			</alepo-core:select>
		</alepo-core:td>
	</alepo-core:tr>
	<%if (isAssociateAffiliateWithPlan) {%>
	<alepo-core:tr>
		<alepo-core:td>
			<label for="productIndex"><alepo-core:message key="PRODUCT_TYPE"  dependson="productName"/><font color="red">*</font></label>
		</alepo-core:td>
		<alepo-core:td>
			<alepo-core:select id="productName"  name="productName" class="" >
				<option value="">--select plan--</option> 
			</alepo-core:select>
			<br/>
			<font color="red"><alepo-core:span id="msg_product"></alepo-core:span></font>
		</alepo-core:td>
		<alepo-core:td style="padding-left:110px;">
			<label><alepo-core:message key="DESCRIPTION" /></label>
		</alepo-core:td>
		<alepo-core:td>
			<textarea name="textarea"  class="productDescription" readonly></textarea> 
		</alepo-core:td>
	</alepo-core:tr>
	<%}else{%>
	<alepo-core:tr>
		<alepo-core:td>
			<label for="creditLimit"><alepo-core:message key="CREDIT_LIMIT" dependson="creditLimit"/></label>
		</alepo-core:td>
		<alepo-core:td >
			<alepo-core:input id="creditLimit" name="creditLimit" maxlength="11" class="number"/>	 
		</alepo-core:td>
	</alepo-core:tr>
	<%}%>
</table>
<div>
	<div id="ServiceViewer"></div>
</div>	 

<div id="loadingdivcontent" style="display:none;">
<div class="loadingdiv" style="text-align:center">
	<img src="${pageContext.request.contextPath}/images/loading.gif" />
	</div>
</div>
<script type="text/javascript">
var postRequest="<%=postRequest%>";
var planMap = {};
$(document).ready(function() {
	
	$("#productName").change(function() {
		$('.productDescription').html('');
		callServiceList();
	});
	
	fetchProductsAndUpdateList();
});

function fetchProductsAndUpdateList(data){
	var affIndex = $("#affiliateIndex").val();	
     var postData ={
			"CMD": "getProductList",	
			"planTag": "AFFILIATE",	
			"contractType":"1"
			};
	// Merge object2 into object1
	//$.extend( postData, data );
	processAjaxPostRequest(postRequest,postData, function(err,data){
		if(err){
			alert('Failed to get product list, please try reloading page');
			return;
		}
		if(data.additional && data.additional.rowMap){
			var productMap = data.additional.rowMap;
			console.log('productMap:',productMap);
			$.each( productMap, function(index,value){					
					var planName=value.planName;
					planMap[planName] = value.description;
					if(typeof affIndex == "undefined"){
						var option = $('<option />');
						option.attr('value',planName).text(planName);
						$('#productName').append(option);	
					}else{
						if(value.affiliateIndex == affIndex || value.affiliateIndex == 0){
							var option = $('<option />');
							option.attr('value',planName).text(planName);
							$('#productName').append(option);	
						}else{
						}
					}				
						 
		    });
		}
	});
}

function callServiceList() {
	var productName = $("#productName").val();
	$('.response').remove();
	
	if (productName != "" && productName != undefined) {
		$('.productDescription').html(planMap[productName]);
			$.blockUI({
				message : "<h2><img src='/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>"
			});
		$("#avptreepane").html($("#loadingdivcontent").html());
		// call ajax to populate services...
		/*if (previousrequest != null) {
			previousrequest.abort();
		}*/
		var renderServiceURL=$('#renderServices').val();
		var renderURL=renderServiceURL+'&product='+ encodeURIComponent(productName);
		$.ajax({
		   url: renderURL,
		   success: function(data){
			   $("#ServiceViewer").html(data);
				$.unblockUI();
		   },
		   error: function(data){
			   $("#ServiceViewer").html('');
			   console.log('Something went wrong');
			   $(".crudform").before('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
				$.unblockUI();
		   },
		   timeout: 3000
		});
		
	} else {
		$("#ServiceViewer").html("");
	}
}
</script>