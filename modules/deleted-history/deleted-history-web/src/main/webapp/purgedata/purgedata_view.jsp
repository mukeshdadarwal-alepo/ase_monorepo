
<%@ include file="../init.jsp" %>

<%
	PortletURL purgeUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	purgeUrl.setParameter("CMD","purgeData");
	purgeUrl.setParameter("mvcPath", "/history/purgedata_action");
	PortletURL resetUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	resetUrl.setParameter("CMD","resetStats");
	resetUrl.setParameter("mvcPath", "/history/purgedata_action");
%>
<script>
jQuery(document).ready(function() {
	$('[name=tableNamePurge]').change(function(){
		$('[name=columnNamePurge]').attr('selectedIndex',$(this).attr('selectedIndex'))
	});
	makeAjaxSubmit('purgeDataForm', true, false);
	makeAjaxSubmit('resetDataForm', true, false);
	$('[name=tableNameReset]').change(function(){
	
		if($('[name=tableNameReset]').val()=='ActiveSessions'){
			$('.activesession').show();
		}else{
			$('.activesession').hide();
		}
	});
});
</script>
<div id="purgeData-result"></div>
<fieldset><legend><liferay-ui:message key="PURGE_DATA" /></legend>
	<div class="card">
	<form id="purgeDataForm" action="<%= purgeUrl %>" method="POST">
		<div class="alepo-card-body">
			<div class="row px-4">
				
				<div class="col-md-6 pb-2">
					<div class="row"> 
						<label><liferay-ui:message key="TABLE_NAME" /></label>									
					</div>									
					<div class="row">
					<select name="tableNamePurge">										
						<option value="AccountingLog">Accounting Log</option>
						<option value="ActionLog">Action Log</option>
						<!-- changes as per  Bug 14477 - Provisioning Logs: 'ProvisioningLogs' table should be available for purging -->
						<option value="provisioninglogs">Provisioning Logs</option>							
						<option value="Notifications">Notification F\W Logs</option>							
						<option value="NotificationLogs">Notification F\W Processing Logs</option>
						<option value="OperationsHistory">Operations History</option>
						<option value="externaltransactionlog">External Transaction Logs</option>
					</select>
					<select name="columnNamePurge" style="display: none;">										
						<option value="acctDate">Accounting Log</option>
						<option value="ActionTime">Action Log</option>
						<option value="dateofprovisioning">Date Of Provisioning</option>
						<option value="createdDate">Created Date</option>								
						<option value="processDate">Process Date</option>
						<option value="eventDate">Event Date</option>
						<option value="transactiontime">Transaction Time</option>
					</select>
					</div>
				</div>
				<div class="col-md-6 pb-2">
					<div class="row">
						<label><liferay-ui:message key="PURGE_TO_DATE" /></label>																						
					</div>
					<div class="row">
						<input type="text" class="toDate"  readonly="readonly" name="purgeToDate" size="23">	
					</div>
				</div>
				<div class="col-md-6 pb-2">
					<div class="row" colspan="2">
						<br />						
						<hr/>
						<br/>
						<div class="actions alepo-card-footer p-3 mx-2">
							<button id="delete-button" class="delete-button" type="submit" onclick="return confirm('Are you sure, you want to delete records from selected table? \nThe action Cannot be reversed.');">
								<i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="CLEAN_DATA" />
							</button>
							<button class="reset-button" type="reset">
								<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
							</button>
							<button class="cancel-button" type="button" onclick="history.back()">
								<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
							</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</form>
</div>
</fieldset>
