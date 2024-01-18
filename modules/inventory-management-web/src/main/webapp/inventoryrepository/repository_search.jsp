












<%@ page import="com.alepo.se.crm.inventory.model.InventoryType"%>


<%@ include file="../init.jsp" %>
<%
Log logger=LogFactoryUtil.getLog("repository_search.jsp");
Map<String,String> categories =  ConfUtil.getConfiguration("admin", "", "InventoryCategories");
Map<String,String> subcategories =  ConfUtil.getConfiguration("admin", "", "InventorySubCategories");
Map<String,String> states =  ConfUtil.getConfiguration("admin", "", "InventoryStatus");
logger.info("states >>"+states.size());

	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/inventoryrepository/inventoryrepository_form.jsp");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#searchInventoryRepository #locationCheckInput");
		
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
	$("select[name=table.inventorytype.inventorytypename]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });	
		populateSubCategory($("[name=table.inventorytype.InventoryType]").val());
		$("[name=table.inventorytype.InventoryType]").change(function(){
			populateSubCategory($(this).val());
		});	
});
	function populateSubCategory(value){
		$("[name=table.inventorytype.InventorySubType] ").html("");
		var output = [];
		if(value!=""){			
		var types = optionMap[""+value];			
			for (var i = 0; i < types.length; i++) {
				output.push(types[i]);
			}			
		}
		$("[name=table.inventorytype.InventorySubType]").html(output.join(''));
		
	}
</script>

 

<div class="card">
    <form id="searchInventoryRepository">
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div class="row px-4 taglib-search-iterator">
                            <div class="col-md-6 pb-2" align="left">
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" /></label>
                                    <br />
                                    <select id="inventoryItemCheck">
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                        <option value="in">List</option>
                                    </select>
                                    <input id="inventoryItemValue" class="search" type="text" size="20" maxlength="50" name="table.inventoryrepository.inventoryitem" searchCondition="inventoryItemCheck">
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="USER_ID" /></label>
                                    <br />
                                    <select id="userId">
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input type="text" size="20" class="search" maxlength="253" name="table.users.userid" searchCondition="userId" />
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label>
                                        <liferay-ui:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" />
                                    </label>
                                    <br />
                                    <select id="batchNumberCheck">
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input type="text" id="batchNumber" class="search" maxlength="32" name="table.inventoryrepository.batchNumber" searchCondition="batchNumberCheck" />
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="QUARANTINE_PERIOD" /></label>
                                    <br />
                                    <select id="quarantineCheck">
                                        <option value="eq">Is</option>
                                    </select>
                                    <input id="quarantineValue" class="search" type="text" maxlength="11" size="20" name="table.inventoryrepository.quarantineperiod" searchCondition="quarantineCheck">
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="STATUS" /></label>
                                    <br />
                                    <select id="statusCheck">
                                        <option value="eq">Is</option>
                                        <option value="ne">Is Not</option>
                                    </select>
                                    <select id="status" class="search" name="table.inventoryrepository.status" searchCondition="statusCheck">
                                        <option value="">All</option>
                                        <%
                                            if(states != null){
                                            Iterator statesiter = states.keySet().iterator();
                                            while(statesiter.hasNext()){
                                                String statuskey = (String)statesiter.next();
                                                String statusvalue = states.get(statuskey);
                                                if(statusvalue.equals("Held")){
                                        %>  
                                            <option class="HELD" value="0"><%=statusvalue%></option>
                                        <%}else{%>
                                            <option class="OTHER" value="<%=statuskey%>"><%=statusvalue%></option>
                                        <%}%>
                                    <% }} %>
                                    </select>
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORY_TYPE" /></label>
                                    <br/>
                                    <select id="InventoryTypeCheck">
                                        <option value="in">Is</option>
                                    </select>
                                    <select multiple="multiple"  class="search" name="table.inventorytype.inventorytypename" searchCondition="InventoryTypeCheck">
                                        <option value="">All</option>
                                        <%    List<InventoryType> inventoryTypeList =  (InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount())); 
                                            if(inventoryTypeList.size() > 0){
                                            for(InventoryType obj : inventoryTypeList){    
                                        %>
                                            <option value="<%=obj.getInventoryTypeName()%>"><%=obj.getInventoryTypeName()%></option>
                                        <%}} %>
                                    </select>
                                </div>
                            </div>
                            <div class="col-md-6 pb-2" align="left">
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORYTYPE_CATEGORY" /></label>
                                    <br />
                                    <select id="inventoryTypeCategory">
                                        <option value="eq">Is</option>
                                        <option value="ne">Not</option>
                                    </select>
                                    <select class="search"  name="table.inventorytype.InventoryType" searchCondition="inventoryTypeCategory">  
                                        <option value="">All</option>
                                            <%
                                            if(categories != null){
                                            Iterator iter = categories.keySet().iterator();
                                            while(iter.hasNext()){
                                                String key = (String)iter.next();
                                                String categoryName = categories.get(key).split(":")[0];
                                            %>           
                                            <option value="<%=key%>"><%=categoryName%></option>
                                        <% }} %>
                                    </select>
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORYTYPE_SUBCATEGORY" /></label>
                                    <br />
                                    <select id="inventoryTypeSubCategory">
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <select class="search" name="table.inventorytype.InventorySubType" searchCondition="inventoryTypeSubCategory">
                                        <option value="">All</option>
                                    </select>
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                            <% if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)==null) {  %>                    
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORY_REPOSITORY_LOCATION" /></label>
                                    <br />
                                    <select id="locationCheck">
                                        <option value="eq">Is</option>
                                        <option value="ne">Not</option>
                                    </select>                            
                                    <input id="locationCheckInput" class="search" readonly type="text" maxlength="11" size="20" name="table.inventoryrepository.location" searchCondition="locationCheck">
                                    <input id="affiliate-assign-search" class="search-button demo" type="button" value="&nbsp;"
                                    onclick="javascript:modalPopup('Select Warehouse','<%=affListURL%>');">
                                </div>                                                
                                <% } %>
                                     
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORYTYPE_ISAUTOACCEPT" /></label><br/>
                                    <select class="search " name="table.inventorytype.isAutoAccept" searchcondition="INVENTORYTYPE_ISAUTOACCEPT">
                                        <option value="">Both</option>
                                        <option value="1">True</option>
                                        <option value="0">False</option>
                                    </select>
                                </div>            
                            </div>
                        </div>
                    </div>
                    <div class="row" valign="top">
                        <div class="row px-4 taglib-search-iterator">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORY_REPOSITORY_DATE_OF_USE"/></label>
                                    <br/>
                                    <select id="fromDateOfUseCheck" style="display: none;" >
                                        <option value="ge" selected="selected">Greater Than Equals</option>
                                    </select>
                                    <input type="text"  class="fromDate search sqlDate"  maxlength="50" readonly="readonly" name="table.inventoryrepository.dateofuse" searchCondition="fromDateOfUseCheck" >
                                    <label><liferay-ui:message key="TO_DATE" /></label>
                                    <select id="toDateOfUseCheck" style="display: none;">
                                        <option value="le" selected="selected">Less Than Equals</option>
                                    </select>
                                    <input type="text" class="toDate search sqlDate" maxlength="50" readonly="readonly" name="table.inventoryrepository.dateofuse" searchCondition="toDateOfUseCheck" >

                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="INVENTORY_RANGE"/></label>
                                    <br/>
                                    <select id="inventoryRangeCheck" style="display: none">
                                        <option value="ge" selected="selected">Greater Than Equals</option>
                                    </select>
                                    <input class="search" type="text"size="20" name="table.inventoryrepository.inventoryitem" searchCondition="inventoryRangeCheck">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    <label><liferay-ui:message key="TO_DATE" /></label>
                                    <select id="inventoryRangeCheck1" style="display: none">
                                        <option value="le" selected="selected">Less Than Equals</option>
                                    </select>
                                    <input class="search" type="text"size="20" name="table.inventoryrepository.inventoryitem" searchCondition="inventoryRangeCheck1">                    
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 pb-2" id="advancedSearchOptionsLink" >
                    <div class="row">
                        <a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');return false;"><liferay-ui:message key="SHOW_ADVANCED_SEARCH" /></a>
                    </div>
                </div>                    
                <div class="col-md-6 pb-2" id="advancedSearchOptions" style="display: none;">
                    <div class="row">
                        <br/>
                        <hr><a class="seperator"  class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');return false;"><liferay-ui:message key="HIDE_ADVANCED_SEARCH" /></a>
                        <jsp:include page="advanceSearch.jsp"></jsp:include>
                    </div>
                </div>
            </div>
            <br />
            <hr>
            <br />
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <input class="search-button"  TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTable.draw(true);"/>
            <input class="reset-button" TYPE="button"  value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchInventoryRepository');oTable.draw(true);"/> 
            <input class="search-button" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onclick="oTable.draw(true);"/>
        </div>
    </form>
</div>