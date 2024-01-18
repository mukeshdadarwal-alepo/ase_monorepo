

<%@ include file="../init.jsp"%>
<%
	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
	long policyIndex=GetterUtil.getLong((String) request.getParameter("policyIndex"), 0);
	String requestType=GetterUtil.getString((String) request.getParameter("requestType"), "updateDefault");
    String hideInventory = ConfUtil.getInstance().getKeyValue("Misc", "ExcludedInventoryItemsFromSalesPolicy", "admin.conf");
	Affiliates affiliates=new AffiliatesImpl();
	try
	{
	    affiliates=AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
	}
	catch(NoSuchAffiliatesException e)
	{
		
	}
	boolean isOverride = "Override".equalsIgnoreCase(requestType);
	
	actionURL.setParameter("ENTITY", StockTransferPolicy.class.getName());
	actionURL.setParameter("CMD", "createOrUpdateStockTransferPolicy");
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	//
	StockTransferPolicy stockTransferPolicy=new StockTransferPolicyImpl();
	Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap=new HashMap<Long, StockTransferPolicyDetail>();

	if( policyIndex > 0 )
	{
		stockTransferPolicy=StockTransferPolicyLocalServiceUtil.getStockTransferPolicy(policyIndex);
		inventoryTypeWiseCostMap=StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostByPolicyIndex(policyIndex);
	}
	if(isOverride)
	{
	   	stockTransferPolicy.setPolicyIndex(0l);
		stockTransferPolicy.setAffiliateIndex(affiliateIndex);
	}
	request.setAttribute("stockTransferPolicy",stockTransferPolicy);
	request.setAttribute("affiliates", affiliates);
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
%>
<script type="text/javascript">
	jQuery(document).ready(function(){
		makeAjaxSubmit('stocktransferpolicy-fm', false, true);
	});
	
	function onSuccessExecute(data)
	{
		<% if(isOverride || "update".equalsIgnoreCase(requestType)){%>
				goToAffiliateAccountPageUrl();
		<%}%>
	}
	
	function goCancelLink()
	{
		<% if(isOverride || "update".equalsIgnoreCase(requestType)){%>
				goToAffiliateAccountPageUrl();
		<%}%>
	}
	function goToAffiliateAccountPageUrl()
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231")%>');
		url.setPortletId('affiliates_WAR_resellermanagement5231');
		url.setParameter("mvcPath", "/affiliates/view.jsp");
		url.setParameter("CMD","form");
		url.setParameter("recId",<%=affiliateIndex%>);
		url.setPortletMode("view");
		url.setWindowState("normal");
		window.location = url.toString();
	}
</script>	
 

<div class="card">
<form id="stocktransferpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="policyIndex" value="${stockTransferPolicy.policyIndex}" />
	<input type="hidden" name="affiliateIndex" value="${stockTransferPolicy.affiliateIndex}" />
	<h4 class="alepo-card-header generic-text-color">
		<alepo-core:message key="Stock_Transfer_Policy" />
	</h4>
	<div class="alepo-card-body">
		<div class="taglib-search-iterator row px-4">
			<%if(affiliateIndex>0){%>
				<alepo-core:div dependson="affiliateIndex" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="AFFILIATE_NAME"></alepo-core:message></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<span>${affiliates.affiliateName} </span>
					</alepo-core:div>
				</alepo-core:div>
				<%}if(isOverride){%>
				<alepo-core:div dependson="stockTransferPolicyName" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="PolicyName"></alepo-core:message> <font color="red">*</font></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" value="${stockTransferPolicy.stockTransferPolicyName}" />
					</alepo-core:div>
				</alepo-core:div>
				<%}else{%>
					<alepo-core:div dependson="stockTransferPolicyName" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="PolicyName"></alepo-core:message> </label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<span>${stockTransferPolicy.stockTransferPolicyName} </span>
						<input type="hidden" class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" value="${stockTransferPolicy.stockTransferPolicyName}" />
					</alepo-core:div>
				</alepo-core:div>
				<%}%>
				<alepo-core:div dependson="allowOutsideHierarchy" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<alepo-core:span class="allowOutsideHierarchy">
							<label><alepo-core:message key="StockTransferPolicy_allowOutsideHierarchy" dependson="allowOutsideHierarchy"/></label>&nbsp;&nbsp;
						</alepo-core:span>
					</alepo-core:div>
					<alepo-core:div style="display: inline-block; margin-right: 4em;" class="row">
						<alepo-core:check  id="allowOutsideHierarchy" dependson="allowOutsideHierarchy" checked="${stockTransferPolicy.allowOutsideHierarchy}" name="allowOutsideHierarchy" />
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<alepo-core:span class="allowExternalToInternalTransfers">
							<label style="white-space: nowrap;"><alepo-core:message key="StockTransferPolicy_allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"/></label>&nbsp;&nbsp;
						</alepo-core:span>
					</alepo-core:div>
					<alepo-core:div style="display: inline-block; margin-right: 4em;" class="row">
						<alepo-core:check  id="allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers" checked="${stockTransferPolicy.allowExternalToInternalTransfers}" name="allowExternalToInternalTransfers" />
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<alepo-core:span class="allowTransfersUpwardsInHierarchy">
							<label><alepo-core:message key="StockTransferPolicy_allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"/></label>&nbsp;&nbsp;
						</alepo-core:span>
					</alepo-core:div>
					<alepo-core:div style="display: inline-block; margin-right: 4em;" class="row">
						<alepo-core:check  id="allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy" checked="${stockTransferPolicy.allowTransfersUpwardsInHierarchy}" name="allowTransfersUpwardsInHierarchy" />
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><liferay-ui:message key="POLICY_DESCRIPTION" /> <font color="red">*</font></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<textarea id="description" name="description" maxchars="750" cols="100" rows="5" class="required">${stockTransferPolicy.description}</textarea>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><liferay-ui:message key="POLICY_TAGS" /> <font color="red"></font></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<textarea id="tags" name="tags" maxchars="750" cols="100" rows="5" class=" ">${stockTransferPolicy.tags}</textarea>
					</alepo-core:div>
				</alepo-core:div>
		</div>
		<div class="taglib-search-iterator row px-4">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div style="border-left: 1px solid;border-color: lightgrey;" class="row">
				<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="AIRTIME_PRICE_FOR_AFFILIATE" /></label></a>
				<div border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable row px-4" style="margin-left: 20px;">
	               <thead>
	                   <div class="portlet-section-header results-header col-md-6 pb-2">
	                       <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="COST_FOR_AFFILIATE" /></label>
	                       </div>
						   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="DISCOUNT_TYPE" /></label>
	                       </div>
						   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="DISCOUNT" /></label>
	                       </div>
						   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="TAX_TYPE" /></label>
	                       </div>
	                   </div>
	               </thead>
					<div class="col-md-6 pb-2">
						<div align="center" class="row">
							<input type="hidden" value="0" name="inventoryTypeIndex"/>
							<input type="text" class="number" name="0_cost" value="<%=inventoryTypeWiseCostMap.containsKey(0l)?inventoryTypeWiseCostMap.get(0l).getCost():0%>" min="0"/>
						</div>
						<div align="center" class="row">
							<alepo-core:select name="discountType"  id="discountType">
								<option <%if(inventoryTypeWiseCostMap.containsKey(0l) &&  inventoryTypeWiseCostMap.get(0l).getDiscountType()==0){%> selected<%}%>value="0">Flat</option>
								<option <%if(inventoryTypeWiseCostMap.containsKey(0l) &&  inventoryTypeWiseCostMap.get(0l).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
							</alepo-core:select>
						</div>
						<div align="center" class="row">
							<input name="0_discount" class="number"  min="0" id="discountPolicyIndex" value="<%=inventoryTypeWiseCostMap.containsKey(0l)?inventoryTypeWiseCostMap.get(0l).getDiscount():0%>" />	
						</div>
						<div align="center" class="row">
							<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="" >
								<option value="0">--select--</option>
								<%for (TaxTypes taxType:taxTypesList)
								{
								  if(inventoryTypeWiseCostMap.containsKey(0l) && inventoryTypeWiseCostMap.get(0l).getTaxTypeIndex()==taxType.getTaxTypeIndex()){
								%>
								<option selected value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
								<%}else{%>
									<option value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
								<%}}%>
							</alepo-core:select>
						</div>
					</div>
				</div> 
			</alepo-core:div>
		</alepo-core:div>
	</div>
	<hr/>
	<div class="taglib-search-iterator row px-4">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div style="border-left: 1px solid;border-color: lightgrey;" class="row">
				<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="INVENTORY_PRICE_FOR_AFFILIATE" /></label></a>
				<div border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable row px-4" style="margin-left: 20px;">
	               <thead>
	                   <div class="portlet-section-header results-header col-md-6 pb-2">
	                   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" /></label>
	                       </div>
	                       <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="INVENTORY_COST" /></label>
	                       </div>
	                       <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="COST_FOR_AFFILIATE" /></label>
	                       </div>
						   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="DISCOUNT_TYPE" /></label>
	                       </div>
						   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="DISCOUNT" /></label>
	                       </div>
						   <div align="center" class="row">
	                           <label style="display: inline;"><alepo-core:message key="TAX_TYPE" /></label>
	                       </div>
	                   </div>
	               </thead>
				<%
					List<InventoryType> inventoryTypeList=InventoryTypeServiceUtil.getAllInventoryType();
					for(InventoryType inventoryType:inventoryTypeList){
					    if(null == hideInventory || null != hideInventory && !hideInventory.equalsIgnoreCase(inventoryType.getInventoryTypeName())){
	                          %>
					<div class="col-md-6 pb-2">
						<div align="center" class="row">
							<label style="text-align: left;padding-left: 10px;" ><%=inventoryType.getInventoryTypeName()%> </label>
							<input type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex"/>
						</div>
						<div align="center" class="row">
							<label class="leftalign" ><alepo-core:span currencyFormat="true" ><%=inventoryType.getCost()%></alepo-core:span></label>
						</div>
						<div align="center" class="row">
							<input type="text" class="number" name="<%=inventoryType.getInventoryTypeIndex() %>_cost" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())?inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getCost():inventoryType.getCost()%>" class="number"  min="0"/>
						</div>
						<div align="center" class="row">
							<alepo-core:select name="discountType"  id="discountType" class="" >
								<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==0){%> selected<%}%>value="0">Flat</option>
								<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) &&  inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
							</alepo-core:select>
						</div>
						<div align="center" class="row">
							<input name="<%=inventoryType.getInventoryTypeIndex() %>_discount" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())? inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscount():0%>" class="number"  min="0"/>
								
						</div>
						<div align="center" class="row">
							<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="" >
								<option value="0">--select--</option>
								<%for (TaxTypes taxType:taxTypesList)
								{
								  if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getTaxTypeIndex()==taxType.getTaxTypeIndex()){
								%>
								<option selected value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
								<%}else{%>
									<option value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
								<%}}%>
							</alepo-core:select>
						</div>
					</div>
				<%}}%>
				</div> 
			</alepo-core:div>
		</alepo-core:div>
	</div>
	<hr/>
	<div class="taglib-search-iterator row px-4">
		<div class="col-md-6 pb-2">
			<div colspan="2" class="row">
				<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
				<%if(isOverride){%>
					<alepo-core:submit id="save-button" languageKey="Override" dependson="update"/>
				<%}else{%>
		         <alepo-core:submit id="save-button" languageKey="UPDATE" dependson="update"/>
				<%}%>
				<%if(isOverride || "update".equalsIgnoreCase(requestType)){%>
		         <input id="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="return goCancelLink();">
				<%}else{%>
				 <input id="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="location.href='<%=renderURL2.toString()%>'">
				<%}%>
				</alepo-core:div>
			</div>
		</div>
	</div>
	</div>
</form>
</div>