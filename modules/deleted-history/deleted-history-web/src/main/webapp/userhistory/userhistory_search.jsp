
<%@ include file="../init.jsp" %>



<div class="card">
	<div class="alepo-card-header generic-text-color"><h4>Search Customer Details</h4></div>
	<div class="alepo-card-body">
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2">
				<div class="row">
					<div class="row px-4 taglib-search-iterator">
						<div class="col-md-6 pb-2" align="left">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_USER_ID" /></label><br/>
								<select id="userIdCheck" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" maxlength="253" name="table.Users.UserID" searchCondition="userIdCheck">
							</div>
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_FIRST_NAME" /></label><br/>
								<select id="firstNameCheck" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" maxlength="384" name="table.UserDetails.firstName" searchCondition="firstNameCheck">
							</div>
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_LAST_NAME" /></label><br/>
								<select id="lastNameCheck" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" maxlength="120" name="table.UserDetails.lastName" searchCondition="lastNameCheck">
							</div>
						</div>
						<div class="col-md-6 pb-2" align="left">
							<div class="row">
								<label><liferay-ui:message key="EMAIL_ADDRESS" /></label><br/>
								<select id="emailCheck" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" maxlength="300" name="table.UserDetails.Email" searchCondition="emailCheck">
							</div>
							<div class="row">
								<label><liferay-ui:message key="MOBILE" /></label><br/>
								<select id="mobileCheck" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" name="table.UserDetails.mobile" searchCondition="mobileCheck">
							</div>						
							<div class="row">
								<label><liferay-ui:message key="CUSTOMER_TYPE"  /></label><br/>
								<input type="hidden" id="userCategory" value="eq" maxlength="50" />
								<select class="search" name="table.userDetails.userCategory" searchCondition="userCategory">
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
							</div>
						</div>
						<div class="col-md-6 pb-2" align="left" style="display:none;">
							<div class="row">
								<label><liferay-ui:message key="Password Source" /></label><br/>
								<select id="passwordSourceCheck" >
									<option value="eq">Equals</option>
									<option value="ne">Not Equals</option>
								</select>
								<select class="search" name="table.Users.passwordSource" searchCondition="passwordSourceCheck">
									<option value="">All</option>
									<option>Group</option>
									<option>RBS</option>
									<option>OS</option>
									<option>LDAP</option>
								</select>
							</div>
							<div class="row">
								<label>
									<liferay-ui:message key="Remote IP" />
								</label>
								<br/>
								<select id="userIpCheck" >
									<option value="like" >Contains</option>
									<option value="eq" >Equals</option>
								</select>
								<input class="search" type="text" name="table.Users.passwordSource.userIp" searchCondition="userIpCheck">
							</div>
							<div class="row">
								<label>
									<liferay-ui:message key="Extended RADIUS Attributes" />
								</label>
								<br/>
								<select id="lastNameCheck" >
									<option value="eq" >Equals</option>
									<option value="like" >Contains</option>
								</select>
								<input class="search" type="text" name="table.UserDetails.lastName" searchCondition="lastNameCheck">
							</div>
						</div>				
					</div>
				</div>
				<div class="row"></div>
				<div class="row">
					<div class="row px-4 taglib-search-iterator" style="display: none">
						<div class="col-md-6 pb-2" align="left">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_USER_ACTIVE" /></label><br/>
								<input type="hidden" id="activeCheck" value="eq">
								<select id="userActive" class="search"  name="table.Users.userActive" searchCondition="activeCheck" >
									<option value=""></option>
									<option value="true" >Active</option>
									<option value="false" >Inactive</option>
								</select>
							</div>
						</div>
						<div class="col-md-6 pb-2" align="left">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_USER_LOCKOUT" /></label><br/>
								<input type="hidden" id="lockoutCheck" value="eq">
								<select id="lockout" class="search"  name="table.Users.lockout" searchCondition="lockoutCheck" >
									<option value=""></option>
									<option value="true" >True</option>
									<option value="false" >False</option>
								</select>
							</div>
						</div>
						<div class="col-md-6 pb-2" align="left">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_USER_IS_MBR" /></label><br/>
								<input type="hidden" id="isMBRCheck" value="eq">
								<select id="isMbr" class="search"  name="table.UserDetails.isMbr" searchCondition="isMBRCheck" >
									<option value=""></option>
									<option value="true" >True</option>
									<option value="false" >False</option>
								</select>
							</div>
						</div>
					</div>
					<div class="row px-4 taglib-search-iterator">
						<div class="col-md-6 pb-2">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_PRODUCT" /></label><br/>
								<input type="hidden" id="checkProduct" value="eq" />
								<select  class="search" name="table.Users.productIndex">
									<option value="">All</option>
									<%						
										List<Plan> listPlan = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
										List<Plan> sortedPlanList = ListUtil.sort(listPlan, new Comparator<Plan>(){

												public int compare(Plan plan1, Plan plan2) {
													return plan1.getPlanName().compareTo(plan2.getPlanName());
												};
												
											});
										for(Plan plans :sortedPlanList){
									%>
									<option value="<%=plans.getPlanIndex()%>"><%=plans.getPlanName()%></option>
									<%
											
										}
									%>
								</select>
							</div>
						</div>
						<div class="col-md-6 pb-2">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_ACCOUNT_TYPE" /></label><br/>
								<input type="hidden" id="checkAccountIndex" value="eq" />
								<select class="search" name="table.Users.accountIndex">
									<option value="">All</option>
									<%
									
										List<BillingPolicy> listBillingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
										List<Plan> sortedBillingPolicyList = ListUtil.sort(listBillingPolicy, new Comparator<BillingPolicy>(){

												public int compare(BillingPolicy policy1, BillingPolicy policy2) {
													return policy1.getBillingPolicyName().compareTo(policy2.getBillingPolicyName());
												};
											});
										for(BillingPolicy billingPolicy :listBillingPolicy){
									%>
									<option value="<%=billingPolicy.getBillingPolicyIndex()%>"><%=billingPolicy.getBillingPolicyName()%></option>
									<%
											
										}
									%>
								</select>
							</div>
						</div>
						<div class="col-md-6 pb-2">
							<div class="row">
								<label><liferay-ui:message key="ADVANCESEARCH_AFFILIATE" /></label><br/>
								<input type="hidden" id="checkAffiliateIndex" value="eq" />
								<select class="search" name="table.UserDetails.affiliateIndex">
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
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row"></div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row"></div>
			</div>
		</div>
		<div class="row px-4" id="advancedSearchOptionsLink">
			<div class="col-md-6 pb-2">
				<div class="row">
					<a href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', 'none');jQuery('#advancedSearchOptions').css('display', '');return false;"><liferay-ui:message key="SHOW_ADVANCED_OPTIONS"/></a>
				</div>
			</div>
		</div>
		<div class="row px-4" id="advancedSearchOptions" style="display: none;">
			<div class="col-md-6 pb-2">
				<div class="row">
					<br/>
					<hr><a class="seperator" href="#" onclick="jQuery('#advancedSearchOptionsLink').css('display', '');jQuery('#advancedSearchOptions').css('display', 'none');return false;"><liferay-ui:message key="HIDE_ADVANCED_OPTIONS"/></a>
					<jsp:include page="advanceSearch.jsp"></jsp:include>
				</div>
			</div>
		</div>
		<br/>
		<hr>
		<br/>
		<div class="actions alepo-card-footer p-3 mx-2">
			<input id="search-button" type="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="doSearch(oTableCustomerDetails, 'searchCustomerDetails');"/>
			<input id="reset-button" type="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableCustomerDetails, 'searchCustomerDetails'),doSearch(oTableCustomerDetails, 'searchCustomerDetails');;"/>
			<input class="hide-search" type="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onclick="hideSearch('#searchCustomerDetails','#alepo-usershistory-list');">
		</div>
	</div>
</div>