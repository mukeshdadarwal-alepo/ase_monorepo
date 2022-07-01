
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
		console.log("tableNamePurge index : " + sel.selectedIndex );
		$('[name=columnNamePurge]').prop('selectedIndex',sel.selectedIndex);
		var selcol = document.getElementById('columnNamePurge');
		console.log("columnNamePurge index : "+ selcol.selectedIndex );
		
	});
	makeAjaxSubmit('purgeDataForm', true, false);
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
	<form id="purgeDataForm" action="<%= purgeUrl %>" method="POST">
		<table class="taglib-search-iterator">
			
			<tr>
				<td width="5%"> 
					<label style="white-space: nowrap;" ><liferay-ui:message key="TABLE_NAME" /></label>									
				</td>									
				<td>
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
				</td>
			</tr>
			<tr align="left">
				<td>
					<label style="white-space: nowrap;"><liferay-ui:message key="PURGE_TO_DATE" /></label>																						
				</td>
				<td>
					<input type="text" class="toDate"  readonly="readonly" name="purgeToDate" size="23">	
				</td>
			</tr>
			<tr align="left">
				<td colspan="2">
					<br />						
					<hr/>
					<br/>
					<div class="actions">
						<input id="delete-button"  class="delete-button"  type="submit" value="<liferay-ui:message key="CLEAN_DATA" />" 
							onclick="return confirm('Are you sure, you want to delete records from selected table? \nThe action Cannot be reversed.');"/>
						<input class="reset-button" type="reset" value="<liferay-ui:message key="RESET" />"/>
						<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="history.back()">
					</div>
				</td>
				
			</tr>
		</table>
	</form>
</fieldset>

