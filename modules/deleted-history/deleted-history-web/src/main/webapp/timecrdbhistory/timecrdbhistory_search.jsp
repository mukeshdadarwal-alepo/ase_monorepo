<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%@ include file="../init.jsp"%>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/advanced_search.js?t=2"></script>
<style>
#userIdCheck,#typeCheck,#USER__SCREENNAME{
	width: 50px;
}
input[name=table.b.userid]{
	width: 120px;
}
</style>
<form id="searchtimecrdbHistory">
	<table class="taglib-search-iterator">
		<tr width="90%">
			<td width="36%">
				<table class="taglib-search-iterator">
					<tr <%=getDisplay("userid")%>>
						<label><liferay-ui:message key="USER_ID" /></label>
						<br/> 
						<select id="userIdCheck">
							<option value="eq">Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like">Contains</option>
						</select>
						<input class="search" type="text" maxlength="253" size="20" name="table.b.userid" searchCondition="userIdCheck">
					</tr>
					<br/>
					<br/>
					<tr <%=getDisplay("type")%>>
						<label><liferay-ui:message key="TRANSACTION_TYPE" /></label>
						<br/>
						<select id="typeCheck">
							<option value="eq">Is</option>
							<option value="ne">sIs Not</option>
						</select>
						<select style="width: 145px;" class="search" maxlength="6" name="table.a.type" searchCondition="typeCheck">
							<option value="">All</option>
							<option value="1">Credit</option>
							<option value="2">Debit</option>
						</select>
					</tr>
					
				</table>
			</td>
			<td width="36%">
				<table class="taglib-search-iterator">
					<tr <%=getDisplay("userCategory")%>>
						<label><liferay-ui:message key="CUSTOMER_TYPE" /></label>
						<br/>
						<input type="hidden" maxlength="50" id="userCategory" style="width: 120px;" value="eq" />
						<select class="search" name="table.ud.userCategory" style="width: 210px;" searchCondition="userCategory">
							<option value="" selected="selected">All</option>
						<%	Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
							Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
							while (itr.hasNext()) {
								Map.Entry<String, String> e = itr.next();
						%>
								<option value="<%=e.getKey()%>"><%=e.getValue()%></option>
						<%	}	%>
						</select>
					</tr>
					<br/>
					<br/>
					<br/>
					<br/>
				</table>
			</td>
			<td width="30%" valign="top" align="left">
				<table class="taglib-search-iterator">
					<tr>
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
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTimeCrDbHistoryDetails, 'searchtimecrdbHistory');" />
	<input id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTimeCrDbHistoryDetails, 'searchtimecrdbHistory'); doSearch(oTableTimeCrDbHistoryDetails, 'searchtimecrdbHistory');" />
	<input class="hide-search" type="button" onclick="hideSearch('#searchtimecrdbHistory','#alepo-timecrdbhistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
</form>