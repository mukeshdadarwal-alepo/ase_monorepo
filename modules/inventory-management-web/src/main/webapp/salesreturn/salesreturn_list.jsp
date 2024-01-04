<jsp:directive.page isELIgnored="false" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="java.util.Map" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil" />
<%
	RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
	String pushVariables="";
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	if (loggedInAffiliateIndex > 0) {
		pushVariables += "appFilter=table.dispatchorder.affiliateIndex:" + loggedInAffiliateIndex;
	}
	ResourceURL downloadURL = renderResponse.createResourceURL();
	String strutsPath="/ase/dispatchorder_action";
	downloadURL.setParameter("struts_action", strutsPath);
	downloadURL.setParameter("CMD", "downloadRefundFile");
	
    renderURL.setParameter("struts_action", "/ase/inventoryreturn_action");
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
			return '<a href="javascript: ;;"  onclick="downloadReciept(\''+ oObj.aData[0] + '\');" > Download </a>';
		</fnrender>
</alepo-datatable:datatable>