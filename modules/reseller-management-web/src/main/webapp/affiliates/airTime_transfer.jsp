<%@page import="com.liferay.portal.kernel.servlet.SessionErrors"%>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.AlepoRollBackException"/>
<jsp:directive.page import= "com.liferay.portlet.PortletURLImpl"/>

<%
	Log logger = LogFactoryUtil.getLog("airTime_transfer");
	
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
	
	Map<String,String>  affiliateMap=new LinkedHashMap<String,String>();
	Affiliates affiliate = null;
	actionURL.setParameter("struts_action", "/ase/affiliates_view");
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
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("struts_action", strutsPath);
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
	affListURL.setParameter("struts_action", "/ase/inventoryrepository_action");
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
	<form id="alepo-hierarchy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" style="max-width: 500px;">
		<table  class="taglib-search-iterator">
			<alepo-core:tr>
				<alepo-core:td width="20%" colspan="1">
					<label><alepo-core:message key="AFFILIATE_NAME"/></label>
				</alepo-core:td>
				<alepo-core:td width="30%" colspan="1">
					<span><%=affiliate.getAffiliateName() %></span>
					<input type="hidden" name="<portlet:namespace/>transferFrom" value="<%=affiliate.getAffiliateName() %>" />
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="tranferInventoryItem">
				<alepo-core:td  colspan="1">
					<label><alepo-core:message key="TRANSFER_TO"></alepo-core:message></label>
				</alepo-core:td>
				<alepo-core:td colspan="1">
					<alepo-core:input name="transferTo" class="required" id="affiliateIndex" style="width:175px;">						
					</alepo-core:input>
					<input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
					onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');">
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="tranferInventoryItem">
				<alepo-core:td  colspan="1">
					<label><alepo-core:message key="SELECT_BANK"></alepo-core:message> <font color="red">*</label>
				</alepo-core:td>
				<alepo-core:td colspan="1">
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
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="tranferInventoryItem">
				<alepo-core:td  colspan="1">
					<label><alepo-core:message key="cr_allowedToTransferAmount"></alepo-core:message> <font color="red">*</label>
				</alepo-core:td>
				<alepo-core:td colspan="1">
					<alepo-core:input name="transactionValue" class="number required" min="0" id="transactionValue" style="width:175px;"/>
				</alepo-core:td>
			</alepo-core:tr>		
			<alepo-core:tr>
				<td>
					<label><liferay-ui:message key="Comments" />	<font color="red">*</font></label>
				</td>
				<td>
					<textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
				</td>
			</alepo-core:tr>
			</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<alepo-core:submit  id="save-button" languageKey="SAVE" dependson="SAVE"/>
			<alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Liferay.Popup.close(this);"  />
		</div>
	</form>
</fieldset>