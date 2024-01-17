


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
	downloadURL.setParameter("CMD", "downloadFile");
	
    renderURL.setParameter("mvcPath", "/ase/inventoryreturn_action");
    renderURL.setParameter("CMD", "return");
    renderURL.setParameter("ENTITY", DispatchOrder.class.getName());
    
%>
<script type="text/javascript">

function downloadReciept(dispatchOrderIndex){
		window.open('<%=downloadURL%>&dispatchOrderIndex='+dispatchOrderIndex);
		return false;
    }
    
function goToReturn(dispatchOrderIndex){
	var url='<%=renderURL%>&dispatchOrderIndex='+dispatchOrderIndex;
	return '<a href="' + url + '">Return</a>';
}
</script>

         <alepo-datatable:datatable tableIdentifier="oTableDisaptchOrder" 
		datatableColumns="
				table.dispatchorder.dispatchorderindex,
				table.affiliates.affiliatename,
				table.user_.screenname,
				table.dispatchorder.customername,
				table.dispatchorder.customermobile,
				[cf]table.dispatchorder.taxtotal,
				[cf]table.dispatchorder.discounttotal,
				[cf]table.dispatchorder.costtotal,
				[cf]table.dispatchorder.totalpayable,
				table.dispatchorder.dispatchdate,
				table.dispatchorder.downloadfilepath,
				Action,
				Download" 
		searchColumns="
		table.dispatchorder.dispatchorderindex,
		table.dispatchorder.customername,
		table.dispatchorder.customermobile,
	    table.affiliates.affiliatename,
		table.user_.screenname,
	    [d]table.dispatchorder.dispatchdate
		"
		queryId="dispatchorder.list"
		aaSorting="[[ 9, 'desc' ]]" 
		languageKeyPrefix="DISPATCHORDER"
		pushVariables="<%=pushVariables%>"
		entityClass="" 
		hidddenColumnsIndex="3,4,5,6,7,10" 
		deleteVisible="false" 
		addVisible="false" 
		addUpdateWithPopup="false">
		
		<fnrender columnIndex="11"> 
			return goToReturn(row['dispatchorderindex']);
		</fnrender>
		<fnrender columnIndex="12"> 
			return '<a href="javascript: ;;"  onclick="downloadReciept(\''+ row['dispatchorderindex'] + '\');" > Download </a>';
		</fnrender>
</alepo-datatable:datatable>