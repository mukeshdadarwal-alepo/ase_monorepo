<%@ include file="../init.jsp"%>

<%
	String strutsPath="/ase/stocktransfer_view";
	PortletURL deleteStockPolicy = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	deleteStockPolicy.setParameter("CMD", "deleteStockTransferPolicy");
	deleteStockPolicy.setParameter("mvcPath", strutsPath);
	deleteStockPolicy.setParameter("primaryKey", "primaryKey_val");

	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
	long policyIndex=GetterUtil.getLong((String) request.getParameter("policyIndex"), 0);
	long airtimeReversalPolicyIndex=GetterUtil.getLong((String) request.getParameter("airtimeReversalPolicyIndex"), 0);

  	String queryUserFilter="affiliateIndex="+affiliateIndex+",policyIndex="+policyIndex+",airtimeReversalPolicyIndex="+airtimeReversalPolicyIndex;
	List<StockTransferPolicy> stockTransferList = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyByAffiliate(affiliateIndex);

	renderURL.setParameter("mvcPath", "/stocktransferpolicy/stocktransferpolicy_edit.jsp");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("policyIndex", "policyIndex_Val");
	renderURL.setParameter("affiliateIndex", affiliateIndex+"");
	renderURL.setParameter("requestType", "type");
	PortletURL renderURL1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL1.setParameter("mvcPath", "/airtimeReversalPolicy/airtimeReversalPolicy_edit.jsp");
	renderURL1.setWindowState(LiferayWindowState.NORMAL);
	renderURL1.setParameter("CMD", "edit");
	renderURL1.setParameter("policyIndex", "policyIndex_Val");
	renderURL1.setParameter("affiliateIndex", affiliateIndex+"");
	renderURL1.setParameter("requestType", "type");
 
  PortletURL actionURL1 =PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURL1.setParameter("CMD", "deleteAirtimereversalpolicy"); 
	actionURL1.setParameter("ENTITY", AirTimeReversalPolicy.class.getName());
	String url = actionURL1.toString();
  url = url.replace("affiliate-overriden-sale-policy","airtime-reversal-policy");
	url = url.replaceAll("stocktransferpolicy_WAR_inventorymanagement5231","airtimereversalpolicy_WAR_resellermanagement5231");
 
  ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "AFFILIATEPOLICY.LIST");
%>


<script type="text/javascript">
function goToAffiliateAccountPageUrl()
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231")%>');
		url.setPortletId('affiliates_WAR_resellermanagement5231');
		url.setParameter("mvcPath", "/affiliates/view.jsp");
		url.setParameter("CMD","form");
		url.setParameter("recId",<%=affiliateIndex%>);
		url.setPortletMode("view");
		url.setWindowState("normal");
		window.location = url.toString();
	}

 function deletePolicy(policyIndex)
 {
	deleteAction(policyIndex,function(error,data){
		if(error){
			console.log('error:',error);
		}
		var boundary = $(oTableStockTransferPolicy).parent().parent();
					if(data.statusCode==0){
				$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
			}else{
				$(boundary).before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');	
			}
		goToAffiliateAccountPageUrl();
		return false;
	});
 
 }
 function deleteAction(policyIndex,callback)
 { 
	var deleteStockPolicy = '<%=deleteStockPolicy%>';
	deleteStockPolicy = deleteStockPolicy.replace('primaryKey_val',policyIndex+"");
	var cnf = confirm("Are you sure to delete?");
	if(cnf){
	processAjaxPostRequest(deleteStockPolicy,"",function(error,data){
			if(error){
				console.log('error:',error);
			}
			callback(error,data);
	});
    	}
 }
 
function deleteAirtimeReversalPolicy(element){
			var postData = {operationIdentifer:'processMultiple',processParamName:'deleteItem',deleteItem:element};
			var url = '<%=url%>';
			var actionHTML ="";
			$.ajax({
				url:  url,
				type: 'POST',
				dataType: 'json',
				data:postData,
				beforeSend: function(){
					$('.response').remove();
					var cnf = confirm("Are you sure to delete?");
					if(cnf)
						return true;
					return false;
				},
				success:    function(data) {
					if(data.statusCode == 0)
					{
					   $('.customtabs').html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
						$('.actions').html(actionHTML);
						$(".ui-dialog-titlebar-close").click();	
					}
					else
					{
						$('#alepo-affiliatepolicy-fm').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
						$('.actions').html(actionHTML);
					}
					
				},
				error: function(data)
				{
					$('#alepo-affiliatepolicy-fm').before('<span class="response portlet-msg-error"> Unkown Error </span>');
					$('.actions').html(actionHTML);
				}
				
			});
     
}

 function createLink(policyIndex,policyName,policyType,type)
 {
	var url ='<%=renderURL%>';
	if(policyType === "Airtime Reversal Policy"){ 
		url ='<%=renderURL1%>';
		url = url.replace("affiliate-overriden-sale-policy","affiliate-overriden-reversal-policy");
		url = url.replaceAll("stocktransferpolicy_WAR_inventorymanagement5231","airtimereversalpolicy_WAR_resellermanagement5231");
		url = url.replaceAll("_policyIndex","_recId");
	}

	var deleteStockPolicy ='<%=deleteStockPolicy%>';
	url = url.replace("policyIndex_Val",policyIndex+""); 

	if(type === "Override")
	{
		url=url.replace("type",type);
		
		return '<a href='+url+'>Override</a>';
	}
	url=url.replace("type",type);
	 
	if(policyType === "Airtime Reversal Policy")
    	return '<a href='+url+'>update</a>/<a href="javascript:;;" onClick="deleteAirtimeReversalPolicy('+policyIndex+');">delete</a>';
  	else
    	return '<a href='+url+'>update</a>/<a href="#" onClick="return deletePolicy('+policyIndex+')">delete</a>';
 }

<alepo-datatable:datatable tableIdentifier="oTablehistoryLog"  
  datatableColumns="
  table.t1.policyIndex,
  table.t1.type,
  table.t1.policyname,
  table.t1.description,
  table.t1.affiliateIndex,
  Override"
  queryId="AFFILIATEPOLICY.LIST"
  aaSorting='[[0, "asc" ]]'
  languageKeyPrefix=""
  entityClass="<%=StockTransferPolicy.class.getName()%>"
  processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
  addVisible="false"
  deleteVisible="false"
  hidddenColumnsIndex="0,4">

  <fnrender columnIndex=""> 
	if(row['affiliateIndex'] === '0')
	{
		return createLink(row['policyIndex'],row['policyname'],row['type'],"Override");
	}
	else
	{
		return createLink(row['policyIndex'],row['policyname'],row['type'],"Update");
	}	                  		        
  </fnrender>
</alepo-datatable:datatable>
