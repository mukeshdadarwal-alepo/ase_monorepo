



<%@ include file="../init.jsp"%>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/advanced_search.js?t=2"></script>
<style>
#userIdCheck,#typeCheck,#USER__SCREENNAME{
	width: 50px;
}
input[name=table.b.userid]{
	width: 120px;
}
</style>
<div class="card">
	<div class="alepo-card-header generic-text-color"><h4>SEARCH_BUTTON</h4></div>
	<div class="alepo-card-body">
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2">
				<div class="row taglib-search-iterator">
					<div class="col-md-6 pb-2" <%=getDisplay("userid")%>>
						<label><liferay-ui:message key="USER_ID" /></label>
						<br/> 
						<select id="userIdCheck">
							<option value="eq">Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like">Contains</option>
						</select>
						<input class="search" type="text" maxlength="253" size="20" name="table.b.userid" searchCondition="userIdCheck">
					</div>
					<br/>
					<br/>
					<div class="col-md-6 pb-2" <%=getDisplay("type")%>>
						<label><liferay-ui:message key="TRANSACTION_TYPE" /></label>
						<br/>
						<select id="typeCheck">
							<option value="eq">Is</option>
							<option value="ne">sIs Not</option>
						</select>
						<select class="search" maxlength="6" name="table.a.type" searchCondition="typeCheck">
							<option value="">All</option>
							<option value="1">Credit</option>
							<option value="2">Debit</option>
						</select>
					</div>
					
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row taglib-search-iterator">
					<div class="col-md-6 pb-2" <%=getDisplay("userCategory")%>>
						<label><liferay-ui:message key="CUSTOMER_TYPE" /></label>
						<br/>
						<input type="hidden" maxlength="50" id="userCategory" value="eq" />
						<select class="search" name="table.ud.userCategory">
							<option value="" selected="selected">All</option>
						<%	Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
							Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
							while (itr.hasNext()) {
								Map.Entry<String, String> e = itr.next();
						%>
								<option value="<%=e.getKey()%>"><%=e.getValue()%></option>
						<%	}	%>
						</select>
					</div>
					<br/>
					<br/>
					<br/>
					<br/>
				</div>
			</div>
			<div class="col-md-6 pb-2" valign="top" align="left">
				<div class="row taglib-search-iterator">
					<div class="col-md-6 pb-2">
						<label ><liferay-ui:message key="TIME_HISTORY_DATE" /></label>		
						<br/>
						<select id="fromDateCheck" style="display: none;">
							<option value="ge" selected="selected">Greater Than Equals</option>
						</select>
						<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="fromDateCheck">
						<label><liferay-ui:message key="TO_DATE" /></label>
						<select id="toDateCheck" style="display: none;">
							<option value="le" selected="selected">Less Than Equals</option>
						</select>
						<input type="text" class="toDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="toDateCheck">
					</div>
				</div>
			</div>
		</div>
		<br/>
		<hr>
		<br/>
		<div class="actions alepo-card-footer p-3 mx-2">
			<input id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTimeCrDbHistoryDetails, 'searchtimecrdbHistory');" />
			<input id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTimeCrDbHistoryDetails, 'searchtimecrdbHistory'); doSearch(oTableTimeCrDbHistoryDetails, 'searchtimecrdbHistory');" />
			<input class="hide-search" type="button" onclick="hideSearch('#searchtimecrdbHistory','#alepo-timecrdbhistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
		</div>
	</div>
</div>