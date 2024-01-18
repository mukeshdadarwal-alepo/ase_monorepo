





<%@ include file="../init.jsp"%>






<%
	String strutsPath="/ase/stocktransfer_view";
	PortletURL generateStockNote = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	generateStockNote.setParameter("CMD", "generateStockTransferNote");
	generateStockNote.setParameter("mvcPath", strutsPath);
	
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
	
	renderURL.setParameter("mvcPath", "/stocktransferpolicy/view.jsp");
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
	addMvcPath=""
	updateMvcPath=""
  addVisible="true"
  deleteVisible="true"
  deleteKeyColumnIndex="1"
  hidddenColumnsIndex="1,4,5" deleteCMD="deleteStockTransferPolicy">
  <fnrender columnIndex="2"> 
  return createLink(row['POLICYINDEX'],row['STOCKTRANSFERPOLICYNAME']);
  </fnrender>
  <actionHTML>
    </actionHTML> 
</alepo-datatable:datatable>