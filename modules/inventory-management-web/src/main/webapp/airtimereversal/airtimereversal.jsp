<%@page import="java.util.List"%>
<%@page import="com.alepo.product.ase.model.DispatchOrderDetail"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<%
	long timeStamp=new Date().getTime();
	Map<String,String> confMap=SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryReturnReason");
	PortletURL processRefundURL= renderResponse.createActionURL();
	processRefundURL.setParameter("struts_action", "/ase/airtimereversal_view");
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
							oTableDispatchOrder.fnDraw(true);
							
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
<link href="<%=ctxPath %>/html/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">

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

<form id="return-inventory-fm" name="<portlet:namespace/>fm" class="crudform" action='<%=actionURL %>' method="POST" >	
		
		<fieldset>
			<hr>
			<table width="90%" class="taglib-search-iterator">
				<tr>
					<td><label style="text-align: left">Comments (Max 750 Characters)<font color="red">*</font></label></td>
				</tr>
				<tr>
					<td><textarea name="remark" id="remark"  maxchars="750" style="text-align: left" class="required" required></textarea></td>
					<td><input type="hidden" id="dispatchDetailsId" name="dispatchDetailsId" maxlength="255" value="<%=data%>" class="required"/></td>
				</tr>
			</table>
			
			<hr>

			<div class="actions">
				<alepo-core:submit id="update-button"class="update-button" languageKey="Confirm" onClick="return processRefund();" />
				<alepo-core:button id="cancel-button" class="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Liferay.Popup.close(this);" />
			</div>
		</fieldset>		
			
		
</form>

<%}catch(Exception e){%>
    <div class="alert alert-danger fade in alert-dismissable">
	    <a href="#" class="close" data-dismiss="alert" aria-label="close" title="close"></a>
	    Only affiliate can perform the inventory sale.
	</div>
<%} %>

<script >

</script>

