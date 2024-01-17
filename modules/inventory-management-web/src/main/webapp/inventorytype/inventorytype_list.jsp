<jsp:directive.include file="../init.jsp" />
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>

<%
    int countColumn = 0;
    String categoryName = null;
    Map<String, String> categories = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryCategories");
    Map<String, String> subcategories = ConfUtil.getConfiguration("admin", "", "InventorySubCategories");
    Map<String, String> inventoryStatusList = ConfUtil.getConfiguration("admin", "", "InventoryStatus");
    StringBuilder categoriesString = new StringBuilder();
    categoriesString.append("=ALL");
    for (Map.Entry<String, String> entry : categories.entrySet())
    {
        String categoryNameInner = entry.getValue().substring(0, entry.getValue().indexOf(":"));
        categoriesString.append(",");
        
        categoriesString.append(entry.getKey());
        categoriesString.append("=");
        categoriesString.append(categoryNameInner);
    }
	String isAutoAcceptFilter = "=Both,1=True,0=False";
%>
<script type="text/javascript">


var categoryMap = new Array();	
var subcategoryMap = new Array();
var inventoryMap = new Array();
<%if (categories != null)
            {
                Iterator<String> iter = categories.keySet().iterator();
                while (iter.hasNext())
                {
                    String key = iter.next();%>
	categoryMap['<%=key%>']='<%=categories.get(key).split(":")[0]%>';     
<%}
            }%>
<%if (subcategories != null)
            {
                Iterator<String> iter = subcategories.keySet().iterator();
                while (iter.hasNext())
                {
                    String key = iter.next();%>
subcategoryMap['<%=key%>']='<%=subcategories.get(key)%>';     
<%}
            }%>
	function createURL(inventoryTypeIndex){
		var url = '<%=renderURL%>' + '&' + '<%=plns%>' + 'recId='+ inventoryTypeIndex;
		modalPopup('Inventory Type Details', url);
		
	}
<%if (inventoryStatusList != null)
            {
                Iterator<String> iter = inventoryStatusList.keySet().iterator();
                while (iter.hasNext())
                {
                    String key = iter.next();%>
inventoryMap['<%=key%>']='<%=inventoryStatusList.get(key).split(",")[0]%>'; 
<%}
            }%>


function onSuccessExecute(data){
	oTableInventoryType.draw(true);
}
		
function getInventorySubType(InventorySubType) {	
	return  subcategoryMap[InventorySubType];	
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableInventoryType" 
		datatableColumns="
				checkbox,
				table.inventorytype.inventoryTypeIndex,
				table.inventorytype.inventoryTypeName,
				table.inventorytype.description,
				table.systemconfigurations.configvalue@InventoryType,
				table.inventorytype.InventorySubType,
				table.inventorytype.QuarantinePeriod,
				table.inventorytype.DepletionalertThreshold,
				table.inventorytype.inputDataLabel1,
				table.inventorytype.inputDataLabel2,
				table.inventorytype.inputDataLabel3,
				table.inventorytype.inputDataLabel4,
				table.inventorytype.inputDataLabel5,
				table.inventorytype.inputDataLabel6,
				table.inventorytype.inputDataLabel7,
				table.inventorytype.inputDataLabel8,
				table.inventorytype.inputDataLabel9,
				table.inventorytype.inputDataLabel10,
				table.inventorytype.inputDataLabel11,
				table.inventorytype.inputDataLabel12,
				table.inventorytype.inputDataLabel13,
				table.inventorytype.inputDataLabel14,
				table.inventorytype.inputDataLabel15,
				table.inventorytype.inputDataLabel16,
				table.inventorytype.inputDataLabel17,
				table.inventorytype.inputDataLabel18,
				table.inventorytype.inputDataLabel19,
				table.inventorytype.inputDataLabel20,
				table.inventorytype.inputDataLabel21,
				table.inventorytype.inputDataLabel22,
				table.inventorytype.inputDataLabel23,
				table.inventorytype.inputDataLabel24,
				table.inventorytype.inputDataLabel25,
				table.inventorytype.inputDataLabel26,
				table.inventorytype.inputDataLabel27,
				table.inventorytype.InputDataLabel28,
				table.inventorytype.inputDataLabel29,
				table.inventorytype.inputDataLabel30,
				[cf]table.inventorytype.cost,
				table.inventorytype.totalCapacity,
				table.inventorytype.isAutoAccept"
		searchColumns="
				table.inventorytype.inventoryTypeName,
				table.systemconfigurations.configkey@InventoryType,
				table.inventorytype.isAutoAccept" 
		queryId="inventorytype.list" 
		entityClass="<%=InventoryType.class.getName()%>"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		addMvcPath="/inventorytype/inventorytype_form.jsp"
		updateMvcPath="/inventorytype/inventorytype_form.jsp" 
		deleteCMD="deleteInventoryTypes" 
		languageKeyPrefix="INVENTORYTYPES" 
		hidddenColumnsIndex="1,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,40" 
		linkColumnIndex="2"
		deleteKeyColumnIndex="1"
		deleteVisible="true" 
		addVisible="true" 
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		usePostMethod="true">

    <searchColumnCriterias columnName="table.systemconfigurations.configkey">
    </searchColumnCriterias>

    <searchColumnValues columnName="table.systemconfigurations.configkey">
        <%=categoriesString.toString()%>
    </searchColumnValues>
	
	<searchColumnCriterias columnName="table.inventorytype.isAutoAccept">		
    </searchColumnCriterias>

	<searchColumnValues columnName="table.inventorytype.isAutoAccept">
		<%=isAutoAcceptFilter%>
    </searchColumnValues>
	
	<fnrender columnIndex="5">
        return getInventorySubType(row['InventorySubType'])
    </fnrender>
    <fnrender columnIndex="4">
        return row['configvalue@InventoryType']!=null ?row['configvalue@InventoryType'].substring(0,row['configvalue@InventoryType'].indexOf(":")) : "";
    </fnrender>
    <fnrender columnIndex="40">
		return capitalize(row['isAutoAccept']);       
	   </fnrender>
</alepo-datatable:datatable>