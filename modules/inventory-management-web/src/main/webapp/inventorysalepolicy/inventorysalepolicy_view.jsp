





<%@ include file="../init.jsp"%>




<portlet:actionURL var="createURL">
    <portlet:param name="mvcPath" value="/ase/inventorytype_action" />
    <portlet:param name="CMD" value="updateInventorySalesPolicy" />
    <portlet:param name="ENTITY" value="com.alepo.se.crm.inventory.model.InventoryType" />
    <portlet:param name="generatePrimaryKey" value="true" />
</portlet:actionURL>

<%
	List<InventoryType> saleableInventoryList=InventoryTypeLocalServiceUtil.getAllSaleableInventory();
%>

<script type="text/javascript">

	jQuery(document).ready(function(){
		makeAjaxSubmit('alepo-inventorysalepolicy-fm', true, true);
	});

</script>



         <div class="card">
    <form id="alepo-inventorysalepolicy-fm" name="fm" action="${updateURL}" method="POST">
        <h4 class="alepo-card-header generic-text-color">
            <alepo-core:message key="INVENTORY_TYPE_INFORMATION" />
        </h4>
        <div class="alepo-card-body">
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2" valign="top">
                    <alepo-core:div class="row">
                        <div class="taglib-search-iterator row px-4">
                            <alepo-core:div class="col-md-6 pb-2" dependson="inventoryTypeName">
                                <alepo-core:div class="row">
                                    <label>
                                        <alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" dependson="inventoryTypeName" />
                                    </label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text"  name="inventoryTypeName" value="" maxlength="32" />
                                    <alepo-core:div id="inventoryTypeName"></alepo-core:div>
                                </alepo-core:div>
                            </alepo-core:div>
                        </div>
                    </alepo-core:div>
                </alepo-core:div>
            </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit id="save-button" languageKey="UPDATE" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
        </div>
    </form>
</div>