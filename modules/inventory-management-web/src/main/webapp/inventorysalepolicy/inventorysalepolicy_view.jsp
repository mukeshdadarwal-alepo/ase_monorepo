





<jsp:directive.include file="../init.jsp" />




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


<form id="alepo-inventorysalepolicy-fm" name="fm" action="${updateURL}" method="POST">
    <fieldset>
        <legend>
            <alepo-core:message key="INVENTORY_TYPE_INFORMATION" />
        </legend>
			        <table  width="100%" class="taglib-search-iterator">
			            <alepo-core:tr valign="top">
			                <alepo-core:td width="40%">
			                    <table class="taglib-search-iterator">
			                        <alepo-core:tr dependson="inventoryTypeName">
			                            <alepo-core:td width="50%">
			                                <label>
			                                    <alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" dependson="inventoryTypeName" />
			                                </label>
			                            </alepo-core:td>
			                            <alepo-core:td width="50%">
			                                <alepo-core:input type="text"  name="inventoryTypeName" value="" maxlength="32" />
			                                <alepo-core:div id="inventoryTypeName"></alepo-core:div>
			                            </alepo-core:td>
			                        </alepo-core:tr>
			                        
			                    </table>
			                </alepo-core:td>
		                </alepo-core:tr>
                    </table>
                    
                    <alepo-core:div class="actions">
                        <alepo-core:submit id="save-button" languageKey="UPDATE" dependson="update"/>
                    </alepo-core:div>
                </fieldset>
            </form>