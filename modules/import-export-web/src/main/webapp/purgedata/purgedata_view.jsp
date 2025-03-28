
<%@ include file="../init.jsp" %>
<%
	PortletURL purgeUrl = renderResponse.createActionURL();
	purgeUrl.setParameter("CMD","purgeData");
	PortletURL resetUrl = renderResponse.createActionURL();
	resetUrl.setParameter("CMD","resetStats");
%>
<script>
jQuery(document).ready(function() {
	$('[name=tableNamePurge]').change(function(){
		var sel = document.getElementById('tableNamePurge');
		$('[name=columnNamePurge]').prop('selectedIndex',sel.selectedIndex);
		var selcol = document.getElementById('columnNamePurge');
		
	});
	makeAjaxSubmit('purgeDataForm', true, false);
	$('[name=tableNameReset]').change(function(){
	
		if($('[name=tableNameReset]').val()=='ActiveSessions'){
			$('.activesession').show();
		}else{
			$('.activesession').hide();
		}
	});
	$('#purgeDataForm').on('reset', function() {
	    setTimeout(function() {
	        $('[name=purgeToDate]').val('');
	    }, 10);
	});
});
</script>
<div class="card">
<form id="purgeDataForm" action="<%= purgeUrl %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="PURGE_DATA" /></h4>
  	<div class="alepo-card-body">
  	<br>
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<div class="row">
					<label style="white-space: nowrap;" ><liferay-ui:message key="TABLE_NAME" /></label>
				</div>
				<div class="row">
					<select name="tableNamePurge" id="tableNamePurge">										
						<option value="AccountingLog">Accounting Log</option>
						<option value="ActionLog">Action Log</option>
						<option value="AuthenticationLog">Authentication Log</option>
						<!-- changes as per  Bug 14477 - Provisioning Logs: 'ProvisioningLogs' table should be available for purging -->
	<!-- 					<option value="provisioninglogs">Provisioning Logs</option>							 -->
	<!-- 					<option value="Notifications">Notification F\W Logs</option>							 -->
	<!-- 					<option value="NotificationLogs">Notification F\W Processing Logs</option> -->
	<!-- 					<option value="OperationsHistory">Operations History</option> -->
	<!-- 					<option value="externaltransactionlog">External Transaction Logs</option> -->
					</select>
					<select name="columnNamePurge" id="columnNamePurge" style="display: none;">										
						<option value="acctDate">Accounting Log</option>
						<option value="ActionTime">Action Log</option>
						<option value="timeStamp">Authentication Log</option>
	<!-- 					<option value="dateofprovisioning">Date Of Provisioning</option> -->
	<!-- 					<option value="createdDate">Created Date</option>								 -->
	<!-- 					<option value="processDate">Process Date</option> -->
	<!-- 					<option value="eventDate">Event Date</option> -->
	<!-- 					<option value="transactiontime">Transaction Time</option> -->
					</select>
				</div>
			</div>
			<div class="col-md-4 pb-2">
				<div class="row">
					<label style="white-space: nowrap;"><liferay-ui:message key="PURGE_TO_DATE" /></label>																						
				</div>
				<div class="row">
					<input type="text" class="toDate"  readonly="readonly" name="purgeToDate" size="23">	
				</div>
			</div>
		</div>
		<br>
	</div>
	<div class="actions alepo-card-footer p-3 mx-2">
		<button id="delete-button" class="delete-button" type="submit" onclick="return confirm('Are you sure, you want to delete records from selected table? \nThe action Cannot be reversed.');"><i class="fa-regular fa-trash-can btn-icon"></i><liferay-ui:message key="CLEAN_DATA"/>
       </button>
        <button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
        </button>
	</div>
</form>
</div>