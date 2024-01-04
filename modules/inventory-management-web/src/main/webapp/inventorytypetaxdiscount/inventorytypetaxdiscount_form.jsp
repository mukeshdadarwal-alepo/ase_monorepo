<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import= "com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.InventoryType"/>
<%
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0, TaxTypesLocalServiceUtil.getTaxTypesesCount());
	List<DiscountPolicies> discountPoliciesList = DiscountPoliciesLocalServiceUtil.getActiveDiscountPolicies();	
	request.setAttribute("taxTypes", taxTypesList);
	request.setAttribute("discountPoliciesList",discountPoliciesList);

	long recordId = GetterUtil.getLong(request.getParameter("recId"),0L);
	InventoryTypeConfig inventoryTypeConfig = new InventoryTypeConfigImpl();
	inventoryTypeConfig.setInventoryTypeIndex(0L);
	boolean taxTypesListFlag = false;
	String statetaxPolicies = "";
	long globaltaxPolicies =0L;
	
	String struts_actions = "/ase/inventorytypetaxdiscount_action";
    actionURL.setParameter("struts_action", struts_actions);
	
	
	renderURL.setParameter("struts_action", struts_actions);
	renderURL.setParameter("CMD", "view");
	if (recordId>0)
	{
	    try
	    {
			actionURL.setParameter("CMD", "updateInventoryPolicy");
			actionURL.setParameter("recId", String.valueOf(recordId));
	    	inventoryTypeConfig = InventoryTypeConfigServiceUtil.getInventoryTypeConfig(recordId);
			statetaxPolicies = inventoryTypeConfig.getStateTaxPolicyIndex();
			globaltaxPolicies = inventoryTypeConfig.getGlobalTaxPolicyIndex();
	    }
	    catch (Exception e)
	    {
	    }
	}
	else{
		actionURL.setParameter("CMD", "addInventoryPolicy");

	}
	request.setAttribute("inventoryTypeConfig", inventoryTypeConfig);
	
    String mode = request.getParameter("CMD");
    Map<String, String[]> result = new HashMap<String, String[]>();
    int resultCount = 0;
	String struts_action="/ase/inventorytypetaxdiscount_action";

	

    
    List<InventoryType> inventoryTypeList = InventoryTypeLocalServiceUtil.getAllSaleableInventory();
    request.setAttribute("inventoryTypeList",inventoryTypeList);
    request.setAttribute("states",SystemConfigurationsLocalServiceUtil.getConfiguration("admin","InventoryStatus"));
    List<TaxTypes> stateTaxTypes = new ArrayList<TaxTypes>();

	if(!"".equals(statetaxPolicies)){
		for(String taxIndex:statetaxPolicies.split(",")){
			stateTaxTypes.add(TaxTypesLocalServiceUtil.getTaxTypes(Long.valueOf(taxIndex)));
		}
	}
	
	if((stateTaxTypes != null && !stateTaxTypes.isEmpty()) || globaltaxPolicies>0)
	{
		
	    taxTypesListFlag = true;
	}

	List<Region> regions = RegionServiceUtil.getRegions();
%>	






<script type="text/javascript">
	var taxTypesMap = new Map();
	<%for(TaxTypes taxtypes : taxTypesList){%>
	taxTypesMap.set("<%=taxtypes.getTaxTypeIndex()%>","<%=taxtypes.getTaxOneRate()%>||<%=taxtypes.getTaxTwoRate()%>||<%=taxtypes.getTaxThreeRate()%>");
	<%}%>
	
	jQuery(document).ready(function(){
		
	
	
		<% 	if(recordId != 0L) {	%>
		makeAjaxSubmit('alepo-inventoryTypeConfig-fm', false, false);
		<%	} else { %>
		makeAjaxSubmit('alepo-inventoryTypeConfig-fm', true, false);
		<%	}	%> 
		
		jQuery("#accordion").accordion( {
			header : 'h5',
			autoHeight : false
		});
		
		$(".selector").accordion( {
			icons : {
				'header' : 'ui-icon-plus',
				'headerSelected' : 'ui-icon-minus'
			}
		});
		$('.portlet-msg-accordian .head').click(function() {
			$(this).next().toggle('slow');
			return false;
		}).next().hide();
		var taxTypesListFlag = '<%=taxTypesListFlag%>';
		
		if(taxTypesListFlag == 'true')
		{
	
		<%
	
			Long taxTypesIndex;
			String regionId;
			for(TaxTypes taxTypes : stateTaxTypes) 
			{
				taxTypesIndex = taxTypes.getTaxTypeIndex();

				regionId = taxTypes.getState();
		%>
				var taxTypesIndex = '<%=taxTypesIndex%>';

				var regionId = '<%=regionId%>'
				addNewTaxPolicy(taxTypesIndex,regionId);
		<%
			}
					
			if(globaltaxPolicies>0){%>
					
				addNewTaxPolicy(<%=globaltaxPolicies%>,0);
			<%}
		%>
		}
		else
		{
			addNewTaxPolicy(0,0);	
		}
	});
	
	function populateTaxPolicyDetails(children){
		var taxPolicyIndex = document.getElementById("taxPolicy-"+children).value;
		var taxes = taxTypesMap.get(taxPolicyIndex)
		if(taxes != null){
			taxes = taxes.split("||");
			document.getElementById("taxOneRate-"+children).innerHTML = taxes[0];
			document.getElementById("taxTwoRate-"+children).innerHTML = taxes[1];
			document.getElementById("taxThreeRate-"+children).innerHTML = taxes[2];
		}
	}	
	function populateTaxPolicy(children,taxTypeIndex)
	{
		
		document.getElementById("taxOneRate-"+children).innerHTML = "";
		document.getElementById("taxTwoRate-"+children).innerHTML = "";
		document.getElementById("taxThreeRate-"+children).innerHTML = "";
		var elementId = "#taxPolicy-" + children;
		var region = document.getElementById("location-"+children).value;
		
		$(elementId).empty();
		if(region == 0){
			$(elementId).append($("<option></option>").attr("value", "0"));
		}
		<% for(TaxTypes obj : taxTypesList) { %>
			var tempTaxTypeIndex = '<%=obj.getTaxTypeIndex()%>';
			var tempRegion = '<%=obj.getState()%>';
			<%boolean stateSpecific =  obj.getTaxOneApplyState() || obj.getTaxTwoApplyState() || obj.getTaxThreeApplyState();%>
			var stateSpecific = <%=stateSpecific%>;

				
			if(region==tempRegion && stateSpecific){
				
				if(taxTypeIndex == tempTaxTypeIndex){	
					$(elementId).append($("<option selected='selected'></option>").attr("value", "<%=obj.getTaxTypeIndex()%>").text("<%=obj.getName()%>"));
				}
				else{
					$(elementId).append($("<option></option>").attr("value", '<%=obj.getTaxTypeIndex()%>').text("<%=obj.getName()%>"));
				}
			}
			else if(region==0 && !stateSpecific){
				
				if(taxTypeIndex == tempTaxTypeIndex){				
					$(elementId).append($("<option selected='selected'></option>").attr("value", "<%=obj.getTaxTypeIndex()%>").text("<%=obj.getName()%>"));
				}
				else{
					$(elementId).append($("<option></option>").attr("value", "<%=obj.getTaxTypeIndex()%>").text("<%=obj.getName()%>"));
				}
			}
			
		<% } %>
		var selectedTaxPolicy = document.getElementById("taxPolicy-"+children).value
		if(selectedTaxPolicy>0){
			populateTaxPolicyDetails(children);
		}
	}
	function addNewTaxPolicy(taxTypeIndex,regionId)
	{
		var children = parseInt($("#taxPolicyConfiguration").children().length) + 1;
		
		$("#taxPolicyConfiguration").
		append("<tr  id='taxPolicyTR-" + children + "' class='taxPolicyLocation'>" +
				"	<td  >" +
				"		<select id='location-" + children + "' class='location noRepeatLocation' style='width: 200px;' onChange='populateTaxPolicy("+children+","+taxTypeIndex+");'>" +
				"		</select>" +
				"	</td>" +				
				"	<td  >" +
				"		<select id='taxPolicy-" + children + "' class='taxPolicy' style='width: 200px;' onChange='populateTaxPolicyDetails("+children+");'>" +
				"		</select>" +
				"	</td>" +
				"	<td>" +
				"		<label id='taxOneRate-" + children + "' style='width: 100px; display:block; text-align:left;' /> </label>" + 
				"	</td>" +
				"	<td>" +
				"		<label id='taxTwoRate-" + children + "'  style='width: 100px; display:block; text-align:left;' /> </label>" + 		
				"	</td>" +
				"	<td>" +
				"		<label id='taxThreeRate-" + children + "'  style='width: 100px;display:block; text-align:left;' /> </label>" + 
				"	</td>" +
				"	<td >" +
				"		<img src='/wintersky-theme/images/portlet/maximize.png' id='buttonAddtaxPolicy-" + children + "' name='addNewRow' onclick='addNewTaxPolicy(0,0)'>" +
				"	</td>" +
				"	<td >" +
				"		<img src='/wintersky-theme/images/portlet/minimize.png' id='buttonRemovetaxPolicy-" + children + "' name='removerow' onclick='removeNewTaxPolicyRow(this)'>" +
				"	</td>" +
				"</tr>");
		
		var elementId = "#location-" + children;
		if(regionId === 0)
			$(elementId).append($("<option selected='selected'>Default</option>").attr("value", "0"));
		else
			$(elementId).append($("<option >Default</option>").attr("value", "0"));
		
		<% for(Region obj : regions) { %>
				var tempRegionId = '<%=obj.getRegionId()%>';
				if(regionId === tempRegionId)
					$(elementId).append($("<option selected='selected'></option>").attr("value", '<%=obj.getRegionId()%>').text("<%=obj.getName()%>"));
				else
					$(elementId).append($("<option></option>").attr("value", '<%=obj.getRegionId()%>').text("<%=obj.getName()%>"));
		<% } %>
		populateTaxPolicy(children,taxTypeIndex);
		var hidePreviousContractRemoveId = "buttonRemoveContract-" + (children - 1);
		$("#"+hidePreviousContractRemoveId).hide();
	}
	function removeNewTaxPolicyRow(element)
	{
		var taxPolicyChild = parseInt($("#taxPolicyConfiguration").children().length);
		var elementId = $(element).attr('id');
		var tableNo = elementId.split('-');
		var taxPolicyTable = tableNo[1];
		var taxPolicyTRId = "taxPolicyTR-" + taxPolicyTable;
		var showPreviousTaxPolicyRemoveId = "buttonRemovetaxPolicy-" + (taxPolicyTable - 1);
		$("#"+showPreviousTaxPolicyRemoveId).show();
		$("#"+taxPolicyTRId).remove();

		if(taxPolicyChild == 1) 
		{
			addNewTaxPolicy(0,0);
		}
		
	
	}
	
	function validateUniqueLocation()
	{
		var flag = true;
		var selector = document.getElementsByClassName("noRepeatLocation");
		var selectorTaxPolicy = document.getElementsByClassName("taxPolicy");
		var currentVal = [];

		var result = [];

		for(var j = 0; j < selector.length; j++)
		{
			var locationName = $(selector[j]).find(":selected").text();
	
			currentVal.push($(selector[j]).val());
			

			var taxPolicyId=$(selectorTaxPolicy[j]).find(":selected").text();
			if(locationName  !== "" && typeof locationName !== 'undefined' && taxPolicyId == "" && locationName  !== "Default"){
				alert("Please select Tax Policy or Remove Tax Policy for '"+locationName +"'");
				return false;
			}
			
		}
		
		$.each(currentVal, function(i, e) {
			if ($.inArray(e, result) == -1  && e != -1) result.push(e);
		});
		
		if(result.length != currentVal.length)
		{
			alert("Duplicate entry for Location.");
			flag = false;
		}
		
		else{
			var items = document.getElementsByClassName("taxPolicyLocation");

			var stateTaxPolicyDataArray = [];
			var globalTaxPolicyData = 0;
			for (var i = 0; i < items.length; i++)
			{
				var item = items[i];
				var locationDropDownVal = $(item).find(".location").val();
				var taxPolicyDropDownVal = $(item).find(".taxPolicy").val();

				if(locationDropDownVal  !== "" && typeof locationDropDownVal !== 'undefined')
				{
					
					if(locationDropDownVal==0){
						globalTaxPolicyData = taxPolicyDropDownVal;
					}
					else{
						stateTaxPolicyDataArray.push(taxPolicyDropDownVal);
					}
				}
			}
			if(stateTaxPolicyDataArray.length!=0){
			 stateTaxPolicyDataArray=stateTaxPolicyDataArray.sort(function(a, b){return a - b});
			}
			$("#stateTaxPolicyIndex").val(stateTaxPolicyDataArray.join(","));
			$("#globalTaxPolicyIndex").val(globalTaxPolicyData);
			flag = true;
		
		}
		
		return flag;
	}
	function goInventoryConfigListPage()
	{
		location.href='inventory-sales-config';
	}
</script>

<div id="accordion">
<form id="alepo-inventoryTypeConfig-fm" name="alepo-inventoryTypeConfig-fm" action="<%=actionURL%>" method="POST">
	
    <fieldset>
        <legend>
            <alepo-core:message key="INVENTORY_TYPE_CONFIG" />
        </legend>
        <c:set var="inventoryTypeIndex" scope="request" value="${inventoryTypeConfig.inventoryTypeIndex }"/>
		<c:set var="discountPolicyIndex" scope="request" value="${inventoryTypeConfig.discountPolicyIndex }"/>	
		<input type="hidden" name="globalTaxPolicyIndex" id="globalTaxPolicyIndex" value=""  />
		<input type="hidden" name="stateTaxPolicyIndex" id="stateTaxPolicyIndex" value="" />		
		<h5 class="portlet-msg-accordian" ><a href="#"><liferay-ui:message key="GENERAL"/>	</a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="inventorytypetaxdiscount_general.jsp" /></div>
		<% if(isShowable("TAXPOLICY")){ %>						
		<h5 class="portlet-msg-accordian" ><a href="#"><liferay-ui:message key="TAX_POLICY"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="inventorytypetaxdiscount_taxpolicy.jsp" /></div>
		<% } %>
		<!--<c:set var="stateTaxPolicyIndex" scope="request" value="${inventoryTypeConfig.stateTaxPolicyIndex }"/>-->
		<input type="hidden" name="configIndex" value="${inventoryTypeConfig.configIndex}"/>
		<input type="hidden" name="uniqueCheckColumns" value="inventoryTypeIndex"/>

		<alepo-core:div class="actions"><%if(recordId == 0L){ %>
			<alepo-core:submit id="save-button" languageKey="Save" dependson="invSalesConfigSaveButton" onclick="return validateUniqueLocation()"/>
			<input name="reset-button" id="reset-button" type="reset" /><%}else{ %>
			<alepo-core:submit id="save-button" languageKey="UPDATE" dependson="invSalesConfigUpdateButton" onclick="return validateUniqueLocation()"/><%} %>
			<alepo-core:button id="cancel-button" languageKey="CANCEL" dependson="cancel" onclick="goInventoryConfigListPage()" />
		</alepo-core:div>
	</fieldset>
</form>
</div>