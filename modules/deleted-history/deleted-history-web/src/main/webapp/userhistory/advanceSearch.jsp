<%@ include file="../init.jsp" %>
<%
Map<Integer, Map<String, String[]>> productResultMap = (Map<Integer, Map<String, String[]>>) request.getAttribute("productResultMap");
%>





<table class="taglib-search-iterator">
	<tr>
		<td>
			<liferay-ui:tabs names="PERSONAL_DETAILS,ACCOUNT_DETAILS" refresh="<%= false %>">
				<liferay-ui:section>
					<table class="taglib-search-iterator">
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_CITY" /></label><br/>
								<select id="cityCheck" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" name="table.UserDetails.city" size="25" searchCondition="cityCheck"/>
							</td>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_STATE" /></label><br/>
								<select id="stateCheck" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" name="table.UserDetails.state" size="25" searchCondition="stateCheck"/>
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_COUNTRY" /></label><br/>
								<select id="countryCheck" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" name="table.UserDetails.country" size="25" searchCondition="countryCheck"/>
							</td>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_ZIP" /></label><br/>
								<select id="zipCheck" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" id="city" type="text" name="table.UserDetails.zip" size="25" searchCondition="zipCheck"/>
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_WORK_PHONE" /></label><br/>
								<select id="phoneWorkCheck" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" id="city" type="text" name="table.UserDetails.phoneWork" size="25" searchCondition="phoneWorkCheck"/>
							</td>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_FAX" /></label><br/>
								<select id="phoneFaxCheck" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search"  type="text" name="table.UserDetails.phoneFax" size="25" searchCondition="phoneFaxCheck"/>
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO1" /></label><br/>
								<select id="customInfo1Check" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" id="city" type="text" name="table.UserDetails.customInfo1" size="25" searchCondition="customInfo1Check"/>
							</td>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO3" /></label><br/>
								<select id="customInfo3Check"  style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" id="city" type="text" name="table.UserDetails.customInfo3" size="25" searchCondition="customInfo3Check"/>
							</td>
							</tr>
						<tr>
							<!--<td>
								<label><liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO2" /></label><br/>
								<select id="customInfo2Check" style="width: 120px;">
									<option value="eq">Equals</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" id="city" type="text" name="table.UserDetails.customInfo2" size="25" searchCondition="customInfo2Check"/>
							</td>
						-->
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO4" /></label><br/>
								<select id="customInfo4Check" style="width: 120px;">
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" id="city" type="text" name="table.UserDetails.customInfo4" size="25" searchCondition="customInfo4Check"/>
							</td>
						</tr>
					</table>
				</liferay-ui:section>
				
				<liferay-ui:section>
					<table class="taglib-search-iterator">
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_CREATED_DATE" /></label><br/>
								<select id="fromDateCheck">
									<option value="lt">Less Than</option>
									<option value="le">Less Than Equals</option>									
									<option value="ge" selected="selected">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetails.createDate" searchCondition="fromDateCheck" size="15">
								&nbsp;
								<label><liferay-ui:message key="and" /></label>
								&nbsp;
								<select id="toDateCheck">
									<option value="lt">Less Than</option>
									<option value="le" selected="selected">Less Than Equals</option>									
									<option value="ge">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="toDate search sqlDate" readonly="readonly" name="table.UserDetails.createDate" searchCondition="toDateCheck" size="15">
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_LAST_MODIFIED" /></label><br/>
								<select id="fromLastModifyCheck">
									<option value="lt">Less Than</option>
									<option value="le">Less Than Equals</option>									
									<option value="ge" selected="selected">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetails.lastModify" searchCondition="fromLastModifyCheck" size="15">
								&nbsp;
								<label><liferay-ui:message key="and" /></label>
								&nbsp;
								<select id="toLastModifyCheck">
									<option value="lt">Less Than</option>
									<option value="le" selected="selected">Less Than Equals</option>									
									<option value="ge">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetails.lastModify" searchCondition="toLastModifyCheck" size="15">
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_START_DATE" /></label><br/>
								<select id="fromStartDateCheck" >
									<option value="lt">Less Than</option>
									<option value="le">Less Than Equals</option>									
									<option value="ge" selected="selected">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.Users.startDate" searchCondition="fromStartDateCheck" size="15">
								&nbsp;
								<label><liferay-ui:message key="and" /></label>
								&nbsp;
								<select id="toStartDateCheck">
									<option value="lt">Less Than</option>
									<option value="le" selected="selected">Less Than Equals</option>									
									<option value="ge">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="toDate search sqlDate" readonly="readonly" name="table.Users.startDate" searchCondition="toStartDateCheck" size="15">
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_EXPIRATION_DATE" /></label><br/>
								<select id="fromUserExpiryDateCheck">
									<option value="lt">Less Than</option>
									<option value="le">Less Than Equals</option>									
									<option value="ge" selected="selected">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.Users.userExpiryDate" searchCondition="fromUserExpiryDateCheck" size="15">
								&nbsp;
								<label><liferay-ui:message key="and" /></label>
								&nbsp;
								<select id="toUserExpiryDateCheck">
									<option value="lt">Less Than</option>
									<option value="le" selected="selected">Less Than Equals</option>									
									<option value="ge" >Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.Users.userExpiryDate" searchCondition="toUserExpiryDateCheck" size="15">
								
							</td>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="ADVANCESEARCH_MANUAL_EXPIRATION_DATE" /></label><br/>
								<select id="fromManualExpirationDateCheck">
									<option value="lt">Less Than</option>
									<option value="le">Less Than Equals</option>									
									<option value="ge" selected="selected">Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.Users.manualExpirationDate" searchCondition="fromManualExpirationDateCheck" size="15">
								&nbsp;
								<label><liferay-ui:message key="and" /></label>
								&nbsp;
								<select id="toManualExpirationDateCheck">
									<option value="lt">Less Than</option>
									<option value="le" selected="selected">Less Than Equals</option>									
									<option value="ge" >Greater Than Equals</option>
									<option value="gt">Greater Than</option>
								</select>
								<input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.Users.manualExpirationDate" searchCondition="toManualExpirationDateCheck" size="15">
								
							</td>
						</tr>
					</table>
				</liferay-ui:section>
			</liferay-ui:tabs>
		</td>
		<td>
		</td>
	</tr>
</table>