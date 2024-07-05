


<%@ include file="../init.jsp"%>

<%
	long timeStamp=new Date().getTime();
	Map<String,String> confMap=SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryReturnReason");
	PortletURL processRefundURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	processRefundURL.setParameter("mvcPath", "/airtimereversal/airtimereversal_list.jsp");
	processRefundURL.setParameter("CMD", "reverseAirtime");
	request.setAttribute("processRefundURL",processRefundURL);
	request.setAttribute("confMap",confMap);
	
	String data = request.getParameter("dispatchOrderItem");
%>

<script type="text/javascript">
	var ctxPath='<%=ctxPath%>';
	var processRefundURL='<%=processRefundURL.toString()%>'
</script>
<script>

$(document).ready(function(){
	});

	function processRefund(){
		try{
			$("#update-button").css("display","none");
			
			var dispatchItemIndex = $('[name=dispatchDetailsId]').val();
			var remarks = "";
			
			remarks = $('[name=remark]').val();
			console.log('Return Data',dispatchItemIndex,'Return Remarks',remarks);
			$.ajax({
				type: "POST",
				url: processRefundURL,
				dataType: 'json',
				data: {'dispatchItemIndex':dispatchItemIndex,'remarks':remarks},
				beforeSend: function()
				{
				},
				success: function(data)
				{
					
					console.log('Success');
					if(data.statusCode == 0){
					   parent.oTableDispatchOrder.draw(true);
					   showSuccessAlert('#return-inventory-fm',data.statusText);
					}
					else{
						showErrorAlert("#return-inventory-fm",data.statusText);
					}
				},
				error: function(data)
				{
					showErrorAlert("#return-inventory-fm","Unknown error");
				}
			});
		}
		catch(e){
			console.log(e);
		}
		return false;
	}
</script>
<link href="<%=ctxPath %>/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">

<%
try{
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    affiliateName=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
	}else{
	    throw new Exception();
	}
%>

<div class="container-fluid">
<form id="return-inventory-fm" name="<portlet:namespace/>fm" class="crudform" action='<%=actionURL %>' method="POST" >
			<alepo-core:div class="taglib-search-iterator row px-2">
			 <alepo-core:div class="col-md-12 pb-2">
               <alepo-core:div class="row"><label><alepo-core:message key="Comments"/><font color="red">*</font></label>
               </alepo-core:div>
             <alepo-core:div class="row">
              <textarea name="remark" id="remark"  class="w-100 required"  maxchars="750"></textarea>
               <alepo-core:div class="row"><input type="hidden" id="dispatchDetailsId" name="dispatchDetailsId" maxlength="255" value="<%=data%>" class="required"/></alepo-core:div>
             </alepo-core:div>
             </alepo-core:div>
             </alepo-core:div>
			<div class="actions alepo-card-footer p-2 mx-2">
                  <alepo-core:submit id="update-button" onclick="return processRefund();" class="update-button" languageKey="Confirm" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                  <alepo-core:button class="cancel-button" id="cancel-button" dependson="cancel" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/>
            </div>
</form>
</div>

<%}catch(Exception e){%>
    <div class="alert alert-danger fade in alert-dismissable">
	    <a href="#" class="close" data-dismiss="alert" aria-label="close" title="close"></a>
	    Only affiliate can perform the inventory sale.
	</div>
<%} %>

<script >

</script>