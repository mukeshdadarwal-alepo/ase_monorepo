<%@ include file="../init.jsp" %>

<%@page import="java.util.Map"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%
	Map<Integer, Map<String, String[]>> productResultMap = (Map<Integer, Map<String, String[]>>) request.getAttribute("productResultMap");
	
	String ccHolderCountry = "";
	String ccHolderState = "";
	String selectedCountry = "";
	String selectedState = "";	
	
	String tabsNameString = "";
	
	    tabsNameString = "BILLING_ADDRESS";
	
	    
	
	    if(StringUtils.isEmpty(tabsNameString))
	    {
	    	tabsNameString = "ACCOUNT_DETAILS";
	    }
	    else
	    {
	        tabsNameString += ",ACCOUNT_DETAILS";
	    }
		
		boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
		boolean enableAffiliateSearch = false;
		boolean isExternalAffiliate = false;
		int loggedInAffiliateIndex = 0;
		if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)==null)
		{
			enableAffiliateSearch = true;
		}else if(isViewEnabled)
		{			
			loggedInAffiliateIndex = Integer.parseInt((session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) + ""));
			isExternalAffiliate =AffiliatesLocalServiceUtil.getAffiliates((long) loggedInAffiliateIndex).getPartnerType() == 3 ? true:false;
			if(!isExternalAffiliate)
			{
				enableAffiliateSearch = true;
			}
		}		

		
	
	PortletURL affListURL = renderResponse.createRenderURL();
	affListURL.setParameter("struts_action", "/ase/subscriberdetails_action");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);
	affListURL.setParameter("affiliateELE", "#searchCustomerDetails #checkAffiliateIndexValue");
	affListURL.setParameter("affiliateELEdisplay", "#searchCustomerDetails #checkAffiliateIndexName");
		
%>

<style>
.ui-datepicker select.ui-datepicker-month,.ui-datepicker select.ui-datepicker-year
	{
		min-width: 52px;
	}

.ui-datepicker-header select
{
	min-width: 40px;
	max-width: 41px;
}


</style>
<script type="text/javascript">
		jQuery(
		        function () {
		              new Liferay.DynamicSelect(
		                    [
		                          {
		                                select: "<portlet:namespace/>country",
		                                selectId: "countryId",
		                                selectDesc: "name",
		                                selectData: Liferay.Address.getCountries
		                          },
		                          {
		                                select: "<portlet:namespace/>state",
		                                selectId: "regionId",
		                                selectDesc: "name",
		                                selectData: Liferay.Address.getRegions
		                          }
		                    ]
		              );
		        }
		  );
  
	
</script>

<table class="taglib-search-iterator">
	<tr>
		<alepo-core:td valign="top">
			<table class="taglib-search-iterator">
			
				<tr align="left">
				
					<alepo-core:td dependson="USERID">
					    
						<label><liferay-ui:message key="USER_ID" /></label><br/>
						<select id="userId" >
							<option value="eq">Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like">Contains</option>
						</select>
						<input class="search userId" type="text" size="16" name="table.Users.userID" searchCondition="userId">
					
					</alepo-core:td>
					
					<alepo-core:td dependson="MOBILE">
						<label><liferay-ui:message key="MOBILE" /></label><br/>
						<select id="mobile" >
							<option value="eq" >Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like" >Contains</option>
						</select>
						<input  class="search mobile" type="text" size="16" name="table.userDetails.mobile" searchCondition="mobile">
					</alepo-core:td>
					<alepo-core:td dependson="USERACTIVE">
						<label><liferay-ui:message key="USER_ACTIVE"/></label><br/>
						<select id="userActive" >
							<option value="eq" >Is</option>
							<option value="like" >Contains</option>
						</select>
						<select class="search"  style="width: 110px;" name="table.users.userActive" searchCondition="userActive" >
							<option value="" >Both</option>
							<option value="1" >Active</option>
							<option value="0" >Inactive</option>
						</select>
					</alepo-core:td>
					
				</tr>
				<tr>
					<alepo-core:td dependson="FIRSTNAME">
						<label><liferay-ui:message key="FIRST_NAME" /></label><br/>
						<select id="firstName" >
							<option value="eq">Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like">Contains</option>
						</select>
						<input class="search firstName" type="text" size="16" name="table.userDetails.firstName" searchCondition="firstName">
					</alepo-core:td>
					<alepo-core:td dependson="LASTNAME">
						<label><liferay-ui:message key="LAST_NAME" /></label><br/>
						<select id="lastName" >
							<option value="eq">Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like">Contains</option>
						</select>
						<input class="search lastName" type="text" size="16" name="table.userDetails.lastName" searchCondition="lastName">
					</alepo-core:td>
					
					<alepo-core:td dependson="ACCOUNTSTATUS">
						<label><liferay-ui:message key="ACCOUNT_STATUS"/></label><br/>
						<select id="accountStatus" >
							<option value="eq" >Is</option>
							<option value="like" >Contains</option>
						</select>
						<select class="search"  style="width: 110px;" name="table.users.accountStatus" searchCondition="accountStatus" >
							<option value="" >All</option>
							<option value="6" >Blocked</option>
							<option value="8" >Freeze</option>
							<option value="9" >Dunning</option>
							<option value="5" >Finalized</option>
						</select>
					</alepo-core:td>
				</tr>
				<tr>
					
					<alepo-core:td dependson="EMAILADDRESS">
						<label><liferay-ui:message key="EMAIL_ADDRESS" /></label><br/>
						<select id="email" >
							<option value="eq" >Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like" >Contains</option>
						</select>
						<input class="search email" type="text" size="16" name="table.userDetails.email" searchCondition="email">
					</alepo-core:td>
					<alepo-core:td dependson="NATIONALIDPASSPORT">
						<label><liferay-ui:message key="NATIONALID_PASSPORT" /></label><br/>
						<select id="userIdentificationNo" >
							<option value="eq">Is</option>
							<option value="sw">StartsWith</option>
							<option value="ew">EndsWith</option>
							<option value="like">Contains</option>
						</select>
						<input type="text" name="table.userDetails.userIdentificationNo"  size="16" class="search"  searchCondition="userIdentificationNo" />
					</alepo-core:td>

				<alepo-core:td dependson="USEMANUALEXPIRATIONACCOUNT">
						<label><liferay-ui:message key="USE_MANUAL_EXPIRATION_ACCOUNT" /></label><br/>							
						<select id="useManualExpiration" >
							<option value="eq" >Is</option>
						</select>
						<select class="search"  style="width: 110px;" name="table.billingpolicies.ISPREPAID" searchCondition="useManualExpiration" >
							<option value="" >Both</option>
							<option value="1" >Prepaid</option>
							<option value="0" >Postpaid</option>
						</select>
					</alepo-core:td>					
				</tr>
				<tr>
					<alepo-core:td dependson="CUSTOMERTYPE">
						<label><liferay-ui:message key="CUSTOMER_TYPE"  /></label><br/>
						<select id="userCategory" >
							<option value="eq" >Is</option>
						</select>
						<select class="search" name="table.userDetails.userCategory" style="width: 110px;" searchCondition="userCategory">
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
					</alepo-core:td>
										
					<alepo-core:td  dependson="SEARCHISMBR">
						<label><liferay-ui:message key="SEARCH_IS_MBR" /></label><br/>
						<select id="isMbr" >
							<option value="eq" >Is</option>
						</select>
						<select id="isMBR" class="search" style="width: 110px;"  name="table.userhierarchy.isroot" searchCondition="isroot" >
							<option value="">Both</option>
							<option value="1" >Root</option>
							<option value="0" >Child</option>
						</select>
					</alepo-core:td>
					
				<% if(enableAffiliateSearch) { %>
					<alepo-core:td dependson="AFFILIATE">
							<label><liferay-ui:message key="AFFILIATE" /></label><br/>
							<select id="checkAffiliateIndex">
								<option value="eq">Is</option>
							</select>
							<input id="checkAffiliateIndexValue" class="search" type="hidden"  name="table.userDetails.affiliateIndex" style="width: 110px;" searchCondition="checkAffiliateIndex"/>
							<input id="checkAffiliateIndexName" class="search" type="text"   style="width: 110px;" />
							<input id="affiliate-assign-search" class="search-button" type="button" value="&nbsp;"
							onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');">						
						</alepo-core:td>
					<% } %>				
				</tr>
										
			</table>
		</alepo-core:td>
		<alepo-core:td valign="top">
			<table  class="taglib-search-iterator" WIDTH="100%" >
				<tr align="left">
					<alepo-core:td dependson="PRODUCT">
					<label><liferay-ui:message key="PRODUCT" /></label><br/>
					<input type="hidden" id="productIndex" value="in" / >
					<select class="search" name="table.users.planIndex" style="min-width: 170px; max-width: 170px" searchCondition="productIndex" size='6' multiple="multiple">
						<option value="" selected="selected">All</option>
							<% 
								List<Plan> listAutoregAccounts = PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
								Map<String,String> autoregAccountsMap=new TreeMap<String,String>(String.CASE_INSENSITIVE_ORDER);
								for(Plan autoRegAccounts :listAutoregAccounts){
									autoregAccountsMap.put(autoRegAccounts.getPlanName(),autoRegAccounts.getPlanIndex().toString());
									}
									for(String str:autoregAccountsMap.keySet()){
										String key = str;
										String value = (String)autoregAccountsMap.get(key);
							%>
						<option value="<%=value%>"><%=str%></option>
							<%} %>
					</select>

					</alepo-core:td>
				</tr>
				<tr>
					<alepo-core:td dependson="ACCOUNTTYPE">
						<label><liferay-ui:message key="ACCOUNT_TYPE" /></label><br/>
						<input type="hidden" id="checkAccountIndex" style="min-width: 120px" value="in" / >
						<select class="search" name="table.users.BILLINGPOLICYINDEX" style="min-width: 170px; max-width: 170px" size='6' searchCondition="checkAccountIndex" multiple="multiple">
							<option value="" selected="selected">All</option>
							<%

								List<BillingPolicy> listAccountTypes = BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
								for(BillingPolicy accountTypes :listAccountTypes){
							%>
							<option value="<%=accountTypes.getBillingPolicyIndex()%>"><%=accountTypes.getBillingPolicyName()%></option>
							<%

								}
							%>
						</select>
					</alepo-core:td>
				</tr>
			</table>
		</alepo-core:td>
	</tr>
	<tr>
		<alepo-core:td valign="top" dependson="OTHERDETAILS">
			<liferay-ui:tabs names="<%=tabsNameString %>" refresh="false">
				<liferay-ui:section>
					<table class="taglib-search-iterator">
						<tr>
							<alepo-core:td dependson="COUNTRY">
								<label><liferay-ui:message key="COUNTRY" /></label><br/>
								<select id="country" >
									<option value="eq">Is</option>
								</select>
								<select name="<portlet:namespace/>country" id="<portlet:namespace/>country">
							       <option value="">-- Select --</option>       
							    </select>
								<input type="hidden" name="table.userDetails.country" id="countryValue"  size="16" class="search"  searchCondition="country" /> 
						
							</alepo-core:td>
							<alepo-core:td dependson="STATE">
								<label><liferay-ui:message key="STATE" /></label><br/>
								<select id="state" >
									<option value="eq">Is</option>
								</select>
								<select id="<portlet:namespace/>state"  name="<portlet:namespace/>state"></select>
								<input type="hidden" name="table.userDetails.state" id="stateValue"  size="16" class="search countryName"  searchCondition="state" />
							</alepo-core:td>
							<alepo-core:td dependson="CITY">
								<label><liferay-ui:message key="CITY" /></label><br/>
								<select id="city" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search" type="text" name="table.userDetails.city" size="16" searchCondition="city"/>
							</alepo-core:td>
							<alepo-core:td dependson="ADVANCESEARCHZIP">
								<label><liferay-ui:message key="ADVANCESEARCH_ZIP" /></label><br/>
								<select id="zip" >
									<option value="eq">Is</option>
									<option value="sw">StartsWith</option>
									<option value="ew">EndsWith</option>
									<option value="like">Contains</option>
								</select>
								<input class="search"  type="text" name="table.userDetails.zip" size="16" searchCondition="zip"/>
							</alepo-core:td>
						</tr>						
					</table>
				</liferay-ui:section>
				
				
				<liferay-ui:section>
					<table class="taglib-search-iterator">
						<tr>
							<alepo-core:td dependson="ADVANCESEARCHCREATEDDATE">
								<label><u><liferay-ui:message key="ADVANCESEARCH_CREATED_DATE"/></u></label>
								<br/><br/>
								<select id="fromDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.userDetails.createDate" searchCondition="fromDateCheck" size="16">
								<select id="toDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.userDetails.createDate" searchCondition="toDateCheck" size="16">
							</alepo-core:td>
							<alepo-core:td dependson="ADVANCESEARCHLASTMODIFIED">
								<label><u><liferay-ui:message key="ADVANCESEARCH_LAST_MODIFIED" /></u></label>
								<br/><br/>
								<select id="fromLastModifyCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.users.lastModify" searchCondition="fromLastModifyCheck" size="16">
								<select id="toLastModifyCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.users.lastModify" searchCondition="toLastModifyCheck" size="16">

							</alepo-core:td>
							<alepo-core:td dependson="ADVANCESEARCHSTARTDATE">
								<label><u><liferay-ui:message key="ADVANCESEARCH_START_DATE" /></u></label>
								<br/><br/>
								<select id="fromStartDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.users.startDate" searchCondition="fromStartDateCheck" size="16">
								<select id="toStartDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.users.startDate" searchCondition="toStartDateCheck" size="16">
							</alepo-core:td>
							<alepo-core:td dependson="ADVANCESEARCHGRACEEXPIRATIONDATE">
								<label><u><liferay-ui:message key="ADVANCESEARCH_GRACE_EXPIRATION_DATE" /></u></label>
								<br/><br/>
								<select id="fromGraceExpirationDateCheck" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</select>
								<label><liferay-ui:message key="From" /></label><br/>
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.users.gracePeriodExpiration" searchCondition="fromGraceExpirationDateCheck" size="16">
								<select id="toGraceExpirationDateCheck" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</select>
								<br/>
								<br/>
								<label><liferay-ui:message key="To" /> </label><br/>
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.users.gracePeriodExpiration" searchCondition="toGraceExpirationDateCheck" size="16">
							</alepo-core:td>
						</tr>
					</table>
				</liferay-ui:section>			
			</liferay-ui:tabs>
		</alepo-core:td>
	</tr>
</table>