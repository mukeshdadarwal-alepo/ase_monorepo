<%@page import="com.liferay.portal.kernel.util.HtmlUtil"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.alepo.product.ase.common.utils.LiferayExtensionHelper"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.utils.SqlQueriesUtil"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page  import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page  import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<%
	String strutsPath="/ase/stocktransfer_view";
	PortletURL deleteStockPolicy = renderResponse.createActionURL();
	deleteStockPolicy.setParameter("CMD", "deleteStockTransferPolicy");
	deleteStockPolicy.setParameter("struts_action", strutsPath);
	deleteStockPolicy.setParameter("primaryKey", "primaryKey_val");

	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
	long policyIndex=GetterUtil.getLong((String) request.getParameter("policyIndex"), 0);
	long airtimeReversalPolicyIndex=GetterUtil.getLong((String) request.getParameter("airtimeReversalPolicyIndex"), 0);
	StringBuilder pushVariables = new StringBuilder("appFilter=");

  String queryId = "AFFILIATEPOLICY.LIST";
  String queryUserFilter="affiliateIndex="+affiliateIndex+",policyIndex="+policyIndex+",airtimeReversalPolicyIndex="+airtimeReversalPolicyIndex;
	List<StockTransferPolicy> stockTransferList = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyByAffiliate(affiliateIndex);

	renderURL.setParameter("struts_action", "/ase/stocktransferpolicy_view");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("policyIndex", "policyIndex_Val");
	renderURL.setParameter("affiliateIndex", affiliateIndex+"");
	renderURL.setParameter("requestType", "type");
	PortletURL renderURL1 = renderResponse.createRenderURL();
	renderURL1.setParameter("struts_action", "/ase/airtimereversalpolicy_action");
	renderURL1.setWindowState(LiferayWindowState.NORMAL);
	renderURL1.setParameter("CMD", "edit");
	renderURL1.setParameter("policyIndex", "policyIndex_Val");
	renderURL1.setParameter("affiliateIndex", affiliateIndex+"");
	renderURL1.setParameter("requestType", "type");
 
  PortletURL actionURL1 =renderResponse.createActionURL();
	actionURL1.setParameter("struts_action", "/ase/airtimereversalpolicy_action"); 
	actionURL1.setParameter("CMD", "deleteAirtimereversalpolicy"); 
	actionURL1.setParameter("ENTITY", AirTimeReversalPolicy.class.getName());
	String url = actionURL1.toString();
  url = url.replace("affiliate-overriden-sale-policy","airtime-reversal-policy");
	url = url.replaceAll("stocktransferpolicy_WAR_inventorymanagement5231","airtimereversalpolicy_WAR_resellermanagement5231");
 
  ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "AFFILIATEPOLICY.LIST");
%>


<script type="text/javascript">
function goToAffiliateAccountPageUrl()
	{
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231")%>');
		url.setPortletId('affiliates_WAR_resellermanagement5231');
		url.setParameter("struts_action","/ase/affiliates_view");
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
 
 var oTablehistoryLog;
	jQuery(document).ready(function() {
 	TableToolsInit.sSwfPath = '/wintersky-theme/javascript/ase/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTablehistoryLog = jQuery('#alepo-affiliatepolicy-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"bFilter": false,			
			"fnServerData": function ( sSource, aoData, fnCallback ) {    
				aoData.push( 
            {"name": "queryId", "value": '<%=queryId%>'},
            {"name": "replaceValues",	"value": "<%=queryUserFilter%>"}
						);
				jQuery.getJSON( sSource, aoData, function (json) {
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],			
			"aoColumnDefs": [
								{"sName" : "table.t1.policyIndex", "bVisible": false, "bSortable": false,  "aTargets": [0]},
								{"sName" : "table.t1.type", "bVisible": true, "bSortable": false,  "aTargets": [1]},
 		            {"sName" : "table.t1.policyname", "bVisible": true, "bSortable": false, "aTargets": [2]},                                
								{"sName" : "table.t1.description", "bVisible": true, "bSortable": false,  "aTargets": [3]},
								{"sName" : "table.t1.affiliateIndex", "bVisible": false, "bSortable": false, "aTargets": [4]},
                {"sName" : "override", "bVisible": true, "bSortable": false, "aTargets": [5],
										"fnRender": function ( oObj ) {										
										      if(oObj.aData[4] === '0')
	                    	      return createLink(oObj.aData[0],oObj.aData[2],oObj.aData[1],"Override");
    	                    else
	                  		        return createLink(oObj.aData[0],oObj.aData[2],oObj.aData[1],"update");
										}
                }
				     		]
		});
	});
 </script>

<form id="alepo-affiliatepolicy-fm" class="alepo-affiliatepolicy-list">
<fieldset><legend >List</legend>
<table id="alepo-affiliatepolicy-table" class="taglib-search-iterator">
	<thead>
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="POLICY_INDEX" /></th>
			<th><liferay-ui:message key="POLICY_TYPE" /></th>
			<th><liferay-ui:message key="POLICY_NAME" /></th>
			<th><liferay-ui:message key="DESCRIPTION" /></th>
			<th><liferay-ui:message key="AFFILIATE_INDEX" /></th>
			<th><liferay-ui:message key="OVERRIDE" /></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="13" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</fieldset>
</form>