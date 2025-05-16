<%@ include file="../init.jsp"%>

<%
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0, PlanLocalServiceUtil.getPlansCount());
	List<Plan> sortedPlanList = ListUtil.sort(planList, new Comparator<Plan>() 
	{
	    public int compare(Plan plan1, Plan plan2) 
	    {
	        return plan1.getPlanName().compareTo(plan2.getPlanName());
	    }
	});

	List<BillingPolicy> billingPolicyList = BillingPolicyLocalServiceUtil.getBillingPolicies(0, BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	List<BillingPolicy> sortedBillingPolicyList = ListUtil.sort(billingPolicyList, new Comparator<BillingPolicy>()
	{
		public int compare(BillingPolicy policy1, BillingPolicy policy2) 
		{
			return policy1.getBillingPolicyName().compareTo(policy2.getBillingPolicyName());
		}
	});

	List<Affiliates> affiliatesList = AffiliatesLocalServiceUtil.getAffiliateses(0, AffiliatesLocalServiceUtil.getAffiliatesesCount());
	List<Affiliates> sortedAffiliatesList = ListUtil.sort(affiliatesList, new Comparator<Affiliates>()
	{
		public int compare(Affiliates affiliate1, Affiliates affiliate2) 
		{
			return affiliate1.getAffiliateName().compareTo(affiliate2.getAffiliateName());
		}
	});
%>

<script type="text/javascript">
jQuery(document).ready(function()
{
    $("#advancedSearchOptionsLink").click(function () 
	{       
        var newText = $("#showAdvancedSearch").is(":visible") ? 'Show Advanced Options' : 'Hide Advanced Options'; 
        $("#showAdvancedSearch").slideToggle("fast", function() 
		{
            $("#advancedSearchOptionsLink h4").text(newText);
        });
    });
});
</script>

<form id="oTableCustomerDetails-search" class="searchForm">
	<div class="accordion" id="alepo-search-accordion-oTableCustomerDetails-Acc-searchtab">
		<div class="card">
			<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
				<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
					<liferay-ui:message key="Search"/>
				</a>
			</div>				
			<div id="collapse-oTableCustomerDetails-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTableCustomerDetails-Acc-searchtab">						
				<div class="card-body">
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4">
    			        	<alepo-core:div class="col-md-4 pb-2">
            					<label>
									<liferay-ui:message key="ADVANCESEARCH_USER_ID"/>
								</label>
            					<br/>
            					<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
	                				<div class="input-group-prepend">
                    					<select id="userIdCheck" class="form-control append-right mr-2">
                        					<option value="eq">Is</option>
                        					<option value="sw">StartsWith</option>
                        					<option value="ew">EndsWith</option>
                        					<option value="like">Contains</option>
	                    				</select>
                					</div>
                					<input id="userIdValue" class="search form-control" type="text" maxlength="253" name="table.UsersHistory.UserId" searchCondition="userIdCheck">
            					</div>
        					</alepo-core:div>
        					<alepo-core:div class="col-md-4 pb-2">
            					<label>
									<liferay-ui:message key="ADVANCESEARCH_FIRST_NAME"/>
								</label>
            					<br/>
            					<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
	                				<div class="input-group-prepend">
                    					<select id="firstNameCheck" class="form-control append-right mr-2">
	                        				<option value="eq">Is</option>
                        					<option value="sw">StartsWith</option>
                        					<option value="ew">EndsWith</option>
                        					<option value="like">Contains</option>
                    					</select>
                					</div>
                					<input id="firstNameValue" class="search form-control" type="text" maxlength="384" name="table.UserDetailsHistory.FirstName" searchCondition="firstNameCheck">
            					</div>
        					</alepo-core:div>
        					<alepo-core:div class="col-md-4 pb-2">
	            				<label>
									<liferay-ui:message key="ADVANCESEARCH_LAST_NAME"/>
								</label>
            					<br/>
            					<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
	                				<div class="input-group-prepend">
                    					<select id="lastNameCheck" class="form-control append-right mr-2">
	                        				<option value="eq">Is</option>
    	                    				<option value="sw">StartsWith</option>
                        					<option value="ew">EndsWith</option>
                        					<option value="like">Contains</option>
                    					</select>
                					</div>
                					<input id="lastNameValue" class="search form-control" type="text" maxlength="120" name="table.UserDetailsHistory.LastName" searchCondition="lastNameCheck">
            					</div>
        					</alepo-core:div>
    					</alepo-core:div>
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="EMAIL_ADDRESS"/>
								</label>
								<br/>
								<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<select id="emailCheck" class="form-control append-right mr-2">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</select>
									</div>
									<input id="emailValue" class="search form-control" type="text" maxlength="300" name="table.UserDetailsHistory.Email" searchCondition="emailCheck">
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="MOBILE"/>
								</label>
								<br/>
								<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<select id="mobileCheck" class="form-control append-right mr-2">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</select>
									</div>
									<input id="mobileValue" class="search form-control" type="text" name="table.UserDetailsHistory.Mobile" searchCondition="mobileCheck">
								</div>	
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="CUSTOMER_TYPE"/>
								</label>
								<br/>
								<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<select  style="width: 125px;display: none;" id="userCategoryCheck" class="append-right">
											<option value="in">Is</option>
										</select>
									</div>
									<select id="userCategorySelect" class="search form-control" name="table.UserDetailsHistory.UserCategory" searchCondition="userCategoryCheck">
										<option value="" selected="selected">All</option>
										<% 
										Map<String, String> userCategories = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
										for (Map.Entry<String, String> category : userCategories.entrySet()) 
										{
											String categoryId = category.getKey();
											String categoryName = category.getValue();
										%>
											<option value="<%=categoryId%>"><%=categoryName%></option>
										<% 
										} 
										%>
									</select>
								</div>
							</alepo-core:div>						
						</alepo-core:div>
						<alepo-core:div class="row px-4">					
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="ADVANCESEARCH_PRODUCT"/>
								</label>
								<br/>
								<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<select  style="width: 125px;display: none;" id="planIndexCheck" class="append-right">
											<option value="in">Is</option>
										</select>
									</div>
									<select id="planIndexSelect" class="search form-control" name="table.UsersHistory.PlanIndex" searchCondition="planIndexCheck">
										<option value="" selected="selected">All</option>
										<%						
										for(Plan plan : sortedPlanList)
										{
										%>
											<option value="<%=plan.getPlanIndex()%>"><%=plan.getPlanName()%></option>
										<%									
										}	
										%>
									</select>
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="ADVANCESEARCH_ACCOUNT_TYPE"/>
								</label>
								<br/>
								<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<select  style="width: 125px;display: none;" id="billingPolicyIndexCheck" class="append-right">
											<option value="in">Is</option>
										</select>
									</div>
									<select id="billingPolicyIndexSelect" class="search form-control" name="table.UsersHistory.BillingPolicyIndex" searchCondition="billingPolicyIndexCheck">
										<option value="" selected="selected">All</option>
										<%
										for (BillingPolicy billingPolicy : sortedBillingPolicyList)
										{ 
										%>
											<option value="<%=billingPolicy.getBillingPolicyIndex()%>"><%=billingPolicy.getBillingPolicyName()%></option>
										<%
										}
										%>
									</select>
								</div>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="ADVANCESEARCH_AFFILIATE"/>
								</label>
								<br/>
								<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<select  style="width: 125px;display: none;" id="affiliateCheck" class="append-right">
											<option value="in">Is</option>
										</select>
									</div>
									<select id="checkAffiliateSelect" class="search form-control" name="table.UserDetailsHistory.AffiliateIndex" searchCondition="affiliateCheck">
										<option value="" selected="selected">All</option>
										<%
										for (Affiliates affiliate : sortedAffiliatesList)
										{ 
										%>
											<option value="<%=affiliate.getAffiliateIndex()%>"><%=affiliate.getAffiliateName()%></option>
										<%
										}	
										%>
									</select>
								</div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
					<br/>
					<a id="advancedSearchOptionsLink" class="col-md-12 pb-2 alepo-theme-color" href="#">
    					<h4>Show Advanced Options</h4>
					</a>
					<br/>
					<div id="showAdvancedSearch" style="display: none;">
    					<jsp:include page="advanceSearch.jsp"></jsp:include>
					</div>			
					<alepo-core:div class="alepo-card-footer">
						<br/>
						<button id="search-button" class="search-button btn btn-primary" type="submit" onclick="oTableCustomerDetails.draw(true);return false;"><i class="fa-solid fa-magnifying-glass btn-icon "></i> <liferay-ui:message key="SEARCH"/>
						</button>
						<button class="reset-button btn btn-outline-secondary" type="button" onclick="resetForm('oTableCustomerDetails-search');oTableCustomerDetails.draw(true);"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
						</button>
					</alepo-core:div>
				</div>	
			</div>
		</div>
	</div>
</form>