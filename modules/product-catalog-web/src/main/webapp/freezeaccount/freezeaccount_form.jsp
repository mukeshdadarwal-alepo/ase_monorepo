<jsp:directive.include file="../init.jsp" />

<%
	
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
    request.setAttribute("GLCodes", ConfUtil.getInstance().getKeyValues("[GLCode]", "Message.properties"));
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
	
	function goToListPage()
	{
		location.href='<%=renderURL.toString()%>';
	}
	
</script>
<alepo-core:div class="card">
<div id="freezeAccountPolicy" >		
	<form id="freezeAccountPolicy-fm" name="fm" action="${actionURL}" method="POST">
		<h4 class="alepo-card-header generic-text-color"><alepo-core:message key="FREEZEACCOUNTPOLICY"/></h4>
		<div class="alepo-card-body border-bottom card-border-color">	
			<alepo-core:div class="taglib-search-iterator">	
				<alepo-core:div class="row px-4 taglib-search-iterator">
				    <alepo-core:div class="col-md-6 pb-2" dependson="freezeAccountPolicyName">
				        <alepo-core:div class="row">
				            <alepo-core:span class="freezeAccountPolicyName">
				                <label><alepo-core:message key="FREEZEACCOUNTPOLICY_FREEZEACCOUNTPOLICYNAME" dependson="freezeAccountPolicyName"/></label>
				            </alepo-core:span>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <c:choose>
				                <c:when test="${recordId!=0}">
				                    <alepo-core:input name="freezeAccountPolicyName" maxchars="255" size="39" value="${freezeAccountPolicy.freezeAccountPolicyName}" class="" />
				                    <input type="hidden" name="freezeAccountPolicyIndex" value="${recordId}" class="required"/>
				                </c:when>
				                <c:otherwise>
				                    <alepo-core:input name="freezeAccountPolicyName" maxchars="255" size="39" class="" />
				                </c:otherwise>
				            </c:choose>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="active">
				        <alepo-core:div class="row pt-4">
				        	<c:choose>
				                <c:when test="${recordId!=0}">
				                    <alepo-core:check name="active" checked="${freezeAccountPolicy.active eq true}"/>
				                </c:when>
				                <c:otherwise>
				                    <alepo-core:check name="active" checked="true"/>
				                </c:otherwise>
				            </c:choose>
				            <label><alepo-core:message key="ACTIVE"/></label>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="description">
				        <alepo-core:div class="row">
				            <alepo-core:span class="description">
				                <label><alepo-core:message key="FREEZEACCOUNTPOLICY_DESCRIPTION" dependson="description"/></label>
				            </alepo-core:span>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <alepo-core:textarea name="description" class="description" maxlength="512" dependson="description" maxchars="512" cols="10" rows="1"><%=freezeAccountPolicy.getDescription()%></alepo-core:textarea>
				        </alepo-core:div>
				    </alepo-core:div>
			    
				    <alepo-core:div class="col-md-6 pb-2" dependson="maxFreezePeriod">
				        <alepo-core:div class="row">
				            <alepo-core:span class="maxFreezePeriod">
				                <label><alepo-core:message key="FREEZEACCOUNTPOLICY_MAXFREEZEPERIOD" dependson="maxFreezePeriod"/></label>
				            </alepo-core:span>
				        </alepo-core:div>
				        <div class="input-group row mb-3" >
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><liferay-ui:message key="Days" /></span>
                              </div>
                                <c:choose>
                                    <c:when test="${recordId!=0}">
                                        <alepo-core:input name="maxFreezePeriod" size="39" value="${freezeAccountPolicy.maxFreezePeriod}" class="digits mx-0 prepend-left"/>
                                    </c:when>
                                    <c:otherwise>
                                        <alepo-core:input name="maxFreezePeriod" size="39" class="digits mx-0 prepend-left" />
                                    </c:otherwise>
                                </c:choose>
                        </div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="maxTimesInYear">
				        <alepo-core:div class="row">
				            <alepo-core:span class="maxFreezePeriod">
				                <label><alepo-core:message key="FREEZEACCOUNTPOLICY_MAXTIMESINYEAR" dependson="maxTimesInYear"/></label>
				            </alepo-core:span>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <c:choose>
				                <c:when test="${recordId!=0}">
				                    <alepo-core:input name="maxTimesInYear" size="39" value="${freezeAccountPolicy.maxTimesInYear}" class="digits"/>
				                </c:when>
				                <c:otherwise>
				                    <alepo-core:input name="maxTimesInYear" size="39" class="digits"/>
				                </c:otherwise>
				            </c:choose>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="minInterval">
				        <alepo-core:div class="row">
				            <alepo-core:span class="minInterval">
				                <label><alepo-core:message key="FREEZEACCOUNTPOLICY_MININTERVAL" dependson="minInterval"/></label>
				            </alepo-core:span>
				        </alepo-core:div>
				        <div class="input-group row mb-3" >
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><liferay-ui:message key="Days" /></span>
                              </div>
                                <c:choose>
                                    <c:when test="${recordId!=0}">
                                        <alepo-core:input name="minInterval" size="39" value="${freezeAccountPolicy.minInterval}" class="digits mx-0 prepend-left" />
                                    </c:when>
                                    <c:otherwise>
                                        <alepo-core:input name="minInterval" size="39" class="digits mx-0 prepend-left" />
                                    </c:otherwise>
                                </c:choose>
                        </div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="glCode">
				        <alepo-core:div class="row">
				            <alepo-core:span class="glCode">
				                <label><alepo-core:message key="FREEZEACCOUNTPOLICY_GLCODE" dependson="glCode"/></label>
				            </alepo-core:span>
				        </alepo-core:div>
				        <alepo-core:div class="row">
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
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="freezeFeePerBillingCycle">
						<alepo-core:div class="row">
							<alepo-core:span class="freezeFeePerBillingCycle">
								<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FREEZEFEEPERBILLINGCYCLE" dependson="freezeFeePerBillingCycle"/></label>
							</alepo-core:span>
						</alepo-core:div>
						<div class="input-group row mb-3" >
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left">${currencySymbol}</span>
                              </div>
                              <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="freezeFeePerBillingCycle" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" size="39" value="${freezeAccountPolicy.freezeFeePerBillingCycle}"/>
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="freezeFeePerBillingCycle" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" size="39"/>
                                </c:otherwise>
                            </c:choose>
                        </div>
					</alepo-core:div>
					
					<alepo-core:div class="col-md-6 pb-2" dependson="fixedFreezeFee">
								<alepo-core:div class="row">
									<alepo-core:span class="fixedFreezeFee">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FIXEDFREEZEFEE" dependson="fixedFreezeFee"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<div class="input-group row mb-3" >
                                      <div class="input-group-prepend">
                                        <span class="input-group-text input-group-left">${currencySymbol}</span>
                                      </div>
                                      <c:choose>
                                        <c:when test="${recordId!=0}">
                                            <alepo-core:input name="fixedFreezeFee" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" size="39" value="${freezeAccountPolicy.fixedFreezeFee}"/>
                                        </c:when>
                                        <c:otherwise>
                                            <alepo-core:input name="fixedFreezeFee" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" size="39"/>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
					</alepo-core:div>
					
					<alepo-core:div class="col-md-6 pb-2" dependson="glCodeForFixedFreezeFee">
								<alepo-core:div class="row">
									<alepo-core:span class="glCodeForFixedFreezeFee">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_GLCODEFORFIXEDFREEZEFEE" dependson="glCodeForFixedFreezeFee"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div class="row">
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
								</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>

			<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
            	<c:choose>
            		<c:when test="${recordId==0}">
            			<button type="submit" id="save-button" class="submitbutton" dependson="save" onclick="return saveFunction();">
                            <i class="fa-solid fa-plus btn-icon"></i><liferay-ui:message key="SAVE" />
                        </button>
                    	<button type="button" id="reset-button" onclick="resetForm('freezeAccountPolicy-fm');">
                            <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
                        </button>
            		</c:when>
            		<c:otherwise>
            			<button type="submit" id="update-button" dependson="update">
                            <i class="fa-solid fa-pencil btn-icon"></i><liferay-ui:message key="UPDATE" />
                        </button>
					</c:otherwise>
            	</c:choose>
            	<button type="button" class="cancel-button" onclick="goToListPage();">
                    <i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
                </button>
            </alepo-core:div>
		</div>
	</form>
</div>
</alepo-core:div>