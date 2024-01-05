<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.PlanLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Plan"%>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.InstalmentCharge"/>
<jsp:directive.page import="com.alepo.product.ase.service.InstalmentChargeLocalServiceUtil"/>
<%@page import="java.text.DecimalFormat"%>
<%
	DecimalFormat decimalFormat = new DecimalFormat("0.00");
	int SETUP_FEE_CHARGE_TYPE = 11;
	final Log logger = LogFactoryUtil.getLog("changeproductendofperiod_form.jsp");

	String affIndex = null;
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { 
		affIndex = String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
	} 

	String userIndex=request.getParameter("userIndex").toString();
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	SubscriberDetail objUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	actionURL.setParameter("struts_action", "/ase/changeproductendofperiod_action");
	actionURL.setParameter("CMD", "switchProductEOP");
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

<style>
.setupFee_divColor
{
	background-color: #eee;
	text-align: center;
}	
</style>
<script type="text/javascript">
	var planMap = {};
	var selectedProductType;
	jQuery(document).ready(function() {
		selectedProductType=$('#productIndex').val();
		 $("#productIndex").change(function()
			       {
		 				var productName=$(this).val();
		 				if(productName != "")
		 				{
		 					$('.productDescription').html(planMap[productName]);
						}							
			       });
		makeAjaxSubmit('changeproduct-eop-fm', false, true);
	});
	function onSuccessExecute(data){
		$('.update-button').css('display','none');
		$('#reload-account-summary').click();
	}
	
</script>

<form id="changeproduct-eop-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
	<fieldset>
	<table  class="taglib-search-iterator" >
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
			<alepo-core:tr class="setupFee_divColor">
				<alepo-core:td colspan="2">Balance setup fee $<alepo-core:span currencyFormat="true" ><%=balanceSetupFee%></alepo-core:span> will be charged for <%=ServiceOptions.getServiceOptionName()%> of <%=planName%> on switching to a new plan
				</alepo-core:td>
			</alepo-core:tr>
			<%
			    	}
			    }
			%>

			<alepo-core:tr>
	 			<alepo-core:td><label><liferay-ui:message key="NEXT_PERIOD"/><input type="hidden" name="listType" value="eop"/></label></alepo-core:td>
				<alepo-core:td><b>(<%=subscriber.getExpiryDate()!=null?(DateUtil.getDate(subscriber.getExpiryDate(),AjaxHelper.getAlepoDateFormat(),Locale.getDefault())):" " %>) Operation for user : <%=subscriber.getSubscriberId() %> </b></alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
		<alepo-core:td><label><liferay-ui:message key="OPERATION"/> </label></alepo-core:td>
			<alepo-core:td> 
			<span>Change Plan<input type="hidden" name="<portlet:namespace/>onExpireAction" value="1"/></span>			    			
			</alepo-core:td>
		</alepo-core:tr>
			<alepo-core:tr>
			 	<alepo-core:td><label><liferay-ui:message key="NEXT_PRODUCT_TYPE"/><font color="red">*</font></label></alepo-core:td>
				<alepo-core:td><select id="productIndex" class="required sort"  name="<portlet:namespace/>productIndex"> 
				<option value=""> --- Select --- </option>
				<%
				for (int index = 0; (rowMap!=null && index <rowMap.length); index++)
				{
				    Map<String, String> objMap = rowMap[index];
				  %>  
				    <script>
				    console.log(<%=objMap.get("planIndex")%>);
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
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label><liferay-ui:message key="DESCRIPTION"/></label> 
			</alepo-core:td>
			<alepo-core:td ><br /> 
				<textarea  class="productDescription" readonly="readonly" maxchars="750" cols="50" rows="5"></textarea>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td colspan="2"><hr/> 
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label><liferay-ui:message key="Comments"/><font color="red">*</font></label> 
			</alepo-core:td>
			<alepo-core:td>
				 <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<br/>
	<hr/>
	<br/>
	
	 <alepo-core:div class="actions">
		<alepo-core:submit class="update-button" languageKey="UPDATE" />
		<alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
	</fieldset>
</form>
