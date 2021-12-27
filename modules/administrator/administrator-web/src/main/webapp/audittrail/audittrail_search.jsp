<%@ include file="../init.jsp"%>
<%@page import="java.util.Date" %>
<%@page import="java.text.SimpleDateFormat" %>
<script type="text/javascript">
jQuery(document).ready(function() {
		// Options displayed in comma-separated list	
		//TODO: Multiselect to correct
		//$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>
<form id="auditTrailSearchForm" >
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td>
				<table class="taglib-search-iterator">
					<tr align="left" >
						<td valign="middle">
							<label><liferay-ui:message key="AUDIT_TRAIL_ACTIONS" /></label>
							<br/>
							<select id="operationCheck" style="display: none;">
								<option value="in">Equals</option>
							</select>
							<select id="operation" multiple="multiple" style="width: 250px;" class="search" name="table.actionLog.operation" searchCondition="operationCheck">
								<option value="" selected="selected">All</option>
								<option value="1">Add</option>
								<option value="2">Update</option>
								<option value="3">Delete</option>
								<option value="4">Transfer</option>
							</select>
						</td>
						<td>	
							<label><liferay-ui:message key="AUDIT_TRAIL_USERID" /></label>
							<br />
							<select id="userIdCheck">
								<option value="like">Contains</option>
								<option value="eq">Equals</option>
								<option value="ne">Not Equals</option>
							</select>
							<input name="table.actionLog.userId" type="text" size="25" class="search" searchCondition="userIdCheck">
						</td>
					</tr>
					<tr align="left">
						<td>
							<label><liferay-ui:message key="AUDIT_TRAIL_TABLE_NAME" /></label>
							<br />
							<select id="tableNameCheck">
								<option value="like">Contains</option>
								<option value="eq">Equals</option>
								<option value="ne">Not Equals</option>
							</select>
							<input style="width:155px" name="table.actionLog.tableName" type="text" size="25" class="search" searchCondition="tableNameCheck">
						</td>
						<td>
							<label><liferay-ui:message key="AUDIT_TRAIL_RECORD_ID" /></label>
							<br />
							<select id="recordIdCheck">
								<option value="like">Contains</option>
								<option value="eq">Equals</option>
								<option value="ne">Not Equals</option>
							</select>
							<input name="table.actionLog.recordId" type="text" size="25" class="search" searchCondition="recordIdCheck">
						</td>
					</tr>
					
				</table>
			</td>
			<td valign="top">
				<table  class="taglib-search-iterator" WIDTH="100%" >
					<tr>
						<td>
							<label><liferay-ui:message key="AUDIT_TRAIL_ACTION_TIME" /></label>
							<br/>
                            <select id="fromDateCheck" style="display: none;">
                                <option value="ge">Greater Than Equals</option>
                            </select>
                            <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.actionLog.actionTime" searchCondition="fromDateCheck">
							<label><liferay-ui:message key="TO" /></label>
                            <select id="toDateCheck" style="display: none;">
                                <option value="le">Less Than Equals</option>
                            </select>
                            <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.actionLog.actionTime" searchCondition="toDateCheck">
						</td>
					</tr>
                </table>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableAuditTrail.fnDraw(true);"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('auditTrailSearchForm');oTableAuditTrail.fnDraw(true);"/>
	<input class="hide-search" type="button" onclick="hideSearch('#auditTrailSearchForm','#alepo-audittrail-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
</form>
