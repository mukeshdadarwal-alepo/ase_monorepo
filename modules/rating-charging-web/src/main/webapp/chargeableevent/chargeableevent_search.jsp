<%@ include file="../init.jsp"%>
<form id="searchChargeableEvent" name="<portlet:namespace/>fm1" action="<%=actionURL%>" method="POST">
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td>
				<table class="taglib-search-iterator">
					<tr align="left">
						<td>
							<label><liferay-ui:message key="CHARGEABLEEVENT_NAME" /></label>
							<br/>
							<select id="EventNameCheck">
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" name="table.chargeableEvent.EventName" searchCondition="EventNameCheck" type="text" size="25" maxlength="56" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<br/>
	<hr/>
	<br/>
	<input id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableChargeableEvent,'searchChargeableEvent');" />
	<input id="reset-button" TYPE="reset" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableChargeableEvent, 'searchChargeableEvent');doSearch(oTableChargeableEvent, 'searchChargeableEvent');" />
	<input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchChargeableEvent','#alepo-chargeableevent-list');" />
</form>
