<%@include file="banktypes.js.jsp" %>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>

<script type="text/javascript">
	jQuery(document).ready(function(){
		$('.contractCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('terminateContract')>-1){
		    	modalPopup('<liferay-ui:message key="TERMINATE_CONTRACT" />','<%=terminateContractURL%>',800,800);
		    }
// 		    CRMUP-1748: Update Contract Pop-up show the main menu(There is not renderURL link provided for Update Contract Popup.)
// 		    else if($(this).parent().attr('class').indexOf('updateContract')>-1){
// 		    	modalPopup('<liferay-ui:message key="UPDATE_CONTRACT" />',' ', 600, 600);
// 		    }
		 });
		$('.usagebalanceCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('changeProduct')>-1){
		    	modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />','<%=changePlanURL%>',800,430);
		    }else if($(this).parent().attr('class').indexOf('changePlanEOP')>-1){
		    	modalPopup('<liferay-ui:message key="CHANGE_PLAN_EOP" />','<%=changeEOP_URL%>', 600, 430);
		    }else if($(this).parent().attr('class').indexOf('manualRenewal')>-1){
		    	modalPopup('<liferay-ui:message key="MANUAL_RENEW" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/manualRenew.jsp&CMD=manualrenew&autoRenew=1', 500, 250);
		    }else if($(this).parent().attr('class').indexOf('manageServices')>-1){
		    	return openTab(<%=((Map)session.getAttribute("tabsMap")).get("SERVICES") %>);
		    }else if($(this).parent().attr('class').indexOf('purchaseContract')>-1){
		    	modalPopup('<liferay-ui:message key="PURCHASE_CONTRACT" />','<%=purchaseContractURL%>', 550, 380);
		    }else if($(this).parent().attr('class').indexOf('refillByPhysicalVoucher')>-1){
		    	modalPopup('<liferay-ui:message key="REFILL_BY_PHYSICAL_VOUCHER" />','<%=refillByPhysicalVoucherURL%>', 650,440);
		    }else if($(this).parent().attr('class').indexOf('vocuherRefillByOfferURL')>-1){
		    	modalPopup('<liferay-ui:message key="REFILL_BY_OFFER" />','<%=vocuherRefillByOfferURL%>', 800, 800);
// 		    }else if($(this).parent().attr('class').indexOf('refillByDynamicBalanceURL')>-1){
// 		    	modalPopup('<liferay-ui:message key="REFILL_DYNAMIC_BALANCE" />','${refillByDynamicBalanceURL}', 600, 600);
		    }else if($(this).parent().attr('class').indexOf('expiredBanks')>-1){
		    	modalPopup('<liferay-ui:message key="EXPIRED_BANKS" />','<%=showExpiredBanks%>', 900, 430);
	 		}else if($(this).parent().attr('class').indexOf('createStatementLink')>-1){
	 			createStatementLink();
	 		}else if($(this).parent().attr('class').indexOf('createValidityStatementLink')>-1){
	 			createValidityStatementLink('');
	 		}else if($(this).parent().attr('class').indexOf('SOSCreditURL')>-1){
		    	modalPopup('<liferay-ui:message key="CREDIT_LINE_STATEMENT" />','<%=SOSCreditURL%>', 900, 600);
	 		}else if($(this).parent().attr('class').indexOf('manageSharing')>-1){
		    	modalPopup('<liferay-ui:message key="MANAGE_SHARING" />','<%=manageSharingURL%>', 900, 600);
	 		}else if($(this).parent().attr('class').indexOf('recurringGiftDetails')>-1){
		    	modalPopup('<liferay-ui:message key="RECURRING_GIFT_TRANSFER_DETAILS" />','<%=recurringGift%>', 900, 420);
	 		}
		 });
		$(".bank-block").hide();
		$(".service-block").hide();			
		var cls=getSubscribedOfferBlockCls();		
		if(cls!=""){
			jQuery(document.getElementsByClassName(cls)).show();			
			jQuery("#block3_identifier").change(function(){
				clearAllBanks();
				$(".bank-block").hide();
				$(".service-block").hide();
				var cls =getSubscribedOfferBlockCls();
				//alert("from change"+cls);
				jQuery(document.getElementsByClassName(cls)).show();
				
				<%if(!bankChartEnabled){%>
					//renderBankTable();
				<%}%>
			});
		}
		<%if(!bankChartEnabled){%>
			//renderBankTable();
		<%}%>
	});
	
	function openTab(index){
		$( "#alepo-tabs" ).tabs();
		$( "#alepo-tabs" ).tabs( "option", "active", index );
	}
	
	function getSubscribedOfferBlockCls()
	{
		var identifierText=$("#block3_identifier").val();
		return identifierText.split('-')[0];
	}
	
	function renderBankTable(){
		var identifierText=$("#block3_identifier").val();
		var identifierVal=identifierText.split('-')[0];
		var identifierName=identifierText.split('-')[1];
		 $.ajax({
            type: "GET",
            url: '<%=bankTableRenderURL%>',
            //	async:   false,
            dataType: 'html',
            data: {
                'identifierName': identifierName,
                'identifierVal':identifierVal,
                'subscriberIndex':${cusPojo.subscriber.subscriberIndex},
            },
            beforeSend: function() {
                $('#subscriptionBanksTabular').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
            },
            success: function(data) {
                $('#subscriptionBanksTabular').html(data);
            },
            error: function(data) {
            	$('#subscriptionBanksTabular').html('Error while fetching banks');
            }
		});
	}
	
	function clearAllBanks(){
		$("#walletbankssection tr").remove();
		$("#timebankssection tr").remove();
		$("#datavolumebankssection tr").remove();
		$("#smsbankssection tr").remove();
		$("#accor1").click();
	}

    	$(".doExpand").click(function(){
    		var clas = $(this).attr("expand-handler");
    		if($(this).hasClass("to-expand")){
    			$(this).removeClass("to-expand");
    			$(this).addClass("to-collapse");
    			$(this).find(".bHolder").html("<a href='javascript: void(0);' ><div class=\"collapsable-collapse\"></div></a>");
    			$("."+clas).show();
    		}else{
    			$(this).addClass("to-expand");
    			$(this).removeClass("to-collapse");
    			$(this).find(".bHolder").html("<a href='javascript: void(0);' ><div class=\"collapsable-expand\"></div></a>");
    			$("."+clas).hide();

    		}
    		return false;
    	});
</script>

	<c:if test="${cusPojo.subscriber.contractIndex ne 0}">
	
	<alepo-core:div class="customer360card contractCard" id="block5">
			<div class="customer-card-header ">
					<h4 ><liferay-ui:message key="CONTRACT"/> </h4>	
					<div id="contractmenu" class="onclick-Menu" >
					<liferay-ui:icon-menu id="contractmenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">	
						<c:if test="${_currentState ne 'FINALIZED' && cusPojo.subscriber.contractIndex ne 0 }">
							<%if(isShowable("terminateContract")) {%>
									<liferay-ui:icon  message="TERMINATE_CONTRACT" target="_blank" id="terminateContract" cssClass="terminateContract" url="#"/>
							<%} %>
						</c:if>
						<!--CRMUP-1748: Update Contract Pop-up show the main menu(There is not renderURL link provided for Update Contract Popup.) -->
	<%-- 					<c:if test="${_currentState ne 'FINALIZED' && cusPojo.subscriber.contractIndex ne 0 }"> --%>
	<%-- 						<%if(isShowable("updateContract")) {%> --%>
	<!-- 								<liferay-ui:icon  message="UPDATE_CONTRACT" target="_blank" id="updateContract" cssClass="updateContract" url="#"/> -->
	<%-- 						<%} %> --%>
	<%-- 					</c:if> --%>
						
					</liferay-ui:icon-menu>
					</div>
			</div>
	
			<div class="customer-card-body pb-6">
				<alepo-core:div dependson="contract">
					<alepo-core:div class="row nowrap" dependson="contractName" id="block5_contractName">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="CONTRACT_NAME"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 contractName">  
							${contractInfo.contractName}
						</div>
					</alepo-core:div>
					<alepo-core:div class="row nowrap" dependson="contractDescription" id="block5_contractDescription">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="CONTRACT_DESCRIPTION"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 contractDescription">  
							${contractInfo.contractDescription}
						</div>
					</alepo-core:div>
					<alepo-core:div class="row nowrap" dependson="contractTenure" id="block5_contractTenure">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="CONTRACT_TENURE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 contractTenure">  
							${contractInfo.contractTenure}
						</div>
					</alepo-core:div>
					<alepo-core:div class="row nowrap" dependson="timeSpentInContract" id="block5_timeSpentInContract">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="TIME_SPENT_IN_CONTRACT"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 timeSpentInContract">  
							${contractInfo.timeSpentInContract}&nbsp;Months
						</div>
					</alepo-core:div>
				</alepo-core:div>
			</div>
		</alepo-core:div>
	</c:if>
<!-- 	<alepo-core:div class="col-lg  col-md col-sm"> -->
<!-- 		<alepo-core:div class="customer360card subscriptionCard" id="block3"> -->
		
<!-- 			<div class="customer-card-body pb-6 pt-5"> -->
<!-- 				<alepo-core:div dependson="subscription"> -->
<!-- 					<alepo-core:div class="row nowrap" dependson="planName" id="block3_planName"> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6 "> -->
<!-- 							<label class="pull-text-right"><liferay-ui:message key="PLAN_NAME" /></label> -->
<!-- 						</div> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6  planName">   -->
<%-- 							${sInfo.planName} --%>
<!-- 						</div> -->
<!-- 					</alepo-core:div> -->
<!-- 					<alepo-core:div class="row nowrap" dependson="planDescription" id="block3_planDescription"> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6 "> -->
<!-- 							<label class="pull-text-right"><liferay-ui:message key="PLAN_DESCRIPTION" /></label> -->
<!-- 						</div> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6  planDescription">   -->
<%-- 							${sInfo.planDescription} --%>
<!-- 						</div> -->
<!-- 					</alepo-core:div> -->
					
<%-- 					<% if(subscriberDetail.getOnExpireAction()==1){ Plan plandetail=PlanLocalServiceUtil.getPlan(Long.parseLong(String.valueOf(subscriberDetail.getNewPlanIndex()))); --%>
 						
<%-- 						%> --%>
<!-- 					<alepo-core:div class="row nowrap" dependson="planChangeScheduled" id="block3_planScheduled"> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6 "> -->
<!-- 							<label class="pull-text-right"><liferay-ui:message key="PLAN_CHANGE_SCHEDULED" /></label> -->
<!-- 						</div> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6  planChangeScheduled">   -->
<%-- 							<%=subscriber.getExpiryDate()!=null?(DateUtil.getDate(subscriber.getExpiryDate(),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault())):" " %> --%>
<!-- 						</div> -->
<!-- 					</alepo-core:div> -->
<!-- 					<alepo-core:div class="row nowrap" dependson="eopPlanName" id="block3_eopPlanName"> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6 "> -->
<!-- 							<label class="pull-text-right"><liferay-ui:message key="NEW_PLAN_NAME" /></label> -->
<!-- 						</div> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6  NewPlan">   -->
<%-- 							<%=plandetail.getPlanName() %> &nbsp; <a href="javascript: void(0);" style="color:#0080C0" id="revokeChangePlanEOP" onClick="modalPopup('<liferay-ui:message key="REVOKE_CHANGE_PLAN_EOP" />', '<%=revokechangePlanEOP_URL%>', 430, 350);"><liferay-ui:message key="REVOKE_CHANGE_PLAN_EOP" /></a> --%>
<!-- 						</div> -->
<!-- 					</alepo-core:div> -->
<!-- 					<alepo-core:div class="row nowrap" dependson="eopPlanDescription" id="block3_eopPlanDescription"> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6 "> -->
<!-- 							<label class="pull-text-right"><liferay-ui:message key="NEW_PLAN_DESCRIPTION" /></label> -->
<!-- 						</div> -->
<!-- 						<div class="col-lg-6 col-md-6 col-xs-6  NewPlan">   -->
<%-- 							<%=(plandetail.getDescription()!=null)?plandetail.getDescription():"" %> --%>
<!-- 						</div> -->
<!-- 					</alepo-core:div> -->
<%-- 					<% }%> --%>
<!-- 				</alepo-core:div> -->
<!-- 			</div> -->
<!-- 		</alepo-core:div> -->
<!-- 	</alepo-core:div> -->
	<alepo-core:div class="col-lg  col-md col-sm">
		<alepo-core:div class="customer360card usagebalanceCard pb-2" id="block4">
			<div class="customer-card-header ">
					<h4 ><liferay-ui:message key="SUBSCRIPTION"/> </h4>
					<div id="usagebalancemenu" class="onclick-Menu" >
					<liferay-ui:icon-menu id="usagebalancemenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">	
						<c:if test="${cusPojo.subscriber.state ne 'FINALIZED' }">
							<%if(isShowable("changeProduct")) {%>
									<liferay-ui:icon  message="NOW" target="_blank" id="changeProduct" cssClass="changeProduct" url="#"/>
							<%} %>
						</c:if>
						<c:if test="${_currentState ne 'EXPIRED' && _currentState ne 'BLOCKED' && _currentState ne 'UNAPPROVED' }">
							<%if(isShowable("changePlanEOP")) {%>
									<liferay-ui:icon  message="END_OF_PERIOD" target="_blank" id="changePlanEOP" cssClass="changePlanEOP" url="#"/>
							<%} %>
						</c:if>	
						<c:if test="${not cusPojo.subscriber.isPrepaid  && _currentState ne 'ACTIVE'}">
									<liferay-ui:icon  message="MANUAL_RENEW" target="_blank" id="manualRenewal" cssClass="manualRenewal" url="#"/>
						</c:if>
						<c:if test="${_currentState ne 'FINALIZED' }">
							<%if(isShowable("manageServices")) {%>
									<liferay-ui:icon  message="MANAGE_SERVICES" target="_blank" id="manageServicesURL" cssClass="manageServices" url="#"/>
							<%} %>
						</c:if>	
						 <c:if test="${_currentState ne 'FINALIZED' && cusPojo.subscriber.contractIndex eq 0}">
						 	<%if(isShowable("purchaseContract")) {%>
									<liferay-ui:icon  message="PURCHASE_CONTRACT" target="_blank" id="purchaseContractURL" cssClass="purchaseContract" url="#"/>
							<%} %>
						 </c:if>	
						
						<%if(isShowable("refillByPhysicalVoucherURL")) {%>
							<liferay-ui:icon  message="REFILL_BY_PHYSICAL_VOUCHER" target="_blank" id="voucherrefill" cssClass="refillByPhysicalVoucher" url="#"/>
						<%} %>
						<%if(isShowable("vocuherRefillByOfferURL")) {%>
							<liferay-ui:icon  message="REFILL_BY_OFFER" target="_blank" id="erefill" cssClass="vocuherRefillByOfferURL" url="#"/>
						<%} %>
		<%-- 				<%if(isShowable("refillByDynamicBalanceURL")) {%> --%>
		<!-- 					<liferay-ui:icon  message="REFILL_DYNAMIC_BALANCE" target="_blank" id="erefill" cssClass="refillByDynamicBalanceURL" url="#"/> -->
		<%-- 				<%} %> --%>
						<c:if test="${_currentState ne 'FINALIZED' }">
							<%if(isShowable("expiredBanks")) {%>
								<liferay-ui:icon  message="SHOW_EXPIRED_BANKS" target="_blank" id="expiredBanks" cssClass="expiredBanks" url="#"/>
							<%} %>
						</c:if>
						<%if(isShowable("createStatementLink")) {%>
							<liferay-ui:icon  message="ADJUST_BANK_STATEMENT" target="_blank" id="createStatementLink" cssClass="createStatementLink" url="#"/>
						<%} %>	
						<%if(isShowable("createValidityStatementLink")) {%>
							<liferay-ui:icon  message="ADJUST_VALIDITY_STATEMENT" target="_blank" id="createValidityStatementLink" cssClass="createValidityStatementLink" url="#"/>
						<%} %>	
						<%if(isShowable("creditlineURL")) {%>
							<liferay-ui:icon  message="CREDIT_LINE_STATEMENT" target="_blank" id="creditlineURL" cssClass="SOSCreditURL" url="#"/>
						<%} %>
						<c:if test="${isAlepoPCRFDeployed}">
							<c:if test="${not cusPojo.subscriber.isPrepaid && isMBR && _currentState eq 'ACTIVE'}">
								<%if(isShowable("manageSharing")) {%>
									<liferay-ui:icon  message="MANAGE_SHARING" target="_blank" id="manageSharing" cssClass="manageSharing" url="#"/>
								<%} %>	
							</c:if>
						</c:if>	
						<%if(isShowable("recurringGiftDetails")) {%>
							<liferay-ui:icon  message="RECURRING_GIFT" target="_blank" id="recurringGiftDetails" cssClass="recurringGiftDetails" url="#"/>
						<%} %>	
					</liferay-ui:icon-menu>
					</div>	
			</div>
			<div class="usage-card-body py-2">
				<alepo-core:div class="row py-2 nowrap" dependson="subscriptionIdentifier" id="block3_subscriptionIdentifier">
						<div class="col-md-6 row pb-2">
                            <div class="col-md-4 pt-3">
                                <label class="ml-5"><liferay-ui:message key="SUBSCRIPTION_IDENTIFIER" /></label>
                            </div>
                                <div class="col-lg-6 col-md-6 col-xs-6 identifier">
                                    <div class="row">
                                    <select name="block3_identifier" id="block3_identifier" style="width:100%">
                                        <c:forEach items="${sInfo.blocks}" var="block">
                                            <option value="${block.indentifier}-${block.iType}">
                                                <c:if test="${not empty block.indentifier }" >
                                                    ${block.indentifier} - ${fn:toUpperCase(block.iType)}
                                                </c:if>
                                            </option>
                                        </c:forEach>
                                    </select>
                                    </div>
                                </div>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
						</div>
					</alepo-core:div> 
				<alepo-core:div dependson="subscriptionBanks">
					<c:if test="${bankChartEnabled}">
						<%@ include file="subscriptionBanksChart.jsp"%>
					</c:if>
					<c:if test="${!bankChartEnabled}">
						<%@ include file="subscriptionBanksTabular.jsp"%>
					</c:if>
				</alepo-core:div>
			</div>	
		</alepo-core:div>
	</alepo-core:div>
