<%@ page import="com.alepo.se.crm.inventory.model.InventoryType"%>
<%@ page
	import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>
<%@ page
	import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>

<%@ include file="../init.jsp"%>
<%
Log logger=LogFactoryUtil.getLog("repository_search.jsp");
Map<String,String> categories =  ConfUtil.getConfiguration("admin", "", "InventoryCategories");
Map<String,String> subcategories =  ConfUtil.getConfiguration("admin", "", "InventorySubCategories");
Map<String,String> states =  ConfUtil.getConfiguration("admin", "", "InventoryStatus");
logger.info("states >>"+states.size());
String serviceProviderName;
String webId = company.getWebId();
if (webId != null) {
    StringBuilder builder = new StringBuilder();
    int dotIndex = webId.indexOf('.');
    if (dotIndex > 0) {
        builder.append(webId, 0, dotIndex);
    } else {
        builder.append(webId);
    }
    builder.append("ISP");
    serviceProviderName = builder.toString();
} else {
	serviceProviderName = "rootISP";
}
%>


<script type="text/javascript">
var optionMap = new Array();	
<%
if(categories!=null && subcategories!=null){
Iterator<String> iter = categories.keySet().iterator();
while(iter.hasNext()){
    String key = iter.next();
    String categoryName = categories.get(key).split(":")[0];	
    String subcategoriesNames = categories.get(key).split(":")[1];
    String subcategoriesNamesArray[]=new String[0];
    if(subcategoriesNames!=null){
        subcategoriesNamesArray= subcategoriesNames.split(",");	
    }
    %>
    var optionArray = new Array();
   <% 
    for(String subcatArray :subcategoriesNamesArray){
        if(subcategories.containsKey(subcatArray)){
   %>
	optionArray['<%=subcatArray%>'] = "<option value='<%=subcatArray%>'><%=subcategories.get(subcatArray)%></option>";//new Option('<%=subcategories.get(subcatArray)%>','<%=subcatArray%>');	
	<% }} %>
optionMap['<%=key%>'] = optionArray;
<% 		   
}} %>
	jQuery(document).ready(function(){
		var selector = document.getElementsByName('table.inventorytype.InventoryType');
		populateSubCategory($(selector).val());
		$(selector).change(function(){
			populateSubCategory($(this).val());
		});
		
		$("#advancedSearchOptionsLink").click(function () {
	        $("#advancedSearchOptionsLink").fadeOut(function () {
	            $("#advancedSearchOptionsLink").text(($("#advancedSearchOptionsLink").text() == 'Hide Advanced Options') ? 'Show Advanced Options' : 'Hide Advanced Options').fadeIn("fast");
	        })
	    });
		
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
});
	function populateSubCategory(value){
		var selector1 = document.getElementsByName('table.inventorytype.InventorySubType');
		$(selector1).html("");
		var output = [];
		if(value!=""){			
		var types = optionMap[""+value];			
			for (var i = 0; i < types.length; i++) {
				output.push(types[i]);
			}			
		}
		$(selector1).html(output.join(''));
		
	}
	
	function more(obj) {
	    var content = document.getElementById("showAdvancedSearch");  
	    if (content.style.display == "none") {
	        content.style.display = "";
	    } else {
	        content.style.display = "none";
	    }
	}

	function toggleAccordion() {
            var $accordionToggle = $('.accordion-toggle.generic-text-color');
            var $accordionContent = $('#collapse-oTableInventory-Acc-searchtab');

            var isExpanded = $accordionContent.hasClass('show');

            if (isExpanded) {
                $accordionToggle.addClass('collapsed');
                $accordionToggle.attr('aria-expanded', 'false');
                $accordionContent.collapse('hide');
            } else {
                $accordionToggle.removeClass('collapsed');
                $accordionToggle.attr('aria-expanded', 'true');
                $accordionContent.collapse('show');
            }
        }
</script>


<form id="oTableInventory-search" class="searchForm">

	<div class="accordion" id="alepo-search-accordion-oTableInventory-Acc-searchtab">
		<div class="card">
			<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse"
			 data-target="#collapse-oTableInventory-Acc-searchtab" aria-expanded="false">
				<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTableInventory-Acc-searchtab"
				 aria-expanded="false">
					<liferay-ui:message key="SEARCH" />
				</a>
			</div>
			<div id="collapse-oTableInventory-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTableInventory-Acc-searchtab"
			 style="">
				<div class="card-body">
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="inventoryItemCheck" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
											<option value="in">List</option>
										</select>
									</div>
									<input id="inventoryItemValue" class="search" type="text" size="25" maxlength="50" name="table.inventoryrepository.inventoryitem"
									 searchCondition="inventoryItemCheck">
								</div>
							</alepo-core:div>

							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="USER_ID" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="userId" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</select>
									</div>
									<input type="text" size="25" class="search" maxlength="253" name="table.users.userid" searchCondition="userId" />
								</div>
							</alepo-core:div>

							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="batchNumberCheck" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</select>
									</div>
									<input type="text" id="batchNumber" class="search" maxlength="32" name="table.inventoryrepository.batchNumber" searchCondition="batchNumberCheck"
									/>
								</div>
							</alepo-core:div>
						</alepo-core:div>
						<br />
						<alepo-core:div class="row px-4">

							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="QUARANTINE_PERIOD" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="quarantineCheck" class="prepend-right search-width">
											<option value="eq">Is</option>
										</select>
									</div>
									<input id="quarantineValue" class="search" type="text" maxlength="11" size="25" name="table.inventoryrepository.quarantineperiod"
									 searchCondition="quarantineCheck">
								</div>
							</alepo-core:div>

							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="STATUS" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="statusCheck" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="ne">Is Not</option>
										</select>
									</div>
									<select id="status" class="search" name="table.inventoryrepository.status" searchCondition="statusCheck">
										<option value="">All</option>
										    <%if (states != null){
										    	Iterator statesiter = states.keySet().iterator();
										    	while (statesiter.hasNext()){
										    		String statuskey = (String) statesiter.next();
										    		String statusvalue = states.get(statuskey);
										    		if (statusvalue.equals("Held")){%>
										<option class="HELD" value="0"><%=statusvalue%></option>
										<%}else{%>
										<option class="OTHER" value="<%=statuskey%>"><%=statusvalue%></option>
										<%}}}%>
									</select>
								</div>
							</alepo-core:div>

							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="INVENTORY_TYPE" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select  style="display: none;" id="InventoryTypeCheck" class="prepend-right search-width">
											<option value="in">Is</option>
										</select>
									</div>
									<select class="search" multiple="multiple" name="table.inventorytype.inventorytypename" searchCondition="InventoryTypeCheck">
										<option value="">All</option>
											<%List<InventoryType> inventoryTypeList = (InventoryTypeLocalServiceUtil.getInventoryTypes(0,
										     InventoryTypeLocalServiceUtil.getInventoryTypesCount()));
										     if (inventoryTypeList.size() > 0){
										        for (InventoryType obj : inventoryTypeList){%>
											<option value="<%=obj.getInventoryTypeName()%>"><%=obj.getInventoryTypeName()%></option>
											<%}}%>
									</select>
								</div>
							</alepo-core:div>
						</alepo-core:div>
						<br>
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="INVENTORYTYPE_CATEGORY" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="inventoryTypeCategory" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="ne">Not</option>
										</select>
									</div>
									<select class="search" name="table.inventorytype.InventoryType" searchCondition="inventoryTypeCategory">
										<option value="">All</option>
										<%if (categories != null){
										    Iterator iter = categories.keySet().iterator();
										    while (iter.hasNext()) {
										    String key = (String) iter.next();
										    String categoryName = categories.get(key).split(":")[0];%>
											<option value="<%=key%>"><%=categoryName%></option>
											<%}}%>
									</select>
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="INVENTORYTYPE_SUBCATEGORY" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="inventoryTypeSubCategory" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</select>
									</div>
									<select class="search" name="table.inventorytype.InventorySubType" searchCondition="inventoryTypeSubCategory">
										<option value="">All</option>
									</select>
								</div>
							</alepo-core:div>

							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="INVENTORY_REPOSITORY_LOCATION" />
								</label>
								<br />
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="locationCheck" class="prepend-right search-width">
											<option value="eq">Is</option>
											<option value="ne">Is Not</option>
										</select>
									</div>
									<select id="location" class="search" name="table.inventoryrepository.location" searchCondition="locationCheck">
										<option value="">All</option>
										<option value="<%=serviceProviderName%>">
											<%=serviceProviderName%>
										</option>
										<%List<Object> affiliateList = AffiliatesLocalServiceUtil.dynamicQuery(AffiliatesLocalServiceUtil.dynamicQuery()
										                                .setProjection(ProjectionFactoryUtil.projectionList().add(ProjectionFactoryUtil.groupProperty("partnerType"))
										                                .add(ProjectionFactoryUtil.groupProperty("affiliateName"))
										                                .add(ProjectionFactoryUtil.groupProperty("affiliateIndex")))
										                                .addOrder(OrderFactoryUtil.asc("partnerType")));
										   Integer oldPartnerType = 0;
										   for (Iterator<Object> iterator = affiliateList.iterator(); iterator.hasNext();)
										     {
										       Object[] row = (Object[]) iterator.next();
										       Integer partnerType = (Integer) row[0];
										       String partnerName = (String) row[1];
										       logger.info("partnerType : " + partnerType + " partnerName :" + partnerName);
										       if (oldPartnerType.intValue() != partnerType.intValue()){%>
											<option style="font-weight: bold; color: red; width: 90px;" disabled="disabled">=====
												<%=ConfUtil.getInstance().getKeyValue("[PartnerType]", partnerType + "", "Message.properties")%>=====
											</option>
											<%}%>
												<option value="<%=partnerName%>"><%=partnerName%></option><%
											oldPartnerType = partnerType; }%>
									</select>
								</div>
							</alepo-core:div>


						</alepo-core:div>
						<br>
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-4">
								<label>
									<liferay-ui:message key="INVENTORY_RANGE_FROM" />
								</label>
								<br>
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="inventoryRangeCheck" class="prepend-right select-width">
											<option value="ge">Greater Than Equals</option>
										</select>
									</div>
									<input class="search" type="text" size="20" name="table.inventoryrepository.inventoryitem" searchCondition="inventoryRangeCheck">
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4">
								<label>
									<liferay-ui:message key="INVENTORY_RANGE_TO" />
								</label>
								<br>
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend  search-padding">
										<select id="inventoryRangeCheck1" class="prepend-right search-width">
											<option value="le">Less Than Equals</option>
										</select>
									</div>
									<input class="search" type="text" size="20" name="table.inventoryrepository.inventoryitem" searchCondition="inventoryRangeCheck1">
								</div>
							</alepo-core:div>
                            <alepo-core:div class="col-md-4">
								<label><liferay-ui:message key="INVENTORYTYPE_ISAUTOACCEPT" /></label><br/>
                                <select class="search " name="table.inventorytype.isAutoAccept" searchcondition="INVENTORYTYPE_ISAUTOACCEPT" >
                                    <option value="">Both</option>
                                    <option value="1">True</option>
                                    <option value="0">False</option>
                                </select>
							</alepo-core:div>
						</alepo-core:div>
						<br>
						<alepo-core:div class="row px-4">
							<div class="col-md-4">
								<label>
									<liferay-ui:message key="INVENTORY_REPOSITORY_DATE_OF_USE_FROM" />
								</label>
								<br>
								<div class="form-group search-date-group input-group">
									<select id="startDateFromCheck" style="display: none;" class="form-control select-width">
										<option value="ge">Greater Than Equals</option>
									</select>
									<input type="text" class="fromDate search sqlDate inp-bdr-rad form-control dateTime" readonly="" name="table.inventoryrepository.dateofuse"
									 searchcondition="startDateFromCheck" size="20">
								</div>
							</div>
							<div class="col-md-4">
								<label>
									<liferay-ui:message key="INVENTORY_REPOSITORY_DATE_OF_USE_TO" />
								</label>
								<br>
								<div class="form-group search-date-group input-group">
									<select id="startDateToCheck" style="display: none;" class="form-control search-width">
										<option value="le">Less Than Equals</option>
									</select>
									<input type="text" class="toDate search sqlDate inp-bdr-rad form-control dateTime" readonly="" name="table.inventoryrepository.dateofuse"
									 searchcondition="startDateToCheck" size="20">
								</div>
							</div>
						</alepo-core:div>

					</alepo-core:div>

					<br />
					<div class="col-md-12 px-4">
						<a id="advancedSearchOptionsLink" class="alepo-theme-color" href="#" onclick="more(this);">
							<h8><liferay-ui:message key="SHOW_ADVANCED_SEARCH" /></h8>
						</a>
					</div>
					<br />
					<div id="showAdvancedSearch" style="display: none;">
						<jsp:include page="advanceSearch.jsp"></jsp:include>
					</div>
					

					<alepo-core:div class="alepo-card-footer ">
						<br />
						<button id="search-button" class="search-button btn btn-primary" type="submit" onclick="oTableInventory.draw(true);return false;"><i class="fa-solid fa-magnifying-glass btn-icon"></i><liferay-ui:message key="SEARCH"/>
                        </button>
						<button class="reset-button btn btn-outline-secondary" type="button" onclick="resetForm('oTableInventory-search');oTableInventory.draw(true);toggleAccordion();"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
                        </button>
					</alepo-core:div>
				</div>
			</div>
		</div>
	</div>
</form>