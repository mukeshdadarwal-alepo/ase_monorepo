<%@ include file="../init.jsp"%>





<%@page import="com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.pc.model.TaxTypes"%>
<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil" %>
<%@page import="com.alepo.se.administrator.custom.exception.AlepoRollBackException" %>
<%@page import="com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.servlet.SessionErrors"%>



<%
	Log logger=LogFactoryUtil.getLog("inventorybulktransfer_form.jsp");
	String inventoryRepositoryTableIdentifier = request.getParameter("inventoryTableIdentifier");
	String pName = "importutility_WAR_importexport";
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL templateURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
    templateURL.setWindowState(LiferayWindowState.POP_UP);
	templateURL.setParameter("mvcPath","/importutility/importutility_template.jsp");
	templateURL.setParameter("CMD","viewtemplate");
	
	actionURL.setParameter("CMD","bulkInventoryTransfer"); 
	actionURL.setParameter("notesInsertFlag","");
	actionURL.setParameter("ENTITY",InventoryRepository.class.getName());	
		
	String serviceProviderName;
	String webId = company.getWebId();
	if (webId != null) {
	    StringBuilder builder = new StringBuilder();
	    int dotIndex = webId.indexOf('.');
	    if (dotIndex > 0) {
	        builder.append(webId, 0, dotIndex);
	    } else {
	        builder.append(webId);
	    }
	    builder.append("ISP");
	    serviceProviderName = builder.toString();
	} else {
		serviceProviderName = "rootISP";
	}
	if(RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){
	    serviceProviderName=String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER));
	}
	
	request.setAttribute("issuedBy",serviceProviderName);
	
	long affiliateIndex=0;			
	Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap= new HashMap<Long, StockTransferPolicyDetail>();
	StockTransferPolicy stockTransferPolicy = null;
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
	
	try{
	    if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null) {
			affiliateIndex = AffiliatesLocalServiceUtil.getAffiliates(serviceProviderName).getAffiliateIndex();
		}
		else{
		    affiliateIndex = (Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);						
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
				parent.window.jQuery(".response").remove();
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
	    			
	                parent.showSuccessAlert('#oTableInventory-list', msgString);
					parent.window['<%=inventoryRepositoryTableIdentifier%>'].draw(true);
					$('.cancel').click();
					parent.window.jQuery(".response").fadeOut(10000);
				}else{
					$('#processing').removeClass('processing');
	    			var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
	    			if(data.additional && data.additional.pdfFile){
	    				msgString+='&nbsp;&nbsp(<a href="#" onclick="return openTransferNotePopUp(\''+data.additional.pdfFile+'\')">Download Stock Transfer Note</a>)';
	    			}
	    			msgString+='</span>';
	                parent.showSuccessAlert('#oTableInventory-list', msgString);
					parent.window['<%=inventoryRepositoryTableIdentifier%>'].draw(true);
					$('.cancel').click();
					parent.window.jQuery(".response").fadeOut(10000);
				}
		    	
			},
			error: function(data)
			{
				var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
				msgString+='</span>';
				parent.showErrorAlert('#oTableInventory-list', msgString);
				parent.window['<%=inventoryRepositoryTableIdentifier%>'].draw(true);
				$('.cancel').click();
				parent.window.jQuery(".response").fadeOut(10000);
				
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
			modalPopup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>','<%=templateURL%>&templateName=bulkInventoryTransfer','700','500','batchImportTemplatePopup');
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

 

<div class="card">
    <form id="alepo-bulkinventorytransfer-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" enctype="multipart/form-data">
        <liferay-ui:error exception="<%= AlepoRollBackException.class %>" message="policynotdefined" />
       
            <div class="alepo-card-body">
                <div class="taglib-search-iterator row px-4">
                  
                    <alepo-core:div class="d-flex justify-content-center col-md-12 py-4">
                            <label><alepo-core:message key="INVENTORY_BULK_TRANSFER_FILE"/><font color="red">*</font></label> 
                            <input style="display:none;" type="file" id="myFile" name="<portlet:namespace/>dataFile" class=" documentFile dataInputFile pl-4 required" accept="text/plain">
				            <button type ="button" class="btn btn-primary chooseButton required" onclick="$('#myFile').click();" name="<portlet:namespace/>dataFile"><i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" /></button>
				            <span class="file-name pr-2 pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
				            <div class="ml-2">
                            <a href="#" id="viewTemplate" onclick="return showTemplate();"><liferay-ui:message key="VIEW_TEMPLATE" /></a>
                            </div>
                    </alepo-core:div>
                   
                    <alepo-core:div class="col-md-6 pb-2" style="display:none;">
                        <alepo-core:div class="row">
                            <label><alepo-core:message key="ISSUED_BY"/></label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <input id="issuedBy" type="text" name="<portlet:namespace/>issuedBy" value='${issuedBy}'/>
                        </alepo-core:div>
                    </alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2"></alepo-core:div>
                    <alepo-core:div class="col-md-12 py-4" dependson="transferoption">
                        <alepo-core:div class="row pb-2">
                            <label><alepo-core:message key="TRANSFER_OPTION"/></label>
                        </alepo-core:div>
                        <alepo-core:div class="row pb-2 px-4 justify-content-around">
                        										<alepo-core:div class="row">
                        											<input type="radio" name="<portlet:namespace/>modeType" id="twaive" checked="checked" dependson="hierarchy" value="waivecharge" onchange="javascript:modifyParent();"/>
                        											<label class="align-top"><alepo-core:message key="TRANSFER_WAIVE" dependson="transferwaive"/></label>
                        										</alepo-core:div>

                        										<alepo-core:div class="row">
                        											<input type="radio" name="<portlet:namespace/>modeType" id="tnooverride" dependson="hierarchy" value="nooverride" onchange="javascript:modifyParent();"/>
                        											<label class="align-top"><alepo-core:message key="TRANSFER_NOOVERRIDE" dependson="transfernooverride"/></label>
                        										</alepo-core:div>

                        										<alepo-core:div class="row">
                        											<input type="radio" name="<portlet:namespace/>modeType" id="toverride" dependson="transferoverride" value="override" onchange="javascript:modifyParent();"/>
                        											<label class="align-top"><alepo-core:message key="TRANSFER_OVERRIDE" dependson="transferoverride"/></label>
                        										</alepo-core:div>
                        									</alepo-core:div>
                    </alepo-core:div>



                    <alepo-core:div class="col-md-12 py-4" dependson="transferoption">
                        
								<div class="taglib-search-iterator row px-4">


									<alepo-core:div class="col-md-12">

										<alepo-core:div class="shift-right row">
											<label><alepo-core:message key="COMMENT" /></label><font color="red">*</font>
										</alepo-core:div>
										<alepo-core:div class="row">
											<textarea id="TransferComment" name="<portlet:namespace/>comment" class="required" maxchars="1024" size="300"/></textarea>
										</alepo-core:div>
									</alepo-core:div>
								</div>
        
                    </alepo-core:div>
                     <alepo-core:div class="col-md-6 pb-2"></alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                       
                    </alepo-core:div>
                </div>
                <br/>
                <%@ include file="inventoryTypeWiseCost.jsp"%>
                <span id="processing">&nbsp;</span>
              
                <br/>
                <div class="actions alepo-card-footer mx-2">
                    <button id="bulk-transfer-submit" class="btn btn-primary" type="submit"><i class="fa-solid fa-exchange-alt btn-icon"></i><liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER" />
                    </button>
                    <button id="cancel-button" type="button" onClick="Liferay.Popup.close(this);" class="cancel"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
                    </button>
                </div>
            </div>
    </form>
</div>