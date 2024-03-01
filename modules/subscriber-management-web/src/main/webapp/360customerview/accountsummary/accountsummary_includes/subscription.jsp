
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@include file="banktypes.js.jsp" %>

<script type="text/javascript">
	jQuery(document).ready(function(){
		$('.subscriptionCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('changeProduct')>-1){
		    	modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />','${changePlanURL}',600,600);
		    }else if($(this).parent().attr('class').indexOf('changePlanEOP')>-1){
		    	modalPopup('<liferay-ui:message key="CHANGE_PLAN_EOP" />','${ changeEOP_URL}', 600, 600);
		    }else if($(this).parent().attr('class').indexOf('manualRenewal')>-1){
		    	modalPopup('<liferay-ui:message key="MANUAL_RENEW" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/manualRenew.jsp&CMD=manualrenew&autoRenew=1', 500, 450);
		    }else if($(this).parent().attr('class').indexOf('manageServices')>-1){
		    	return openTab(<%=((Map)session.getAttribute("tabsMap")).get("SERVICES") %>);
		    }else if($(this).parent().attr('class').indexOf('purchaseContract')>-1){
		    	modalPopup('<liferay-ui:message key="PURCHASE_CONTRACT" />','${ purchaseContractURL}', 600, 600);
		    }
		 });
		$('.contractCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('terminateContract')>-1){
		    	modalPopup('<liferay-ui:message key="TERMINATE_CONTRACT" />','${terminateContractURL}',800,800);
		    }else if($(this).parent().attr('class').indexOf('updateContract')>-1){
		    	modalPopup('<liferay-ui:message key="UPDATE_CONTRACT" />',' ', 600, 600);
		    }
		 });
		$('.usagebalanceCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('refillByPhysicalVoucher')>-1){
		    	modalPopup('<liferay-ui:message key="REFILL_BY_PHYSICAL_VOUCHER" />','${refillByPhysicalVoucherURL}', 800,800);
		    }else if($(this).parent().attr('class').indexOf('vocuherRefillByOfferURL')>-1){
		    	modalPopup('<liferay-ui:message key="REFILL_BY_OFFER" />','${vocuherRefillByOfferURL}', 800, 800);
// 		    }else if($(this).parent().attr('class').indexOf('refillByDynamicBalanceURL')>-1){
// 		    	modalPopup('<liferay-ui:message key="REFILL_DYNAMIC_BALANCE" />','${refillByDynamicBalanceURL}', 600, 600);
		    }else if($(this).parent().attr('class').indexOf('expiredBanks')>-1){
		    	modalPopup('<liferay-ui:message key="EXPIRED_BANKS" />','${showxpiredBanks}', 800, 500);
	 		}else if($(this).parent().attr('class').indexOf('createStatementLink')>-1){
	 			modalPopup('<liferay-ui:message key="ADJUST_BANK_STATEMENT" />','${createStatementLink}', 800, 500);
	 		}else if($(this).parent().attr('class').indexOf('createValidityStatementLink')>-1){
	 			createValidityStatementLink('');
	 		}else if($(this).parent().attr('class').indexOf('SOSCreditURL')>-1){
		    	modalPopup('<liferay-ui:message key="CREDIT_LINE_STATEMENT" />','${SOSCreditURL}', 600, 600);
	 		}else if($(this).parent().attr('class').indexOf('manageSharing')>-1){
		    	modalPopup('<liferay-ui:message key="MANAGE_SHARING" />','${manageSharingURL}', 600, 600);
	 		}else if($(this).parent().attr('class').indexOf('recurringGiftDetails')>-1){
		    	modalPopup('<liferay-ui:message key="RECURRING_GIFT_TRANSFER_DETAILS" />','${recurringGift}', 600, 600);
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
	
	function getSubscribedOfferBlockCls()
	{
		var identifierText=$("#block3_identifier").val();
		return identifierText.split('-')[0];
	}
	
	function renderBankTable(){
		console.log('Rendering Bank Table');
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
                $('#subscriptionBanksTabular').html('<span class="processing">&nbsp;</span>');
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
		
</script>
<c:if test="${cusPojo.subscriber.contractIndex ne 0}">

<alepo-core:div class="card customer360card contractCard" id="block5">
		<div class="alepo-card-header">
				<h4 ><liferay-ui:message key="CONTRACT"/> </h4>	
				<div id="contractmenu" class="onclick-Menu" >
				<liferay-ui:icon-menu id="contractmenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">	
					<c:if test="${_currentState ne 'FINALIZED' && cusPojo.subscriber.contractIndex ne 0 }">
						<%if(isShowable("terminateContract")) {%>
								<liferay-ui:icon  message="TERMINATE_CONTRACT" target="_blank" id="terminateContract" cssClass="terminateContract" url="#"/>
						<%} %>
					</c:if>
					<c:if test="${_currentState ne 'FINALIZED' && cusPojo.subscriber.contractIndex ne 0 }">
						<%if(isShowable("updateContract")) {%>
								<liferay-ui:icon  message="UPDATE_CONTRACT" target="_blank" id="updateContract" cssClass="updateContract" url="#"/>
						<%} %>
					</c:if>
					
				</liferay-ui:icon-menu>
				</div>
		</div>

		<div class="alepo-block">
			<alepo-core:div class="panel-body" dependson="contract">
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

<alepo-core:div class="card customer360card subscriptionCard" id="block3">
	<div class="alepo-card-header">
			<h4 ><liferay-ui:message key="SUBSCRIPTION"/> </h4>	
			<div id="subscriptionmenu" class="onclick-Menu" >
			<liferay-ui:icon-menu id="subscriptionmenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">	
				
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
			</liferay-ui:icon-menu>
			</div>
	</div>

	<div class="alepo-card-body"> 
		<alepo-core:div dependson="subscription">
			<alepo-core:div class="row nowrap" dependson="planName" id="block3_planName">
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<label class="pull-text-right"><liferay-ui:message key="PLAN_NAME" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6  planName">  
					${sInfo.planName}
				</div>
			</alepo-core:div>
			<alepo-core:div class="row nowrap" dependson="planDescription" id="block3_planDescription">
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<label class="pull-text-right"><liferay-ui:message key="PLAN_DESCRIPTION" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6  planDescription">  
					${sInfo.planDescription}
				</div>
			</alepo-core:div>
			<alepo-core:div class="row nowrap" dependson="subscriptionIdentifier" id="block3_subscriptionIdentifier">
				<div class="col-lg-6 col-md-6 col-xs-6">
				<label class="pt-3"><liferay-ui:message key="SUBSCRIPTION_IDENTIFIER" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6  identifier">
					<div class="row"> 
					<select name="block3_identifier" style="width:65%">
    					<c:forEach items="${sInfo.blocks}" var="block"> 
							<option value="${block.indentifier}-${block.iType}">
								<c:if test="${not empty block.indentifier }" > 
									${block.indentifier} - ${block.subscriptionType} 
								</c:if> 
							</option>
						</c:forEach>
  					</select>
  					&nbsp;
  					<a href="javascript:;;" id="gotoServices" class="pt-2" onclick="return openTab(<%=((Map)session.getAttribute("tabsMap")).get("SERVICES") %>);"><liferay-ui:message key="SERVICES" />&nbsp;></a>
  				   </div>
				</div>
			</alepo-core:div>
			<% if(subscriberDetail.getOnExpireAction()==1){
				Plan plandetail=PlanLocalServiceUtil.getPlan(Long.parseLong(String.valueOf(subscriberDetail.getNewPlanIndex())));
				%>
			<alepo-core:div class="row nowrap" dependson="planChangeScheduled" id="block3_planScheduled">
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<label class="pull-text-right"><liferay-ui:message key="PLAN_CHANGE_SCHEDULED" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6  planChangeScheduled">  
					<%=subscriber.getExpiryDate()!=null?(DateUtil.getDate(subscriber.getExpiryDate(),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault())):" " %>
				</div>
			</alepo-core:div>
			<alepo-core:div class="row nowrap" dependson="eopPlanName" id="block3_eopPlanName">
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<label class="pull-text-right"><liferay-ui:message key="NEW_PLAN_NAME" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6  NewPlan">  
					<%=plandetail.getPlanName() %> &nbsp; <a href="javascript: void(0);" style="color:#0080C0" id="revokeChangePlanEOP" onClick="modalPopup('<liferay-ui:message key="REVOKE_CHANGE_PLAN_EOP" />', '${revokechangePlanEOP_URL}', 430, 350);"><liferay-ui:message key="REVOKE_CHANGE_PLAN_EOP" /></a>
				</div>
			</alepo-core:div>
			<alepo-core:div class="row nowrap" dependson="eopPlanDescription" id="block3_eopPlanDescription">
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<label class="pull-text-right"><liferay-ui:message key="NEW_PLAN_DESCRIPTION" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6  NewPlan">  
					<%=(plandetail.getDescription()!=null)?plandetail.getDescription():"" %>
				</div>
			</alepo-core:div>
			<% }%>
			<!--
			<div class="row"><hr></div>
			<div class="row">
				<div class="col-lg-12 col-md-12 col-xs-12 "><label><b style=" font-size: 15px;"><liferay-ui:message key="SUBSCRIBED_OFFERS" /></b> </label>
				</div>
			</div>
			<c:forEach items="${sInfo.blocks}" var="block" > 	
				<div id="subscribedServicesBlock"  class="${block.indentifier} service-block">
					<c:forEach items="${block.option.serviceDetails}" var="sd" varStatus="status">
						<alepo-core:div expand-handler="${sd.sOption.serviceOptionIndex}" class="to-expand doExpand row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 pull-text-right"><label><b>${sd.serviceName}</b> </label></div>
							<div class="col-lg-6 col-md-6 col-xs-6 " ></div>
						</alepo-core:div>
						<alepo-core:div expand-handler="${sd.sOption.serviceOptionIndex}" class="to-expand doExpand row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 pull-text-right">${sd.sOption.serviceOptionName}</div>
							<div class="col-lg-4 col-md-4 col-xs-4">
								${sd.serviceValidity} 
								<c:if test="${not empty sd.parameters}" >
									<alepo-core:span dependson="updateService">
									<a href="javascript: void(0);" style="color:#0080C0" onclick='modalPopup("Update Service","<liferay-portlet:renderURL  windowState='exclusive' >
										<liferay-portlet:param name='mvcPath' value='/ase/managedaddonservices_action' />
										<liferay-portlet:param name='userId' value="${cusPojo.subscriber.subscriberId}"/>
										<liferay-portlet:param name='from360' value='from360'/>
										<liferay-portlet:param name='OptionName' value='${sd.sOption.serviceOptionName }'/>
										<liferay-portlet:param name='Name' value='${sd.sOption.serviceName }'/>
										<liferay-portlet:param name='serviceTransactionIndex' value='${sd.serviceTransactionIndex}'/>
										<liferay-portlet:param name='subscriberId' value='${cusPojo.subscriber.subscriberId}'/>
										<liferay-portlet:param name='userIndex' value='${cusPojo.subscriber.subscriberIndex}'/>
										<liferay-portlet:param name='CMD' value='form'/>
										</liferay-portlet:renderURL >");'><div id="updateService" class="edit-icon"></div>
									</a>
									</alepo-core:span>
								</c:if>
								&nbsp;
								<c:if test="${sd.sOption.purchaseOption ne 0}" >
									<a href="javascript: void(0);" style="color:#0080C0" style="padding-left: 10px;" onclick='modalPopup("CancelService","<liferay-portlet:renderURL  windowState='exclusive'  >
										<liferay-portlet:param name='mvcPath' value='/ase/managedaddonservices_action' />
										<liferay-portlet:param name='userId' value="${cusPojo.subscriber.subscriberId}"/>
										<liferay-portlet:param name='from360' value='from360'/>
										<liferay-portlet:param name='OptionName' value='${sd.sOption.serviceOptionName }'/>
										<liferay-portlet:param name='Name' value='${sd.sOption.serviceName }'/>
										<liferay-portlet:param name='serviceTransactionIndex' value='${sd.serviceTransactionIndex}'/>
										<liferay-portlet:param name='subscriberId' value='${cusPojo.subscriber.subscriberId}'/>
										<liferay-portlet:param name='userIndex' value='${cusPojo.subscriber.subscriberIndex}'/>
										<liferay-portlet:param name='Operation' value='Cancel'/>
										<liferay-portlet:param name='CMD' value='cancelservice'/>
										</liferay-portlet:renderURL >");'><img src='/wintersky-theme/images/ase/redicon.png'/>
									</a> 
								</c:if>
							</div>
							<div class="col-lg-2 col-md-2 col-xs-2 bHolder pull-text-right">
								<a href="javascript: void(0);" style="color:#0080C0" ><div class="collapsable-expand"></div></a>
							</div>
						</alepo-core:div>
						<c:forEach var="keyValue" items="${sd.parameters}">
							<alepo-core:div class="row ${sd.sOption.serviceOptionIndex} notDisplay nowrap">
								<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right">${keyValue.key }</label></div>
								<div class="col-lg-6 col-md-6 col-xs-6  planDescription">  
									${keyValue.value}
								</div>
							</alepo-core:div>
						</c:forEach>
					</c:forEach>
					<c:if test="${not empty block.option.serviceDetails}" > 	
					<alepo-core:div class="row collapsable expand nowrap" >
						<div class="col-lg-10 col-md-10 col-xs-10 "></div>						
						<div class="col-lg-1 col-md-1 col-xs-1 ">
						<a href="javascript: void(0);" id="gotoServices" style="color:#0080C0" ><div class="collapsable-expand" ></div></a>
						</div>
					</alepo-core:div>
					</c:if> 
				</div>
			</c:forEach>						
			-->
		</alepo-core:div>
	</div>
</alepo-core:div>

<alepo-core:div class="card customer360card usagebalanceCard" id="block4">
	<div class="alepo-card-header">
			<h4 ><liferay-ui:message key="USAGAE_BALANCE_SECTION"/> </h4>	
			<div id="usagebalancemenu" class="onclick-Menu" >
			<liferay-ui:icon-menu id="usagebalancemenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">	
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

	<div class="alepo-block"> 
		<alepo-core:div class="panel-body" dependson="subscriptionBanks">
			<c:if test="${bankChartEnabled}">
				<!-- TODO:Include JSPs  subscriptionBanksChart.jsp-->
			</c:if>
			<c:if test="${!bankChartEnabled}">
				<!-- TODO:Include JSPs  subscriptionBanksTabular.jsp-->
			</c:if>
		</alepo-core:div>
	</div>	
</alepo-core:div>

<script type="text/javascript">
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