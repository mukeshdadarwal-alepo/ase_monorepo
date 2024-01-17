
<%@ include file="../init.jsp"%>










<%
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
	 
	String pName = "inventoryrepository_WAR_inventorymanagement5231";
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "inventoryrepository_WAR_inventorymanagement5231");
	PortletURL affListURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/ase/inventoryrepository_action");//TODO :Check and add for mvcPath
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
			$('[name=parentAffiliateName]').val('0');
		makeAjaxSubmit('alepo-hierarchy-fm', false, true);
    });
	function onSuccessExecute(data){
		$("#update-button").css("display","none");
	}
	
</script>
<fieldset>
	 

<div class="card">
    <form id="alepo-hierarchy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
        <div class="alepo-card-body">
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" width="20%" colspan="1">
                        <label><alepo-core:message key="AFFILIATE_NAME"/></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" width="30%" colspan="1">
                        <span><%=affiliate.getAffiliateName() %></span>
                        <input type="hidden" name="<portlet:namespace/>transferFrom" value="<%=affiliate.getAffiliateName() %>" />
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="tranferInventoryItem">
                    <alepo-core:div class="row" colspan="1">
                        <label><alepo-core:message key="TRANSFER_TO"></alepo-core:message></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" colspan="1">
                        <alepo-core:input name="transferTo" class="required" id="affiliateIndex" style="width:175px;">						
                        </alepo-core:input>
                        <input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
                        onclick="javascript:modalPopup('<liferay-ui:message key="SELECT_AFFILIATE"/>', '<%=affListURL%>');">
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="tranferInventoryItem">
                    <alepo-core:div class="row" colspan="1">
                        <label><alepo-core:message key="SELECT_BANK"></alepo-core:message> <font color="red">*</label>
                    </alepo-core:div>
                    <alepo-core:div class="row" colspan="1">
                        <alepo-core:select name="sourceBankName" class="required"  id="sourceBankName" style="width:175px;">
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
                    <alepo-core:div class="row" colspan="1">
                        <label><alepo-core:message key="cr_allowedToTransferAmount"></alepo-core:message> <font color="red">*</label>
                    </alepo-core:div>
                    <alepo-core:div class="row" colspan="1">
                        <alepo-core:input name="transactionValue" class="number required" min="0" id="transactionValue" style="width:175px;"/>
                    </alepo-core:div>
                </alepo-core:div>		
                <alepo-core:div class="col-md-6 pb-2">
                    <div class="row">
                        <label><liferay-ui:message key="Comments" />	<font color="red">*</font></label>
                    </div>
                    <div class="row">
                        <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
                    </div>
                </alepo-core:div>
            </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit  id="save-button" languageKey="SAVE" dependson="SAVE"/>
            <alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
        </div>
    </form>
</div>
</fieldset>