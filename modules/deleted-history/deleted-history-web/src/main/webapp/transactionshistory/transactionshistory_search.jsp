<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%@ include file="../init.jsp" %>

<script type="text/javascript" src="<%=ctxPath%>/html/js/advanced_search.js?t=9"></script>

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
<form id="searchTransactionsHistory">
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td width="40%">
				<table class="taglib-search-iterator">
					<tr <%=getDisplay("userid")%>>
						<td>
							<label><liferay-ui:message key="USER_ID" /></label><br/>
							<select id="userIdCheck" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input id="userIdValue" maxlength="253" class="search" type="text" size="20" name="table.b.userid" searchCondition="userIdCheck">
						</td>
					</tr>
					<tr <%=getDisplay("userType")%> style="display:none;">
						<td>
							<label><liferay-ui:message key="USER_TYPE" /></label><br/>
							<select name="queryType" >
							<option value="user">User</option>
							<option value="group">Group</option>
							<option value="proxy">Proxy</option>															
							</select>	
						</td>
					</tr>
				</table>	
			</td>
			<td width="30%">
				<table class="taglib-search-iterator">
					<tr <%=getDisplay("userCategory")%>>
						<td>
							<label><liferay-ui:message key="CUSTOMER_TYPE"  /></label><br/>
							<input type="hidden" maxlength="50" id="userCategory" style="width: 120px;" value="eq"/>
							<select class="search" name="table.ud.userCategory" style="width: 210px;" searchCondition="userCategory">
							<option value="" selected="selected">All</option>
							<%	Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
							Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
							while (itr.hasNext()) {
							Map.Entry<String, String> e = itr.next();
							%>
							<option value="<%=e.getKey()%>"><%=e.getValue()%></option>
							<%	} %>
							</select>
						</td>
					</tr>
				</table>
			</td>
			<td width="30%" valign="top">
				<table class="taglib-search-iterator">
					<tr align="left">
						<td>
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
						</td>		
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTransactionsHistoryDetails, 'searchTransactionsHistory');"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTransactionsHistoryDetails, 'searchTransactionsHistory'),doSearch(oTableTransactionsHistoryDetails, 'searchTransactionsHistory');"/>
	<input class="hide-search" type="button" onclick="hideSearch('#searchTransactionsHistory','#alepo-transactionhistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
</form>