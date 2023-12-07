<%@page import="org.apache.commons.lang.StringUtils"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<%
	long recordId = GetterUtil.getInteger(request.getParameter("recId"));
	long planIndex = 0;
	String requestFromPlanContractAsssoication = GetterUtil.getString(renderRequest.getParameter("requestFrom"), "");
	if(requestFromPlanContractAsssoication != null && StringUtils.isNotBlank(requestFromPlanContractAsssoication))
	{
	    planIndex = GetterUtil.getLong(renderRequest.getParameter("pIndex"), 0);
	}
	
	String strutsActionPath = "/ase/contract_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", Contract.class.getName());
	
	Contract contract = null;
	
	if (recordId == 0L)
	{
		if(planIndex != 0L)
		{
		    actionURL.setParameter("CMD", "addContractAndPlanAssociate");
		    actionURL.setParameter("planIndex", String.valueOf(planIndex));
		}
		else
		{
	    	actionURL.setParameter("CMD", "addContract");
		}
	    actionURL.setParameter("generatePrimaryKey", "true");
		contract = ContractLocalServiceUtil.createContract(recordId);
	} 
	else
	{
		actionURL.setParameter("CMD", "updateContract");
		contract = ContractLocalServiceUtil.getContract(recordId);
	}
	
	request.setAttribute("recordId", recordId);
	request.setAttribute("contract", contract);
	request.setAttribute("planIndex", String.valueOf(planIndex));
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		var recordId = "${recordId}";
		var planIndex = parseInt("${planIndex}");
		if (recordId != 0) {
			makeAjaxSubmit('contract-fm', false, true);
		}
		else 
		{
			makeAjaxSubmit('contract-fm', true, true);
		}
	});
	
	function onSuccessExecute(data){
		$('.submitbutton').hide();
		if(planIndex != 0)
		{
			loadPlanContractList();
		}
	}
	//It validates if the withdrawal date of contract is greater than the activation date of the contract
	function checkValidations()
	{
		 if(($('#availableFrom').val()!='') && ($('#withdrawOn]').val()!='')) {
			 
			var activationDate = new Date(Date.parse($('#availableFrom').val()));
			var withdrawalDate = new Date(Date.parse($('#withdrawOn').val()));
			if(withdrawalDate <= activationDate)
			{
				alert("Withdrawal Date should be greater than Activation Date.");
				return false;
			}
		}
		else
		{
			return true;
		}
		return true;
	 }
	
	function loadPlanContractList()
	{
		$('#accordionDiv').accordion('activate', 0);
	}
</script>

<div id="contract">		
	<form id="contract-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<fieldset>
			<legend>
				<alepo-core:message key="CONTRACT"/>
			</legend>
			<input type="hidden" name="<portlet:namespace/>contractIndex" value="${recordId}"/>
			
			<table class="taglib-search-iterator" style="width:100%">
				<tr valign="top">
					<alepo-core:td valign="top">
						<table class="taglib-search-iterator">
							
							<alepo-core:tr dependson="name">
								<alepo-core:td>
									<alepo-core:span class="name">
										<label><alepo-core:message key="CONTRACT_NAME" dependson="name"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="name" maxchars="255" size="39" value="${contract.name}" class="name" id="name" />
										</c:when>
										<c:otherwise>
											<alepo-core:input name="name" maxchars="255" size="39" class="name" id="name" />
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="description">
								<alepo-core:td>
									<alepo-core:span class="description">
										<label><alepo-core:message key="CONTRACT_DESCRIPTION" dependson="description"/></label>
									</alepo-core:span>
									<alepo-core:td>
										<c:choose>
											<c:when test="${recordId!=0}">
												<alepo-core:textarea name="description" class="description" maxlength="512" 
												dependson="description" maxchars="512" cols="10" rows="3"><%=contract.getDescription()%></alepo-core:textarea>
											</c:when>
											<c:otherwise>
												<alepo-core:textarea name="description" class="description" maxlength="512" 
												dependson="description" maxchars="512" cols="10" rows="3"></alepo-core:textarea>
											</c:otherwise>
										</c:choose>
									</alepo-core:td>
								</alepo-core:td>
							</alepo-core:tr>
							
						</table>
					</alepo-core:td>
					
					<alepo-core:td valign="top">
						<table class="taglib-search-iterator">
							
							<alepo-core:tr dependson="tenure">
								<alepo-core:td>
									<alepo-core:span class="tenure">
										<label><alepo-core:message key="CONTRACT_TENURE" dependson="tenure"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="tenure" class="tenure digits" id="tenure" style="width:190px;" value="${contract.tenure}"/>
										</c:when>
										<c:otherwise>
											<alepo-core:input name="tenure" class="tenure digits" id="tenure" style="width:190px;"/>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="availableFrom">
								<alepo-core:td>
									<alepo-core:span class="tenure">
										<label><alepo-core:message key="CONTRACT_AVAILABLEFROM" dependson="availableFrom"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input type="text" name="availableFrom" class="dateTime notPastDate" readonly="readonly" id="availableFrom" style="width:190px;"  value="<%=AjaxHelper.formatDate(contract.getAvailableFrom()) %>"></alepo-core:input>
										</c:when>
										<c:otherwise>
											<alepo-core:input type="text" name="availableFrom" class="dateTime notPastDate" readonly="readonly" id="availableFrom" style="width:190px;" value=""></alepo-core:input>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="withdrawOn">
								<alepo-core:td>
									<alepo-core:span class="tenure">
										<label><alepo-core:message key="CONTRACT_WITHDRAWON" dependson="withdrawOn"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input type="text" name="withdrawOn" class="dateTime notPastDate" readonly="readonly" id="withdrawOn" style="width:190px;"  value="<%=AjaxHelper.formatDate(contract.getWithdrawOn()) %>"></alepo-core:input>
										</c:when>
										<c:otherwise>
											<alepo-core:input type="text" name="withdrawOn" class="dateTime notPastDate" readonly="readonly" id="withdrawOn" style="width:190px;"  value=''></alepo-core:input>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
						</table>
					</alepo-core:td>
				</tr>
			</table>
			<hr/>
			<br/>
			<alepo-core:div class="actions">
			<% 	if(requestFromPlanContractAsssoication != null && StringUtils.isNotBlank(requestFromPlanContractAsssoication))
				{	%>
					<input type="hidden" name="<portlet:namespace/>pIndex" value="<%=planIndex%>"/>
					<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" class="submitbutton"/>
			<% 	} else { %>		
	            	<c:choose>
	            		<c:when test="${recordId==0}">
	            			<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" class="submitbutton" onclick="return checkValidations()"/>
	                    	<input id="reset-button" type="button" onclick="resetForm('contract-fm');" value="<liferay-ui:message key="RESET" />"/>
	            		</c:when>
	            		<c:otherwise>
	            			<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="update" class="submitbutton" onclick="return checkValidations()"/>
						</c:otherwise>
	            	</c:choose>
	            	<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="oTableContract_cancelPage()"/>
			<% 	}	%>
            </alepo-core:div>
		</fieldset>
	</form>
</div>