<%@ include file="../init.jsp"%>

<table border="1" id="stocktransferpolicyTable" class="taglib-search-iterator" style="width: 50%">
               <thead>
                   <tr class="portlet-section-header results-header">
                   	<th align="center" width="35%">
                           <label><alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" /></label>
                       </th>
                       <th align="center" width="35%">
                           <label style="display: inline;"><alepo-core:message key="COST" /></label>
                       </th>
                   </tr>
               </thead>
<%
	List<InventoryType> inventoryTypeList=InventoryTypeServiceUtil.getAllInventoryType();
	for(InventoryType inventoryType:inventoryTypeList){%>
			<tr >
                   	<td align="center" width="35%">
                           <label ><%=inventoryType.getInventoryTypeName()%> </label>
                           <input type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" />
                       </td>
                       <td align="center" width="35%">
                           <input type="text" class="number" name="cost"/>
                       </td>
                   </tr>
<%}%>
</table> 
