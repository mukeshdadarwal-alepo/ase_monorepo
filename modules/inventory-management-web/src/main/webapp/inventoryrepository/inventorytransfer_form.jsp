
<%@page import="com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.pc.model.TaxTypes"%>
<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil" %>
<%@page import="com.alepo.se.administrator.custom.exception.AlepoRollBackException" %>
<%@page import="com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.servlet.SessionErrors"%>
<%@ include file="../init.jsp"%>

<%
	Log logger=LogFactoryUtil.getLog("inventorytransfer_form.jsp");
	String inventoryRepositoryTableIdentifier = request.getParameter("inventoryTableIdentifier");
	logger.info("inventoryRepositoryTableIdentifier : "+inventoryRepositoryTableIdentifier);
	String[] deleteItem = new String[] {};
	if(request.getParameter("deleteItem") != null)
	{
	    deleteItem = request.getParameter("deleteItem").split(",");  
	}
	logger.info("deleteItem : "+Arrays.toString(deleteItem) );
	
	actionURL.setParameter("CMD","inventoryTransfer"); 
	actionURL.setParameter("notesInsertFlag","");
	actionURL.setParameter("ENTITY",InventoryRepository.class.getName());
	Set<String> partnerTypeSet = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "PartnerType").keySet();
	String transferFrom=request.getParameter("origAffiliateName").split(",")[0];
	String isDifferentAutoAccept = request.getParameter("isDifferentAutoAccept");
	String  serviceProviderName;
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
	String operatorAdmin = PropsUtil.get("ServiceProviderName");
    Map<String,String>  affiliateMap=new LinkedHashMap<String,String>();
    affiliateMap.put(serviceProviderName,serviceProviderName);
	long policyIndex=0,affiliateIndex=0;
	Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap= new HashMap<Long, StockTransferPolicyDetail>();
	List<TaxTypes> taxTypesList = TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
	StockTransferPolicy stockTransferPolicy = null;
	long affIndex =0L;	
	boolean allowExternalToInternalTransfers = true;
	boolean allowTransfersUpwardsInHierarchy = true;
	boolean allowoutsideHierarchy=true;
    try{
	
	    if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null) {			
	        affiliateIndex = AffiliatesLocalServiceUtil.getAffiliates(serviceProviderName).getAffiliateIndex();
	        stockTransferPolicy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
	        inventoryTypeWiseCostMap =StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostForAffiliate(affiliateIndex,stockTransferPolicy.getPolicyIndex(),deleteItem);
		}else{
		    affiliateIndex = (Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);			
		    stockTransferPolicy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
			allowExternalToInternalTransfers = StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers((Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
			allowTransfersUpwardsInHierarchy = StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy((Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
			affIndex = affiliateIndex; 
			allowoutsideHierarchy = stockTransferPolicy.isAllowOutsideHierarchy();			
			inventoryTypeWiseCostMap =StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostForAffiliate(affiliateIndex,stockTransferPolicy.getPolicyIndex(),deleteItem);
		}
		
    }catch(Exception e){ 
        logger.error("AlepoRollBackException "+e.getClass().getName());
        SessionErrors.add(request, e.getClass().getName());
    }    
	
	if(RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){
	    serviceProviderName=String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER));
	}
	request.setAttribute("partnerTypeSet", partnerTypeSet);
	request.setAttribute("affiliateMap",affiliateMap);
	request.setAttribute("issuedBy",serviceProviderName);
	request.setAttribute("transferFrom",transferFrom);
	request.setAttribute("StockTransferType",SystemConfigurationsLocalServiceUtil.getConfiguration("admin",
            "StockTransferType"));
	request.setAttribute("deleteItem",deleteItem);
	  
	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/inventoryrepository/transferTo_popup.jsp");
	affListURL.setParameter("CMD", "transferToList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#alepo-inventorytransfer-fm #affiliateIndex");
	affListURL.setParameter("affIndex", affIndex+"");
	affListURL.setParameter("allowoutsideHierarchy", allowoutsideHierarchy+"");
	affListURL.setParameter("allowExternalToInternalTransfers", allowExternalToInternalTransfers+"");
	affListURL.setParameter("allowTransfersUpwardsInHierarchy", allowTransfersUpwardsInHierarchy+"");	
%>
<script type="text/javascript">
	jQuery(document).ready(function() {

		$('#alepo-inventorytransfer-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){

				parent.window.jQuery(".response").remove();
				$(".downloadlink").remove();
				if($('#alepo-inventorytransfer-fm').valid()){
					$('#processing').addClass('processing');
					if(confirm("Do you want to transfer selected inventory to " +$('#affiliateIndex').val())){
						return true;
					}else{
						$('#processing').removeClass('processing');
						return false;
					}
				}
				return false;
			},
			success:    function(data) {

				data.statusCode=0;
				if(data.statusCode == 0)
				{

					$('#processing').removeClass('processing');
					var msgString='';
					console.log('data.additional',data);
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
						if(data.additional.pdfFile){
							msgString+='&nbsp;&nbsp(<a href="#" onclick="return openTransferNotePopUp(\''+data.additional.pdfFile+'\')">Download Stock Transfer Note</a>)';
						}
					}else{
						msgString+=data.statusText;
					}
					parent.showSuccessAlert('#oTableInventory-list', msgString);
					parent.window['<%=inventoryRepositoryTableIdentifier%>'].draw(true);
					$('.cancel').click();
					parent.window.jQuery(".response").fadeOut(10000);
				}else{
					$('#processing').removeClass('processing');
					var msgString=''+ data.statusText;

					if(data.additional && data.additional.pdfFile){
						msgString+='&nbsp;&nbsp(<a href="#" onclick="return openTransferNotePopUp(\''+data.additional.pdfFile+'\')">Download Stock Transfer Note</a>)';
					}
					parent.showErrorAlert('#oTableInventory-list', msgString);
					parent.window['<%=inventoryRepositoryTableIdentifier%>'].draw(true);
					$('.cancel').click();
					parent.window.jQuery(".response").fadeOut(10000);
				}
				$('[name='+'<%=plns%>'+'check]').removeAttr('checked');
				parent.window.jQuery('#transfer-button').css('display', 'none');
				parent.window.jQuery('#delete-button').css('display', 'none');
			},
			error: function(data)
			{
				parent.showErrorAlert('#oTableInventory-list', data.statusText);
				parent.window['<%=inventoryRepositoryTableIdentifier%>'].draw(true);
				$('.cancel').click();
				parent.window.jQuery(".response").fadeOut(10000);
				parent.window.jQuery('[name='+'check]').removeAttr('checked');

			}
		});
		$('.cancel').click(function(){
			Liferay.Popup.close(this);
		});
		$('#affiliateIndex').change(function(){
			var sourceName='<%=transferFrom%>';
			var destName=$('#affiliateIndex').val();
			if(sourceName==destName){
				alert("Stock Transfer is not allowed to same affiliate. Please select appropriate affiliate for stock transfer.");
				$('#affiliateIndex').val('');
				return false;
			}
			validateIsAutoAccept(destName);
		});
		$('#alepo-inventorytransfer-fm').validate({
			rules:
					{
						noteNo:{digits: true}
					}
		});
		$('.transfer').css('display','none');
		$('.transfer').prop("disabled", "disabled");
	});
	function modifyParent()
	{
		if($('#toverride').is(":checked"))
		{
			$('.transfer').css('display','block');
			$('.transfer').prop("disabled", "");
		}
		else
		{
			$('.transfer').css('display','none');
			$('.transfer').prop("disabled", "disabled");
		}
	}

	function validateIsAutoAccept(transferTo)
	{		
		var serviceProviderName = '<%=operatorAdmin%>';	
		if( '<%=isDifferentAutoAccept%>' === 'true' && transferTo != serviceProviderName)
		{
			alert("Please select inventory items with the same auto accept value and try again.");
			$('#affiliateIndex').val('');
			return false;
		}
	}
		
</script>
<style>
.align-top{
	vertical-align:top;
}

.form-padding-top {
        padding-top: 50px;
    }
</style>


	<form id="alepo-inventorytransfer-fm" class="form-padding-top" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<liferay-ui:error exception="<%= AlepoRollBackException.class %>" message="policynotdefined" />

		<div class="alepo-card-body">
			<div class="taglib-search-iterator row px-4">
				<alepo-core:div dependson="tranferInventoryItem" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label class="float-right"><alepo-core:message key="TRANSFER_TO"></alepo-core:message><font color="red">*</font></label></label>
					</alepo-core:div>
					<alepo-core:div colspan="2" class="row">
						<alepo-core:buttonsearch name="transferTo" class="required"  id="affiliateIndex" readOnly="readonly" buttonId="affiliate-assign-search" buttonName="searchReferingUser" buttonClass="" iconClass="" popuptitle="SELECT_AFFILIATE" modalurl="<%=affListURL.toString()%>" popupwidth="800" popupheight="600" popupId="affiliateListPopup" />
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div  class="row">
						<label class="float-right"><alepo-core:message key="TRANSFER_TYPE"/><font color="red">*</font></label>
					</alepo-core:div>
					<alepo-core:div  class="row">
						<alepo-core:select name="transferType" id="transferType">
							<option value="">--None--</option>
							<c:forEach items="${StockTransferType}" var="transferType">
								<option value="${transferType.key}" >${transferType.value}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div style="display:none;" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="ISSUED_BY"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<input id="issuedBy" type="text" name="<portlet:namespace/>issuedBy" value='${issuedBy}'/>
					</alepo-core:div>
				</alepo-core:div>


				<alepo-core:div dependson="transferoption" class="col-md-12 px-0 pb-2">
				    <fieldset>
				        <legend><label><alepo-core:message key="TRANSFER_OPTION"/></label></legend>
					<alepo-core:div  class="row">
						<div class="taglib-search-iterator row px-4 pb-2 justify-content-around">

							<alepo-core:div class="row">
								<%if(isShowable("WaiveAllCharges")){%>
								<input type="radio" name="<portlet:namespace/>modeType" id="twaive"  class="required" checked="checked"  value="waivecharge" onchange="javascript:modifyParent();"/>
								<label class="align-top px-2"><alepo-core:message key="TRANSFER_WAIVE"  /></label>
								<%}%>
							</alepo-core:div>



							<alepo-core:div class="row">
								<%if(isShowable("NoOverrideCharges")){%>
								<input type="radio" name="<portlet:namespace/>modeType" id="tnooverride"  class="required" value="nooverride" onchange="javascript:modifyParent();" />
								<label class="align-top px-2"><alepo-core:message key="TRANSFER_NOOVERRIDE"  /></label>
								<%}%>
							</alepo-core:div>



							<alepo-core:div class="row">
								<%if(isShowable("OverrideCharges")){%>
								<input type="radio" name="<portlet:namespace/>modeType" id="toverride"  class="required" value="override" onchange="javascript:modifyParent();"/>
								<label class="align-top px-2" ><alepo-core:message key="TRANSFER_OVERRIDE"  /></label>
								<%}%>
							</alepo-core:div>


						</div>
					</alepo-core:div>
                 </fieldset>
				</alepo-core:div>

				<alepo-core:div dependson="comment" class="col-md-12 pb-2">
					<alepo-core:div  class="row">
						<label class="float-right" ><alepo-core:message key="COMMENT" dependson="comment"/></label>
					</alepo-core:div>
					<alepo-core:div  class="row">
						<textarea id="comment" name="<portlet:namespace/>comment" class="required" maxchars="1024" size="300"/></textarea>
					</alepo-core:div>
				</alepo-core:div>
			</div>

			<%@ include file="inventoryTypeWiseCost.jsp"%>
			<span id="processing">&nbsp;</span>
			<div class="actions alepo-card-footer mx-2">
				<button id="save-button" type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
                </button>
                <button id="cancel-button" type="button" class="cancel"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
                </button>
			</div>
		</div>

		<input type="hidden" value ="${transferFrom}" name="transferFrom" />
		<c:forEach items="${deleteItem}" var="item">
			<input type="hidden" value ="${item}" name="inventoryIndex" />
		</c:forEach>
	</form>