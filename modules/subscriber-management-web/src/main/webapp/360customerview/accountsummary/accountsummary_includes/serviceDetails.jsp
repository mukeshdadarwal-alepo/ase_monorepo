<%@page import="com.alepo.constants.SubscriberType"%>
<%@page import="com.alepo.constants.SubscriberState"%>
<jsp:directive.page isELIgnored="false"/>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.Date"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page	import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.ServicesTransactions"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page	import="com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.alepo.product.ase.model.CUG"%>
<%@page import="com.alepo.product.ase.service.CUGLocalServiceUtil"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.liferay.portal.kernel.util.StringUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.ase.utils.CommonUtils"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.PlanLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BillingPolicy"%>

<%
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
	PortletURL showxpiredServices = renderResponse.createRenderURL();
	showxpiredServices.setParameter("struts_action", "/ase/customerview_action");
	showxpiredServices.setParameter("CMD", "ShowExpiredServices"); 
	showxpiredServices.setWindowState(LiferayWindowState.EXCLUSIVE);
	showxpiredServices.setParameter("recId", recId);
	
	// url for cancle service
	
	PortletURL cancelServices = renderResponse.createRenderURL();
	cancelServices.setParameter("struts_action", "/ase/customerview_action");
	cancelServices.setParameter("CMD", "ShowCancleServices"); 
	cancelServices.setWindowState(LiferayWindowState.EXCLUSIVE);
	cancelServices.setParameter("recId", recId);
	
	
	PortletURL radiusTestUrl = renderResponse.createRenderURL();
	radiusTestUrl.setParameter("struts_action", "/ase/extendexpirydateaction");
	radiusTestUrl.setParameter("CMD", "radiustest");
	radiusTestUrl.setParameter("recId", recId);
	radiusTestUrl.setWindowState(LiferayWindowState.POP_UP);
	
    long productIndex = 0;
    productIndex = subscriber.getProductIndex();
    String prepaidMde = new Boolean(BillingPolicyLocalServiceUtil.getBillingPolicy(
            Long.valueOf(subscriber.getBillingPolicyIndex())).getIsPrepaid()).toString();
    String userSpeed = "";
    String serviceOptionsName = "";
    String profile = "";
    String isSpeedChangeAllowed = "true";
    String errorMessage = "";
    String restrictedTimeForSpeedChange = "";
    boolean isUserExpired = false;
    serviceOptionsName = subscriber.getCustomField1();
    if (serviceOptionsName != null && !serviceOptionsName.equalsIgnoreCase(""))
    {
        profile=serviceOptionsName;
        Map<String, String> speedServiceOptionMap = ConfUtil.getInstance().getKeyValues("[Speed]",
        "Message.properties");
		userSpeed = speedServiceOptionMap.get(serviceOptionsName);		
	}
%>
<%
	String format1 = "%.2f";
     
    //get sms service from admin.conf
    Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[services]", "admin.conf");
    String smsService = configMap.get("smsService");
    System.out.println("sms service in admin.conf:--------------------"+smsService);
    String smsQuota = "0";
    int serviceAccountIndex = 0;
    long serviceTransactionIndex = 0;
    String sTransIndex = "0";
    
    PortletURL renderURL11 = renderResponse.createRenderURL();
    renderURL11.setParameter("struts_action", "/ase/extendexpirydateaction");
    renderURL11.setParameter("CMD", "extendsms");
    renderURL11.setWindowState(LiferayWindowState.POP_UP);
    renderURL11.setParameter("recId", recId);
    renderURL11.setParameter("smsQuota", smsQuota);
    renderURL11.setParameter("serviceTransactionIndex", sTransIndex);
    
    PortletURL updateVolumeQuota = renderResponse.createRenderURL();
    updateVolumeQuota.setParameter("struts_action", "/ase/extendexpirydateaction");
    updateVolumeQuota.setParameter("CMD", "updateVolumeQuota");
    updateVolumeQuota.setWindowState(LiferayWindowState.POP_UP);
    updateVolumeQuota.setParameter("recId", recId);
    //updateVolumeQuota.setParameter("smsQuota", smsQuota);		
    //updateVolumeQuota.setParameter("serviceTransactionIndex", sTransIndex);
    
    String userId11 = subscriber.getSubscriberId();
    PortletURL renderURL10 = renderResponse.createRenderURL();
    renderURL10.setParameter("struts_action", "/ase/extendexpirydateaction");
    renderURL10.setParameter("CMD", "changeplan");
    renderURL10.setWindowState(LiferayWindowState.POP_UP);
    if(userSpeed != null){
        renderURL10.setParameter("UserSpeed", userSpeed);
    }
    renderURL10.setParameter("UserIndex", recId);
    renderURL10.setParameter("UserId", userId11);
    renderURL10.setParameter("SpeedChangeRestrictedTime", restrictedTimeForSpeedChange);
    
    PortletURL renderURLPrepayCardRefillHistory = renderResponse.createRenderURL();
    renderURLPrepayCardRefillHistory.setParameter("struts_action", "/ase/extendexpirydateaction");
    renderURLPrepayCardRefillHistory.setParameter("CMD", "prepayCardRefillHistory");
    renderURLPrepayCardRefillHistory.setWindowState(LiferayWindowState.POP_UP);
    renderURLPrepayCardRefillHistory.setParameter("UserIndex", recId);
	
	PortletURL viewPromotionalOffersUrl = renderResponse.createRenderURL();
	viewPromotionalOffersUrl.setParameter("userIndex",recId);
	viewPromotionalOffersUrl.setParameter("struts_action","/ase/promotions_view");
	viewPromotionalOffersUrl.setParameter("CMD","view");
	viewPromotionalOffersUrl.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL contactInformationChange = renderResponse.createRenderURL();
	contactInformationChange.setParameter("struts_action", "/ase/customerview_action");
	contactInformationChange.setParameter("CMD", "ContactInformationEdit"); 
	contactInformationChange.setWindowState(LiferayWindowState.EXCLUSIVE);
	contactInformationChange.setParameter("recId", recId);
    
%>


<script type="text/javascript">	
	function validateSpeedChangeAllow(){
		var errorMessage = '<%=errorMessage%>';
		var isSpeedChangeAllowed = '<%=isSpeedChangeAllowed%>';
		if(isSpeedChangeAllowed != null && isSpeedChangeAllowed == 'false'){  
	        alert(errorMessage);   
	        return false;
		}
		popup('<liferay-ui:message key="BASE_PROFILE" />', '<%=renderURL10.toString()%>', '600', '500');
		return true;
	}
	
</script>
<style>
	label {
	    font-variant: normal;
	    font-weight: bold;
	    padding-right: 0;
	    white-space: nowrap;
}
</style>

<div class="content-tab">
	<h2><liferay-ui:message key="SUBSCRIPTION_INFORMATION" /></h2>
	<table class="taglib-search-iterator">
		<tr>
			<td width="30%"><label><liferay-ui:message key="PLAN" /></label></td>
				<% String productName = PlanLocalServiceUtil.getPlan(productIndex).getPlanName();%>
			<td width="70%" class="productName"><%=productName%> </td>
		</tr>		
		<tr>
			<td width="30%"></td>
			<td width="70%" class="link">
			<%DynamicQuery queryTochecKAccountSatus=DynamicQueryFactoryUtil.forClass(Subscriber.class).add(PropertyFactoryUtil.forName("subscriberIndex").eq(Long.parseLong(recId)));
			 List<Object> valueOfaccountStatus=SubscriberLocalServiceUtil.dynamicQuery(queryTochecKAccountSatus);
			 int accountStatus=0;
			 for(Object obj:valueOfaccountStatus){
				 Subscriber subscriber1  =(Subscriber)obj;
				 accountStatus=subscriber1.getAccountStatus();
			 } 
			%>
			</td>
		</tr>
		<tr>
			<td width="30%"><label><liferay-ui:message key="PRODUCT_DESCRIPTION" /></label></td>
				<% String description = PlanLocalServiceUtil.getPlan(productIndex).getDescription();%>
			<td width="70%" class="description"><%=description%> </td>
		</tr>
		<%if(subscriber.getState()==SubscriberState.ACTIVE){ %>
		<tr> 
			<td width="30%"></td>
			<td colspan="3" width="70%" class="link">
			   
			    <liferay-ui:message key="CHANGE_PRODUCT" /> 
				<a href="javascript: void(0);"	class="changeProduct" onClick="modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidVal1 %>" 
					portletName="customerview_WAR_subscribermanagement5231">
     					<liferay-portlet:param name="struts_action" value="/ase/changeproductnow_action" />
						<liferay-portlet:param name="subscriberIndex" value="<%=recId%>"/> 
						<liferay-portlet:param name="productIndex" value="<%=String.valueOf(productIndex) %>"/>
						<liferay-portlet:param name="CMD" value="changeproductnow"/>
    				</liferay-portlet:renderURL >');  return false;	">
					<liferay-ui:message key="NOW" /> 
				</a>
				
		 <%if(subscriber.getState()==SubscriberState.ACTIVE && subscriber.getType()==SubscriberType.CYCLIC){%> 
				/
				<a href="javascript: void(0);" class="endOfPeriod" onClick="modalPopup('<liferay-ui:message key="END_OF_PERIOD" />', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidVal1 %>" 
					portletName="customerview_WAR_subscribermanagement5231">
	     				<liferay-portlet:param name="struts_action" value="/ase/changeproductendofperiod_action" />
						<liferay-portlet:param name="userIndex" value="<%=recId%>"/>
						<liferay-portlet:param name="productIndex" value="<%=String.valueOf(productIndex)%>"/>
						<liferay-portlet:param name="CMD" value="eopform"/>
    				</liferay-portlet:renderURL >');  return false;	">
					<liferay-ui:message key="END_OF_PERIOD" />
				</a> 
			</td> 
		<%}}%> 
		</tr>
		
		<!-- 
		<tr>
			<td ><label><liferay-ui:message key="PROMOTIONAL_OFFER"/></label></td>
			<td  ><a href="javascript: void(0);" class="promotionalOffer" onClick="popup('View Promotional Offer','<%=viewPromotionalOffersUrl.toString()%>');" >View Offers</a></td>
		</tr>
		
		 -->
		<tr>
			
			<%
				HttpServletRequest httpRequestt = PortalUtil.getHttpServletRequest(renderRequest); 
				httpRequestt = PortalUtil.getOriginalServletRequest(httpRequestt);
				String ratePlanPortlet= "cug_WAR_ocsbusinessconfig5231";
				boolean cugDisplayFlag = false;
				long ratePlanPLID = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), ratePlanPortlet);
				PortletURL cugURL = PortletURLFactoryUtil.create(httpRequestt ,ratePlanPortlet, ratePlanPLID ,PortletRequest.RENDER_PHASE);
				cugURL.setParameter("struts_action","/ase/cug_action");
				cugURL.setParameter("CMD", "edit");
				cugURL.setParameter("from360", "from360");
				cugURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    
				PortletURL plpURL = renderResponse.createRenderURL();
			    plpURL.setParameter("struts_action", "/ase/extendexpirydateaction");
			    plpURL.setParameter("CMD", "plplist");
			    plpURL.setParameter("recId", recId);
			    plpURL.setWindowState(LiferayWindowState.POP_UP);
			    
			    
				String ratingTokens=subscriber.getRatingTokens();
				
				if(!StringUtils.isEmpty(ratingTokens) && ratingTokens.contains("CUG=")){
					String[] ratingTokensArray=ratingTokens.split(",");
						
					for(String str:ratingTokensArray){
						if(str.contains("CUG=")){
							DynamicQuery ratePlans = DynamicQueryFactoryUtil.forClass(CUG.class).add(
									            PropertyFactoryUtil.forName("cugId").eq(str.substring(4)));
		    				List<Object> cugIndexList = CUGLocalServiceUtil.dynamicQuery(ratePlans);
							if(cugIndexList.size() > 0) {
								for (Iterator iterator = cugIndexList.iterator(); iterator.hasNext();)
								{
									CUG obj = ((CUG) iterator.next());
									cugURL.setParameter("recId", String.valueOf(obj.getCugIndex()));
								}
								cugDisplayFlag = true;
							} else {
								cugDisplayFlag = false;
							}
						}
					}
				}
				if(!StringUtils.isEmpty(ratingTokens) && (cugDisplayFlag == true) && ratingTokens.contains("PLP"))
				{
			 %>
			 <td><label>Subscribed to</label></td> 
			 <td> <a href="javascript: void(0);" class="cuglink" onClick="modalPopup('<liferay-ui:message key="CUG" />', '<%=cugURL.toString()%>');  return false;"><liferay-ui:message key="CUG" /></a> / 
				<a href="javascript: void(0);" class="plplink" onClick="modalPopup('<liferay-ui:message key="PLP" />', '<%=plpURL.toString()%>');  return false;"><liferay-ui:message key="PLP" /></a> Services
			 </td>
			<%	}
				else if(!StringUtils.isEmpty(ratingTokens) && (cugDisplayFlag == true) )
				{
			%>
				<td><label>Subscribed to</label></td>
				<td> <a href="javascript: void(0);" class="cuglink" onClick="modalPopup('<liferay-ui:message key="CUG" />', '<%=cugURL.toString()%>');  return false;"><liferay-ui:message key="CUG" /></a> Services</td>
				
			<%	}
				else if(!StringUtils.isEmpty(ratingTokens) && ratingTokens.contains("PLP"))
				{
			%>
				<td><label>Subscribed to</label></td>
				<td> <a href="javascript: void(0);" class="plplink" onClick="modalPopup('<liferay-ui:message key="PLP" />', '<%=plpURL.toString()%>');  return false;"><liferay-ui:message key="PLP" /></a> Services</td>
			<%}%>
		</tr>
		<tr>
			<td colspan="4">
				<%@ include file="/html/360customerview/accountsummary/accountsummary_includes/usersServices.jsp"%>
			</td>
		</tr>		
		<tr>
				<% long oldProductIndex = subscriber.getOldPlanIndex();%>
				<%if(oldProductIndex !=0){
					String oldPlanName = PlanLocalServiceUtil.getPlan(oldProductIndex).getPlanName();
					if(oldPlanName!=null && !StringUtils.isEmpty(oldPlanName))%>
					<td width="30%"><label><liferay-ui:message key="OLDPLAN" /></label></td>
					<td width="70%"><%=oldPlanName%> </td>
				<%} %>
		</tr>
		<tr>
				<% long newproductIndex = subscriberDetail.getNewPlanIndex();
					long onexpireaction = subscriberDetail.getOnExpireAction();%>
				<%if(onexpireaction == 1 && newproductIndex !=0){
					String productNameEOP = PlanLocalServiceUtil.getPlan(newproductIndex).getPlanName();%>
					<td width="30%"><label><liferay-ui:message key="PLANEOP" /></label></td>
					<td width="70%" ><%=productNameEOP%> </td>
				<%} %>
		</tr>
		<%if(currentState != SubscriberState.FINALIZED){%>
			<tr>			
				<td colspan="4" nowrap="nowrap" align="right">
					<div>
					<label style="text-decoration: underline"><a href="javascript: void(0);" class="expiredServices" onclick="modalPopup('<liferay-ui:message key="EXPIRED_SERVICES"/>', '<%=showxpiredServices.toString() %>');"><liferay-ui:message key="SHOW_EXPIRED_SERVICES"/></a>
					 /</label>
					 </div>
					 <div>
					<label style="text-decoration: underline"><a href="javascript: void(0);" class="cancelServices" onclick="modalPopup('<liferay-ui:message key="CANCEL_SERVICES"/>', '<%=cancelServices.toString() %>');"><liferay-ui:message key="SHOW_CANCEL_SERVICES"/></a></label>
					</div>	
				</td>
			</tr>
			<tr>	
			 <td colspan="4" nowrap="nowrap" align="right">
					<label style="text-decoration: underline"><a href="javascript: void(0);" class="services" onclick="return openTab(<%=((Map)session.getAttribute("tabsMap")).get("SERVICES") %>);"><liferay-ui:message key="MANAGE_SERVICES" /></a>
				       </label>
				</td>
			</tr>
		<%}%>
	</table>
</div>