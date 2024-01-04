
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>

<style type="text/css">
select {
 max-width: 100px;
}
input[type=text] {
     width: 90px;
}

</style>

<form id="searchInventoryRepository">
	<table class="taglib-search-iterator">
		<tr>
			<td>
				<div>
					<label><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" /></label><br/>
							<select  style="width:80px;" id="InventoryTypeCheck">
											<option value="eq">Is</option>
											<option value="like">Contains</option>
							</select>
					<input class="search" type="text" size="20" name="table.inventoryRepository.inventoryitem" searchCondition="InventoryTypeCheck">
				</div>
			</td>
	<%	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
		if (loggedInAffiliateIndex <=	 0) {	%>
			<td>
				<div>
					<label><liferay-ui:message key="INVENTORY_REPOSITORY_LOCATION" /></label><br/>
						<input class="search" type="text" readonly="readonly" id="affiliateName"  name="table.inventoryRepository.location" searchCondition="affiliateName" />
						<portlet:renderURL var="WarehouseByUrl" windowState="pop_up">
								<portlet:param name="struts_action" value="/ase/inventoryrepository_action" />
								<portlet:param name="CMD" value="selectLocation" />
						</portlet:renderURL>
						<input type="button" name="searchWarehouse" id="search-button" onclick="var acWindow = modalPopup('Select Warehouse','${WarehouseByUrl}'); acWindow.focus();" class="hight22px">
				</div>
			</td>
	<%}%>
		</tr>
		<tr>
			<td>
				<input class="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableInventoryPopup,'searchInventoryRepository' );"/>
				<input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchInventoryRepository');oTableInventoryPopup.fnDraw(true);"/>
				<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick=" Liferay.Popup.close(this);"/>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
</form>
