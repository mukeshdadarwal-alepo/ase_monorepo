<%@ include file="../init.jsp"%>
<%
	int switchGlCode = 0;
	AccountsSwitchFees accountSwitchfees = null;
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount()); 
	String currencySymbol = ConfUtil.getInstance().getKeyValue("Constants", "CurrencySymbol", "");
	Long accountSwitchFeesIndex = GetterUtil.getLong(request.getParameter("recId"));
	if(accountSwitchFeesIndex == 0L)
	{
	    accountSwitchfees = AccountsSwitchFeesLocalServiceUtil.createAccountsSwitchFees(accountSwitchFeesIndex);
	    actionURL.setParameter("CMD", "addAccountSwitchFees");
	}
	else
	{
	    accountSwitchfees = AccountsSwitchFeesLocalServiceUtil.getAccountsSwitchFees(accountSwitchFeesIndex);
	    actionURL.setParameter("CMD", "updateAccountSwitchFees");
	    switchGlCode = accountSwitchfees.getSwitchGlCode();
	}
 	request.setAttribute("planList", planList);
 	request.setAttribute("accountSwitchfees", accountSwitchfees);
 	request.setAttribute("switchGlCode", switchGlCode);
 	request.setAttribute("glCodeMap",ConfUtil.getInstance().getKeyValues("[GLCode]","Message.properties"));

%>

<script type="text/javascript">


	$(document).ready(function()
	{
	  makeAjaxSubmit('alepo-accountswitchfees-fm', false, true);
	});
	
	function afterswitchingSuccess(){
		oTableAccountSwitchFees.draw(true);
	}
</script>
<alepo-core:div class="card">
<form onsuccess="afterswitchingSuccess" id="alepo-accountswitchfees-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="accountsSwitchFeesIndex" value="<%=accountSwitchfees.getAccountsSwitchFeesIndex()%>"/>
	<h4 class="alepo-card-header generic-text-color"><alepo-core:message key="ACCOUNTS_SWITCH_FEES_INFORMATION" /> </h4>
	<div class="alepo-card-body border-bottom card-border-color">
	<div class="colapse-section">
			<alepo-core:div class="row px-2 ml-1 taglib-search-iterator">
						<alepo-core:div class="col-md-6 pb-2" dependson="origAccountIndex">
							<alepo-core:div class="row">
								<label><alepo-core:message key="ORIG_ACCOUNT_INDEX" dependson="origAccountIndex"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:select name="origAccountIndex">
									<option value="0"> All </option>
									<c:forEach items="${planList}" var="plan">
										<option value="${plan.planIndex}" <c:out value="${accountSwitchfees.origAccountIndex == plan.planIndex?'selected':''}"/>>
											${plan.planName}
										</option>
									</c:forEach>							
								</alepo-core:select>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2 px-0" dependson="destAccountIndex">
							<alepo-core:div class="row">
								<label><alepo-core:message key="DEST_ACCOUNT_INDEX" dependson="destAccountIndex"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:select name="destAccountIndex">
									<option value="0"> All </option>
									<c:forEach items="${planList}" var="plan">
										<option value="${plan.planIndex}" <c:out value="${accountSwitchfees.destAccountIndex == plan.planIndex?'selected':''}"/>>
											${plan.planName}
										</option>
									</c:forEach>							
								</alepo-core:select>
							</alepo-core:div>
						</alepo-core:div>
			</alepo-core:div>
		<fieldset class="px-1 ml-2" style="width:96%">
			<legend><label><alepo-core:message key="ACCOUNTSSWITCHFEES_CHARGE_SECTION" /></label></legend>
				<alepo-core:div class="row px-1 ml-1 taglib-search-iterator">
							<alepo-core:div class="col-md-6 pb-2" dependson="charge">
								<alepo-core:div class="row">
									<label><alepo-core:message key="SWITCH_CHARGE" dependson="charge"/></label>
								</alepo-core:div>
								<div class="input-group row mb-3">
                                      <div class="input-group-prepend">
                                        <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                                      </div>
                                       <alepo-core:input type="text" class="number mx-0 prepend-left" maxlength="9"  name="charge" value="${accountSwitchfees.charge}"/>
                                </div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="switchGlCode">
								<alepo-core:div class="row">
									<label><alepo-core:message key="SWITCH_GL_CODE" dependson="switchGlCode"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<c:set var="glCode" scope="request" value="520"/>
									<c:if test="${switchGlCode != 0}">
										<c:set var="glCode" scope="request" value="${switchGlCode}"/>
									</c:if>
									<c:set var="glCodeOverusage" scope="request" value="${glCode}"/>
									<alepo-core:select name="switchGlCode" >
										<option value="">--None--</option>
										<c:forEach items="${glCodeMap}" var="entryglCode">
											<option value="${entryglCode.key}" <c:out value="${glCodeOverusage == entryglCode.key?'selected':''}" />>${entryglCode.value}</option>
										</c:forEach>
									</alepo-core:select>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="servicesSetupFee">
								<alepo-core:div class="row">
									<alepo-core:check name="servicesSetupFee" checked="${accountSwitchfees.servicesSetupFee eq true}" />&nbsp;&nbsp;&nbsp;&nbsp;
									<label><alepo-core:message key="SERVICE_SETUP_FEE" dependson="servicesSetupFee"/></label>
								</alepo-core:div>
							</alepo-core:div>

							<alepo-core:div class="col-md-6 pb-2" dependson="noRefundOnSwitch" id="switchFeesection">
								<alepo-core:div class="row">
									<alepo-core:check name="noRefundOnSwitch" checked="${accountSwitchfees.noRefundOnSwitch eq true}" />&nbsp;&nbsp;&nbsp;&nbsp;
									<label><alepo-core:message key="NO_REFUND_ON_SWITCH" dependson="noRefundOnSwitch"/></label>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2" dependson="carryOverBank">
								<alepo-core:div class="row">
									<alepo-core:check name="carryOverBank" checked="${accountSwitchfees.carryOverBank eq true}" />&nbsp;&nbsp;&nbsp;&nbsp;
									<label><alepo-core:message key="ACCOUNTSSWITCHFEES_ACCOUNT_RESET_REMAIN_BANK" dependson="carryOverBank"/></label>
								</alepo-core:div>
							</alepo-core:div>
				</alepo-core:div>
		</fieldset>	

		<fieldset class="px-1 ml-2" style="width:96%" >
		<legend><label><alepo-core:message key="ACCOUNTSSWITCHFEES_APPLICABLE_FOR_SECTION" /></label> </legend>
			<alepo-core:div class="row px-1 ml-1 taglib-search-iterator">
				 <alepo-core:div class="col-md-6 pb-2">
			            <alepo-core:div class="row">
			                <label><alepo-core:message key="IMMEDIATE"/></label>
			            </alepo-core:div>
			            <alepo-core:div class="row" dependson="adminImmediate">
							<%if(accountSwitchFeesIndex == 0L) { %>
								<alepo-core:check name="adminImmediate"  checked="true"  />
							<%}else{%>
								<alepo-core:check name="adminImmediate"  checked="${accountSwitchfees.adminImmediate eq true}"  />
							<%}%>
							&nbsp;&nbsp;&nbsp;&nbsp;<label><alepo-core:message key="ADMIN_IMMEDIATE" dependson="adminImmediate"/></label>
			            </alepo-core:div>
			            
			            <alepo-core:div class="row" dependson="userImmediate">
			                	<alepo-core:check name="userImmediate" checked="${accountSwitchfees.userImmediate eq true}"/>&nbsp;&nbsp;&nbsp;&nbsp;
			                    <label><alepo-core:message key="USER_IMMEDIATE" dependson="userImmediate"/></label>
			            </alepo-core:div>        
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2">
			            <alepo-core:div class="row">
			                <label><alepo-core:message key="END_OF_PERIOD"/></label>
			            </alepo-core:div>
			            <alepo-core:div class="row" dependson="adminPeriodEnd">
							<%if(accountSwitchFeesIndex == 0L) { %>
                                <alepo-core:check name="adminPeriodEnd"  checked="true"  />
                            <%}else{%>
                                <alepo-core:check name="adminPeriodEnd"  checked="${accountSwitchfees.adminPeriodEnd eq true}"  />
                            <%}%>
							&nbsp;&nbsp;&nbsp;&nbsp;<label><alepo-core:message key="ADMIN_PERIOD_END" dependson="adminPeriodEnd"/></label>
			            </alepo-core:div>
			            <alepo-core:div class="row" dependson="userPeriodEnd">
			                	<alepo-core:check name="userPeriodEnd" checked="${accountSwitchfees.userPeriodEnd eq true}"/>&nbsp;&nbsp;&nbsp;&nbsp;
			                    <label><alepo-core:message key="USER_PERIOD_END" dependson="userPeriodEnd"/></label>
			            </alepo-core:div>
			    </alepo-core:div> 
			</alepo-core:div>
		</fieldset>

		<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		<%if(accountSwitchFeesIndex == 0L){%>
			<button type="submit" id="save-button" class="save-button" dependson="save">
              <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key='SAVE'/>
            </button>
			<button type="button" id="reset-button" onclick="resetForm('alepo-accountswitchfees-fm');setDefaultValues()">
              <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
            </button>
		<%}else{%>
			<button type="submit" id="save-button" class="update-button" dependson="update">
              <i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key='UPDATE'/>
            </button>
		<%}%>
			<button type="button" class="cancel-button" onclick="location.href='<%=renderURL.toString()%>'">
              <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
            </button>
		</alepo-core:div>
	</div>
	</div>
</form>
</alepo-core:div>