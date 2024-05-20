


<%@ include file="../init.jsp"%>





<%
    int countColumn = 0;
    String strutsPath = "/ase/inventorytypetaxdiscount_action";
    
    actionURL.setParameter("CMD", "deleteInventoryPolicy");
    actionURL.setParameter("ENTITY", InventoryTypeConfig.class.getName());

    DynamicQuery dynamicQuery = InventoryTypeConfigLocalServiceUtil.dynamicQuery();
    List<InventoryTypeConfig> inventoryTypeConfigList = (List) InventoryTypeConfigLocalServiceUtil.dynamicQuery(dynamicQuery);

    renderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    renderURL.setParameter("mvcPath", "/inventorytypetaxdiscount/inventorytypetaxdiscount_form.jsp");
    renderURL.setParameter("CMD", "updateInventoryPolicy");
    renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">


var inventoryIndexPolicyName = new Map();

<%	

	out.println(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		
		String stateAff=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getState();
		for(InventoryTypeConfig inventoryTypeConfig: inventoryTypeConfigList)
		{
			String policyName = "";
			Long policyId=new Long(0);
			List<TaxTypes> taxtypes = InventoryTypeConfigLocalServiceUtil.getStateTaxTypesByInventoryTypeIndex(inventoryTypeConfig.getInventoryTypeIndex());
			for(TaxTypes taxTypes : InventoryTypeConfigLocalServiceUtil.getStateTaxTypesByInventoryTypeIndex(inventoryTypeConfig.getInventoryTypeIndex()))
			{
			    if(taxTypes.getState().equals(stateAff)){
					policyName = taxTypes.getName();
					policyId = taxTypes.getTaxTypeIndex();
					break;
				}
			}
			if("".equals(policyName)){
				TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeConfig.getInventoryTypeIndex());
				if(null!=taxTypes){
					policyName = taxTypes.getName();
					policyId = taxTypes.getTaxTypeIndex();
				}
			}%>	
			
			inventoryIndexPolicyName.set("<%=inventoryTypeConfig.getInventoryTypeIndex()%>","<%=policyId%>"+","+"<%=policyName%>");
			<%
		}
	}
	else{
		for(InventoryTypeConfig inventoryTypeConfig: inventoryTypeConfigList){
			TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeConfig.getInventoryTypeIndex());
			String policyName = "";
			String policyId="";
			if(null!=taxTypes){
				policyId = "|"+taxTypes.getTaxTypeIndex();
				policyName ="|"+taxTypes.getName();
			}
		   List<TaxTypes> taxtypesList = InventoryTypeConfigLocalServiceUtil.getStateTaxTypesByInventoryTypeIndex(inventoryTypeConfig.getInventoryTypeIndex());
			for(TaxTypes stateTaxTypes : taxtypesList)
			{
				policyId =policyId+"|"+stateTaxTypes.getTaxTypeIndex();
				policyName =policyName+"|"+stateTaxTypes.getName();   
			}
			%>	
			inventoryIndexPolicyName.set("<%=inventoryTypeConfig.getInventoryTypeIndex()%>","<%=policyId.replaceFirst("\\|","")%>"+","+"<%=policyName.replaceFirst("\\|","")%>");
			
		<%
		}
	}
	
			String invSalesConfigAddButton = "false";
			if(isShowable("invSalesConfigAddButton"))
			{
				invSalesConfigAddButton = "true";
			}
		
%>


function createURL(inventoryTypeIndex){
	var url = '<%=renderURL%>' + '&' + '<%=plns%>' + 'recId='+ configIndex;
	modalPopup('Inventory Type Details', url);
}
function getTaxPolicy(inventoryTypeIndex){	
	console.log(inventoryTypeIndex +" "+ inventoryIndexPolicyName.get(inventoryTypeIndex));
	var string = inventoryIndexPolicyName.get(inventoryTypeIndex);
	var url = "";
	if(inventoryTypeIndex!=null && typeof inventoryTypeIndex !== 'undefined' && string!=""){
  	var strArr = string.split(",");
	var strIndex = strArr[0].split("|");
	var strName = strArr[1].split("|");
		for(i in strIndex){
	         if(url === "")
			 {
				 url= returnRenderURL(strIndex[i],strName[i]);
			 }
			 else{
				  url=url+","+returnRenderURL(strIndex[i],strName[i]);
			 }
		}		
	}
	return url;
}

function returnRenderURL(dataValue,policyName)
	{
		<%
        long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, "TaxTypes_WAR_productcatalog");
        PortletURL url = PortletURLFactoryUtil.create(request, "TaxTypes_WAR_productcatalog", plidVal, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/taxtypes/taxtypes_form.jsp");
            url.setParameter("CMD", "edit");
        	url.setParameter("fromInventorySales","true");
        	url.setWindowState(LiferayWindowState.POP_UP);
			url.setParameter("recId","dataValue");

        %>
        var url='<%=url%>';
        url = url.replace('dataValue', dataValue);
		return '<a name="inventorytypetaxdiscount" href="javascript:displayPage(\'' + url + '\',\'inventorytypetaxdiscount-content-panel\');"><i class="fa-solid fa-pen pr-1"></i>' + policyName + '</a>';
	}
	
</script>

<alepo-datatable:datatable tableIdentifier="oTableInventoryTypeConfig" 
		datatableColumns="
				checkbox,
				table.inventoryTypeConfig.configIndex,
				table.inventoryTypeConfig.inventorySalesConfigName@inventoryType_inventorySalesConfigName,
				table.inventoryType.inventoryTypeName,
				table.discountPolicies.discountPolicyName,
				table.inventoryTypeConfig.globalTaxPolicyIndex,
				table.inventoryTypeConfig.stateTaxPolicyIndex,
				table.inventoryTypeConfig.inventoryTypeIndex,
				TAXPOLICY@TAX_POLICY" 
		queryId="inventorytypeconfig.list" 
		entityClass="<%=InventoryTypeConfig.class.getName()%>"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		addMvcPath="/inventorytypetaxdiscount/inventorytypetaxdiscount_form.jsp"
		updateMvcPath="/inventorytypetaxdiscount/inventorytypetaxdiscount_form.jsp"
		deleteCMD="deleteInventoryPolicy"
		languageKeyPrefix="INVENTORYTYPESTAXDISCOUNT" 
		hidddenColumnsIndex="1,5,6,7"
		deleteVisible="true" 
		addVisible="<%=invSalesConfigAddButton%>"
		showUpdateLink="true"
		linkColumnIndex="2"
		deleteKeyColumnIndex="1" 
		addUpdateWithPopup="false">
		<fnrender columnIndex="8"> 
			return getTaxPolicy(row['inventoryTypeIndex']);
		</fnrender>
</alepo-datatable:datatable>