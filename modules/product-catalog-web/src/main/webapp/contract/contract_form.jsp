

<jsp:directive.include file="../init.jsp" />

<%
	long recordId = GetterUtil.getInteger(request.getParameter("recId"));
	long planIndex = 0;
	String requestFromPlanContractAsssoication = GetterUtil.getString(renderRequest.getParameter("requestFrom"), "");
	if(requestFromPlanContractAsssoication != null && StringUtils.isNotBlank(requestFromPlanContractAsssoication))
	{
	    planIndex = GetterUtil.getLong(renderRequest.getParameter("pIndex"), 0);
	}
	
	String strutsActionPath = "/ase/contract_action";
	actionURL.setParameter("mvcPath", strutsActionPath);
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

	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath", "/contract/contract_list.jsp");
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

	function back(){
		location.href='<%=backURL.toString()%>';
	}
</script>

<div id="contract" class="card">		
        <form id="contract-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
			<h4 class="alepo-card-header generic-text-color"><alepo-core:message key="CONTRACT"/></h4>
			<input type="hidden" name="<portlet:namespace/>contractIndex" value="${recordId}"/>
			<div class="alepo-card-body">
			<div class="taglib-search-iterator row px-4" style="width:100%">
				<div valign="top" class="col-md-12 pb-2">
					<alepo-core:div valign="top" class="row">
						<div class="taglib-search-iterator row px-4">
							
							<alepo-core:div dependson="name" class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<alepo-core:span class="name">
										<label><alepo-core:message key="CONTRACT_NAME" dependson="name"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div class="row">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="name" maxchars="255" size="39" value="${contract.name}" class="name" id="name" />
										</c:when>
										<c:otherwise>
											<alepo-core:input name="name" maxchars="255" size="39" class="name" id="name" />
										</c:otherwise>
									</c:choose>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div dependson="description" class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<alepo-core:span class="description">
										<label><alepo-core:message key="CONTRACT_DESCRIPTION" dependson="description"/></label>
									</alepo-core:span>
								</alepo-core:div>
									<alepo-core:div class="row">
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
									</alepo-core:div>
							</alepo-core:div>
							
						</div>
					</alepo-core:div>
					
					<alepo-core:div valign="top" class="row">
						<div class="taglib-search-iterator row px-4">
							
							<alepo-core:div dependson="tenure" class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<alepo-core:span class="tenure">
										<label><alepo-core:message key="CONTRACT_TENURE" dependson="tenure"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div class="row">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="tenure" class="tenure digits" id="tenure"  value="${contract.tenure}"/>
										</c:when>
										<c:otherwise>
											<alepo-core:input name="tenure" class="tenure digits" id="tenure" />
										</c:otherwise>
									</c:choose>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div dependson="availableFrom" class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<alepo-core:span class="tenure">
										<label><alepo-core:message key="CONTRACT_AVAILABLEFROM" dependson="availableFrom"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div class="row">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input type="text" name="availableFrom" class="dateTime notPastDate" readonly="readonly" id="availableFrom"  value="<%=AjaxHelper.formatDate(contract.getAvailableFrom()) %>"></alepo-core:input>
										</c:when>
										<c:otherwise>
											<alepo-core:input type="text" name="availableFrom" class="dateTime notPastDate" readonly="readonly" id="availableFrom" value=""></alepo-core:input>
										</c:otherwise>
									</c:choose>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div dependson="withdrawOn" class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<alepo-core:span class="tenure">
										<label><alepo-core:message key="CONTRACT_WITHDRAWON" dependson="withdrawOn"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div class="row">
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input type="text" name="withdrawOn" class="dateTime notPastDate" readonly="readonly" id="withdrawOn"  value="<%=AjaxHelper.formatDate(contract.getWithdrawOn()) %>"></alepo-core:input>
										</c:when>
										<c:otherwise>
											<alepo-core:input type="text" name="withdrawOn" class="dateTime notPastDate" readonly="readonly" id="withdrawOn" value=''></alepo-core:input>
										</c:otherwise>
									</c:choose>
								</alepo-core:div>
							</alepo-core:div>
							
						</div>
					</alepo-core:div>
				</div>
			</div>
			</div>
			<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<% 	if(requestFromPlanContractAsssoication != null && StringUtils.isNotBlank(requestFromPlanContractAsssoication))
				{	%>
					<input type="hidden" name="<portlet:namespace/>pIndex" value="<%=planIndex%>"/>
					<alepo-core:submit id="save-button" languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="save" class="submitbutton"/>
			<% 	} else { %>		
	            	<c:choose>
	            		<c:when test="${recordId==0}">
	            			<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" class="submitbutton" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return checkValidations()"/>
	                    	<button id="reset-button" type="button" onclick="resetForm('contract-fm');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
                            </button>
	            		</c:when>
	            		<c:otherwise>
	            			<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon" class="submitbutton" onclick="return checkValidations()"/>
						</c:otherwise>
	            	</c:choose>
	            	<alepo-core:button class="cancel-button" iconClass="fa-solid fa-xmark btn-outline-icon"  languageKey="CANCEL" onclick="back()"/>
			<% 	}	%>
            </alepo-core:div>
	</form>
</div>