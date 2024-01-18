

<%@ include file="../init.jsp"%>
<%
	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
    String hideInventory = ConfUtil.getInstance().getKeyValue("Misc", "ExcludedInventoryItemsFromSalesPolicy", "admin.conf");
	Affiliates affiliates=new AffiliatesImpl();
	try{
	    affiliates=AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
	}catch(NoSuchAffiliatesException e){}
	
	actionURL.setParameter("ENTITY", StockTransferPolicy.class.getName());
	actionURL.setParameter("CMD", "createOrUpdateStockTransferPolicy");
	
	
	StockTransferPolicy stockTransferPolicy=new StockTransferPolicyImpl();
	
	request.setAttribute("stockTransferPolicy",stockTransferPolicy);
	request.setAttribute("affiliates", affiliates);
	List<DiscountPolicies> discountPolicyList = DiscountPoliciesLocalServiceUtil.getDiscountPolicieses(0,DiscountPoliciesLocalServiceUtil.getDiscountPoliciesesCount());
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
%>
<script type="text/javascript">
	jQuery(document).ready(function(){
		makeAjaxSubmit('stocktransferpolicy-fm', false, true);
		
		<%if(affiliateIndex<=0){%>
		//goToAffiliatePageUrl();
		<%}%>
	});
	
	function onSuccessExecute(data){
		$("#save-button").css("display","none")
	}
	
	function goToAffiliatePageUrl()
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231")%>');
		url.setPortletId('affiliates_WAR_resellermanagement5231');
		url.setParameter("mvcPath", "/affiliates/view.jsp");
		url.setParameter("CMD","view");
		url.setPortletMode("view");
		url.setWindowState("normal");
		window.location = url.toString();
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
	
		function cancelPage(){
		$("#search-list-panel").show();
		$("#view-content-panel").html("");
		$("#view-content-panel").hide();
			oTableStockTransferPolicy.draw(true);
		}
</script>	
 

<div class="card">
<form id="stocktransferpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<!-- Required Hidden Fields -->
	<input type="hidden" name="policyIndex" value="${stockTransferPolicy.policyIndex}" />
	<input type="hidden" name="affiliateIndex" value="${affiliates.affiliateIndex}" />
	<h4 class="alepo-card-header generic-text-color">
		<alepo-core:message key="Stock_Transfer_Policy" />
	</h4>
	<div class="alepo-card-body">
	<div class="row px-4 taglib-search-iterator">
		<alepo-core:div dependson="stockTransferPolicyName" class="col-md-6 pb-2">
			<alepo-core:div class="row">
				<label><alepo-core:message key="PolicyName"></alepo-core:message> <font color="red">*</font></label></label>
			</alepo-core:div>
			<alepo-core:div class="row">
					<alepo-core:input class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" />
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div dependson="allowOutsideHierarchy" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<alepo-core:span class="allowOutsideHierarchy">
						<label><alepo-core:message key="StockTransferPolicy_allowOutsideHierarchy" dependson="allowOutsideHierarchy"/></label>&nbsp;&nbsp;
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:check checked="" id="allowOutsideHierarchy" dependson="allowOutsideHierarchy"  name="allowOutsideHierarchy" />
			  </alepo-core:div>
			  </alepo-core:div>
			  <alepo-core:div class="col-md-6 pb-2">
			  <alepo-core:div class="row">
					<alepo-core:span class="allowExternalToInternalTransfers">
						<label><alepo-core:message key="StockTransferPolicy_allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"/></label>&nbsp;&nbsp;
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:check checked="" id="allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"  name="allowExternalToInternalTransfers" />
			  </alepo-core:div>
			  </alepo-core:div>
			  <alepo-core:div class="col-md-6 pb-2">
			  <alepo-core:div class="row">
					<alepo-core:span class="allowTransfersUpwardsInHierarchy">
						<label><alepo-core:message key="StockTransferPolicy_allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"/></label>&nbsp;&nbsp;
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:check checked="" id="allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"  name="allowTransfersUpwardsInHierarchy" />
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
	<div class="row px-4 taglib-search-iterator">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row">
					<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="AIRTIME_PRICE_FOR_AFFILIATE" /></label></a>
					<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable">
		               <thead>
		                   <tr class="portlet-section-header results-header">
		                       <th align="center">
		                           <label><alepo-core:message key="COST_FOR_AFFILIATE" /></label>
		                       </th>
							   <th align="center">
		                           <label><alepo-core:message key="DISCOUNT_TYPE" /></label>
		                       </th>
							   <th align="center">
		                           <label><alepo-core:message key="DISCOUNT" /></label>
		                       </th>
							   <th align="center">
		                           <label><alepo-core:message key="TAX_TYPE" /></label>
		                       </th>
		                   </tr>
		               </thead>
						<tr>	
							<td align="center">
							<input type="hidden" value="0" name="inventoryTypeIndex"/>
								<input type="text" class="digit" name="0_cost" class="number"  min="0"/>
							</td>
							<td align="center">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option value="0">Flat</option>
									<option value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center">
								<input name="0_discount" class="number"  min="0" id="discountPolicyIndex" value="0" />
									
							</td>
							<td align="center">
								<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="" >
									<option value="0">--Select--</option>
									<%	for (TaxTypes taxType:taxTypesList)
									{
									%>
										<option value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
									<%}%>
								</alepo-core:select>
							</td>
						</tr>
					</table> 
			</alepo-core:div>
		</alepo-core:div>
	</div>
	<hr/>
	<div class="row px-4 taglib-search-iterator">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row">
					<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="INVENTORY_PRICE_FOR_AFFILIATE" /></label></a>
					<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator stocktransferpolicyTable">
		               <thead>
		                   <tr class="portlet-section-header results-header">
		                   	<th align="center">
		                           <label><alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" /></label>
		                       </th>
		                       <th align="center">
		                           <label><alepo-core:message key="INVENTORY_COST" /></label>
		                       </th>
		                       <th align="center">
		                           <label><alepo-core:message key="COST_FOR_AFFILIATE" /></label>
		                       </th>
							   <th align="center">
		                           <label><alepo-core:message key="DISCOUNT_TYPE" /></label>
		                       </th>
							   <th align="center">
		                           <label><alepo-core:message key="DISCOUNT" /></label>
		                       </th>
							   <th align="center">
		                           <label><alepo-core:message key="TAX_TYPE" /></label>
		                       </th>
		                   </tr>
		               </thead>
					<%
						List<InventoryType> inventoryTypeList=InventoryTypeServiceUtil.getAllInventoryType();
						for(InventoryType inventoryType:inventoryTypeList){
						    if(null == hideInventory || null != hideInventory && !hideInventory.equalsIgnoreCase(inventoryType.getInventoryTypeName())){
						    %>
						<tr >
							<td align="center">
								<label><%=inventoryType.getInventoryTypeName()%> </label>
								<input type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex"/>
							</td>
							<td align="center">
								<label class="leftalign"><alepo-core:span currencyFormat="true" ><%=inventoryType.getCost()%></alepo-core:span></label>
							</td>
							<td align="center">
								<input type="text" class="digit" name="<%=inventoryType.getInventoryTypeIndex() %>_cost" value="<%=inventoryType.getCost()%>" class="number"  min="0"/>
							</td>
							<td align="center">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option value="0">Flat</option>
									<option value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center">
								<input name="<%=inventoryType.getInventoryTypeIndex() %>_discount" class="number"  min="0" value="0" />
									
							</td>
							<td align="center">
								<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="" >
									<option value="0">--Select--</option>
									<%	for (TaxTypes taxType:taxTypesList)
									{
									%>
										<option value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
									<%}%>
								</alepo-core:select>
							</td>
						</tr>
					<%}}%>
					</table> 
			</alepo-core:div>
		</alepo-core:div>
	</div>
	<hr/>
	<div class="row px-4 taglib-search-iterator">
		
		<div class="col-md-6 pb-2">
			<div class="row">
				<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		         <alepo-core:submit id="save-button" languageKey="SAVE" dependson="save"/>
		          <input name="reset-button" id="reset-button" type="reset" />
				 <alepo-core:button id="cancel-button" languageKey="CANCEL" dependson="cancel" onclick="cancelPage();" />
		     	</alepo-core:div>
			</div>
		</div>
	</div>
	</div>
</form>
</div>
<!-- 
<style>
#sstocktransferpolicyTable table,td{
	width: 70%;
	border: 1px solid;
}
</style>
 -->