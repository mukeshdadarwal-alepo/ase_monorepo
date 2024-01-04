<jsp:directive.page isELIgnored="false" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="java.util.Map" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil" />
<jsp:directive.page import= "com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"/>
<alepo-core:help name="inventoryDefinition-guide"/>
<%
    int countColumn = 0;
    String strutsPath = "/ase/inventorytypetaxdiscount_action";
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "deleteInventoryPolicy");
    actionURL.setParameter("ENTITY", InventoryTypeConfig.class.getName());
    
    renderURL = renderResponse.createRenderURL();
    renderURL.setParameter("struts_action", strutsPath);
    renderURL.setParameter("CMD", "updateInventoryPolicy");
    renderURL.setWindowState(LiferayWindowState.EXCLUSIVE);
%>
<script type="text/javascript">


var inventoryIndexPolicyName = new Map();

<%	

	out.println(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		
		String stateAff=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getState();
		for(InventoryTypeConfig inventoryTypeConfig: InventoryTypeConfigServiceUtil.getAllInventoryTypeConfig())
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
		for(InventoryTypeConfig inventoryTypeConfig: InventoryTypeConfigServiceUtil.getAllInventoryTypeConfig()){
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
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "TaxTypes_WAR_productcatalog5231")%>');
		url.setPortletId('TaxTypes_WAR_productcatalog5231');
		url.setParameter("CMD","edit");
		url.setParameter("fromInventorySales","true");
		url.setPortletMode("view");
		url.setParameter("struts_action","/ase/taxtypes_action");
		url.setParameter("recId",dataValue);		


		return '<a name="inventorytypetaxdiscount" href="javascript:displayPage(\'' + url + '\',\'inventorytypetaxdiscount-content-panel\');">' + policyName + '</a>';
	}
	
</script>

<alepo-datatable:datatable tableIdentifier="oTableInventoryTypeConfig" 
		datatableColumns="
				table.inventoryTypeConfig.configIndex,
				table.inventoryTypeConfig.inventorySalesConfigName@inventoryType_inventorySalesConfigName,
				table.inventoryType.inventoryTypeName,
				table.discountPolicies.discountPolicyName,
				table.inventoryTypeConfig.globalTaxPolicyIndex,
				table.inventoryTypeConfig.stateTaxPolicyIndex,
				table.inventoryTypeConfig.inventoryTypeIndex,
				TAXPOLICY@TAX_POLICY,
				checkbox" 
		queryId="inventorytypeconfig.list" 
		entityClass="<%=InventoryTypeConfig.class.getName()%>" 
		deleteCMD="deleteInventoryPolicy" 
		languageKeyPrefix="INVENTORYTYPESTAXDISCOUNT" 
		hidddenColumnsIndex="0,4,5,6"
		deleteVisible="true" 
		addVisible="<%=invSalesConfigAddButton%>"
		showUpdateLink="true" 
		addUpdateWithPopup="false">
		<fnrender columnIndex="7"> 
			return getTaxPolicy(oObj.aData[6]);
		</fnrender>
</alepo-datatable:datatable>