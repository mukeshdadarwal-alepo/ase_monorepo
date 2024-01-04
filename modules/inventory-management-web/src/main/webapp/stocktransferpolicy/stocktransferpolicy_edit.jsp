<%@page import="com.alepo.product.ase.NoSuchAffiliatesException"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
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
	actionURL.setParameter("struts_action", "/ase/stocktransferpolicy_view");
	actionURL.setParameter("ENTITY", StockTransferPolicy.class.getName());
	actionURL.setParameter("CMD", "createOrUpdateStockTransferPolicy");
	PortletURL renderURL2 = renderResponse.createRenderURL();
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
		url.setParameter("struts_action","/ase/affiliates_view");
		url.setParameter("CMD","form");
		url.setParameter("recId",<%=affiliateIndex%>);
		url.setPortletMode("view");
		url.setWindowState("normal");
		window.location = url.toString();
	}
</script>	
<form id="stocktransferpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<!-- Required Hidden Fields -->
	<input type="hidden" name="policyIndex" value="${stockTransferPolicy.policyIndex}" />
	<input type="hidden" name="affiliateIndex" value="${stockTransferPolicy.affiliateIndex}" />
		<fieldset>
		<legend>
			<alepo-core:message key="Stock_Transfer_Policy" />
		</legend>
		<table class="taglib-search-iterator" style="width:25%">
					<%if(affiliateIndex>0){%>
						<alepo-core:tr dependson="affiliateIndex">
							<alepo-core:td>
								<label><alepo-core:message key="AFFILIATE_NAME"></alepo-core:message></label>
							</alepo-core:td>
							<alepo-core:td>
								<span>${affiliates.affiliateName} </span>
							</alepo-core:td>
						</alepo-core:tr>
						<%}if(isOverride){%>
						<alepo-core:tr dependson="stockTransferPolicyName">
							<alepo-core:td>
								<label><alepo-core:message key="PolicyName"></alepo-core:message> <font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" value="${stockTransferPolicy.stockTransferPolicyName}" />
							</alepo-core:td>
						</alepo-core:tr>
						<%}else{%>
							<alepo-core:tr dependson="stockTransferPolicyName">
							<alepo-core:td>
								<label><alepo-core:message key="PolicyName"></alepo-core:message> </label>
							</alepo-core:td>
							<alepo-core:td>
								<span>${stockTransferPolicy.stockTransferPolicyName} </span>
								<input type="hidden" class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" value="${stockTransferPolicy.stockTransferPolicyName}" />
							</alepo-core:td>
						</alepo-core:tr>
						<%}%>
						<alepo-core:tr dependson="allowOutsideHierarchy" >
							<alepo-core:td>
								<alepo-core:span class="allowOutsideHierarchy">
									<label><alepo-core:message key="StockTransferPolicy_allowOutsideHierarchy" dependson="allowOutsideHierarchy"/></label>&nbsp;&nbsp;
								</alepo-core:span>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 4em;">
								<alepo-core:check  id="allowOutsideHierarchy" dependson="allowOutsideHierarchy" checked="${stockTransferPolicy.allowOutsideHierarchy}" name="allowOutsideHierarchy" />
						  </alepo-core:td>
						  </alepo-core:tr>
						  <alepo-core:tr>
						  <alepo-core:td>
								<alepo-core:span class="allowExternalToInternalTransfers">
									<label style="white-space: nowrap;"><alepo-core:message key="StockTransferPolicy_allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"/></label>&nbsp;&nbsp;
								</alepo-core:span>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 4em;">
								<alepo-core:check  id="allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers" checked="${stockTransferPolicy.allowExternalToInternalTransfers}" name="allowExternalToInternalTransfers" />
						  </alepo-core:td>
						  </alepo-core:tr>
						  <alepo-core:tr>
						  <alepo-core:td>
								<alepo-core:span class="allowTransfersUpwardsInHierarchy">
									<label><alepo-core:message key="StockTransferPolicy_allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"/></label>&nbsp;&nbsp;
								</alepo-core:span>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 4em;">
								<alepo-core:check  id="allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy" checked="${stockTransferPolicy.allowTransfersUpwardsInHierarchy}" name="allowTransfersUpwardsInHierarchy" />
						  </alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label><liferay-ui:message key="POLICY_DESCRIPTION" /> <font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<textarea id="description" name="description" maxchars="750" cols="100" rows="5" class="required">${stockTransferPolicy.description}</textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label><liferay-ui:message key="POLICY_TAGS" /> <font color="red"></font></label>
							</alepo-core:td>
							<alepo-core:td>
								<textarea id="tags" name="tags" maxchars="750" cols="100" rows="5" class=" ">${stockTransferPolicy.tags}</textarea>
							</alepo-core:td>
						</alepo-core:tr>
		</table>
		<table class="taglib-search-iterator" width="100%">
		<alepo-core:tr>
			<alepo-core:td style="width:50%;border-left: 1px solid;border-color: lightgrey;">
					<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="AIRTIME_PRICE_FOR_AFFILIATE" /></label></a>
					<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable" style="width: 74%;margin-left: 20px;">
		               <thead>
		                   <tr class="portlet-section-header results-header">
		                       <th align="center" style="text-align: center;" width="25%">
		                           <label style="display: inline;"><alepo-core:message key="COST_FOR_AFFILIATE" /></label>
		                       </th>
							   <th align="center" style="text-align: center;" width="25%">
		                           <label style="display: inline;"><alepo-core:message key="DISCOUNT_TYPE" /></label>
		                       </th>
							   <th align="center" style="text-align: center;" width="25%">
		                           <label style="display: inline;"><alepo-core:message key="DISCOUNT" /></label>
		                       </th>
							   <th align="center" style="text-align: center;" width="25%">
		                           <label style="display: inline;"><alepo-core:message key="TAX_TYPE" /></label>
		                       </th>
		                   </tr>
		               </thead>
						<tr>
							<td align="center" width="25%">
								<input type="hidden" value="0" name="inventoryTypeIndex"/>
								<input type="text" class="number" name="0_cost" style="width:100px" value="<%=inventoryTypeWiseCostMap.containsKey(0l)?inventoryTypeWiseCostMap.get(0l).getCost():0%>" min="0"/>
							</td>
							<td align="center" width="20%">
								<alepo-core:select name="discountType"  id="discountType">
									<option <%if(inventoryTypeWiseCostMap.containsKey(0l) &&  inventoryTypeWiseCostMap.get(0l).getDiscountType()==0){%> selected<%}%>value="0">Flat</option>
									<option <%if(inventoryTypeWiseCostMap.containsKey(0l) &&  inventoryTypeWiseCostMap.get(0l).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="25%">
								<input name="0_discount" class="number"  min="0" id="discountPolicyIndex" value="<%=inventoryTypeWiseCostMap.containsKey(0l)?inventoryTypeWiseCostMap.get(0l).getDiscount():0%>" />	
							</td>
							<td align="center" width="25%">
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
							</td>
						</tr>
					</table> 
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<hr/>
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:tr>
			<alepo-core:td style="width:50%;border-left: 1px solid;border-color: lightgrey;">
					<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="INVENTORY_PRICE_FOR_AFFILIATE" /></label></a>
					<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable" style="width: 74%;margin-left: 20px;">
		               <thead>
		                   <tr class="portlet-section-header results-header">
		                   <th align="center" style="text-align: center;" width="10%">
		                           <label style="display: inline;"><alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" /></label>
		                       </th>
		                       <th align="center" style="text-align: center;" width="10%">
		                           <label style="display: inline;"><alepo-core:message key="INVENTORY_COST" /></label>
		                       </th>
		                       <th align="center" style="text-align: center;" width="10%">
		                           <label style="display: inline;"><alepo-core:message key="COST_FOR_AFFILIATE" /></label>
		                       </th>
							   <th align="center" style="text-align: center;" width="10%">
		                           <label style="display: inline;"><alepo-core:message key="DISCOUNT_TYPE" /></label>
		                       </th>
							   <th align="center" style="text-align: center;" width="10%">
		                           <label style="display: inline;"><alepo-core:message key="DISCOUNT" /></label>
		                       </th>
							   <th align="center" style="text-align: center;" width="15%">
		                           <label style="display: inline;"><alepo-core:message key="TAX_TYPE" /></label>
		                       </th>
		                   </tr>
		               </thead>
					<%
						List<InventoryType> inventoryTypeList=InventoryTypeServiceUtil.getAllInventoryType();
						for(InventoryType inventoryType:inventoryTypeList){
						    if(null == hideInventory || null != hideInventory && !hideInventory.equalsIgnoreCase(inventoryType.getInventoryTypeName())){
	                              %>
						<tr>
							<td align="center" width="35%">
								<label style="text-align: left;padding-left: 10px;" ><%=inventoryType.getInventoryTypeName()%> </label>
								<input type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex"/>
							</td>
							<td align="center" width="35%">
								<label class="leftalign" ><alepo-core:span currencyFormat="true" ><%=inventoryType.getCost()%></alepo-core:span></label>
							</td>
							<td align="center" width="35%">
								<input type="text" class="number" name="<%=inventoryType.getInventoryTypeIndex() %>_cost" style="width:100px" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())?inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getCost():inventoryType.getCost()%>" class="number"  min="0"/>
							</td>
							<td align="center" width="10%">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==0){%> selected<%}%>value="0">Flat</option>
									<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) &&  inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="10%">
								<input name="<%=inventoryType.getInventoryTypeIndex() %>_discount" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())? inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscount():0%>" class="number"  min="0"/>
									
							</td>
							<td align="center" width="35%">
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
							</td>
						</tr>
					<%}}%>
					</table> 
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<hr/>
	<table class="taglib-search-iterator" style="width: 50%">
		
		<tr>
			<td width="35%" colspan="2">
				<alepo-core:div class="actions">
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
			</td>
		</tr>
	</table>
	</fieldset>
</form>