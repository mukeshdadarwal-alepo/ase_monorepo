<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%
		long currentTime = System.currentTimeMillis();
		long recordId = GetterUtil.getLong(request.getParameter("recId"),0);
		Affiliates affiliates = AffiliatesLocalServiceUtil.createAffiliates(recordId);
		Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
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
		PortletURL affiliateAccountURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
		affiliateAccountURL.setWindowState(LiferayWindowState.POP_UP);
		affiliateAccountURL.setParameter("mvcPath", "/affiliates/affiliates_account.jsp");
		affiliateAccountURL.setParameter("CMD", "account");
		affiliateAccountURL.setParameter("recId", String.valueOf(affiliates.getAffiliateIndex()));
		affiliateAccountURL.setParameter("refreshTime",String.valueOf(currentTime));
		
		if(recordId != 0L){
			affiliates = AffiliatesLocalServiceUtil.getAffiliates(recordId);
			subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(String.valueOf(affiliates.getUserIndex())));
			/**  SYSTEM USER Tab URLS**/
			HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
            
			long portletTroubleTickets = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket");
			troubleTicketURL = PortletURLFactoryUtil.create(httpRequest ,"troubleticket_WAR_troubleticket", portletTroubleTickets ,PortletRequest.RENDER_PHASE);
			troubleTicketURL.setParameter("mvcPath","/troubleticket/view.jsp");
			troubleTicketURL.setParameter("p_p_state","pop_up");
			troubleTicketURL.setParameter("CMD","view");
			troubleTicketURL.setParameter("displayActive", String.valueOf(true));
			troubleTicketURL.setParameter("displayDeleted", String.valueOf(false));
			troubleTicketURL.setParameter("affiliateIndex",String.valueOf(affiliates.getAffiliateIndex()));
			troubleTicketURL.setParameter("affiliateName",affiliates.getAffiliateName());
			troubleTicketURL.setParameter("refreshTime",String.valueOf(currentTime));
			troubleTicketURL.setParameter("fromAffiliate360","true");
			  
			affiliateCustomFielsURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			affiliateCustomFielsURL.setWindowState(LiferayWindowState.POP_UP);
			affiliateCustomFielsURL.setParameter("mvcPath", "/affiliates/affiliates_customfield.jsp");
			affiliateCustomFielsURL.setParameter("CMD", "customfield");
			affiliateCustomFielsURL.setParameter("recId", String.valueOf(affiliates.getAffiliateIndex()));
			
			long airtimeTransferHistoryPLID = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "airtimeTransactions_WAR_resellermanagement");
			airtimeTransferHistoryURL = PortletURLFactoryUtil.create(httpRequest ,"airtimeTransactions_WAR_resellermanagement", airtimeTransferHistoryPLID ,PortletRequest.RENDER_PHASE);
			airtimeTransferHistoryURL.setParameter("p_p_state","pop_up");
			airtimeTransferHistoryURL.setWindowState(LiferayWindowState.POP_UP);
			airtimeTransferHistoryURL.setParameter("mvcPath", "/affiliates/airtimeTransferHistory_view.jsp");
			airtimeTransferHistoryURL.setParameter("CMD", "view");
			airtimeTransferHistoryURL.setParameter("affiliateName", String.valueOf(affiliates.getAffiliateName()));
			airtimeTransferHistoryURL.setParameter("refreshTime",String.valueOf(currentTime));
			airtimeTransferHistoryURL.setParameter("affiliateIndex", String.valueOf(affiliates.getAffiliateIndex()));
      
			long systemUserPLID=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement");
			systemUserURL = PortletURLFactoryUtil.create(request ,"affiliates_WAR_resellermanagement", systemUserPLID ,PortletRequest.RENDER_PHASE);
			systemUserURL.setWindowState(LiferayWindowState.POP_UP);
			systemUserURL.setParameter("mvcPath", "/agentdetails/agentdetails_list.jsp");
			systemUserURL.setParameter("ENTITY",SystemUserExtended.class.getName());
			systemUserURL.setParameter("CMD","u_view");
			systemUserURL.setParameter("displayActive", String.valueOf(true));
			systemUserURL.setParameter("displayDeleted", String.valueOf(false));
			systemUserURL.setParameter("affiliateIndex", String.valueOf(affiliates.getAffiliateIndex()));
			systemUserURL.setParameter("affiliateType", String.valueOf(affiliates.getPartnerType()));
			systemUserURL.setParameter("refreshTime",String.valueOf(currentTime));
			
			String pName = "stocktransferpolicy_WAR_inventorymanagement"; 
    		long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
			transferPolicyURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
			transferPolicyURL.setWindowState(LiferayWindowState.POP_UP);
			transferPolicyURL.setParameter("mvcPath", "/stocktransferpolicy/view.jsp");
			transferPolicyURL.setParameter("ENTITY",StockTransferPolicy.class.getName());
			transferPolicyURL.setParameter("CMD","view");
			transferPolicyURL.setParameter("affiliateIndex", String.valueOf(affiliates.getAffiliateIndex()));
			transferPolicyURL.setParameter("policyIndex", String.valueOf(affiliates.getPolicyIndex()));
			transferPolicyURL.setParameter("airtimeReversalPolicyIndex", String.valueOf(affiliates.getAirtimeReversalPolicyIndex()));
			
			long viewPaymentPLID=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "Payments_WAR_billing");
			viewPaymentsURL = PortletURLFactoryUtil.create(request ,"Payments_WAR_billing", viewPaymentPLID ,PortletRequest.RENDER_PHASE);
			viewPaymentsURL.setWindowState(LiferayWindowState.POP_UP);
			viewPaymentsURL.setParameter("mvcPath", "/paymentlogs/paymentlogs_view.jsp");
			viewPaymentsURL.setParameter("ENTITY",Payments.class.getName());
			viewPaymentsURL.setParameter("CMD","view");
			viewPaymentsURL.setParameter("userId", subscriber.getSubscriberId());
			viewPaymentsURL.setParameter("userIndex", String.valueOf(subscriber.getSubscriberIndex()));
			viewPaymentsURL.setParameter("recId", String.valueOf(subscriber.getSubscriberIndex()));
			viewPaymentsURL.setParameter("from360", "true");
			viewPaymentsURL.setParameter("refreshTime",String.valueOf(currentTime));

			long portletHistoryPLID = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "accounthistory_WAR_administrator");
			portletHistoryURL = PortletURLFactoryUtil.create(request ,"accounthistory_WAR_administrator", portletHistoryPLID ,PortletRequest.RENDER_PHASE);
			portletHistoryURL.setWindowState(LiferayWindowState.POP_UP);
			portletHistoryURL.setParameter("mvcPath", "/account_history/account_history_list.jsp");
			portletHistoryURL.setParameter("CMD","tabview");
			portletHistoryURL.setParameter("displayActive", String.valueOf(true));
			portletHistoryURL.setParameter("displayDeleted", String.valueOf(false));
			portletHistoryURL.setParameter("userId", subscriber.getSubscriberId());
			portletHistoryURL.setParameter("recId",String.valueOf(subscriber.getSubscriberIndex()));
			portletHistoryURL.setParameter("isFromCust360","true");
			portletHistoryURL.setParameter("refreshTime",String.valueOf(currentTime));
			
			affiliateServiceOrderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			affiliateServiceOrderURL.setWindowState(LiferayWindowState.POP_UP);
			affiliateServiceOrderURL.setParameter("mvcPath", "/affiliates/serviceorders.jsp");
			affiliateServiceOrderURL.setParameter("CMD", "serviceorders");
			affiliateServiceOrderURL.setParameter("recId", String.valueOf(affiliates.getAffiliateName()));

			long portletDocumentPLID = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliatesuserdocuments_WAR_resellermanagement");
			affiliatesUserdocumentsURL = PortletURLFactoryUtil.create(request ,"affiliatesuserdocuments_WAR_resellermanagement", portletDocumentPLID ,PortletRequest.RENDER_PHASE);
			affiliatesUserdocumentsURL.setWindowState(LiferayWindowState.POP_UP);
			affiliatesUserdocumentsURL.setParameter("mvcPath", "/affiliates/userdocuments_view.jsp");
			affiliatesUserdocumentsURL.setParameter("CMD", "view");
			affiliatesUserdocumentsURL.setParameter("userId", subscriber.getSubscriberId());
			affiliatesUserdocumentsURL.setParameter("userIndex",String.valueOf(subscriber.getSubscriberIndex()));				
			affiliatesUserdocumentsURL.setParameter("recId",String.valueOf(subscriber.getSubscriberIndex()));
			affiliatesUserdocumentsURL.setParameter("from360","true");
			affiliatesUserdocumentsURL.setParameter("refreshTime",String.valueOf(currentTime));

		}
	%>

<%!
	public boolean isAffiliateDocumentsUploadShowable(String tabName)
	{
		// Check if this is the Affiliate Documents Upload tab
		if(!"AFFILIATEDOCUMENTS".equalsIgnoreCase(tabName)){
			return true; // Allow all other tabs
		}

		// For Affiliate Documents Upload tab, check system configuration
		try{
			String enableAffiliateDocumentsUpload = SystemConfigurationsLocalServiceUtil
				.getSystemConfigurationValue("admin", "PrivacySettings", "EnableAffiliateDocumentsUpload");

			if(enableAffiliateDocumentsUpload == null || enableAffiliateDocumentsUpload.trim().isEmpty()){
				return false; // Hidden by default for privacy
			}

			boolean isEnabled = "true".equalsIgnoreCase(enableAffiliateDocumentsUpload.trim()) || "1".equals(enableAffiliateDocumentsUpload.trim());
			return isEnabled;
		}catch(Exception e){
			// On any error, default to hidden for privacy
			Log logger = LogFactoryUtil.getLog("affiliates_form.jsp");
			logger.error("Error checking Affiliate Documents Upload configuration: " + e.getMessage(), e);
			return false;
		}
	}
%>

<script type="text/javascript">

AUI().use('liferay-loader', function(A) {
    Liferay.Loader.require('frontend-js-tabs-support-web@2.0.0', function(TabsSupport) {
        console.log('TabsSupport module loaded successfully');
        jQuery( "#alepo-tabs" ).tabs({
			active: 0,
			activate: function(event, ui) {
				datepickerDestroyandRecreate();
            }
		});

        
        if (TabsSupport && TabsSupport.default) {
            var tabsSupport = new TabsSupport.default();
            tabsSupport.init('#alepo-tabs');
        }
    }, function(error) {
        console.error('Failed to load the TabsSupport module:', error);
        Liferay.fire('initFailure', {
            error: error,
            module: 'frontend-js-tabs-support-web@2.0.0'
        });
    });
});

jQuery(document).ready(function(){

	   $("#tab-5").click(function(){
		  setTimeout(function(){
            $("#searchAccountHistory label , #alepo-usershistory-table th").filter(function() {
				return $(this).text().includes("Customer ID");
				}).html("Affiliate ID");   
			}, 500);
		})
		// Function to handle accordion toggling
	    function setupAccordions() {
	        $('.alepo-list-search.alepo-card-header').each(function() {
	            var targetId = $(this).attr('data-target');
	            var $target = $(targetId);
	            $(this).off('click');
	            $(this).on('click', function(e) {
	                e.preventDefault();
	                e.stopPropagation();
	                $target.toggleClass('show');
	                var isExpanded = $target.hasClass('show');
	                $(this).attr('aria-expanded', isExpanded);
	                var $icon = $(this).find('.fa-angle-down, .fa-angle-up');
	                if ($icon.length) {
	                    $icon.toggleClass('fa-angle-down fa-angle-up');
	                }
	            });
	            $target.off('hide.bs.collapse show.bs.collapse');
	            $target.on('hide.bs.collapse show.bs.collapse', function(e) {
	                e.preventDefault();
	                e.stopPropagation();
	                return false;
	            });
	        });
	    }
	    setupAccordions();
	    $('#alepo-tabs').on('tabsactivate', function(event, ui) {
	        setTimeout(setupAccordions, 300);
	    });
	    $('a[data-toggle="tab"]').on('shown.bs.tab', function(e) {
	        setTimeout(setupAccordions, 300);
	    });
	    $(document).ajaxComplete(function() {
	        setTimeout(setupAccordions, 300);
	    });		
});
</script>
<style type="text/css">		
@import "<%=ctxPath%>/css_wizard/wizard_custom.css?<%=currentTime%>";

.ui-tabs .ui-tabs-panel {
    padding: 1em 0em !important;
}
</style>

<%if(affiliates.getAffiliateIndex()==0){%>
		<jsp:include page="affiliates_account.jsp"></jsp:include>
<%}else if(affiliates.getAffiliateIndex()>0){%>
<div id="alepo-tabs">
	<ul>


	<% if(isShowable("INFORMATION")){%>
		<li><a id='tab-1' href="<%=affiliateAccountURL%>"><liferay-ui:message key="AFFILIATES_INFORMATION"/></a></li>
	<%} %>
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
	<% if(isShowable("AFFILIATEDOCUMENTS") && isAffiliateDocumentsUploadShowable("AFFILIATEDOCUMENTS")){%>
		<li><a id='tab-8' href="<%=affiliatesUserdocumentsURL%>"><liferay-ui:message key="AFFILIATES_USERDOCUMENTS"/></a></li>
	<%} %>
	  <% if(isShowable("TROUBLETICKETS")){%>
		<li><a id='tab-9' href="<%=troubleTicketURL%>"><liferay-ui:message key="AFFILIATES_TROUBLETICKETS"/></a></li>
	<%} %>	
<%} %>
		
	</ul>	
</div>