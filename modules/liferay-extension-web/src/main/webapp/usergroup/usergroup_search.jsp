<form id="searchUserGroup">
	<table class="taglib-search-iterator">
		<tr>
			<td>
				<table class="taglib-search-iterator">
					
					<tr align="left">
						<td>
							<label><liferay-ui:message key="USERGROUPNAME" /></label><br/>
							<select id="usergroupname" >
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" name="table.usergroup.name" searchCondition="usergroupname">
						</td>						
				</table>
			</td>			
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input  id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableUserGroup.fnDraw(true); return false;"/>
	<input  id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableUserGroup, 'searchUserGroup');"/>
	<input class="hide-search" type="button" onclick="hideSearch('#searchUserGroup','#alepo-usergroup-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
</form>