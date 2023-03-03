<%@ include file="../init.jsp"%>
<form id="searchTieredTariffPolicy" name="<portlet:namespace/>fm1" action="<%=actionURL%>"
	method="POST">
	<table class="taglib-search-iterator" width="90%">
		<alepo-core:tr>
			<alepo-core:td>
				<table class="taglib-search-iterator">
					<alepo-core:tr align="left">
						<alepo-core:td>
							<label><alepo-core:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" /></label>
							<br />
							<alepo-core:select id="nameCheck" name="nameCheck">
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</alepo-core:select>
							<input id="name" type="text" size="25" maxlength="56" class="search" name="table.tieredtariffpolicy.name" searchCondition="nameCheck">
						</alepo-core:td>
						<alepo-core:td>
							<label><alepo-core:message key="TIEREDTARIFFPOLICY_NON_ACCUMULATED" /></label>
							<br />
							<alepo-core:select id="accumulatedCheck" name="accumulatedCheck">
								<option value="eq">Is</option>
								<option value="ne">Is Not</option>
							</alepo-core:select>
							<select id="nonAccumulated" class="search" name="table.tieredtariffpolicy.accumulation" searchCondition="accumulatedCheck" >
								<option value="" SELECTED="selected">All</option>
								<option value="1">Session Based</option>
								<option value="0">Period Based</option>
							</select>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<br />
	<input id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableTieredTariffPolicy,'searchTieredTariffPolicy');" />
	<input id="reset-button" TYPE="reset" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableTieredTariffPolicy,'searchTieredTariffPolicy');" />
</form>
