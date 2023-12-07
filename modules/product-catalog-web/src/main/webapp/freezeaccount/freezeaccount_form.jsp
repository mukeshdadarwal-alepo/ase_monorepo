<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>

<jsp:directive.page import= "com.alepo.product.ase.model.FreezeAccountPolicy"/>
<jsp:directive.page import= "com.alepo.product.ase.service.FreezeAccountPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.FeesType"/>
<jsp:directive.page import="com.alepo.product.ase.service.FeesTypeLocalServiceUtil"/>

<%
	String strutsActionPath = "/ase/freezeaccountpolicy_action";
	
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", FreezeAccountPolicy.class.getName());

	FreezeAccountPolicy freezeAccountPolicy = null;
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	
	if(recordId == 0L)
	{
		actionURL.setParameter("CMD", "addFreezeAccountPolicy");
		actionURL.setParameter("generatePrimaryKey", "true");
		freezeAccountPolicy = FreezeAccountPolicyLocalServiceUtil.createFreezeAccountPolicy(recordId);
		freezeAccountPolicy.setGlCodeForFixedFreezeFee(511);
		freezeAccountPolicy.setGlCodePerBillingCycle(536);
	}
	else
	{
	    actionURL.setParameter("CMD", "updateFreezeAccountPolicy");
	    freezeAccountPolicy = FreezeAccountPolicyLocalServiceUtil.getFreezeAccountPolicy(recordId);
	}
	
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	request.setAttribute("recordId", recordId);
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("freezeAccountPolicy", freezeAccountPolicy);
    request.setAttribute("currencySymbol", currencySymbol);
    
   	List<FeesType> feeTypes = FeesTypeLocalServiceUtil.getFeesTypes(0, FeesTypeLocalServiceUtil.getFeesTypesCount());
    request.setAttribute("feeTypes", feeTypes);
%>

<script type="text/javascript">	

	jQuery(document).ready(function() {
		
		var recordId = "${recordId}";
		if (recordId!=0) {
			makeAjaxSubmit('freezeAccountPolicy-fm', false, true);
		}
		else 
		{
			makeAjaxSubmit('freezeAccountPolicy-fm', true, true);
		}
	});
	
</script>
<div id="freezeAccountPolicy" >		
	<form id="freezeAccountPolicy-fm" name="fm" action="${actionURL}" method="POST">
		<fieldset>
			<legend><alepo-core:message key="FREEZEACCOUNTPOLICY"/></legend>
			<table class="taglib-search-iterator" style="width:100%">
				<alepo-core:tr>
					<alepo-core:td valign="top">
						<table class="taglib-search-iterator">
							<alepo-core:tr dependson="freezeAccountPolicyName">
								<alepo-core:td>
									<alepo-core:span class="freezeAccountPolicyName">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FREEZEACCOUNTPOLICYNAME" dependson="freezeAccountPolicyName"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<input type="hidden" name="freezeAccountPolicyIndex" value="${recordId}" class="required"/>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="freezeAccountPolicyName"  maxchars="255" size="39" value ="${freezeAccountPolicy.freezeAccountPolicyName}" class="" />
										</c:when>
										<c:otherwise>
											<alepo-core:input name="freezeAccountPolicyName" maxchars="255" size="39" class="" />
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="description">
								<alepo-core:td colspan="1">
									<alepo-core:span class="description">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_DESCRIPTION" dependson="description"/></label>
									</alepo-core:span>
									<alepo-core:td colspan="2" style="display: inline-block; margin-right: 4em;">
										<alepo-core:textarea name="description" class="description" maxlength="512" 
										dependson="description" maxchars="512" cols="10" rows="1"><%=freezeAccountPolicy.getDescription()%></alepo-core:textarea>
									</alepo-core:td>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="maxFreezePeriod">
								<alepo-core:td>
									<alepo-core:span class="maxFreezePeriod">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_MAXFREEZEPERIOD" dependson="maxFreezePeriod"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<div style="width: 100%;">
										<c:choose>
											<c:when test="${recordId!=0}">
												<alepo-core:input name="maxFreezePeriod" size="39" value="${freezeAccountPolicy.maxFreezePeriod}" class="digits"/>
											</c:when>
											<c:otherwise>
												<alepo-core:input name="maxFreezePeriod" size="39" class="digits" />
											</c:otherwise>
										</c:choose>
										<alepo-core:span><b>&nbsp;Days </b></alepo-core:span>
									</div>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="minInterval">
								<alepo-core:td>
									<alepo-core:span class="minInterval">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_MININTERVAL" dependson="minInterval"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<div style="width: 100%;">
										<c:choose>
											<c:when test="${recordId!=0}">
												<alepo-core:input name="minInterval" size="39" value="${freezeAccountPolicy.minInterval}" class="digits" />
											</c:when>
											<c:otherwise>
												<alepo-core:input name="minInterval" size="39" class="digits" />
											</c:otherwise>
										</c:choose>
										<alepo-core:span><b>&nbsp;Days </b></alepo-core:span>
									</div>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="maxTimesInYear">
								<alepo-core:td>
									<alepo-core:span class="maxFreezePeriod">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_MAXTIMESINYEAR" dependson="maxTimesInYear"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="maxTimesInYear" size="39" value="${freezeAccountPolicy.maxTimesInYear}" class="digits"/>
										</c:when>
										<c:otherwise>
											<alepo-core:input name="maxTimesInYear" size="39" class="digits"/>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					</alepo-core:td>
					
					<alepo-core:td valign="top">
						<table class="taglib-search-iterator">
							<alepo-core:tr dependson="active">
								<alepo-core:td colspan="1">
								   	<alepo-core:span>
								   		<label><alepo-core:message key="ACTIVE"/></label>
								   	</alepo-core:span>
								   	<alepo-core:td colspan="2">
										<c:choose>
											<c:when test="${recordId!=0}">
												<alepo-core:check name="active" checked="${freezeAccountPolicy.active eq true}"/>
											</c:when>
											<c:otherwise>
								    			<alepo-core:check name="active" checked="true"/>
								    		</c:otherwise>
										</c:choose>
									</alepo-core:td>
								</alepo-core:td>
							</alepo-core:tr>		
							<alepo-core:tr dependson="fixedFreezeFee">
								<alepo-core:td>
									<alepo-core:span class="fixedFreezeFee">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FIXEDFREEZEFEE" dependson="fixedFreezeFee"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="fixedFreezeFee" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" size="39" value="${freezeAccountPolicy.fixedFreezeFee}"/>
										</c:when>
										<c:otherwise>
											<alepo-core:input name="fixedFreezeFee" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" size="39"/>
										</c:otherwise>
									</c:choose>
									<alepo-core:span><b>&nbsp;${currencySymbol}</b></alepo-core:span>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="glCodeForFixedFreezeFee">
								<alepo-core:td>
									<alepo-core:span class="glCodeForFixedFreezeFee">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_GLCODEFORFIXEDFREEZEFEE" dependson="glCodeForFixedFreezeFee"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:select name="glCodeForFixedFreezeFee">
												<c:set var="glCodeForFixedFreezeFeeDB" scope="request" value="${freezeAccountPolicy.glCodeForFixedFreezeFee}" />
												<c:forEach var="feeType" items="${feeTypes}">
													<option value=${feeType.glCode} <c:out value="${feeType.glCode  == glCodeForFixedFreezeFeeDB ? 'selected' : ' '}" />>${feeType.name}</option>
												</c:forEach>
											</alepo-core:select>
										</c:when>
										<c:otherwise>
											<alepo-core:select name="glCodeForFixedFreezeFee">
												<c:forEach var="feeType" items="${feeTypes}">
													<option value="${feeType.glCode}" ${feeType.glCode==511?'selected':' '}>${feeType.name}</option>
												</c:forEach>
											</alepo-core:select>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="freezeFeePerBillingCycle">
								<alepo-core:td>
									<alepo-core:span class="freezeFeePerBillingCycle">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FREEZEFEEPERBILLINGCYCLE" dependson="freezeFeePerBillingCycle"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="freezeFeePerBillingCycle" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" size="39" value="${freezeAccountPolicy.freezeFeePerBillingCycle}"/>
										</c:when>
										<c:otherwise>
											<alepo-core:input name="freezeFeePerBillingCycle" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" size="39"/>
										</c:otherwise>
									</c:choose>
									<alepo-core:span><b>&nbsp;${currencySymbol}</b></alepo-core:span>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="glCodePerBillingCycle">
								<alepo-core:td>
									<alepo-core:span class="glCodePerBillingCycle">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_GLCODEPERBILLINGCYCLE" dependson="glCodePerBillingCycle"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td style="display: inline-block; margin-right: 4em;">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:select name="glCodePerBillingCycle">
												<c:set var="glCodePerBillingCycleDB" scope="request" value="${freezeAccountPolicy.glCodePerBillingCycle}" />
												<c:forEach var="feeType" items="${feeTypes}">
													<option value=${feeType.glCode} <c:out value="${feeType.glCode  == glCodePerBillingCycleDB ? 'selected' : ' '}" />>${feeType.name}</option>
												</c:forEach>
											</alepo-core:select>
										</c:when>
										<c:otherwise>
											<alepo-core:select name="glCodePerBillingCycle">
												<c:forEach var="feeType" items="${feeTypes}">
													<option value=${feeType.glCode} ${feeType.glCode==536?'selected':' '}>${feeType.name}</option>
												</c:forEach>
											</alepo-core:select>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
						</table>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			<hr/>
			<br/>
			<alepo-core:div class="actions">
            	<c:choose>
            		<c:when test="${recordId==0}">
            			<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" class="submitbutton"/>
                    	<input id="reset-button" type="button" onclick="resetForm('freezeAccountPolicy-fm');" value="<liferay-ui:message key="RESET" />"/>
            		</c:when>
            		<c:otherwise>
            			<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="update" />
					</c:otherwise>
            	</c:choose>
            	<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="oTableFreezeAccountPolicy_cancelPage()"/>
            </alepo-core:div>
		</fieldset>
	</form>
</div>