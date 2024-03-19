



<%@ include file="../init.jsp" %>

<script type="text/javascript" src="<%=ctxPath%>/js/advanced_search.js?t=9"></script>

<script type="text/javascript">
	jQuery(document).ready(function() {
		$('[name=queryType]').change(function()
		{
			if ($(this).val() == "group")
			{
				$('#userIdValue').attr('name', 'table.b.groupname');
			}
			else if ($(this).val() == "proxy")
			{
				$('#userIdValue').attr('name', 'table.b.domainname');
			}
			else if ($(this).val() == "user")
			{
				$('#userIdValue').attr('name', 'table.b.userId');
			}
		});
	});
</script>
<div class="card">
	<div class="alepo-card-body">
		<form id="searchTransactionsHistory">
			<div class="row px-4">
				<div class="col-md-6 pb-2">
					<div class="row">
						<div class="row px-4">
							<div class="col-md-6 pb-2" <%=getDisplay("userid")%>>
								<div class="row">
									<label><liferay-ui:message key="USER_ID" /></label><br/>
									<select id="userIdCheck" >
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</select>
									<input id="userIdValue" maxlength="253" class="search" type="text" size="20" name="table.b.userid" searchCondition="userIdCheck">
								</div>
							</div>
							<div class="col-md-6 pb-2" <%=getDisplay("userType")%> style="display:none;">
								<div class="row">
									<label><liferay-ui:message key="USER_TYPE" /></label><br/>
									<select name="queryType" >
									<option value="user">User</option>
									<option value="group">Group</option>
									<option value="proxy">Proxy</option>															
									</select>	
								</div>
							</div>
						</div>	
					</div>
					<div class="row">
						<div class="row px-4">
							<div class="col-md-6 pb-2" <%=getDisplay("userCategory")%>>
								<div class="row">
									<label><liferay-ui:message key="CUSTOMER_TYPE"  /></label><br/>
									<input type="hidden" maxlength="50" id="userCategory" value="eq"/>
									<select class="search" name="table.ud.userCategory" searchCondition="userCategory">
									<option value="" selected="selected">All</option>
									<%	Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
									Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
									while (itr.hasNext()) {
									Map.Entry<String, String> e = itr.next();
									%>
									<option value="<%=e.getKey()%>"><%=e.getValue()%></option>
									<%	} %>
									</select>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="row px-4">
							<div class="col-md-6 pb-2" align="left">
								<div class="row">
									<label ><liferay-ui:message key="TRANSACTIONS_HISTORY_DATE" /></label>
									<br/>
									<select id="fromDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
									</select>
									<input type="text" id="fromDateTransaction" class="fromDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="fromDateCheck">
									<label><liferay-ui:message key="TO_DATE" /></label>
									<select id="toDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
									</select>
									<input type="text" id="toDateTransaction" class="toDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="toDateCheck">
								</div>		
							</div>
						</div>
					</div>
				</div>
			</div>
			<br/>
			<hr>
			<br/>
			<div class="actions alepo-card-footer p-3 mx-2">
				<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTransactionsHistoryDetails, 'searchTransactionsHistory');"/>
				<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTransactionsHistoryDetails, 'searchTransactionsHistory'),doSearch(oTableTransactionsHistoryDetails, 'searchTransactionsHistory');"/>
				<input class="hide-search" type="button" onclick="hideSearch('#searchTransactionsHistory','#alepo-transactionhistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
			</div>
		</form>
	</div>
</div>