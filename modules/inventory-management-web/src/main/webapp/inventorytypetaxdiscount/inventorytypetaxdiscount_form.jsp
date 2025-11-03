
<%@ include file="../init.jsp"%>
<%@ page import="java.util.stream.Collectors" %>
<%@ page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal" %>




<%
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0, TaxTypesLocalServiceUtil.getTaxTypesesCount());
	List<DiscountPolicies> discountPoliciesList = DiscountPoliciesLocalServiceUtil.getActiveDiscountPolicies();	
	request.setAttribute("taxTypes", taxTypesList);
	request.setAttribute("discountPoliciesList",discountPoliciesList);

	long recordId = GetterUtil.getLong(request.getParameter("recId"),0L);
	InventoryTypeConfig inventoryTypeConfig = InventoryTypeConfigLocalServiceUtil.createInventoryTypeConfig(0L);
	inventoryTypeConfig.setInventoryTypeIndex(0L);
	boolean taxTypesListFlag = false;
	String statetaxPolicies = "";
	long globaltaxPolicies =0L;
	
	String mvcPaths = "/ase/inventorytypetaxdiscount_action";
    
	
	
	renderURL.setParameter("mvcPath", mvcPaths);
	renderURL.setParameter("CMD", "view");
	if (recordId>0)
	{
	    try
	    {
			actionURL.setParameter("CMD", "updateInventoryPolicy");
			actionURL.setParameter("recId", String.valueOf(recordId));
	    	inventoryTypeConfig = InventoryTypeConfigLocalServiceUtil.getInventoryTypeConfig(recordId);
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
	String mvcPath="/ase/inventorytypetaxdiscount_action";

	

    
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

	// Get regions filtered by companyId
	List<Region> regions = RegionServiceUtil.getRegions(true)
	    .stream()
	    .filter(region -> region.getCompanyId() == CompanyThreadLocal.getCompanyId())
	    .collect(Collectors.toList());
	
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath", "/inventorytypetaxdiscount/inventorytypetaxdiscount_list.jsp");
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
	$(document).ready(function() {
		  $.validator.addMethod("notEqualToZero", function(value, element) {
		    return value !== "0" && value !== "";
		  }, "This field is required.");
		  
		});
	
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
			var tempRegion = '<%= obj.getState().replaceAll("'", "\\\\'") %>';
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
</script>

    <div class="card">
    <form id="alepo-inventoryTypeConfig-fm" name="alepo-inventoryTypeConfig-fm" action="<%=actionURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color">
            <alepo-core:message key="INVENTORY_TYPE_CONFIG" />
        </h4>
        <div class="alepo-card-body">
            <div class="accordion" id="alepo-users-accordion">
                <c:set var="inventoryTypeIndex" scope="request" value="${inventoryTypeConfig.inventoryTypeIndex }"/>
                <c:set var="discountPolicyIndex" scope="request" value="${inventoryTypeConfig.discountPolicyIndex }"/>
                <input type="hidden" name="globalTaxPolicyIndex" id="globalTaxPolicyIndex" value=""  />
                <input type="hidden" name="stateTaxPolicyIndex" id="stateTaxPolicyIndex" value="" />
                <div class="card">
                	<div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true" id="general">
                        <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true">
                            <liferay-ui:message key="GENERAL"/>
                        </a>
                    </div>
                    <div id="collapseOne" class="collapse show" data-parent="#alepo-users-accordion">
                        <div class="card-body">
                            <jsp:include page="inventorytypetaxdiscount_general.jsp" />
                           </div>
                        </div>
                    </div>
                </div>
                <% if(isShowable("TAXPOLICY")){ %>
                <div class="card">
                    <div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTwo" id="taxpolicy" aria-expanded="false">
                        <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-target="#collapseTwo" aria-expanded="false">
                            <liferay-ui:message key="TAX_POLICY"/>
                        </a>
                    </div>
                    <div id="collapseTwo" class="collapse" data-parent="#alepo-users-accordion">
                        <div class="card-body">
                            <jsp:include page="inventorytypetaxdiscount_taxpolicy.jsp" />
                        </div>
                    </div>
                </div>
                <% } %>
                <!--<c:set var="stateTaxPolicyIndex" scope="request" value="${inventoryTypeConfig.stateTaxPolicyIndex }"/>-->
                <input type="hidden" name="configIndex" value="${inventoryTypeConfig.configIndex}"/>
                <input type="hidden" name="uniqueCheckColumns" value="inventoryTypeIndex"/>
            </div>
            <alepo-core:div class="actions alepo-card-footer mx-2"><%if(recordId == 0L){ %>
                <alepo-core:submit id="save-button" languageKey="Save" dependson="invSalesConfigSaveButton"  iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return validateUniqueLocation()"/>
                <alepo-core:button id="reset-button" type="reset" languageKey="RESET" iconClass="fa-solid fa-arrows-rotate btn-outline-icon"/>
                <%}else{ %>
                <alepo-core:submit id="save-button" languageKey="UPDATE" dependson="invSalesConfigUpdateButton" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return validateUniqueLocation()"/><%} %>
                <alepo-core:button id="cancel-button" languageKey="CANCEL" dependson="cancel" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="goInventoryConfigListPage()" />
            </alepo-core:div>
        </div>
    </form>

</div>

<script type="text/javascript">
$(document).ready(function() {
           <% 	if(recordId != 0L) {	%>
           		makeAjaxSubmit('alepo-inventoryTypeConfig-fm', false, false);
           		<%	} else { %>
           		makeAjaxSubmit('alepo-inventoryTypeConfig-fm', true, false);
           <%	}	%>
        });
        function goInventoryConfigListPage()
        {
        	location.href = '<%=backURL.toString()%>'
        }
    	function populateTaxPolicyDetails(children){
    	console.log("populateTaxPolicyDetails children :",children);
    		var taxPolicyIndex = document.getElementById("taxPolicy-"+children).value;
            console.log("taxPolicyIndex :",taxPolicyIndex);
    		var taxes = taxTypesMap.get(taxPolicyIndex)
    		console.log("taxes :",taxes);
    		if(taxes != null){
    			taxes = taxes.split("||");
    			document.getElementById("taxOneRate-"+children).innerHTML = taxes[0];
    			document.getElementById("taxTwoRate-"+children).innerHTML = taxes[1];
    			document.getElementById("taxThreeRate-"+children).innerHTML = taxes[2];
    		}
    	}
    	function addNewTaxPolicy(taxTypeIndex,regionId)
    	{
    		var children = parseInt($("#taxPolicyConfiguration").children().length) + 1;
    		
    		$("#taxPolicyConfiguration").
    		append("<tr  id='taxPolicyTR-" + children + "' class='taxPolicyLocation'>" +
    				"	<td  >" +
    				"		<select id='location-" + children + "' class='location form-control noRepeatLocation' style='width: 200px;' onChange='populateTaxPolicy("+children+","+taxTypeIndex+");'>" +
    				"		</select>" +
    				"	</td>" +				
    				"	<td  >" +
    				"		<select id='taxPolicy-" + children + "' class='taxPolicy form-control' style='width: 200px;' onChange='populateTaxPolicyDetails("+children+");'>" +
    				"		</select>" +
    				"	</td>" +
    				"	<td>" +
    				"		<label style='width: 35px; display:block; text-align:left;' /> </label>" + 
    				"	</td>" +    				
    				"	<td>" +
    				"		<label id='taxOneRate-" + children + "' style='width: 100px; display:block; text-align:left;' /> </label>" + 
    				"	</td>" +
    				"	<td>" +
    				"		<label id='taxTwoRate-" + children + "'  style='width: 100px; display:block; text-align:left;' class='pl-1'/> </label>" + 		
    				"	</td>" +
    				"	<td>" +
    				"		<label id='taxThreeRate-" + children + "'  style='width: 100px;display:block; text-align:left;' class='pl-1'/> </label>" + 
    				"	</td>" +
    				"	<td >" +
    				"		<i id='buttonAddtaxPolicy-" + children + "' class='fa-solid fa-circle-plus' name='addNewRow' onclick='addNewTaxPolicy(0,0)'></i>" +
    				"	</td>" +
    				"	<td >" +
    				"		<i id='buttonRemovetaxPolicy-" + children + "' class='fa-solid fa-circle-minus' name='removerow' onclick='removeNewTaxPolicyRow(this)'></i>" +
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
</script>
<style>
.moon .table thead td, .moon .table thead th {
    color: var(--nav-text-color) 
}    
</style>