



<%@ include file="../init.jsp" %>

<script type="text/javascript" src="<%=ctxPath%>/js/advanced_search.js?t=9"></script>
<script type="text/javascript">
	jQuery(document).ready(function() 
	{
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
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2">
				<div class="row">
					<div class="row px-4 taglib-search-iterator">												
						<div class="col-md-6 pb-2" <%=getDisplay("userid")%>>
							<label><liferay-ui:message key="USER_ID" /></label>
							<br/>
							<select id="userIdCheck" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input id="userIdValue" class="search" type="text" size="20" name="table.b.UserId" searchCondition="userIdCheck">
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<div class="row px-4 taglib-search-iterator">	
						<div class="col-md-6 pb-2" <%=getDisplay("billIndex")%>>
							<label><liferay-ui:message key="INVOICE_NUMBER"  /></label>
							<br/>
							<select id="billNumberCheck" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input id="billNumberCheck" type="hidden" value="eq">
							<input type="text" class="search" name="table.a.BillIndex" searchCondition="billNumberCheck"/>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<div class="row px-4 taglib-search-iterator">	
						<div class="col-md-6 pb-2" <%=getDisplay("historydate")%> align="left" valign="top">
							<div class="row">
								<label ><liferay-ui:message key="INVOICES_HISTORY_DATE" /></label>
								<br/>
								<select id="toDateCheck"  style="display: none;">
								<option value="ge" selected="selected">Less Than Equals</option>
								</select>
								<input type="text" class=" fromDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="toDateCheck">									
								<label><liferay-ui:message key="TO_DATE" /></label>
								<select id="fromDateCheck"  style="display: none;">
								<option value="le" selected="selected">Greater Than Equals</option>
								</select>
								<input type="text" class="toDate search sqlDate" readonly="readonly" name="table.a.historydate" searchCondition="fromDateCheck">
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
			<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableInvoicesHistory, 'searchInvoicesHistory');"/>
			<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableInvoicesHistory, 'searchInvoicesHistory'), doSearch(oTableInvoicesHistory, 'searchInvoicesHistory');"/>
			<input class="hide-search" type="button" onclick="hideSearch('#searchInvoicesHistory','#alepo-billshistory-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
		</div>
	</div>
</div>