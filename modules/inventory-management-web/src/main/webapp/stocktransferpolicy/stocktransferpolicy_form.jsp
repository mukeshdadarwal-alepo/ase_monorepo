<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.pc.model.*"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%@page import="com.alepo.se.crm.reseller.exception.*"%>

<%
	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
    String hideInventory = ConfUtil.getInstance().getKeyValue("Misc", "ExcludedInventoryItemsFromSalesPolicy", "admin.conf");
	Affiliates affiliates=AffiliatesLocalServiceUtil.createAffiliates(0L);
	try{
	    affiliates=AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
	}catch(NoSuchAffiliatesException e){}
	
	actionURL.setParameter("ENTITY", StockTransferPolicy.class.getName());
	actionURL.setParameter("CMD", "createOrUpdateStockTransferPolicy");
	
	
	StockTransferPolicy stockTransferPolicy=StockTransferPolicyLocalServiceUtil.createStockTransferPolicy(0L);
	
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
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement")%>');
		url.setPortletId('affiliates_WAR_resellermanagement');
		url.setParameter("mvcPath", "/affiliates/view.jsp");
		url.setParameter("CMD","view");
		url.setPortletMode("view");
		url.setWindowState("normal");
		window.location = url.toString();
	}
	
	function goToAffiliateAccountPageUrl()
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement")%>');
		url.setPortletId('affiliates_WAR_resellermanagement');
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
	<!-- Required Hidden Fields -->
	<input type="hidden" name="policyIndex" value="${stockTransferPolicy.policyIndex}" />
	<input type="hidden" name="affiliateIndex" value="${affiliates.affiliateIndex}" />
	<h4 class="alepo-card-header generic-text-color">
		<alepo-core:message key="Stock_Transfer_Policy" />
	</h4>
	<div class="alepo-card-body">
	<div class="row px-4 taglib-search-iterator">
		<alepo-core:div dependson="stockTransferPolicyName" class="col-md-6">
			<alepo-core:div class="row">
				<label><alepo-core:message key="POLICYNAME"></alepo-core:message></label> <font color="red">*</font>
			</alepo-core:div>
			<alepo-core:div class="row">
					<alepo-core:input class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" />
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div dependson="allowOutsideHierarchy" class="col-md-6">
			  <alepo-core:div class="row pt-4">
			  		<alepo-core:check checked="" id="allowOutsideHierarchy" dependson="allowOutsideHierarchy"  name="allowOutsideHierarchy" />
					<label><alepo-core:message key="STOCKTRANSFERPOLICY_ALLOWOUTSIDEHIERARCHY" dependson="allowOutsideHierarchy"/></label>
			  </alepo-core:div>
		</alepo-core:div>
			  <alepo-core:div class="col-md-6 pb-4">
			  		<alepo-core:div class="row pt-4">
			  			<alepo-core:check checked="" id="allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"  name="allowExternalToInternalTransfers" />
						<label><alepo-core:message key="StockTransferPolicy_allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"/></label>
			  		</alepo-core:div>
			  </alepo-core:div>

			  <alepo-core:div class="col-md-6 pb-4">
			  		<alepo-core:div class="row pt-4">
			  			<alepo-core:check checked="" id="allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"  name="allowTransfersUpwardsInHierarchy" />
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
								<input type="text" name="0_cost" style="width:80%" class="number"  min="0"/>
							</td>
							<td align="center" width="10%">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option value="0">Flat</option>
									<option value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="10%">
								<input type="text" name="0_discount" class="number form-control"  min="0" id="discountPolicyIndex" value="0" />
									
							</td>
							<td align="center" width="25%">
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
								<input type="text" class="digit" name="<%=inventoryType.getInventoryTypeIndex() %>_cost" style="width:100px" value="<%=inventoryType.getCost()%>" class="number"  min="0"/>
							</td>
							<td align="center" width="10%">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option value="0">Flat</option>
									<option value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="10%">
								<input type="text" name="<%=inventoryType.getInventoryTypeIndex() %>_discount" class="number form-control"  min="0" value="0" />	
							</td>
							<td align="center" width="25%">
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
					<br> 
			
	</div>
	
				<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		         <alepo-core:submit id="save-button" languageKey="SAVE"  iconClass="fa-solid fa-floppy-disk btn-icon" dependson="save"/>
				 <button name="reset-button" id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
                 </button>
                 <button class="cancel-button" type="button" onclick="closeForm('<%=renderURL.toString()%>')"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
                 </button>
		     	</alepo-core:div>
			
	
</form>
</div>

