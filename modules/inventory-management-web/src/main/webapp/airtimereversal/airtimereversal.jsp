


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
					console.log('Before send');
				},
				success: function(data)
				{
					
					console.log('Success');
					if(data.statusCode == 0){	
							console.log('Code 0');
							oTableDispatchOrder.draw(true);
							
							$('#oTableDispatchOrder-list').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');						
							$('.cancel-button').click();
					}
					else{
						console.log('Code NOT 0');
						$('#return-inventory-fm').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
					}
					
				},
				error: function(data)
				{
					console.log('Error');
					$('#return-inventory-fm').before('<span class="response portlet-msg-error"> Unknown Error </span>');
				}
			});
		}
		catch(e){
			console.log(e);
		}
		return false;
	}
</script>
<link href="<%=ctxPath %>/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">

<style>
.taglib-search-iterator th{
	padding: 5px
}
.flipbox{
	padding:0px 0px 20px 20px;
}
</style>
<%
try{
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    affiliateName=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
	}else{
	    throw new Exception();
	}
%>


         <div class="card">
<form id="return-inventory-fm" name="<portlet:namespace/>fm" class="crudform" action='<%=actionURL %>' method="POST" >	
	<h4 class="alepo-card-header generic-text-color">
		<div class="alepo-card-body">
			<hr>
			<div class="taglib-search-iterator row px-4">
				<div class="col-md-6 pb-2">
					<div class="row"><label>Comments (Max 750 Characters)<font color="red">*</font></label></div>
				</div>
				<div class="col-md-6 pb-2">
					<div class="row"><textarea name="remark" id="remark"  maxchars="750" class="required" required></textarea></div>
					<div class="row"><input type="hidden" id="dispatchDetailsId" name="dispatchDetailsId" maxlength="255" value="<%=data%>" class="required"/></div>
				</div>
			</div>
			
			<hr>

			<div class="actions alepo-card-footer p-3 mx-2">
				<alepo-core:submit id="update-button"class="update-button" languageKey="Confirm" onClick="return processRefund();" />
				<alepo-core:button id="cancel-button" class="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Liferay.Popup.close(this);" />
			</div>
		</div>
	</h4>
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