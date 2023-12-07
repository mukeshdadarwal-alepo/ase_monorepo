<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.AccountsSwitchFees" />
<jsp:directive.page  import="com.alepo.product.ase.service.AccountsSwitchFeesLocalServiceUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />


<%
	int switchGlCode = 0;
	AccountsSwitchFees accountSwitchfees = null;
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount()); 
	String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
	Long accountSwitchFeesIndex = GetterUtil.getLong(request.getParameter("recId"));
	String strutsActionPath = "/ase/accountsswitchfees_view";
	actionURL.setParameter("struts_action", strutsActionPath);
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
		oTableAccountSwitchFees.fnDraw(true);
	}
</script>

<form onsuccess="afterswitchingSuccess" id="alepo-accountswitchfees-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="accountsSwitchFeesIndex" value="<%=accountSwitchfees.getAccountsSwitchFeesIndex()%>"/>
   <fieldset>
	<legend><alepo-core:message key="ACCOUNTS_SWITCH_FEES_INFORMATION" /> </legend>
	<div class="colapse-section">
		<table   class="taglib-search-iterator">
			<alepo-core:tr valign="top">
				<alepo-core:td width="50%">					
					<table width="50%" class="taglib-search-iterator">				
						<alepo-core:tr dependson="origAccountIndex">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="ORIG_ACCOUNT_INDEX" dependson="origAccountIndex"/></label>
							</alepo-core:td>
							<alepo-core:td  width="25%">	
								<alepo-core:select name="origAccountIndex"   >
										<option value="0"> All </option>
										<c:forEach items="${planList}" var="plan">
											<option value="${plan.planIndex}" <c:out value="${accountSwitchfees.origAccountIndex == plan.planIndex?'selected':''}"/>>${plan.planName}</option>
										</c:forEach>							
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="destAccountIndex">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="DEST_ACCOUNT_INDEX" dependson="destAccountIndex"/></label>
							</alepo-core:td>
							<alepo-core:td  width="25%">	
								<alepo-core:select name="destAccountIndex"   >
										<option value="0"> All </option>
										<c:forEach items="${planList}" var="plan">
											<option value="${plan.planIndex}" <c:out value="${accountSwitchfees.destAccountIndex == plan.planIndex?'selected':''}"/>>${plan.planName}</option>
										</c:forEach>							
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>	
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%">
					<table width="50%" class="taglib-search-iterator">						
						
					</table>
				</alepo-core:td>
			</alepo-core:tr>
			</table>
			<legend><alepo-core:message key="ACCOUNTSSWITCHFEES_CHARGE_SECTION" /> </legend>
			<table   class="taglib-search-iterator">
			<alepo-core:tr valign="top">
				<alepo-core:td width="50%">
					
					<table width="50%" class="taglib-search-iterator">				
						<alepo-core:tr dependson="charge">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="SWITCH_CHARGE" dependson="charge"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<alepo-core:input type="text" class="number" maxlength="9"  name="charge" value="${accountSwitchfees.charge}"/><b><%=currencySymbol%>&nbsp;</b>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="switchGlCode">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="SWITCH_GL_CODE" dependson="switchGlCode"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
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
							</alepo-core:td>
						</alepo-core:tr>
						
						<alepo-core:tr dependson="servicesSetupFee">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="SERVICE_SETUP_FEE" dependson="servicesSetupFee"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<alepo-core:check name="servicesSetupFee"  checked="${accountSwitchfees.servicesSetupFee eq true}"  /></label>
							</alepo-core:td>
						</alepo-core:tr>
						
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%" id="switchFeesection">
					<table width="50%" class="taglib-search-iterator">						
						<alepo-core:tr dependson="noRefundOnSwitch">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="NO_REFUND_ON_SWITCH" dependson="noRefundOnSwitch"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<alepo-core:check name="noRefundOnSwitch"  checked="${accountSwitchfees.noRefundOnSwitch eq true}"  />
							</alepo-core:td>
						</alepo-core:tr>					
						<alepo-core:tr dependson="carryOverBank">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="ACCOUNTSSWITCHFEES_ACCOUNT_RESET_REMAIN_BANK" dependson="carryOverBank"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<alepo-core:check name="carryOverBank"  checked="${accountSwitchfees.carryOverBank eq true}"  /></label>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
			</table>
			<legend><alepo-core:message key="ACCOUNTSSWITCHFEES_APPLICABLE_FOR_SECTION" /> </legend>
			<table   class="taglib-search-iterator">
			<alepo-core:tr valign="top">
				<alepo-core:td width="42.5%">					
					<table width="50%" class="taglib-search-iterator">									
						<alepo-core:tr>
							<alepo-core:td width="25%"> <label>Immediate</label> 
							</alepo-core:td>
							<alepo-core:td width="25%"> 
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="adminImmediate">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="ADMIN_IMMEDIATE" dependson="adminImmediate"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							    <%if(accountSwitchFeesIndex == 0L) { %>
								    <alepo-core:check name="adminImmediate"  checked="true"  />
								<%}else{%>
								    <alepo-core:check name="adminImmediate"  checked="${accountSwitchfees.adminImmediate eq true}"  />
								<%}%>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="userImmediate">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="USER_IMMEDIATE" dependson="userImmediate"/></label>
							</alepo-core:td><alepo-core:td width="25%">
								<alepo-core:check name="userImmediate"  checked="${accountSwitchfees.userImmediate eq true}"  />
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%">
					<table width="50%" class="taglib-search-iterator">						
						<alepo-core:tr>
							<alepo-core:td width="25%"> <label>End of period</label> 
							</alepo-core:td>
							<alepo-core:td width="25%"> 
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="adminPeriodEnd">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="ADMIN_PERIOD_END" dependson="adminPeriodEnd"/></label>
							</alepo-core:td><alepo-core:td width="25%">
							<%if(accountSwitchFeesIndex == 0L) { %>
                                <alepo-core:check name="adminPeriodEnd"  checked="true"  />
                            <%}else{%>
                                <alepo-core:check name="adminPeriodEnd"  checked="${accountSwitchfees.adminPeriodEnd eq true}"  />
                            <%}%>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="userPeriodEnd">
							<alepo-core:td width="25%">
								<label><alepo-core:message key="USER_PERIOD_END" dependson="userPeriodEnd"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<alepo-core:check name="userPeriodEnd"  checked="${accountSwitchfees.userPeriodEnd eq true}"  />
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
			</table>
		</fieldset>
		<hr/>
		<br/>
		<div class="actions">
		<%if(accountSwitchFeesIndex == 0L){%>
			<alepo-core:submit id="save-button"  languageKey='SAVE' class="save-button" dependson="save"/>
			<input id="reset-button" type="button" onclick="resetForm('alepo-accountswitchfees-fm');setDefaultValues()" value="<liferay-ui:message key="RESET" />">
		<%}else{%>
			<alepo-core:submit id="save-button"  languageKey='UPDATE' class="update-button" dependson="update"/>
		<%}%>
			<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="oTableAccountSwitchFees_cancelPage()"> 
		</div>
	</div>
</form>
