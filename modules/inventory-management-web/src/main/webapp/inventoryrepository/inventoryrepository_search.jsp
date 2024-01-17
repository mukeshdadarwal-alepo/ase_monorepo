

<%@ include file="../init.jsp" %>

<style type="text/css">
select {
 max-width: 100px;
}
input[type=text] {
     width: 90px;
}

</style>

 

<div class="card">
    <form id="searchInventoryRepository">
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div>
                            <label><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" /></label><br/>
                            <select id="InventoryTypeCheck">
                                <option value="eq">Is</option>
                                <option value="like">Contains</option>
                            </select>
                            <input class="search" type="text" size="20" name="table.inventoryRepository.inventoryitem" searchCondition="InventoryTypeCheck">
                        </div>
                    </div>
                    <%	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
                        if (loggedInAffiliateIndex <=	 0) {	%>
                    <div class="row">
                        <div>
                            <label><liferay-ui:message key="INVENTORY_REPOSITORY_LOCATION" /></label><br/>
                            <input class="search" type="text" readonly="readonly" id="affiliateName"  name="table.inventoryRepository.location" searchCondition="affiliateName" />
                            <portlet:renderURL var="WarehouseByUrl" windowState="pop_up">
                                <portlet:param name="mvcPath" value="/ase/inventoryrepository_action" />
                                <portlet:param name="CMD" value="selectLocation" />
                            </portlet:renderURL>
                            <input type="button" name="searchWarehouse" id="search-button" onclick="var acWindow = modalPopup('Select Warehouse','${WarehouseByUrl}'); acWindow.focus();" class="hight22px">
                        </div>
                    </div>
                    <%}%>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <input class="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableInventoryPopup,'searchInventoryRepository' );"/>
                        <input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchInventoryRepository');oTableInventoryPopup.draw(true);"/>
                        <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick=" Liferay.Popup.close(this);"/>
                    </div>
                </div>
            </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <br/>
            <hr>
            <br/>
        </div>
    </form>
</div>