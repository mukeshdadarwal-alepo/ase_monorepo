<jsp:directive.page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import ="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page  import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page  import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page  import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page  import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.page  import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.model.SystemUserExtended"/>
<jsp:directive.page  import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page  import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page  import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page  import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.page  import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"/>
<%@include file="../init.jsp"%>
<%
		long currentTime = System.currentTimeMillis();
		long recordId = GetterUtil.getLong(request.getParameter("recId"),0);
		Affiliates affiliates = AffiliatesLocalServiceUtil.createAffiliates(recordId);
		Subscriber subscriber = new SubscriberImpl();
		PortletURL systemUserURL = null;
		PortletURL transferPolicyURL = null;
		PortletURL viewPaymentsURL = null;
		PortletURL portletHistoryURL = null;
		PortletURL affiliateCustomFielsURL = null;
		PortletURL airtimeTransferHistoryURL = null;
		PortletURL affiliateServiceOrderURL = null;
		PortletURL affiliatesUserdocumentsURL = null;
		PortletURL 	troubleTicketURL=null;
			
		String IsServiceOrderShowableworkflow = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems","IsServiceOrderShowable");
		Boolean IsServiceOrderShowable = GetterUtil.getBoolean(IsServiceOrderShowableworkflow, true);
		/** AFFILIATE ACCOUNT **/
		String strutsPath = "/ase/affiliates_view";
		PortletURL affiliateAccountURL = renderResponse.createRenderURL();
		affiliateAccountURL.setWindowState(LiferayWindowState.EXCLUSIVE);
		affiliateAccountURL.setParameter("struts_action", strutsPath);
		affiliateAccountURL.setParameter("CMD", "account");
		affiliateAccountURL.setParameter("recId", String.valueOf(affiliates.getAffiliateIndex()));
		
		if(recordId != 0L){
			affiliates = AffiliatesLocalServiceUtil.getAffiliates(recordId);
			subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(String.valueOf(affiliates.getUserIndex())));
			/**  SYSTEM USER Tab URLS**/
			HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
            
			long portletTroubleTickets = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");
			troubleTicketURL = PortletURLFactoryUtil.create(httpRequest ,"troubleticket_WAR_troubleticket5231", portletTroubleTickets ,PortletRequest.RENDER_PHASE);
			troubleTicketURL.setParameter("p_p_state","exclusive");
			troubleTicketURL.setParameter("CMD","view");
			troubleTicketURL.setParameter("displayActive", String.valueOf(true));
			troubleTicketURL.setParameter("displayDeleted", String.valueOf(false));
			troubleTicketURL.setParameter("affiliateIndex",String.valueOf(affiliates.getAffiliateIndex()));
			troubleTicketURL.setParameter("affiliateName",affiliates.getAffiliateName());
			troubleTicketURL.setParameter("refreshTime",String.valueOf(currentTime));
			troubleTicketURL.setParameter("fromAffiliate360","true");
			  
			affiliateCustomFielsURL = renderResponse.createRenderURL();
			affiliateCustomFielsURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			affiliateCustomFielsURL.setParameter("struts_action", strutsPath);
			affiliateCustomFielsURL.setParameter("CMD", "customfield");
			affiliateCustomFielsURL.setParameter("recId", String.valueOf(affiliates.getAffiliateIndex()));
			
			long airtimeTransferHistoryPLID = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "airtimeTransactions_WAR_resellermanagement5231");
			airtimeTransferHistoryURL = PortletURLFactoryUtil.create(httpRequest ,"airtimeTransactions_WAR_resellermanagement5231", airtimeTransferHistoryPLID ,PortletRequest.RENDER_PHASE);
			airtimeTransferHistoryURL.setParameter("p_p_state","exclusive");
			airtimeTransferHistoryURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			airtimeTransferHistoryURL.setParameter("struts_action", "/ase/airtimeTransactions_view");
			airtimeTransferHistoryURL.setParameter("CMD", "view");
			airtimeTransferHistoryURL.setParameter("affiliateName", String.valueOf(affiliates.getAffiliateName()));
			airtimeTransferHistoryURL.setParameter("refreshTime",String.valueOf(currentTime));
			airtimeTransferHistoryURL.setParameter("affiliateIndex", String.valueOf(affiliates.getAffiliateIndex()));
      
			long systemUserPLID=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231");
			systemUserURL = PortletURLFactoryUtil.create(httpRequest ,"affiliates_WAR_resellermanagement5231", systemUserPLID ,PortletRequest.RENDER_PHASE);
			systemUserURL.setParameter("p_p_state","exclusive");
			systemUserURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			systemUserURL.setParameter("struts_action","/ase/agentdetails_action");
			systemUserURL.setParameter("ENTITY",SystemUserExtended.class.getName());
			systemUserURL.setParameter("CMD","u_view");
			systemUserURL.setParameter("displayActive", String.valueOf(true));
			systemUserURL.setParameter("displayDeleted", String.valueOf(false));
			systemUserURL.setParameter("affiliateIndex", String.valueOf(affiliates.getAffiliateIndex()));
			systemUserURL.setParameter("affiliateType", String.valueOf(affiliates.getPartnerType()));
			systemUserURL.setParameter("refreshTime",String.valueOf(currentTime));
			
			String targetPageURL = "/affiliate-overriden-sale-policy";
			long transferPolicyPLID =LayoutLocalServiceUtil.getFriendlyURLLayout(layout.getGroupId(), true, targetPageURL).getPlid();			
			transferPolicyURL = PortletURLFactoryUtil.create(httpRequest ,"stocktransferpolicy_WAR_inventorymanagement5231", transferPolicyPLID ,PortletRequest.RENDER_PHASE);
			transferPolicyURL.setParameter("p_p_state","exclusive");
			transferPolicyURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			transferPolicyURL.setParameter("struts_action","/ase/stocktransferpolicy_view");
			transferPolicyURL.setParameter("ENTITY",StockTransferPolicy.class.getName());
			transferPolicyURL.setParameter("CMD","view");
			transferPolicyURL.setParameter("affiliateIndex", String.valueOf(affiliates.getAffiliateIndex()));
			transferPolicyURL.setParameter("policyIndex", String.valueOf(affiliates.getPolicyIndex()));
			transferPolicyURL.setParameter("airtimeReversalPolicyIndex", String.valueOf(affiliates.getAirtimeReversalPolicyIndex()));
			
			long viewPaymentPLID=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "Payments_WAR_billing5231");
			viewPaymentsURL = PortletURLFactoryUtil.create(httpRequest ,"Payments_WAR_billing5231", viewPaymentPLID ,PortletRequest.RENDER_PHASE);
			viewPaymentsURL.setParameter("p_p_state","exclusive");
			viewPaymentsURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			viewPaymentsURL.setParameter("struts_action","/ase/paymentlogs_action");
			viewPaymentsURL.setParameter("ENTITY",Payments.class.getName());
			viewPaymentsURL.setParameter("CMD","view");
			viewPaymentsURL.setParameter("userId", subscriber.getSubscriberId());
			viewPaymentsURL.setParameter("userIndex", String.valueOf(subscriber.getSubscriberIndex()));
			viewPaymentsURL.setParameter("recId", String.valueOf(subscriber.getSubscriberIndex()));
			viewPaymentsURL.setParameter("from360", "from360");
			viewPaymentsURL.setParameter("refreshTime",String.valueOf(currentTime));
			
			long portletHistoryPLID = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "accounthistory_WAR_administrator5231");
			portletHistoryURL = PortletURLFactoryUtil.create(httpRequest ,"accounthistory_WAR_administrator5231", portletHistoryPLID ,PortletRequest.RENDER_PHASE);
			portletHistoryURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			portletHistoryURL.setParameter("p_p_state","exclusive");
			portletHistoryURL.setParameter("CMD","tabview");
			portletHistoryURL.setParameter("displayActive", String.valueOf(true));
			portletHistoryURL.setParameter("displayDeleted", String.valueOf(false));
			portletHistoryURL.setParameter("userId", subscriber.getSubscriberId());
			portletHistoryURL.setParameter("recId",String.valueOf(subscriber.getSubscriberIndex()));
			portletHistoryURL.setParameter("from360","true");
			portletHistoryURL.setParameter("refreshTime",String.valueOf(currentTime));
			
			affiliateServiceOrderURL = renderResponse.createRenderURL();
			affiliateServiceOrderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			affiliateServiceOrderURL.setParameter("struts_action", strutsPath);
			affiliateServiceOrderURL.setParameter("CMD", "serviceorders");
			affiliateServiceOrderURL.setParameter("recId", String.valueOf(affiliates.getAffiliateName()));

			long portletDocumentPLID = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliatesuserdocuments_WAR_resellermanagement5231");
			affiliatesUserdocumentsURL = PortletURLFactoryUtil.create(httpRequest ,"affiliatesuserdocuments_WAR_resellermanagement5231", portletDocumentPLID ,PortletRequest.RENDER_PHASE);
			affiliatesUserdocumentsURL.setParameter("p_p_state","exclusive");
			affiliatesUserdocumentsURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			affiliatesUserdocumentsURL.setParameter("struts_action", "/ase/affiliatesuserdocuments_action");
			affiliatesUserdocumentsURL.setParameter("CMD", "view");
			affiliatesUserdocumentsURL.setParameter("userId", subscriber.getSubscriberId());
			affiliatesUserdocumentsURL.setParameter("userIndex",String.valueOf(subscriber.getSubscriberIndex()));				
			affiliatesUserdocumentsURL.setParameter("recId",String.valueOf(subscriber.getSubscriberIndex()));
			affiliatesUserdocumentsURL.setParameter("from360","true");
			affiliatesUserdocumentsURL.setParameter("refreshTime",String.valueOf(currentTime));
			
			
			

		}
	%>
<script type="text/javascript">
	jQuery(document).ready(function(){
		jQuery( "#tabs" ).tabs({
			cache: true,
			ajaxOptions: {
				error: function( xhr, status, index, anchor ) {
					$( anchor.hash ).html("Couldn't load this tab. We'll try to fix this as soon as possible. " );
				}
			},
			load: function(event, ui) { 
				$("#tabs").append('<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js" />');
			}
		});
		
	   $("#tab-5").click(function(){
		  setTimeout(function(){
               $("#searchAccountHistory label , #alepo-usershistory-table th").filter(function() {
				return $(this).text().includes("Customer ID");
				}).html("Affiliate ID");   
			}, 500);
		})	
		
	});
</script>
<style type="text/css">		
@import "<%=ctxPath%>/html/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css_wizard/wizard_custom.css?<%=currentTime%>";
</style>
<style>
.swMain ul.anchor li a{
	width: 240px;
}
</style>
<div id="tabs">
	<ul>
	<% if(isShowable("INFORMATION")){%>
		<li><a id='tab-1' href="<%=affiliateAccountURL%>"><liferay-ui:message key="AFFILIATES_INFORMATION"/></a></li>
	<%} %>	
<%if(affiliates.getAffiliateIndex()>0){%>
	<% if(isShowable("CUSTOMFIELDS")){%>
		<li><a id='tab-1' href="<%=affiliateCustomFielsURL%>"><liferay-ui:message key="AFFILIATES_CUSTOM_FIELDS"/></a></li>
	<%} %>
	<% if(isShowable("SYSTEMUSER") && affiliates.getAccountStatus() == 0){%>
		<li><a id='tab-2' href="<%=systemUserURL%>"><liferay-ui:message key="AFFILIATE_SYSTEM_USER"/></a></li>
	<%} %>
	<% if(isShowable("STOCKTRANSFERPOLICY")){%>
		<li><a id='tab-3' href="<%=transferPolicyURL%>"><liferay-ui:message key="STOCK_TRANSFER_POLICY"/></a></li>
	<%} %>
	<% if(isShowable("AIRTIMETRANSFERHISTORY")){%>
		<li><a id='tab-4' href="<%=airtimeTransferHistoryURL%>"><liferay-ui:message key="AIRTIME_TRANSFER_HISTORY"/></a></li>
	<%} %>
	<% if(isShowable("VIEWPAYMENTS")){%>
		<li><a id='tab-5' href="<%=viewPaymentsURL%>"><liferay-ui:message key="CUSTOMER_VIEWPAYMENTS"/></a></li>
	<%} %>
	<% if(isShowable("HISTORY")){%>
		<li><a id='tab-6' href="<%=portletHistoryURL%>"><liferay-ui:message key="HISTORY"/></a></li>
	<%} %>
	<% if(isShowable("SERVICEORDER") && IsServiceOrderShowable){%>
		<li><a id='tab-7' href="<%=affiliateServiceOrderURL%>"><liferay-ui:message key="WORKFLOW_STATUS"/></a></li>
	<%} %>
	<% if(isShowable("AFFILIATEDOCUMENTS")){%>
		<li><a id='tab-8' href="<%=affiliatesUserdocumentsURL%>"><liferay-ui:message key="AFFILIATES_USERDOCUMENTS"/></a></li>
	<%} %>
	  <% if(isShowable("TROUBLETICKETS")){%>
		<li><a id='tab-9' href="<%=troubleTicketURL%>"><liferay-ui:message key="AFFILIATES_TROUBLETICKETS"/></a></li>
	<%} %>	
<%} %>
		
	</ul>	
</div>