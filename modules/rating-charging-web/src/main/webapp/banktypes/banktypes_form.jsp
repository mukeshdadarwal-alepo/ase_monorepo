<jsp:directive.include file="../init.jsp" />
<jsp:directive.include file= "banktypes.js.jsp"/>

<%
	String bankCategoryIndex = "";
	String serviceUnitTypeIndex = "";
	
	actionURL.setParameter("ENTITY", BankTypes.class.getName());	
	
	BankTypes bankTypes = null;
	request.setAttribute("bankCategoryMap", bankCategoryMap);
	request.setAttribute("glCodeMap",ConfUtil.getInstance().getKeyValues("[GLCode]","Message.properties"));
	request.setAttribute("bankTypesMap",ConfUtil.getInstance().getKeyValues("[BankTypes]","admin.conf"));
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	request.setAttribute("recordId", recordId);
	if(recordId == 0L)
	{
		actionURL.setParameter("CMD", "addBankTypes");
		actionURL.setParameter("generatePrimaryKey", "true");
		bankTypes = BankTypesLocalServiceUtil.createBankTypes(recordId);
		bankTypes.setGlCodeForOverageUsage(529);
		bankTypes.setIsActive(1);
	}
	else
	{
	    actionURL.setParameter("CMD", "updateBankTypes");
		bankTypes = BankTypesLocalServiceUtil.getBankTypes(recordId);
		bankCategoryIndex = String.valueOf(bankTypes.getBankCategory());
		serviceUnitTypeIndex = String.valueOf(bankTypes.getServiceUnitType());
	}
	request.setAttribute("bankCategoryIndex", bankCategoryIndex);
	request.setAttribute("serviceUnitTypeIndex", serviceUnitTypeIndex);
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("ctxPath", ctxPath);
	request.setAttribute("bankTypes",bankTypes);
	boolean isExternalChargingEnable = true;	
	
%>

<script type="text/javascript">	

jQuery(document).ready(function() {
	
	$("input[name='check']").hide();
	$( "#dialog" ).dialog({
	    autoOpen: false,
	    width: 600,
		height: 355,
	    model: true   
	});

	chkIsExternalBank('creditLimitToken');
	var recordId = "${recordId}";
	if (recordId != 0) {
		makeAjaxSubmit('bankTypes-general-fm', false, true);
		$("[name=serviceUnitType]").val('${serviceUnitTypeIndex}')
	} else {
		makeAjaxSubmit('bankTypes-general-fm', true, true);

	}
	onChangeBankCategory();	
});

	function navigateToListPage()
	{
		location.href='<%=renderURL.toString()%>';
	}
	
</script>

<div class="card">
    <div id="bankTypes" >	
        <form id="bankTypes-general-fm" name="fm" action="${actionURL}" method="POST">
        <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="BANKTYPES_formName"/></h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                   <alepo-core:div dependson="bankName" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="bankName">
								<label><alepo-core:message key="BANKTYPES_bankName" dependson="bankName"/></label>
							</alepo-core:span>
                        </div>
                        <div class="row">
							<c:choose>
								<c:when test="${recordId!=0}">
									<alepo-core:input   name="bankName"  maxchars="255" size="39" value ="${bankTypes.bankName}"class="" />
									<input type="hidden" name="bankTypeIndex"  value="${recordId}" class="required"/>
								</c:when>
								<c:otherwise>
									<alepo-core:input   name="bankName"  maxchars="255" size="39" class="" />
								</c:otherwise>
							</c:choose>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="bankDescription" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="bankDescription">
                                <label><alepo-core:message key="BANKTYPES_bankDescription" dependson="bankDescription"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:textarea name="bankDescription" class="bankDescription" maxlength="512" dependson="bankDescription" maxchars="512" cols="10" rows="1"><%=bankTypes.getBankDescription()%></alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                   <alepo-core:div dependson="usageMonitorKey" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="usageMonitorKey">
								<label>
                                    <alepo-core:message key="BANKTYPES_usageMonitorKey" dependson="usageMonitorKey" />
								</label>
							</alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
								<c:when test="${recordId != 0}">
									<alepo-core:input dependson="usageMonitorKey" maxlength="16" size="39" name="usageMonitorKey" value="${bankTypes.usageMonitorKey}" />
								</c:when>
								<c:otherwise>
									<alepo-core:input dependson="usageMonitorKey" maxlength="16" size="39" name="usageMonitorKey" />
								</c:otherwise>
							</c:choose>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="creditLimitTokenLabel" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="unitType">
								<label for="creditLimitToken"><alepo-core:message
									key="BANKTYPES_creditLimitTokenLabel" dependson="creditLimitToken" />
							</alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
								<c:when test="${recordId !=0 }">
									<alepo-core:input id="creditLimitTokenId" maxlength="255" size="39"
										name="creditLimitTokenLabel"
										class="creditLimitToken" value="${empty bankTypes.creditLimitTokenLabel ?'':bankTypes.creditLimitTokenLabel}" />
								</c:when>
								<c:otherwise>
									<alepo-core:input id="creditLimitTokenId" maxlength="255" size="39"
										class="creditLimitToken" name="creditLimitTokenLabel" />
								</c:otherwise>
							</c:choose>
                        </div>
                    </alepo-core:div>
                    <c:if test="${recordId==0}">
						<input type="hidden" value="1" name="<portlet:namespace/>isActive" />
					</c:if>
                   <alepo-core:div dependson="bankCategory" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="bankCategory">
								<label><alepo-core:message key="BANKTYPES_bankCategory" dependson="bankCategory"/></label>
							</alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:select  name="bankCategory" id="bankCategory" onchange="onChangeBankCategory()">
								<c:forEach items="${bankCategoryMap}" var="bankCategoryEntry">
									<option value="${bankCategoryEntry.key}" <c:out value="${bankCategoryIndex == bankCategoryEntry.key?
									'selected':''}"   />>${bankCategoryEntry.value}</option>	
									</c:forEach>
							</alepo-core:select>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="serviceUnitType" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="serviceUnitType"><label><alepo-core:message key="BANKTYPES_ChargingUnit" dependson="serviceUnitType"/></label></alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:configselect  style=" display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeTime"  class="sUnitType Time" configGroup="TimeBankCategory">
																				
							</alepo-core:configselect>
							<alepo-core:configselect  name="serviceUnitType" id="serviceUnitTypeWallet"  class="sUnitType Wallet" configGroup="Wallet">
																				
							</alepo-core:configselect>
							<alepo-core:configselect style="display:none;" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeDataVolume"  class="sUnitType DataVolume" configGroup="DataVolume">
																				
							</alepo-core:configselect>
							<alepo-core:configselect style="display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeRingTones"  class="sUnitType RingTones" configGroup="RingTones">
																
							</alepo-core:configselect>
							<alepo-core:configselect style="display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeSMS"  class="sUnitType SMS" configGroup="SMS">
																				
							</alepo-core:configselect>
											
							<alepo-core:configselect style="display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeMMS"  class="sUnitType MMS" configGroup="MMS">
																				
							</alepo-core:configselect>
							<alepo-core:configselect style="display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeCallerTune"  class="sUnitType CallerTune" configGroup="CallerTune">
																				
							</alepo-core:configselect>
							<alepo-core:configselect style="display:none" name="serviceUnitType" id="serviceUnitTypeBonusPoints"  class="sUnitType BonusPoints" configGroup="BonusPointsBankCategory">
																				
							</alepo-core:configselect>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="glCodeForOverageUsage" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="GL_CODE_FOR_OVERCHARGING">
								<label><alepo-core:message key="BANKTYPES_glCodeForOverageUsage" dependson="glCodeForOverageUsage"/></label>
							</alepo-core:span>
                        </div>
                        <div class="row">
                            <c:set var="glCode" scope="request" value="529"/>
								<c:if test="${bankTypes!=null}">
								 <c:set var="glCode" scope="request" value="${bankTypes.glCodeForOverageUsage }"/>
							</c:if>
							<c:set var="glCodeOverusage" scope="request" value="${glCode}"/>
                            <alepo-core:select name="glCodeForOverageUsage"  id="glCode">
								<option value="">--None--</option>
								<c:forEach items="${glCodeMap}" var="entryglCode">
								<option value="${entryglCode.key}" <c:out value="${glCodeOverusage == entryglCode.key?'selected':''}" />>${entryglCode.value}</option>
												
								</c:forEach>
							</alepo-core:select>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="isSharedBank" class="col-md-6 pt-4">
                        <div class="row">
                        <alepo-core:span class="isSharedBankLable">
                        	<alepo-core:check  id="isSharedBank" dependson="isSharedBank"  checked="${bankTypes.isSharedBank eq true}" name="isSharedBank" />
							<label><alepo-core:message key="BANKTYPES_isSharedBank" dependson="isSharedBank"/></label>&nbsp;&nbsp;
						</alepo-core:span>
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            <div class="actions alepo-card-footer p-3 mx-2">
                <%if(recordId == 0L){ %>
					<button type="submit" id="save-button" onclick="setCrLimitToken_GlCode()" class="submitbutton" dependson="save"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key='SAVE'/></button>
					<button type="button" id="reset-button" onclick="resetForm('bankTypes-general-fm');setDefaultValues()"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" /></button>
				<%}else{ %>
					<button type="submit" id="update-button" onclick="setCrLimitToken_GlCode()" class="submitbutton" dependson="update"><i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key='UPDATE'/>
					</button>
				<%} %>				
				<button type="button" class="cancel-button" onclick="navigateToListPage()"><i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/></button>
            </div>
        </form>
    </div>
</div>