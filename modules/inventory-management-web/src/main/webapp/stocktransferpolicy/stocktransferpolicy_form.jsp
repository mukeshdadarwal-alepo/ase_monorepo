<%@page import="com.alepo.product.ase.NoSuchAffiliatesException"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@ include file="../init.jsp"%>
<%
	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
    String hideInventory = ConfUtil.getInstance().getKeyValue("Misc", "ExcludedInventoryItemsFromSalesPolicy", "admin.conf");
	Affiliates affiliates=new AffiliatesImpl();
	try{
	    affiliates=AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
	}catch(NoSuchAffiliatesException e){}
	actionURL.setParameter("struts_action", "/ase/stocktransferpolicy_view");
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
		url.setParameter("struts_action","/ase/affiliates_view");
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
		url.setParameter("struts_action","/ase/affiliates_view");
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
			oTableStockTransferPolicy.fnDraw(true);
		}
</script>	
<form id="stocktransferpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<!-- Required Hidden Fields -->
	<input type="hidden" name="policyIndex" value="${stockTransferPolicy.policyIndex}" />
	<input type="hidden" name="affiliateIndex" value="${affiliates.affiliateIndex}" />
		<fieldset>
		<legend>
			<alepo-core:message key="Stock_Transfer_Policy" />
		</legend>
	<table class="taglib-search-iterator" style="width:25%">
		<alepo-core:tr dependson="stockTransferPolicyName">
			<alepo-core:td>
				<label style="white-space: nowrap;"><alepo-core:message key="PolicyName"></alepo-core:message> <font color="red">*</font></label></label>
			</alepo-core:td>
			<alepo-core:td>
					<alepo-core:input class="required" id="stockTransferPolicyName" name="stockTransferPolicyName" />
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr dependson="allowOutsideHierarchy" >
				<alepo-core:td>
					<alepo-core:span class="allowOutsideHierarchy">
						<label><alepo-core:message key="StockTransferPolicy_allowOutsideHierarchy" dependson="allowOutsideHierarchy"/></label>&nbsp;&nbsp;
					</alepo-core:span>
				</alepo-core:td>
				<alepo-core:td style="display: inline-block; margin-right: 4em;">
					<alepo-core:check checked="" id="allowOutsideHierarchy" dependson="allowOutsideHierarchy"  name="allowOutsideHierarchy" />
			  </alepo-core:td>
			  </alepo-core:tr>
			  <alepo-core:tr>
			  <alepo-core:td>
					<alepo-core:span class="allowExternalToInternalTransfers">
						<label><alepo-core:message key="StockTransferPolicy_allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"/></label>&nbsp;&nbsp;
					</alepo-core:span>
				</alepo-core:td>
				<alepo-core:td style="display: inline-block; margin-right: 4em;">
					<alepo-core:check checked="" id="allowExternalToInternalTransfers" dependson="allowExternalToInternalTransfers"  name="allowExternalToInternalTransfers" />
			  </alepo-core:td>
			  </alepo-core:tr>
			  <alepo-core:tr>
			  <alepo-core:td>
					<alepo-core:span class="allowTransfersUpwardsInHierarchy">
						<label style="white-space: nowrap;"><alepo-core:message key="StockTransferPolicy_allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"/></label>&nbsp;&nbsp;
					</alepo-core:span>
				</alepo-core:td>
				<alepo-core:td style="display: inline-block; margin-right: 4em;">
					<alepo-core:check checked="" id="allowTransfersUpwardsInHierarchy" dependson="allowTransfersUpwardsInHierarchy"  name="allowTransfersUpwardsInHierarchy" />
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
								<input type="text" class="digit" name="0_cost" style="width:100px" class="number"  min="0"/>
							</td>
							<td align="center" width="10%">
								<alepo-core:select name="discountType"  id="discountType" class="" >
									<option value="0">Flat</option>
									<option value="1">Percentage</option>
								</alepo-core:select>
							</td>
							<td align="center" width="10%">
								<input name="0_discount" class="number"  min="0" id="discountPolicyIndex" value="0" />
									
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
						<tr >
							<td align="center" width="15%">
								<label style="text-align: left;padding-left: 10px;" ><%=inventoryType.getInventoryTypeName()%> </label>
								<input type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex"/>
							</td>
							<td align="center" width="10%">
								<label class="leftalign"><alepo-core:span currencyFormat="true" ><%=inventoryType.getCost()%></alepo-core:span></label>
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
								<input name="<%=inventoryType.getInventoryTypeIndex() %>_discount" class="number"  min="0" value="0" />
									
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
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<hr/>
	<table class="taglib-search-iterator" style="width: 50%">
		
		<tr>
			<td width="35%" colspan="2">
				<alepo-core:div class="actions">
		         <alepo-core:submit id="save-button" languageKey="SAVE" dependson="save"/>
		          <input name="reset-button" id="reset-button" type="reset" />
				 <alepo-core:button id="cancel-button" languageKey="CANCEL" dependson="cancel" onclick="cancelPage();" />
		     	</alepo-core:div>
			</td>
		</tr>
	</table>
	</fieldset>
</form>
<!-- 
<style>
#sstocktransferpolicyTable table,td{
	width: 70%;
	border: 1px solid;
}
</style>
 -->