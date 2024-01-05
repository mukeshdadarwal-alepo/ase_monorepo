
<%@ include file="../init.jsp" %>

<form id="searchCustomerDetails">
	<table class="taglib-search-iterator">
		<tr>
			<td>
				<table class="taglib-search-iterator">
					<tr align="left">
						<td>
							<label><liferay-ui:message key="ADVANCESEARCH_USER_ID" /></label><br/>
							<select id="userIdCheck" >
								<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" maxlength="253" name="table.Users.UserID" searchCondition="userIdCheck">
						</td>
						<td>
							<label><liferay-ui:message key="ADVANCESEARCH_FIRST_NAME" /></label><br/>
							<select id="firstNameCheck" >
								<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" maxlength="384" name="table.UserDetails.firstName" searchCondition="firstNameCheck">
						</td>
						<td>
							<label><liferay-ui:message key="ADVANCESEARCH_LAST_NAME" /></label><br/>
							<select id="lastNameCheck" >
								<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" maxlength="120" name="table.UserDetails.lastName" searchCondition="lastNameCheck">
						</td>
					</tr>
					<tr align="left">
						<td>
							<label><liferay-ui:message key="EMAIL_ADDRESS" /></label><br/>
							<select id="emailCheck" >
								<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" maxlength="300" name="table.UserDetails.Email" searchCondition="emailCheck">
						</td>
						<td>
							<label><liferay-ui:message key="MOBILE" /></label><br/>
							<select id="mobileCheck" >
								<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" name="table.UserDetails.mobile" searchCondition="mobileCheck">
						</td>
						<td>
							<label><liferay-ui:message key="ADVANCESEARCH_COMPANY" /></label><br/>
							<select id="companyCheck" >
								<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
							</select>
							<input class="search" type="text" size="20" maxlength="180" name="table.UserDetails.company" searchCondition="companyCheck">
						</td>
					</tr>
					<tr align="left" style="display:none;">
						<td>
							<label><liferay-ui:message key="Password Source" /></label><br/>
							<select id="passwordSourceCheck" >
								<option value="eq">Equals</option>
								<option value="ne">Not Equals</option>
							</select>
							<select class="search" name="table.Users.passwordSource" searchCondition="passwordSourceCheck" style="width: 125px;">
								<option value="">All</option>
								<option>Group</option>
								<option>RBS</option>
								<option>OS</option>
								<option>LDAP</option>
							</select>
						</td>
						<td>
							<label>
								<liferay-ui:message key="Remote IP" />
							</label>
							<br/>
							<select id="userIpCheck" >
								<option value="like" >Contains</option>
								<option value="eq" >Equals</option>
							</select>
							<input class="search" type="text" size="20" name="table.Users.passwordSource.userIp" searchCondition="userIpCheck">
						</td>
						<td>
							<label>
								<liferay-ui:message key="Extended RADIUS Attributes" />
							</label>
							<br/>
							<select id="lastNameCheck" >
								<option value="eq" >Equals</option>
								<option value="like" >Contains</option>
							</select>
							<input class="search" type="text" size="20" name="table.UserDetails.lastName" searchCondition="lastNameCheck">
						</td>
					</tr>
					<tr>
						<td>
								<label><liferay-ui:message key="CUSTOMER_TYPE"  /></label><br/>
								<input type="hidden" id="userCategory" style="width: 120px;" value="eq" maxlength="50" />
									<select class="search" name="table.userDetails.userCategory" style="width: 215px;" searchCondition="userCategory">
										<option value="" selected="selected">All</option>
										<%
										    Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin","", "UserCategory");
											Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
										        while (itr.hasNext())
										        {
										            Map.Entry<String, String> e = itr.next();
										%>
										<option value="<%=e.getKey()%>"><%=e.getValue()%></option>
										<%
										    }
										%>
								</select>
							</td>
							<td colspan="2">
								<label ><liferay-ui:message key="HISTORY_DATE" /></label>
								<br/>
								<select id="fromDateCheck" style="display: none;">
				                    <option value="ge">Greater Than Equals</option>
				                </select>
								<input type="text" size="25" class="fromDate search sqlDate" name="table.Users.HistoryDate" searchCondition="fromUserDateCheck" readonly="readonly"/>
								<label><liferay-ui:message key="to" /></label>
								<select id="toDateCheck" style="display: none;">
				                    <option value="le">Less Than Equals</option>
				                </select>
								<input  type="text" size="25" class="toDate search sqlDate" name="table.Users.HistoryDate" searchCondition="toUserDateCheck" readonly="readonly"/>
							</td>
					  </tr>
				</table>
			</td>
			<TD ></td>
			<td>
				<table  class="taglib-search-iterator" WIDTH="100%" style="display: none" >
					<tr align="left">
						<td >
							<label><liferay-ui:message key="ADVANCESEARCH_USER_ACTIVE" /></label><br/>
							<input type="hidden"" id="activeCheck" value="eq">
							<select id="userActive" class="search"  name="table.Users.userActive" searchCondition="activeCheck" >
								<option value=""></option>
								<option value="true" >Active</option>
								<option value="false" >Inactive</option>
							</select>
							
						</td>
					</tr>
					<tr align="left">
						<td >
							<label><liferay-ui:message key="ADVANCESEARCH_USER_LOCKOUT" /></label><br/>
							<input type="hidden"" id="lockoutCheck" value="eq">
							<select id="lockout" class="search"  name="table.Users.lockout" searchCondition="lockoutCheck" >
								<option value=""></option>
								<option value="true" >True</option>
								<option value="false" >False</option>
							</select>
						</td>
					</tr>
					<tr align="left">
						<td >
							<label><liferay-ui:message key="ADVANCESEARCH_USER_IS_MBR" /></label><br/>
							<input type="hidden"" id="isMBRCheck" value="eq">
							<select id="isMbr" class="search"  name="table.UserDetails.isMbr" searchCondition="isMBRCheck" >
								<option value=""></option>
								<option value="true" >True</option>
								<option value="false" >False</option>
							</select>
						</td>
					</tr>
				</table>
							<table class="taglib-search-iterator">
				<tr>
					<td>
						<label><liferay-ui:message key="ADVANCESEARCH_PRODUCT" /></label><br/>
						<input type="hidden" id="checkProduct" style="width: 120px;" value="eq" / >
						<select  class="search" name="table.Users.productIndex" style="width: 180px" searchCondition="checkProduct" >
							<option value="">All</option>
							<%						
								List<Plan> listPlan = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
								for(Plan plans :listPlan){
							%>
							<option value="<%=plans.getPlanIndex()%>"><%=plans.getPlanName()%></option>
							<%
									
								}
							%>
						</select>
					</td>
				</tr>
				
				<tr>
					<td>
						<label><liferay-ui:message key="ADVANCESEARCH_ACCOUNT_TYPE" /></label><br/>
						<input type="hidden" id="checkAccountIndex" style="width: 120px;" value="eq" / >
						<select class="search" name="table.Users.accountIndex" style="width: 180px" searchCondition="checkAccountIndex">
							<option value="">All</option>
							<%
							
								List<BillingPolicy> listBillingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
								for(BillingPolicy billingPolicy :listBillingPolicy){
							%>
							<option value="<%=billingPolicy.getBillingPolicyIndex()%>"><%=billingPolicy.getBillingPolicyName()%></option>
							<%
									
								}
							%>
						</select>
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="ADVANCESEARCH_AFFILIATE" /></label><br/>
						
						<input type="hidden" id="checkAffiliateIndex" style="width: 120px;" value="eq" / >
						<select class="search" name="table.UserDetails.affiliateIndex" style="width: 180px" searchCondition="checkAffiliateIndex">
							
							<option value="">All</option>
							<%
							
								List<Affiliates> listAffiliates = AffiliatesLocalServiceUtil.getAffiliateses(0,AffiliatesLocalServiceUtil.getAffiliatesesCount());
								for(Affiliates affiliates :listAffiliates){
							%>
							<option value="<%=affiliates.getAffiliateIndex()%>"><%=affiliates.getAffiliateName()%></option>
							<%
									
								}
							%>
						</select>
					</td>
				</tr>
			</table>
			</td>
		</tr>
		<tr id="advancedSearchOptionsLink" >
			<td colspan="3">
				<a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');return false;"><liferay-ui:message key="SHOW_ADVANCED_OPTIONS"/></a>
			</td>
		</tr>
		<tr id="advancedSearchOptions" style="display: none;">
			<td colspan="3">
				<br/>
				<hr><a class="seperator"  class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');return false;"><liferay-ui:message key="HIDE_ADVANCED_OPTIONS"/></a>
				<jsp:include page="advanceSearch.jsp"></jsp:include>
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableCustomerDetails, 'searchCustomerDetails');"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableCustomerDetails, 'searchCustomerDetails'),doSearch(oTableCustomerDetails, 'searchCustomerDetails');;"/>
	<input class="hide-search" type="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onclick="hideSearch('#searchCustomerDetails','#alepo-usershistory-list');">
</form>