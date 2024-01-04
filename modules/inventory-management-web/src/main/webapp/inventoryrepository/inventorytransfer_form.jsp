<%@page import="com.liferay.portal.kernel.servlet.SessionErrors"%>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.AlepoRollBackException"/>

<%
	Log logger=LogFactoryUtil.getLog("inventorytransfer_form.jsp");
	Map<String, String[]> result = new HashMap<String, String[]>();
	int resultCount = 0;
	String[] deleteItem  = null;
	if(request.getParameter("isQuantityBasedTransfer") != null)
	{
		 deleteItem = request.getParameter("deleteItem").split(",");
	}
	else
	{
		 deleteItem = request.getParameterValues("deleteItem");
	}	
	logger.info("deleteItem : "+Arrays.toString(deleteItem) );
	actionURL.setParameter("struts_action", "/ase/inventoryrepository_action");
	actionURL.setParameter("CMD","inventoryTransfer"); 
	actionURL.setParameter("notesInsertFlag","");
	actionURL.setParameter("ENTITY",InventoryRepository.class.getName());
	Set<String> partnerTypeSet = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "PartnerType").keySet();
	String transferFrom=request.getParameter("origAffiliateName").split(",")[0];
	String isDifferentAutoAccept = request.getParameter("isDifferentAutoAccept");
	String  serviceProviderName=PropsUtil.get("ServiceProviderName");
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
	
	    if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null) {			
	        affiliateIndex = AffiliatesLocalServiceUtil.getAffiliates(serviceProviderName).getAffiliateIndex();
	        stockTransferPolicy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
	        inventoryTypeWiseCostMap =StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostForAffiliate(affiliateIndex,stockTransferPolicy.getPolicyIndex(),deleteItem);
		}else{
		    affiliateIndex = (Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);			
		    stockTransferPolicy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
			allowExternalToInternalTransfers = StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers((Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
			allowTransfersUpwardsInHierarchy = StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy((Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
			affIndex = affiliateIndex;
			allowoutsideHierarchy = stockTransferPolicy.isAllowOutsideHierarchy();			
			inventoryTypeWiseCostMap =StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostForAffiliate(affiliateIndex,stockTransferPolicy.getPolicyIndex(),deleteItem);
		}
		
    }catch(Exception e){
        logger.error("AlepoRollBackException "+e.getClass().getName());
        SessionErrors.add(request, e.getClass().getName());
    }    
	
	if(RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){
	    serviceProviderName=String.valueOf(session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER));
	}
	request.setAttribute("partnerTypeSet", partnerTypeSet);
	request.setAttribute("affiliateMap",affiliateMap);
	request.setAttribute("issuedBy",serviceProviderName);
	request.setAttribute("transferFrom",transferFrom);
	request.setAttribute("StockTransferType",SystemConfigurationsLocalServiceUtil.getConfiguration("admin",
            "StockTransferType"));
	request.setAttribute("deleteItem",deleteItem);
	  
	PortletURL affListURL = renderResponse.createRenderURL();
	affListURL.setParameter("struts_action", "/ase/inventoryrepository_action");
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
				$('.response').remove();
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
		    	if(data.statusCode == 0)
		    	{
	    			$('#processing').removeClass('processing');
	    			var msgString='<span class="response portlet-msg-success"> ';
	    			console.log('data.additional',data.additional);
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
		    	$('[name='+'<%=plns%>'+'check]').removeAttr('checked');
		    	$('#transfer-button').css('display', 'none');
			},
			error: function(data)
			{
				var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
				msgString+='</span>';
				$("#alepo-list").before(msgString);
				oTable.fnDraw(true);
				$('.cancel').click();
				$('.response').fadeOut(10000);
				$('[name='+'<%=plns%>'+'check]').removeAttr('checked');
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
			$('.transfer').attr("disabled", "disabled");
	});	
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
.floatRight{
	float:right;
}
.align-top{
	vertical-align:top;
}
</style>
<form id="alepo-inventorytransfer-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<liferay-ui:error exception="<%= AlepoRollBackException.class %>" message="policynotdefined" />
	<fieldset>
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:tr dependson="tranferInventoryItem">
				<alepo-core:td  colspan="2">
					<label class="floatRight"><alepo-core:message key="TRANSFER_TO"></alepo-core:message><font color="red">*</font></label></label>
				</alepo-core:td>
				<alepo-core:td colspan="2">
					<alepo-core:input name="transferTo" readonly="readonly" class="required" id="affiliateIndex" style="width:175px;">						
					</alepo-core:input>
					<input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
					onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');">
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td colspan="2">
					<label class="floatRight"><alepo-core:message key="TRANSFER_TYPE"/><font color="red">*</font></label>
				</alepo-core:td>
				<alepo-core:td colspan="2">
					<alepo-core:select name="transferType" id="transferType" style="width:175px;">
						<option value="">--None--</option>
						<c:forEach items="${StockTransferType}" var="transferType">
						<option value="${transferType.key}" >${transferType.value}</option>
						</c:forEach>
					</alepo-core:select>
				</alepo-core:td>
			</alepo-core:tr>			
				<alepo-core:tr style="display:none;">
					<alepo-core:td >
						<label><alepo-core:message key="ISSUED_BY"/></label>
					</alepo-core:td>
					<alepo-core:td>
						<input id="issuedBy" type="text" name="<portlet:namespace/>issuedBy" value='${issuedBy}'/>
					</alepo-core:td>
				</alepo-core:tr>
				
				<alepo-core:tr>
					<td colspan="6"><hr/></td>
				</alepo-core:tr>
				
				
		<alepo-core:tr dependson="transferoption">
				<alepo-core:td>
					<label><alepo-core:message key="TRANSFER_OPTION"/></label>
				</alepo-core:td>
				<alepo-core:td colspan="2" >
				<table class="taglib-search-iterator" width="100%">
					<alepo-core:tr>
					<alepo-core:td>
					<%if(isShowable("WaiveAllCharges")){%>
					<input type="radio" name="<portlet:namespace/>modeType" id="twaive"  class="required" checked="checked"  value="waivecharge" onchange="javascript:modifyParent();"/>
					<label class="align-top"><alepo-core:message key="TRANSFER_WAIVE"  /></label>
					<%}%>
					</alepo-core:td>
					
					<alepo-core:td>	</alepo-core:td>
					
					<alepo-core:td>
						<%if(isShowable("NoOverrideCharges")){%>
						<input type="radio" name="<portlet:namespace/>modeType" id="tnooverride"  class="required" value="nooverride" onchange="javascript:modifyParent();" />
						<label class="align-top"><alepo-core:message key="TRANSFER_NOOVERRIDE"  /></label>
						<%}%>
					</alepo-core:td>
					
					<alepo-core:td></alepo-core:td>
					
					<alepo-core:td>
						<%if(isShowable("OverrideCharges")){%>
						<input type="radio" name="<portlet:namespace/>modeType" id="toverride"  class="required" value="override" onchange="javascript:modifyParent();"/>
						<label class="align-top" ><alepo-core:message key="TRANSFER_OVERRIDE"  /></label>
						<%}%>
					</alepo-core:td>
					
					</alepo-core:tr>
					</table>
				  </alepo-core:td>	
				  
			</alepo-core:tr>
				
				<alepo-core:tr dependson="comment">
					<alepo-core:td colspan="2">
						<label class="floatRight" ><alepo-core:message key="COMMENT" dependson="comment"/></label>
					</alepo-core:td>
					<alepo-core:td colspan="2">	
						<textarea id="comment" name="<portlet:namespace/>comment" class="required" maxchars="1024" size="300"/></textarea>
					</alepo-core:td>
				</alepo-core:tr>
		</table>
		
		 <%@ include file="inventoryTypeWiseCost.jsp"%>
			<span id="processing">&nbsp;</span>
			<hr/>
			<br/>
			<input id="save-button" type="submit" value="<liferay-ui:message key="SAVE" />">
			<input id="cancel-button" type="button" class="cancel"value="<liferay-ui:message key="CANCEL" />" />
	</fieldset>
	
	<input type="hidden" value ="${transferFrom}" name="transferFrom" />
	<c:forEach items="${deleteItem}" var="item">
		<input type="hidden" value ="${item}" name="inventoryIndex" />
	</c:forEach>
</form>