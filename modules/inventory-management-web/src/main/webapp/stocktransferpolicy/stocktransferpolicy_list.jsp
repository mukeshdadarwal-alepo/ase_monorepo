<%@page import="com.liferay.portal.kernel.util.HtmlUtil"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.alepo.product.ase.common.utils.LiferayExtensionHelper"/>
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.ArrayList"/>

<%
	String strutsPath="/ase/stocktransfer_view";
	PortletURL generateStockNote = renderResponse.createActionURL();
	generateStockNote.setParameter("CMD", "generateStockTransferNote");
	generateStockNote.setParameter("struts_action", strutsPath);
	
	StringBuilder pushVariables = new StringBuilder("appFilter=");

	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null)
    {
	    pushVariables.append(",table.STOCKTRANSFERPOLICY.AFFILIATEINDEX:0,table.STOCKTRANSFERPOLICY.AFFILIATEINDEX:-1:or");
	}
	else
	{
		pushVariables.append(",table.STOCKTRANSFERPOLICY.AFFILIATEINDEX:0");
	}
	StringBuilder searchColumns = new StringBuilder("table.STOCKTRANSFERPOLICY.STOCKTRANSFERPOLICYNAME");
	
	renderURL.setParameter("struts_action", "/ase/stocktransferpolicy_view");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("policyIndex", "policyIndex_Val");
	
	
%>


<script type="text/javascript">
 function createLink(policyIndex,policyName){
	var url ='<%=renderURL%>';
	url=url.replace("policyIndex_Val",policyIndex+"");
    return '<a href='+url+'>'+policyName+'</a>';
 }
 </script>	

 
<alepo-datatable:datatable tableIdentifier="oTableStockTransferPolicy"  
  datatableColumns="
    table.STOCKTRANSFERPOLICY.POLICYINDEX,
    table.STOCKTRANSFERPOLICY.STOCKTRANSFERPOLICYNAME,
    table.STOCKTRANSFERPOLICY.DESCRIPTION,
    table.STOCKTRANSFERPOLICY.ALLOWOUTSIDEHIERARCHY,
    table.STOCKTRANSFERPOLICY.AFFILIATEINDEX,
	checkBox"
  searchColumns="<%=searchColumns.toString()%>"
  queryId="STOCKTRANSFERPOLICY.LIST"   
  pushVariables="<%=pushVariables.toString()%>"
  sortedColumnIndex="1"
  aaSorting='[[0, "asc" ]]'
  languageKeyPrefix="STOCKTRANSFERPOLICY"
  addUpdateWithPopup="false"
  entityClass="<%=StockTransferPolicy.class.getName()%>"
  addVisible="true"
  deleteVisible="true"
  hidddenColumnsIndex="0,3,4" deleteCMD="deleteStockTransferPolicy">
  <fnrender columnIndex="1"> 
  return createLink(oObj.aData[0],oObj.aData[1]);
  </fnrender>
  <actionHTML>
    </actionHTML> 
</alepo-datatable:datatable>

