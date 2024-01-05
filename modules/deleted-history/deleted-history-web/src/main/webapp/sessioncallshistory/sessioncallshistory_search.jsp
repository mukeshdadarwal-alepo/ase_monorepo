
<%@ include file="../init.jsp" %>


<%
	String userId="";
	if( request.getParameter("userId")!=null &&  !request.getParameter("userId").equals("")){
		userId = request.getParameter("userId");
	
	}
 %>
<script>
jQuery(document).ready(function() {
	
});
</script>
<form id="searchsessionCalls" class="searchForm">
	<table class="taglib-search-iterator">
		<tr width="90%">
			<td <%=getDisplay("searchFields")%> width="35%">
				<table class="taglib-search-iterator">
					<tr>
						<td>
							<label><liferay-ui:message key="ACCOUNTING_LOG_USER_ID" /></label>
								<br />
								<select id="userId" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" size="25" name="table.b.userId" searchCondition="userId">
						</td>
					</tr>
					<tr>
						<td>
							<label>
								<liferay-ui:message key="ACCOUNTING_LOG_IP_ADDRESS" />
							</label>
							<br />
							<select id="framedAddress" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search ipAddress" type="text" size="25" name="table.a.framedAddress" searchCondition="framedAddress">
						</td>
					</tr>
				</table>
			</td>
			<td <%=getDisplay("searchFields")%> width="38%">
				<table class="taglib-search-iterator">
					<tr>
						<td>
							<label>
								<liferay-ui:message key="ACCOUNTING_LOG_CALLER_ID" />
							</label>
								<br />
									<select id="accountinglog_callerId">
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</select>
									<input class="search" name="table.a.callerId" type="text" size="25" searchCondition="accountinglog_callerId">
						</td>
					</tr>
					<tr>
						<td>
							<label>
								<liferay-ui:message key="ACCOUNTING_LOG_IMSI" />
							</label>
							<br />
							<select id="imsi" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="25" name="table.a.imsi" searchCondition="imsi">
						</td>
					</tr>		
				</table>
			</td>
			<!-- <td style="border-left: 2px groove; padding: 30px;"></td> -->
			<td <%=getDisplay("searchFields")%> width="40%" valign="top">
				<table class="taglib-search-iterator">
					<tr align="left">
						<td>
							<label ><liferay-ui:message key="ACCOUNTING_LOG_ACCT_DATE" /></label>
							<br/>
							<input type="hidden" id="fromAcctDate" value="ge"/>
							<input type="text" class="fromDate search sqlDate" name="table.a.acctDate" searchCondition="fromAcctDate" readonly="readonly"/>
							<label><liferay-ui:message key="to" /></label>
							<input type="hidden" id="toAcctDate" value="le"/>
							<input  type="text" class="toDate search sqlDate" name="table.a.acctDate" searchCondition="toAcctDate" readonly="readonly"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="submit"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableAccountingSummaryLog.fnDraw(true); return false;"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchsessionCalls');oTableAccountingSummaryLog.fnDraw(true);"/>
	<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchsessionCalls','#alepo-accountingSummarylog-list');" />
</form>