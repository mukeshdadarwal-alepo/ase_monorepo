


<%@ include file="../init.jsp"%>



<%
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) {
		pushVariables += "appFilter=table.dispatchorder.affiliateIndex:" + loggedInAffiliateIndex;
	}
	ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	String strutsPath="/ase/dispatchorder_action";
	downloadURL.setParameter("mvcPath", strutsPath);
	downloadURL.setParameter("CMD", "downloadRefundFile");
	
    renderURL.setParameter("mvcPath", "/ase/inventoryreturn_action");
    renderURL.setParameter("CMD", "return");
    renderURL.setParameter("ENTITY", DispatchOrder.class.getName());
    
%>
<script type="text/javascript">

function downloadReciept(returnIndex){
		window.open('<%=downloadURL%>&returnIndex='+returnIndex)
		return false;
    }
    
</script>

         <alepo-datatable:datatable tableIdentifier="oTableDisaptchOrder" 
		datatableColumns="
				table.salesreturn.returnIndex,
				table.dispatchorder.dispatchorderindex,
				table.affiliates.affiliatename,
				[cf]table.salesreturn.refundTotal,
				table.user_.screenname,
				table.dispatchorder.customername,
				table.dispatchorder.customermobile,
				table.salesreturn.downloadfilepath,
				Download" 
		searchColumns="
		table.dispatchorder.dispatchorderindex,
		table.dispatchorder.customername,
		table.dispatchorder.customermobile,
	    table.affiliates.affiliatename,
		table.user_.screenname,
	    [d]table.salesreturn.dateOfReturn"
		queryId="SALESORDERRETURN.LIST"
		aaSorting="[[ 0, 'desc' ]]" 
		languageKeyPrefix="INVENTORYSALESRETURN"
		pushVariables="<%=pushVariables%>"
		entityClass="" 
		hidddenColumnsIndex="1,7" 
		deleteVisible="false" 
		addVisible="false" 
		addUpdateWithPopup="false">
		
		<fnrender columnIndex="8"> 
			return '<a href="javascript: ;;"  onclick="downloadReciept(\''+ row['returnIndex'] + '\');" > Download </a>';
		</fnrender>
</alepo-datatable:datatable>