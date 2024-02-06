<%@ include file="../init.jsp"%>

<%
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	Log logger = LogFactoryUtil.getLog("airTime_transfer");
	
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
	
	Map<String,String>  affiliateMap=new LinkedHashMap<String,String>();
	Affiliates affiliate = null;
	actionURL.setParameter("ENTITY", Affiliates.class.getName());
	if (isAssociateAffiliateWithPlan)
	{
		actionURL.setParameter("CMD", "TransferAirtime");	
	}
	else
	{
		actionURL.setParameter("CMD", "TransferAffiliateAllowances");	
	}
	long affiliateIndex = GetterUtil.getLong(request.getParameter("affiliateIndex"),0);
	long affIndex =0L;	
	boolean allowExternalToInternalTransfers = true;
	boolean allowTransfersUpwardsInHierarchy = true;
	boolean allowoutsideHierarchy=true;
	try
	{
		affIndex =affiliateIndex;		 
		allowExternalToInternalTransfers = StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers(affiliateIndex);
		allowTransfersUpwardsInHierarchy = StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy(affiliateIndex);
		affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
		if(!StockTransferPolicyLocalServiceUtil.isAllowedOutsideHierarchcy(affiliateIndex))
		{
			allowoutsideHierarchy = false;
		}				
    }
	catch(Exception e)
	{
        logger.error("AlepoRollBackException "+e.getClass().getName());
        SessionErrors.add(request, e.getClass().getName());
    }
	
	request.setAttribute("affiliateMap",affiliateMap);
	String strutsPath = "/ase/affiliates_view";
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("mvcPath", "/affiliates/affiliates_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("recId", String.valueOf(affiliateIndex));
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(affiliate.getAffiliateName());
	
	List<BankInstances> walletBanks = null;
	List<AffiliateAllowances> affiliateBanks = null;
	
	if (isAssociateAffiliateWithPlan)
	{
		walletBanks = subscriber.fetchAllWalletBanks();
		request.setAttribute("walletBanks",walletBanks);
	}
	else
	{
		affiliateBanks = affiliate.fetchAllWalletBanks();
		request.setAttribute("affiliateBanks",affiliateBanks);
	}
	
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "Message.properties");
	String currencySymbol = constantsMap.get("currencySymbol");
	 
	String pName = "inventoryrepository_WAR_inventorymanagementweb";
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "inventoryrepository_WAR_inventorymanagementweb");
	PortletURL affListURL = PortletURLFactoryUtil.create(httpRequest ,pName, plidVal ,PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/inventoryrepository/transferTo_popup.jsp");
	affListURL.setParameter("CMD", "transferToList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#alepo-hierarchy-fm #affiliateIndex");
	affListURL.setParameter("affIndex", affIndex+"");
	affListURL.setParameter("allowoutsideHierarchy", allowoutsideHierarchy+"");
	affListURL.setParameter("allowExternalToInternalTransfers", allowExternalToInternalTransfers+"");
	affListURL.setParameter("allowTransfersUpwardsInHierarchy", allowTransfersUpwardsInHierarchy+"");	
%>
<script type="text/javascript">	
	jQuery(document).ready(function() 
	{
		$('.selectParent').hide();
			$('[name=_<%= pName %>_parentAffiliateName]').val('0');
		makeAjaxSubmit('alepo-hierarchy-fm', false, true);
    });
	function onSuccessExecute(data){
		$("#update-button").css("display","none");
	}
	
</script>

<div class="container-fluid">
    <form id="alepo-hierarchy-fm" name="_<%= pName %>_fm" action="<%=actionURL%>" method="POST" >
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label><alepo-core:message key="AFFILIATE_NAME"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <span><%=affiliate.getAffiliateName() %></span>
                        <input type="hidden" name="_<%= pName %>_transferFrom" value="<%=affiliate.getAffiliateName() %>" />
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="tranferInventoryItem">
                    <alepo-core:div class="row" >
                        <label><alepo-core:message key="TRANSFER_TO"></alepo-core:message></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" >
                        <alepo-core:input name="_<%= pName %>_transferTo" class="width80 mr-3 required" id="affiliateIndex">						
                        </alepo-core:input>
                        <button id="affiliate-assign-search" class="btn btn-outline-primary" value="&nbsp;"
                    	onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_AFFILIATE"/>','<%=affListURL%>',700,800);">
						<i class="fa-solid fa-magnifying-glass"></i>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="tranferInventoryItem">
                    <alepo-core:div class="row" >
                        <label><alepo-core:message key="SELECT_BANK"></alepo-core:message> <font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" >
                        <alepo-core:select name="_<%= pName %>_sourceBankName" class="required"  id="sourceBankName" >
                            <option value="">--None--</option>
                            <% if (isAssociateAffiliateWithPlan)
                            {%>
                                <%for(BankInstances affiliateBank : walletBanks)
                                {%>
                                    <option value="<%=affiliateBank.getBankName()%>"><%=affiliateBank.getBankName()%></option>	
                                <%}
                            } 
                            else 
                            {
                                for(AffiliateAllowances affiliateAllowance : affiliateBanks)
                                {%>
                                    <option value="<%=affiliateAllowance.getBankName()%>"><%=affiliateAllowance.getBankName()%></option>	
                                <%}
                            }%>
                        </alepo-core:select>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="tranferInventoryItem">
                    <alepo-core:div class="row" >
                        <label><alepo-core:message key="cr_allowedToTransferAmount"></alepo-core:message> <font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" >
                        <alepo-core:input name="_<%= pName %>_transactionValue" class="number required" min="0" id="transactionValue" />
                    </alepo-core:div>
                </alepo-core:div>		
                <alepo-core:div class="col-md-6 pb-2">
                    <div class="row">
                        <label><liferay-ui:message key="Comments" />	<font color="red">*</font></label>
                    </div>
                    <div class="row">
                        <textarea name="_<%= pName %>_operationComment" class="required" maxlength="750"></textarea>
                    </div>
                </alepo-core:div>
            </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit  id="save-button" languageKey="SAVE" dependson="SAVE"/>
            <alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
        </div>
    </form>
</div>
