
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.pc.model.*"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%@page import="com.alepo.se.crm.reseller.exception.*"%>
<%
	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
	long policyIndex=GetterUtil.getLong((String) request.getParameter("policyIndex"), 0);
	String requestType=GetterUtil.getString((String) request.getParameter("requestType"), "updateDefault");
    String hideInventory = ConfUtil.getInstance().getKeyValue("Misc", "ExcludedInventoryItemsFromSalesPolicy", "admin.conf");
	Affiliates affiliates=AffiliatesLocalServiceUtil.createAffiliates(0L);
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
	StockTransferPolicy stockTransferPolicy=StockTransferPolicyLocalServiceUtil.createStockTransferPolicy(0L);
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

	long affiliate360PLID=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement");
	PortletURL affiliate360URL = PortletURLFactoryUtil.create(request ,"affiliates_WAR_resellermanagement", affiliate360PLID ,PortletRequest.RENDER_PHASE);
	affiliate360URL.setParameter("mvcPath","/affiliates/affiliates_form.jsp");
	affiliate360URL.setParameter("CMD","form");
	affiliate360URL.setParameter("recId",String.valueOf(affiliateIndex));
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
		location.href="<%=affiliate360URL.toString()%>";
	}
</script>	
 

<div class="card">
<form id="stocktransferpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<!-- Required Hidden Fields -->
	<input type="hidden" name="policyIndex" value="${stockTransferPolicy.policyIndex}" />
	<input type="hidden" name="affiliateIndex" value="${stockTransferPolicy.affiliateIndex}" />
	<h4 class="alepo-card-header generic-text-color">
		<alepo-core:message key="Stock_Transfer_Policy" />
	</h4>
	<div class="alepo-card-body">
	<div class="row px-4 taglib-search-iterator">
		<%if(affiliateIndex>0){%>				
		<alepo-core:div dependson="affiliateIndex" class="col-md-6">
			<alepo-core:div class="row pt-4">
				<label><alepo-core:message key="AFFILIATE_NAME"></alepo-core:message></label>
				<span style="margin-left:10%">${affiliates.affiliateName} </span>
			</alepo-core:div>
		</alepo-core:div>
		<%}if(isOverride){%>
		<alepo-core:div dependson="stockTransferPolicyName" class="col-md-6">
			<alepo-core:div class="row">
				<label><alepo-core:message key="POLICYNAME"></alepo-core:message> <font color="red">*</font></label></label>
			</alepo-core:div>
			<alepo-core:div class="row">
					<alepo-core:input class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" value="${stockTransferPolicy.stockTransferPolicyName}"/>
			</alepo-core:div>
		</alepo-core:div>
		<%}else{%>
		<alepo-core:div dependson="stockTransferPolicyName" class="col-md-6">
			<alepo-core:div class="row pt-4">
				<label><alepo-core:message key="POLICYNAME"></alepo-core:message></label>
				<span style="margin-left:10%">${stockTransferPolicy.stockTransferPolicyName} </span>
				<input type="hidden" class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" value="${stockTransferPolicy.stockTransferPolicyName}" />
			</alepo-core:div>
		</alepo-core:div>
		<%}%>
		<alepo-core:div dependson="allowOutsideHierarchy" class="col-md-6">
			  <alepo-core:div class="row pt-4">
			  		<alepo-core:check id="allowOutsideHierarchy" dependson="allowOutsideHierarchy"  name="allowOutsideHierarchy" checked="${stockTransferPolicy.allowOutsideHierarchy}"/>
					<label><alepo-core:message key="STOCKTRANSFERPOLICY_ALLOWOUTSIDEHIERARCHY" dependson="allowOutsideHierarchy"/></label>
			  </alepo-core:div>
		</alepo-core:div>
			  <alepo-core:div class="col-md-6 pb-4">
			  		<alepo-core:div class="row pt-4">
			  			<alepo-core:check id="allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"  name="allowExternalToInternalTransfers" checked="${stockTransferPolicy.allowExternalToInternalTransfers}"/>
						<label><alepo-core:message key="StockTransferPolicy_allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"/></label>
			  		</alepo-core:div>
			  </alepo-core:div>

			  <alepo-core:div class="col-md-6 pb-4">
			  		<alepo-core:div class="row pt-4">
			  			<alepo-core:check id="allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"  name="allowTransfersUpwardsInHierarchy" checked="${stockTransferPolicy.allowTransfersUpwardsInHierarchy}"/>
						<label><alepo-core:message key="StockTransferPolicy_allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"/></label>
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
	
					<br>
					<label style="margin-left: 15px;"><alepo-core:message key="AIRTIME_PRICE_FOR_AFFILIATE" /></label>
					<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable" style="width: 94%;margin-left: 10px;">
		               <thead>
		                   <tr class="portlet-section-header results-header">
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
						<tr>	
							<td align="center" width="10%">
							<input type="hidden" value="0" name="inventoryTypeIndex"/>
								<input type="text" name="0_cost" style="width:80%" class="number" value="<%=inventoryTypeWiseCostMap.containsKey(0l)?inventoryTypeWiseCostMap.get(0l).getCost():0%>" min="0"/>
							</td>
							<td align="center" width="10%">
								<alepo-core:select name="discountType"  id="discountType">
									<option <%if(inventoryTypeWiseCostMap.containsKey(0l) &&  inventoryTypeWiseCostMap.get(0l).getDiscountType()==0){%> selected<%}%>value="0">Flat</option>
									<option <%if(inventoryTypeWiseCostMap.containsKey(0l) &&  inventoryTypeWiseCostMap.get(0l).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="10%">
								<input type="text" name="0_discount" class="number form-control"  min="0" id="discountPolicyIndex" value="<%=inventoryTypeWiseCostMap.containsKey(0l)?inventoryTypeWiseCostMap.get(0l).getDiscount():0%>" />
									
							</td>
							<td align="center" width="25%">
								<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="" >
									<option value="0">--Select--</option>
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

					<br>
					<label style="margin-left: 15px;"><alepo-core:message key="INVENTORY_PRICE_FOR_AFFILIATE" /></label>
					<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable" style="width: 94%;margin-left: 10px;">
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
						List<InventoryType> inventoryTypeList=(List) InventoryTypeLocalServiceUtil.dynamicQuery(InventoryTypeLocalServiceUtil.dynamicQuery());
						for(InventoryType inventoryType:inventoryTypeList){
						    if(null == hideInventory || null != hideInventory && !hideInventory.equalsIgnoreCase(inventoryType.getInventoryTypeName())){
						    %>
						<tr >
							<td align="center" width="15%">
								<label style="text-align: center;" ><%=inventoryType.getInventoryTypeName()%> </label>
								<input type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex"/>
							</td>
							<td align="center" width="10%">
								<label style="text-align: right;"><alepo-core:span currencyFormat="true" ><%=inventoryType.getCost()%></alepo-core:span></label>
							</td>
							<td align="center" width="10%">
								<input type="text" name="<%=inventoryType.getInventoryTypeIndex() %>_cost" style="width:100px" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())?inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getCost():inventoryType.getCost()%>" class="number"  min="0"/>
							</td>
							<td align="center" width="10%">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==0){%> selected<%}%>value="0">Flat</option>
									<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) &&  inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="10%">
								<input type="text" name="<%=inventoryType.getInventoryTypeIndex() %>_discount" class="number form-control"  min="0" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())? inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscount():0%>" />	
							</td>
							<td align="center" width="25%">
								<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="" >
									<option value="0">--Select--</option>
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
					<br> 
			
	</div>
	
				<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		        <%if(isOverride){%>
					<alepo-core:submit id="save-button" languageKey="Override" dependson="update"/>
				<%}else{%>
		         <alepo-core:submit id="save-button" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey="UPDATE" dependson="update"/>
				<%}%>
				<%if(isOverride || "update".equalsIgnoreCase(requestType)){%>
		         <button id="cancel-button" type="button" onClick="return goCancelLink();"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL" />
                 </button>

				<%}else{%>
				 <button id="cancel-button" type="button" onClick="location.href='<%=renderURL2.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL" />
                 </button>
				<%}%>
		     	</alepo-core:div>
			
	
</form>
</div>