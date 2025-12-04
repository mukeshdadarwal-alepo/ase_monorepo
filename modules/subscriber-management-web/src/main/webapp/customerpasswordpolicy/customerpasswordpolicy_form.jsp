
<%@ include file="../init.jsp" %>

<%
	actionURL.setParameter("ENTITY", "com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy");
	actionURL.setParameter("CMD", "updateCustomerPasswordPolicy");
	renderURL.setWindowState(LiferayWindowState.POP_UP);

	List<CustomerPasswordPolicy> customerPasswordPolicyList = null;
	CustomerPasswordPolicy customerPasswordPolicy = null;
	String notifEnabled = "false";
	long index = 0l;
	try {
		customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
		if(!CollectionUtils.isEmpty(customerPasswordPolicyList)) {
			customerPasswordPolicy = customerPasswordPolicyList.get(0);
			index = customerPasswordPolicy.getPolicyIndex();
			notifEnabled = customerPasswordPolicy.getNotificationEnabled() ? "true" : "false";
		}
	} catch (SystemException e ) {
	}
%>


<script type="text/javascript">
	jQuery(document).ready(function() {		
		makeAjaxSubmit('customerpasswordpolicy-fm', false, true);	
		initAll();
		$("button[type='reset']").on('click', function() {
	        setTimeout(function() {
	            var isChecked = $("#notificationEnabled").is(":checked");	            
	            if (!isChecked) {
	                $(".notificationPeriodClass").hide();
	            }
	        }, 10);
	    });
	});

	function onSuccessExecute(data)
	{
	}

	function saveCustomerForm(){
		return true;
	}
	
	function initAll() {
		enableDisableLockoutFields();
		showHideNotifPeriodFields();
	}
	
	function enableDisableLockoutFields() {
		var lockoutVal = document.getElementById("lockout").value;
		if(lockoutVal == "false") {
			$("#retryAttempts").attr('disabled','disabled');
			$("#lockoutDuration").attr('disabled','disabled');
			$("#lockoutDurationUnit").attr('disabled','disabled');
		} else {
			$("#retryAttempts").removeAttr('disabled');
			$("#lockoutDuration").removeAttr('disabled');
			$("#lockoutDurationUnit").removeAttr('disabled');
		}
	}
	
	function showHideNotifPeriodFields() {
		var notifications = document.getElementById("notificationEnabled").checked;
		if(notifications) {
			$(".notificationPeriodClass").show();
		} else {
			$(".notificationPeriodClass").hide();
		}
	}
</script>




         
<div class="card">
<form id="customerpasswordpolicy-fm" name="fm" action="<%= actionURL %>" method="POST">
	<div class="alepo-card-header generic-text-color">
		<h4>
			<liferay-ui:message key="CUSTOMER_PASSWORD_POLICY"/>
		</h4>
	</div>
	<div class="alepo-card-body">
		<div class="taglib-search-iterator row px-4">
			<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
			
			<div class="taglib-search-iterator row px-4">
				<alepo-core:div dependson="pattern" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
			              <alepo-core:message key="PASSWORD_PATTERN" dependson="pattern"/><font color="red">*</font>
   			  			   <liferay-ui:icon-help message="Regex = .*[@]*.<br> &#13;&#10; <span>Regex = ^(?=.*\\w)(?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,256}$</span>" />
            			</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" name="pattern" id="pattern" class="required" value="<%=customerPasswordPolicy.getPattern()%>" />
					</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div dependson="uniquePasswordCount" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="PASSWORD_REUSE" dependson="uniquePasswordCount"/><font color="red">*</font> 	
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" name="uniquePasswordCount" id="uniquePasswordCount" class="number required" value="<%=customerPasswordPolicy.getUniquePasswordCount()%>"/>
					</alepo-core:div>
				</alepo-core:div>

				<%
					Map<Integer, String> validityUnitsMap = new HashMap<Integer, String>();
					validityUnitsMap.put(4,"Days");
					validityUnitsMap.put(5,"Months");
				%>
				<alepo-core:div dependson="validity" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="PASSWORD_VALIDITY" dependson="validity"/>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row"><alepo-core:div class="col-md-6 px-0"><alepo-core:input  type="text" name="validity" id="validity" class="number" value="<%=customerPasswordPolicy.getValidity()%>" /></alepo-core:div>
					    <alepo-core:div class="col-md-6 pl-0 pr-4">
						<select name="validityUnit" id="validityUnit">
							<%
								for(Integer opts:validityUnitsMap.keySet()){ 
								String selected = "";
								if(opts.equals(customerPasswordPolicy.getValidityUnit())){
									selected = "selected=selected";
								}
							%>
							<option <%=selected %> value="<%=opts%>"><%=validityUnitsMap.get(opts)%></option>
							<%} %>
						</select>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>

				<%
					Map<Boolean, String> lockoutMap = new HashMap<Boolean, String>();
					lockoutMap.put(false,"Disable");
					lockoutMap.put(true,"Enable");
				%>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<liferay-ui:message key="PASSWORD_LOCKOUT"/><font color="red"> *</font>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<select name="lockout" id="lockout" onchange="enableDisableLockoutFields()">
						<%
							for(Boolean opts:lockoutMap.keySet()){ 
								String selected = "";
								if(opts.equals(customerPasswordPolicy.getLockout())){
									selected = "selected=selected";
								}
						%>
						<option <%=selected %> value="<%=opts%>"><%=lockoutMap.get(opts)%></option>
						<%} %>
						</select>
					</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div dependson="retryAttempts" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="PASSWORD_RETRY_ATTEMPT" dependson="retryAttempts"/>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row"><alepo-core:input  type="text" name="retryAttempts" id="retryAttempts" class="number" value="<%=customerPasswordPolicy.getRetryAttempts()%>" /></alepo-core:div>
				</alepo-core:div>

				<%
					Map<Integer, String> lockoutDurationUnitMap = new HashMap<Integer, String>();
					lockoutDurationUnitMap.put(2,"Minutes");
					lockoutDurationUnitMap.put(3,"Hours");
				%>
				<alepo-core:div dependson="lockoutDuration" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="PASSWORD_LOCKOUT_DURATION" dependson="lockoutDuration"/>
						</label>
					</alepo-core:div>
					<alepo-core:div class="row"><alepo-core:div class="col-md-6 px-0"><alepo-core:input  type="text" name="lockoutDuration" id="lockoutDuration" class="number" value="<%=customerPasswordPolicy.getLockoutDuration()%>" /></alepo-core:div>
					<alepo-core:div class="col-md-6 pl-0 pr-4">
					<select name="lockoutDurationUnit" id="lockoutDurationUnit">
					<%
						for(Integer opts:lockoutDurationUnitMap.keySet()){ 
							String selected = "";
							if(opts.equals(customerPasswordPolicy.getLockoutDurationUnit())){
							selected = "selected=selected";
							}
					%>
					<option <%=selected %> value="<%=opts%>"><%=lockoutDurationUnitMap.get(opts)%></option>
					<%} %>
					</select>
					</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</div>
				
			</alepo-core:div>
			<alepo-core:div class="row">
				
			<div class="taglib-search-iterator row px-4">
				
				<alepo-core:div class="notificationEnabled col-md-6 pb-2" dependson="notificationEnabled" >
					<alepo-core:div class="row">
						<label>
							<alepo-core:message key="NOTIFICATIONS" />
						</label>
						<alepo-core:check id="notificationEnabled" name="notificationEnabled" onclick="showHideNotifPeriodFields()" checked="<%=notifEnabled%>"  />
					</alepo-core:div>
				</alepo-core:div>
				
				<%
					Map<Integer, String> notificationPeriodUnitsMap = new HashMap<Integer, String>();
					notificationPeriodUnitsMap.put(3,"Hours");
					notificationPeriodUnitsMap.put(4,"Days");
				%>
				<alepo-core:div dependson="notificationPeriod" class="col-md-6 pb-2 notificationPeriodClass">
					<alepo-core:div class="row">
						<label>
							<alepo-core:message id="notificationperiodlabel" dependson="notificationPeriod" key="NOTIFICATIONPERIOD"/>
						</label>
					</alepo-core:div>
				
					<alepo-core:div class="row"><alepo-core:div class="col-md-6 px-0"><alepo-core:input  type="text" name="notificationPeriod" id="notificationPeriod" class="number" value="<%=customerPasswordPolicy.getNotificationPeriod()%>" /></alepo-core:div>
					<alepo-core:div class="col-md-6 pl-0 pr-4">
					<select name="notificationPeriodUnit" id="notificationPeriodUnit">
					<%
						for(Integer opts:notificationPeriodUnitsMap.keySet()){ 
							String selected = "";
							if(opts.equals(customerPasswordPolicy.getNotificationPeriodUnit())){
								selected = "selected=selected";
							}
					%>
					<option <%=selected %> value="<%=opts%>"><%=notificationPeriodUnitsMap.get(opts)%></option>
					<%} %>
					</select>
					</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</div>
			
			</alepo-core:div>
			</alepo-core:div>           
		</div>
		<input type="hidden" id="policyIndex" name="policyIndex" value="<%=index%>">
	</div>
	<div class="actions alepo-card-footer mx-2">
		<button type="submit" class="save-button" onclick="return saveCustomerForm();"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE"/>
		</button>	
		<button type="reset" class="reset-button"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
		</button>
		<button type="button" class="cancel-button" onclick="history.back()"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</div>
</form>
</div>