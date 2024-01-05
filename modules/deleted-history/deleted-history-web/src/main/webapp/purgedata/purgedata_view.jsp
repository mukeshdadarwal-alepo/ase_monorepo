
<%@ include file="../init.jsp" %>

<%
	PortletURL purgeUrl = renderResponse.createActionURL();
	purgeUrl.setParameter("CMD","purgeData");
	purgeUrl.setParameter("struts_action", "/history/purgedata_action");
	PortletURL resetUrl = renderResponse.createActionURL();
	resetUrl.setParameter("CMD","resetStats");
	resetUrl.setParameter("struts_action", "/history/purgedata_action");
%>
<script>
jQuery(document).ready(function() {
	$('[name=tableNamePurge]').change(function(){
// 		$('[name=columnNamePurge]').attr('selectedIndex',$(this).attr('selectedIndex'))
		var sel = document.getElementById('tableNamePurge');
		$('[name=columnNamePurge]').prop('selectedIndex',sel.selectedIndex);
		var selcol = document.getElementById('columnNamePurge');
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
<alepo-core:div class="card">
<div id="purgeData-result"></div>
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="PURGE_DATA" /></h4>

	<form id="purgeDataForm" action="<%= purgeUrl %>" method="POST">
	
		
		<alepo-core:div class="alepo-card-body">
  		<br>
  			<alepo-core:div class="row px-4 taglib-search-iterator">
				<alepo-core:div class="col-md-6 pb-0"> 
					<alepo-core:div class="row">
						<label style="white-space: nowrap;" ><liferay-ui:message key="TABLE_NAME" /></label>									
					</alepo-core:div>
					<alepo-core:div class="row">								
						<select name="tableNamePurge" id="tableNamePurge">										
							<option value="AccountingLog">Accounting Log</option>
							<option value="ActionLog">Action Log</option>
							<!-- changes as per  Bug 14477 - Provisioning Logs: 'ProvisioningLogs' table should be available for purging -->
							<option value="provisioninglogs">Provisioning Logs</option>							
							<option value="Notifications">Notification F\W Logs</option>							
							<option value="NotificationLogs">Notification F\W Processing Logs</option>
							<option value="OperationsHistory">Operations History</option>
							<option value="externaltransactionlog">External Transaction Logs</option>
						</select>
						<select name="columnNamePurge" id="columnNamePurge" style="display: none;">										
							<option value="acctDate">Accounting Log</option>
							<option value="ActionTime">Action Log</option>
							<option value="dateofprovisioning">Date Of Provisioning</option>
							<option value="createdDate">Created Date</option>								
							<option value="processDate">Process Date</option>
							<option value="eventDate">Event Date</option>
							<option value="transactiontime">Transaction Time</option>
						</select>
					</alepo-core:div>
				</alepo-core:div>			
			
				<alepo-core:div class="col-md-6 pb-0"> 
					<alepo-core:div class="row">
						<label style="white-space: nowrap;"><liferay-ui:message key="PURGE_TO_DATE" /></label>																						
					</alepo-core:div>
					<alepo-core:div class="row">
						<input type="text" class="toDate"  readonly="readonly" name="purgeToDate" size="23">	
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		<br>	
		</alepo-core:div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<input id="delete-button"  class="delete-button"  type="submit" value="<liferay-ui:message key="CLEAN_DATA" />" onclick="return confirm('Are you sure, you want to delete records from selected table? \nThe action Cannot be reversed.');"/>
			<input class="reset-button" type="reset" value="<liferay-ui:message key="RESET" />"/>
			<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="history.back()">
		</div>
				
		
	</form>

</alepo-core:div>