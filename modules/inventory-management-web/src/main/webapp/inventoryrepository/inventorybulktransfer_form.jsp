<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.AlepoRollBackException"/>
<%@page import="com.liferay.portal.kernel.servlet.SessionErrors"%>

<%
	Log logger=LogFactoryUtil.getLog("inventorybulktransfer_form.jsp");
	String pName = "importutility_WAR_importexport5231";
	long plidServiceVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexport5231");
	PortletURL templateURL = new PortletURLImpl(request, pName, plidServiceVal, PortletRequest.RENDER_PHASE);
	templateURL.setWindowState(LiferayWindowState.POP_UP);
	templateURL.setParameter("struts_action","/importutility/importutility_action");
	templateURL.setParameter("CMD","viewtemplate");
	actionURL.setParameter("struts_action", "/ase/inventoryrepository_action");
	actionURL.setParameter("CMD","bulkInventoryTransfer"); 
	actionURL.setParameter("notesInsertFlag","");
	actionURL.setParameter("ENTITY",InventoryRepository.class.getName());	
		
	String  serviceProviderName=PropsUtil.get("ServiceProviderName");
	if(RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){
	    serviceProviderName=String.valueOf(session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER));
	}
	
	request.setAttribute("issuedBy",serviceProviderName);
	
	long affiliateIndex=0;			
	Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap= new HashMap<Long, StockTransferPolicyDetail>();
	StockTransferPolicy stockTransferPolicy = null;
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
	
	try{
	    if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null) {
			affiliateIndex = AffiliatesLocalServiceUtil.getAffiliates(serviceProviderName).getAffiliateIndex();
		}
		else{
		    affiliateIndex = (Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);						
		}
		
		stockTransferPolicy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
		inventoryTypeWiseCostMap =StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostByPolicyIndex(stockTransferPolicy.getPolicyIndex());
		
     }catch(Exception e){
        logger.error("AlepoRollBackException "+e.getClass().getName());
        SessionErrors.add(request, e.getClass().getName());
     }

	
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		$('#alepo-bulkinventorytransfer-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){
				$('.response').remove();
				$(".downloadlink").remove();
				if($('#alepo-bulkinventorytransfer-fm').valid()){
					$('#processing').addClass('processing');
						return true
				}
				return false;
			},
		    success:    function(data) {
		    	if(data.statusCode == 0)
		    	{
	    			$('#processing').removeClass('processing');
	    			var msgString='<span class="response portlet-msg-success"> ';
	    			if(data.additional){
	    				if(data.additional.failedCount){
	    					var failedCount=parseInt(data.additional.failedCount);
	    					var successCount=parseInt(data.additional.successCount);
	    					if(failedCount>0){
	    						msgString+=successCount+" items transfered successfully , "+failedCount +' items failed to transfer.';
	    					}else{
	    						msgString+=data.statusText;
	    					}
	    					if(data.additional.logFilePath){
	    						msgString+='&nbsp;&nbsp(<a href="#" onclick="return openTransferNotePopUp(\''+data.additional.logFilePath+'\')"> Click here</a>) to see log file';
	    					}
	    				}
	    			}
	    			if(data.additional && data.additional.pdfFile){
	    				msgString+='&nbsp;&nbsp(<a href="#" onclick="return openTransferNotePopUp(\''+data.additional.pdfFile+'\')">Download Stock Transfer Note</a>)';
	    			}
	    			msgString+='</span>';
	    			
	                $("#alepo-list").before(msgString);
					oTable.fnDraw(true);
					$('.cancel').click();
					$('.response').fadeOut(10000);
				}else{
					$('#processing').removeClass('processing');
	    			var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
	    			if(data.additional && data.additional.pdfFile){
	    				msgString+='&nbsp;&nbsp(<a href="#" onclick="return openTransferNotePopUp(\''+data.additional.pdfFile+'\')">Download Stock Transfer Note</a>)';
	    			}
	    			msgString+='</span>';
	                $("#alepo-list").before(msgString);
					oTable.fnDraw(true);
					$('.cancel').click();
					$('.response').fadeOut(10000);
				}
		    	
			},
			error: function(data)
			{
				var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
				msgString+='</span>';
				$("#alepo-list").before(msgString);
				oTable.fnDraw(true);
				$('.cancel').click();
				$('.response').fadeOut(10000);
				
			}
		});
		
		$('.cancel').click(function(){
		  Liferay.Popup.close(this);
	  });
	  
	  

	  
	  $('#alepo-bulkinventorytransfer-fm').validate({
		rules:
			{
				noteNo:{digits: true}
			}
		});
	});
	
	
		   function showTemplate(){
					popup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>','<%=templateURL%>&templateName=bulkInventoryTransfer');
					return false;
			}
	
	function modifyParent()
	{
		if($('#toverride').is(":checked"))
		{
			$('.transfer').css('display','block');
			$('.transfer').attr("disabled", "");
		}
		else
		{
			$('.transfer').css('display','none');
			$('.transfer').attr("disabled", "disabled");
		}
	}
		
</script>

<style>
.shift-right{
	text-align:right;
}
.floatRight{
	float:right;
}
.align-top{
	vertical-align:top;
}
</style>

<form id="alepo-bulkinventorytransfer-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" enctype="multipart/form-data">
	<liferay-ui:error exception="<%= AlepoRollBackException.class %>" message="policynotdefined" />
	<fieldset>
		<table class="taglib-search-iterator" width="100%">
			
				<alepo-core:tr >
					<alepo-core:td  class="shift-right" colspan="2">
						<label><alepo-core:message key="INVENTORY_BULK_TRANSFER_FILE"/><font color="red">*</font></label>
					</alepo-core:td>
					<alepo-core:td colspan="2">
					 <input type="file"   accept="txt" id="myFile" style="width: 200px;" name="<portlet:namespace/>dataFile" class="documentFile required"/>
						<a href="#" id="viewTemplate" onclick="return showTemplate();" >View Template</a>
					</alepo-core:td>
				<alepo-core:td colspan="2">						
				</alepo-core:td>
			</alepo-core:tr>
			
				<alepo-core:tr>
					<td colspan="6"><hr/></td>
				</alepo-core:tr>
				
				<alepo-core:tr style="display:none;">
					<alepo-core:td >
						<label><alepo-core:message key="ISSUED_BY"/></label>
					</alepo-core:td>
					<alepo-core:td>
						<input id="issuedBy" type="text" name="<portlet:namespace/>issuedBy" value='${issuedBy}'/>
					</alepo-core:td>
				</alepo-core:tr>
				
				<alepo-core:tr dependson="transferoption">
					<alepo-core:td>
						<label><alepo-core:message key="TRANSFER_OPTION"/></label>
					</alepo-core:td>
				</alepo-core:tr>
				
		<alepo-core:tr dependson="transferoption">
				<alepo-core:td colspan="2">
				</alepo-core:td>
				<alepo-core:td colspan="2" >
				<table class="taglib-search-iterator" width="100%">
					<alepo-core:tr>
					<alepo-core:td>
					<input type="radio" name="<portlet:namespace/>modeType" id="twaive"  checked="checked" dependson="hierarchy" value="waivecharge" onchange="javascript:modifyParent();"/>
					<label class="align-top"><alepo-core:message key="TRANSFER_WAIVE"  dependson="transferwaive"/></label>
					</alepo-core:td>
					
					<alepo-core:td>	</alepo-core:td>
					
					<alepo-core:td>
						<input type="radio" name="<portlet:namespace/>modeType" id="tnooverride" dependson="hierarchy" value="nooverride" onchange="javascript:modifyParent();" />
						<label class="align-top"><alepo-core:message key="TRANSFER_NOOVERRIDE"  dependson="transfernooverride"/></label>
					</alepo-core:td>
					
					<alepo-core:td></alepo-core:td>
					
					<alepo-core:td>
						<input type="radio" name="<portlet:namespace/>modeType" id="toverride" dependson="transferoverride" value="override" onchange="javascript:modifyParent();"/>
						<label class="align-top" ><alepo-core:message key="TRANSFER_OVERRIDE"  dependson="transferoverride"/></label>
					</alepo-core:td>
					
					</alepo-core:tr>
					</table>
				  </alepo-core:td>	
				  
			</alepo-core:tr>
				
				<alepo-core:tr>
				</alepo-core:tr>
				
				<alepo-core:tr>
					<alepo-core:td	class="shift-right" >
						<label><alepo-core:message key="COMMENT" /></label><font color="red">*</font>
					</alepo-core:td>
					<alepo-core:td colspan="3">	
						<textarea id="TransferComment" name="<portlet:namespace/>comment" class="required" maxchars="1024" size="300"/></textarea>
					</alepo-core:td>
				</alepo-core:tr>
		</table>
		<br/>
	     
		 <%@ include file="inventoryTypeWiseCost.jsp"%>
		 
			<span id="processing">&nbsp;</span>
			<hr/>
			<br/>
				<input id="bulk-transfer-submit" type="submit"
					value="&#8644 <liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER" />">
					<input id="cancel-button" type="button" class="cancel"
					value="<liferay-ui:message key="CANCEL"/>" />
	</fieldset>
	
</form>