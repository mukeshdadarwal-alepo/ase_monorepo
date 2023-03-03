<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.include file= "banktypes.js.jsp"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.BankTypes"/>


<%
	String bankCategoryIndex = "";
	String serviceUnitTypeIndex = "";
	String strutsActionPath = "/ase/banktypes_action";
	
	actionURL.setParameter("struts_action", strutsActionPath);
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
	} else {
		makeAjaxSubmit('bankTypes-general-fm', true, true);

	}
	onChangeBankCategory();
	$("[name=serviceUnitType]").val('${serviceUnitTypeIndex}')
});
	
</script>

<div id="bankTypes" >		
	<form id="bankTypes-general-fm" name="fm" action="${actionURL}" method="POST">
		<fieldset>
			<legend><alepo-core:message key="BANKTYPES_formName"/></legend>
				<table class="taglib-search-iterator" style="width:100%">
					<alepo-core:tr>
						<alepo-core:td valign="top">
							<table class="taglib-search-iterator">
									<alepo-core:tr dependson="bankName">
										<alepo-core:td>
											<alepo-core:span class="bankName">
												<label><alepo-core:message key="BANKTYPES_bankName" dependson="bankName"/></label>
											</alepo-core:span>
										</alepo-core:td>
										<alepo-core:td style="display: inline-block; margin-right: 4em;">
												<c:choose>
													<c:when test="${recordId!=0}">
														<alepo-core:input   name="bankName"  maxchars="255" size="39" value ="${bankTypes.bankName}"class="" />
														<input type="hidden" name="bankTypeIndex"  value="${recordId}" class="required"/>
													</c:when>
													<c:otherwise>
														<alepo-core:input   name="bankName"  maxchars="255" size="39" class="" />
													</c:otherwise>
												</c:choose>
										</alepo-core:td>
									</alepo-core:tr>
									
									<alepo-core:tr dependson="bankDescription">
										<alepo-core:td colspan="1">
											<alepo-core:span class="bankDescription">
												<label><alepo-core:message key="BANKTYPES_bankDescription" dependson="bankDescription"/></label>
											</alepo-core:span>
											<alepo-core:td colspan="2" style="display: inline-block; margin-right: 4em;">
												<alepo-core:textarea name="bankDescription" class="bankDescription" maxlength="512" 
												dependson="bankDescription" maxchars="512" cols="10" rows="1"><%=bankTypes.getBankDescription()%></alepo-core:textarea>
											</alepo-core:td>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="usageMonitorKey">
										<alepo-core:td>
											<alepo-core:span class="usageMonitorKey">
												<label><alepo-core:message key="BANKTYPES_usageMonitorKey"
													dependson="usageMonitorKey" />
												</label>
											</alepo-core:span>
										</alepo-core:td>
										<alepo-core:td style="display: inline-block; margin-right: 4em;">
											<c:choose>
												<c:when test="${recordId != 0}">
													<alepo-core:input dependson="usageMonitorKey" maxlength="16" size="39" name="usageMonitorKey" value="${bankTypes.usageMonitorKey}" />
												</c:when>
												<c:otherwise>
													<alepo-core:input dependson="usageMonitorKey" maxlength="16" size="39" name="usageMonitorKey" />
												</c:otherwise>
											</c:choose>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="creditLimitTokenLabel">										
										<alepo-core:td>
											<alepo-core:span class="unitType">
												<label for="creditLimitToken"><alepo-core:message
													key="BANKTYPES_creditLimitTokenLabel" dependson="creditLimitToken" />
											</alepo-core:span>
										</alepo-core:td>
										<alepo-core:td colspan="3" style="display: inline-block; margin-right: 4em;">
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
										</alepo-core:td>
									</alepo-core:tr>
									
								</table>
							</alepo-core:td>
							<alepo-core:td valign="top">
								<table class="taglib-search-iterator">
									<c:if test="${recordId==0}">
										<input type="hidden" value="1" name="<portlet:namespace/>isActive" />
									</c:if>
									<alepo-core:tr dependson="bankCategory">
										<alepo-core:td>
											<alepo-core:span class="bankCategory">
												<label><alepo-core:message key="BANKTYPES_bankCategory" dependson="bankCategory"/></label>
											</alepo-core:span>
										</alepo-core:td>
										<alepo-core:td style="display: inline-block; margin-right: 18em;">
											<alepo-core:select style="width: 200px;" name="bankCategory" id="bankCategory" onchange="onChangeBankCategory()">
										<c:forEach items="${bankCategoryMap}" var="bankCategoryEntry">
											<option value="${bankCategoryEntry.key}" <c:out value="${bankCategoryIndex == bankCategoryEntry.key?
											'selected':''}"   />>${bankCategoryEntry.value}</option>
											
										</c:forEach>
											</alepo-core:select>				
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="serviceUnitType">
										<alepo-core:td>
											<alepo-core:span class="serviceUnitType"><label><alepo-core:message key="BANKTYPES_ChargingUnit" dependson="serviceUnitType"/></label></alepo-core:span>
										</alepo-core:td>
										<alepo-core:td style="display: inline-block; margin-right: 4em;">
											<alepo-core:configselect   style="width: 200px; display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeTime"  class="sUnitType Time" configGroup="TimeBankCategory">
																				
											</alepo-core:configselect>
											<alepo-core:configselect style="width: 200px;" name="serviceUnitType" id="serviceUnitTypeWallet"  class="sUnitType Wallet" configGroup="Wallet">
																				
											</alepo-core:configselect>
											<alepo-core:configselect style="width: 200px;display:none;" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeDataVolume"  class="sUnitType DataVolume" configGroup="DataVolume">
																				
											</alepo-core:configselect>
											<alepo-core:configselect style="width: 200px;display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeRingTones"  class="sUnitType RingTones" configGroup="RingTones">
																				
											</alepo-core:configselect>
											<alepo-core:configselect style="width: 200px;display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeSMS"  class="sUnitType SMS" configGroup="SMS">
																				
											</alepo-core:configselect>
											
											<alepo-core:configselect style="width: 200px;display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeMMS"  class="sUnitType MMS" configGroup="MMS">
																				
											</alepo-core:configselect>
											<alepo-core:configselect style="width: 200px;display:none" disabeled="disabeled" name="serviceUnitType" id="serviceUnitTypeCallerTune"  class="sUnitType CallerTune" configGroup="CallerTune">
																				
											</alepo-core:configselect>
											<alepo-core:configselect style="width: 200px;display:none" name="serviceUnitType" id="serviceUnitTypeBonusPoints"  class="sUnitType BonusPoints" configGroup="BonusPointsBankCategory">
																				
											</alepo-core:configselect>
											
											
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="glCodeForOverageUsage">
										<alepo-core:td>
											<alepo-core:span class="GL_CODE_FOR_OVERCHARGING">
												<label><alepo-core:message key="BANKTYPES_glCodeForOverageUsage" dependson="glCodeForOverageUsage"/></label>
											</alepo-core:span>
										</alepo-core:td>
										<c:set var="glCode" scope="request" value="529"/>
										<c:if test="${bankTypes!=null}">
											 <c:set var="glCode" scope="request" value="${bankTypes.glCodeForOverageUsage }"/>
										</c:if>
										<c:set var="glCodeOverusage" scope="request" value="${glCode}"/>
										<alepo-core:td colspan="3" style="display: inline-block; margin-right: 4em;"> 										
											<alepo-core:select name="glCodeForOverageUsage"  id="glCode" style="width: 200px;">
												<option value="">--None--</option>
												<c:forEach items="${glCodeMap}" var="entryglCode">
												<option value="${entryglCode.key}" <c:out value="${glCodeOverusage == entryglCode.key?'selected':''}" />>${entryglCode.value}</option>
												
												</c:forEach>
											</alepo-core:select>
										</alepo-core:td>
									</alepo-core:tr>
									<alepo-core:tr dependson="isSharedBank" >
										<alepo-core:td>
											<alepo-core:span class="isSharedBankLable">
												<label><alepo-core:message key="BANKTYPES_isSharedBank" dependson="isSharedBank"/></label>&nbsp;&nbsp;
											</alepo-core:span>
										</alepo-core:td>
										<alepo-core:td style="display: inline-block; margin-right: 4em;">
											<alepo-core:check  id="isSharedBank" dependson="isSharedBank"  checked="${bankTypes.isSharedBank eq true}" name="isSharedBank" />
									  </alepo-core:td>
									</alepo-core:tr>
								</table>
							</alepo-core:td>
						</alepo-core:tr>
							</table>
				<hr/>
				<br/>
				<div class="actions">
				<%if(recordId == 0L){ %>
					<alepo-core:submit id="save-button" onclick="setCrLimitToken_GlCode()" class="submitbutton" languageKey='SAVE' dependson="save"/>
					<input id="reset-button" type="button" onclick="resetForm('bankTypes-general-fm');setDefaultValues()" value="<liferay-ui:message key="RESET" />"/>
				<%}else{ %>
					<alepo-core:submit id="update-button" onclick="setCrLimitToken_GlCode()" class="submitbutton" languageKey='UPDATE' dependson="update"/>
				<%} %>				
				<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="oTableBankTypes_cancelPage()"/> 
				</div>
		</fieldset>	
	</form>
</div>
<style>
.bankDescription{
	width: 275px; height: 39px;
}	
<style> 
