<%@ include file="../init.jsp"%>
<%
	StringBuilder pushVariables = new StringBuilder("appFilter=");

	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null)
    {
	    pushVariables.append(",table.STOCKTRANSFERPOLICY.AFFILIATEINDEX:0,table.STOCKTRANSFERPOLICY.AFFILIATEINDEX:-1:or");
	}
	else
	{
		pushVariables.append(",table.STOCKTRANSFERPOLICY.AFFILIATEINDEX:0");
	}
	StringBuilder searchColumns = new StringBuilder("table.STOCKTRANSFERPOLICY.STOCKTRANSFERPOLICYNAME");
	renderURL.setParameter("mvcPath", "/stocktransferpolicy/stocktransferpolicy_edit.jsp");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("policyIndex", "policyIndex_Val");
%>

<script type="text/javascript">
 function createLink(policyIndex,policyName){
	var url ='<%=renderURL%>';
	url=url.replace("policyIndex_Val",policyIndex+"");
    return '<a href='+url+'><i class="fa-solid fa-pen pr-1"></i>'+policyName+'</a>';
 }
 </script>	

<alepo-datatable:datatable tableIdentifier="oTableStockTransferPolicy"  
  datatableColumns="
    checkBox,
    table.STOCKTRANSFERPOLICY.POLICYINDEX,
    table.STOCKTRANSFERPOLICY.STOCKTRANSFERPOLICYNAME,
    table.STOCKTRANSFERPOLICY.DESCRIPTION,
    table.STOCKTRANSFERPOLICY.ALLOWOUTSIDEHIERARCHY,
    table.STOCKTRANSFERPOLICY.AFFILIATEINDEX"
  searchColumns="<%=searchColumns.toString()%>"
  queryId="STOCKTRANSFERPOLICY.LIST"   
  pushVariables="<%=pushVariables.toString()%>"
  sortedColumnIndex="2"
  aaSorting='[[1, "asc" ]]'
  languageKeyPrefix="STOCKTRANSFERPOLICY"
  addUpdateWithPopup="false"
  entityClass="<%=StockTransferPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/stocktransferpolicy/stocktransferpolicy_form.jsp"
  addVisible="true"
  deleteVisible="true"
  deleteKeyColumnIndex="1"
  hidddenColumnsIndex="1,4,5" deleteCMD="deleteStockTransferPolicy">
  <fnrender columnIndex="2"> 
    return createLink(row['POLICYINDEX'],row['STOCKTRANSFERPOLICYNAME']);
  </fnrender>

  
</alepo-datatable:datatable>