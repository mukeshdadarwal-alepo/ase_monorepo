<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Country"%>
<%@page import="com.liferay.portal.kernel.model.Region"%>
<%@page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.service.RegionServiceUtil"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>

<!-- Include Tenant Country Configuration -->
<%@ include file="../tenant-country-config.jsp" %>

<!-- Include Phone Formatter CSS and JavaScript -->
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/phone-formatter.css">
<script src="<%=request.getContextPath()%>/js/phone-formats-config.js"></script>
<script src="<%=request.getContextPath()%>/js/phone-formatter-generic.js"></script>

<%
	// Set the company context for the entire page
	long currentCompanyId = themeDisplay.getCompanyId();
	CompanyThreadLocal.setCompanyId(currentCompanyId);

	Map<String, String> salutationOptions = new LinkedHashMap<String, String>();

	Map<String, String> userCategory = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
	Map<String, String> paramPreferredLanguage = ConfUtil.getInstance().getConfiguration("admin", "", "PreferredLanguage");
	Map<String, String> userSubCategory = ConfUtil.getInstance().getConfiguration("admin","","UserSubCategory");
	Map<String, String> userGenderMap = ConfUtil.getInstance().getConfiguration("admin","","UserGender");
	Map<String, String> taxExemptionCodesMap = ConfUtil.getInstance().getConfiguration("admin","","TaxExemptionCodesForSubscriber");
	String availableGlobalTags = ConfUtil.getInstance().getMapValuesAsCommaSeparatedString("admin", "", "SubscriberTags");

	String salutationName = ConfUtil.getInstance().getKeyValue("salutation", "salutationKeys", "Message.properties");
	if(salutationName != null)
	{
		String[] salutations =  salutationName.split(",");
		for(String salutationKey: salutations )
		{
			salutationOptions.put(salutationKey, salutationKey);
		}
	}

	request.setAttribute("userCategory", userCategory);
	request.setAttribute("preferredLanguage", paramPreferredLanguage);
	request.setAttribute("userGenderMap", userGenderMap);
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	String loggedInAffiliateId = "";
	if(loggedInAffiliateIndex >0){

		loggedInAffiliateId = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex).getAffiliateName();
		session.setAttribute(RoleBasedAccessConstants.AFFILIATEINDEX,loggedInAffiliateIndex);
	}

	// Fetch countries for the current company
	List<Country> countries = CountryLocalServiceUtil.getCompanyCountries(currentCompanyId, true);
%>

<script type="text/javascript">
	$("#ui-datepicker-div").bind("click", function() {
		$("#dateOfBirth").valid();
	});

	jQuery(document).ready(function() {
        $('.sw-btn-next, .sw-btn-prev').on('click', function(e) {
            if ($(e.target).hasClass('btn-icon')) {
                e.stopPropagation();
                $(this).trigger('click');
            }
        });
		var val="private";
		var attrVal = 1;
		$("[name=<portlet:namespace/>userSubCategory] option").each(function(){
			$(this).remove();
		});
		$("[name=<portlet:namespace/>userSubCategory]").append('<option value=""><liferay-ui:message key="--None--"/></option>');
		if(val!=""){
			<%
			if(userSubCategory !=null ){
				Iterator<String> iter = userCategory.keySet().iterator();
				while(iter.hasNext()){
					String key = iter.next();
					if(userSubCategory.containsKey(key)){
						String values[] = userSubCategory.get(key).split(",");
						for(String value : values){
							%>

							if(attrVal == '<%=key%>'){
								$("[name=<portlet:namespace/>userSubCategory]").append('<option value="<%=value%>"><%=value%></option>');
							}
							<%
						}
					}
				}
			}
			%>
		}
 	});

	function populateSubType(field){
		var val = $(field).val();
		var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
		$("[name=<portlet:namespace/>userSubCategory] option").each(function(){
			$(this).remove();
		});
		$("[name=<portlet:namespace/>userSubCategory]").append('<option value=""><liferay-ui:message key="--None-- "/></option>');
		if(val!=""){
			<%
			if(userSubCategory !=null ){
				Iterator<String> iter = userCategory.keySet().iterator();
				while(iter.hasNext()){
					String key = iter.next();
					if(userSubCategory.containsKey(key)){
						String values[] = userSubCategory.get(key).split(",");
						for(String value : values){
							%>

							if(attrVal == '<%=key%>'){
								$("[name=<portlet:namespace/>userSubCategory]").append('<option value="<%=value%>"><%=value%></option>');
							}
							<%
						}
					}
				}
			}
			%>
		}
	}
</script>

<script type="text/javascript">
// Handle country change to load regions
$(document).ready(function() {
	// Remove the old Liferay.DynamicSelect initialization for country/state
	// We'll handle it manually now

	// Handle country change
	$('#country').on('change', function() {
		var countryId = $(this).val();
		var stateSelect = $('#state');

		// Clear state dropdown
		stateSelect.empty().append('<option value="">-- Select --</option>');

		if (countryId && countryId !== "") {
			// Use Liferay's region service to get regions
			Liferay.Service(
				'/region/get-regions',
				{
					countryId: parseInt(countryId)
				},
				function(regions) {
					if (regions && regions.length > 0) {
						$.each(regions, function(index, region) {
							if (region.active) {
								stateSelect.append(
									'<option value="' + region.regionId + '">' +
									region.name + '</option>'
								);
							}
						});
					}
				}
			);
		}
	});
});
</script>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<alepo-core:div class="content-tab" style="border:0px; display: flex; flex-wrap: wrap;">
	  <div class="taglib-search-iterator row px-4 pb-2" >
	  <alepo-core:div class="col-md-6 pb-2">
	        <fieldset><legend><h4><alepo-core:message key="CUSTOMER_PERSONAL_DETAILS"/></h4></legend>
                <div class="taglib-search-iterator row px-4">
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row">
                            <label>
                               <alepo-core:message key="SALUTATION" dependson="salutation"/>
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:select name="salutation">
                                        <option value=""><liferay-ui:message key="NONE"/></option>
                                <% 	for (String option : salutationOptions.keySet()) {	%>
                                        <option value="<%=option%>"><%=salutationOptions.get(option)%></option>
                                <%	} %>
                            </alepo-core:select>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row">
                            <label>
                                <alepo-core:message key="FIRST_NAME" dependson="firstName"/></label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input  placeholder="First Name" name="firstName"  maxchars="384" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row"><label><alepo-core:message key="MIDDLE_NAME"/></label></alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input  placeholder="Middle Name" name="middleName"  maxchars="120" class=""  />
                         </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="lastName">
                        <div class="row"><label><alepo-core:message key="LAST_NAME" dependson="lastName"/> </label></div>
                        <alepo-core:div class="row">
                            <alepo-core:input type="text"  placeholder="Last Name" name="lastName" maxchars="120" class="" />
                         </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="userCategory">
                        <div class="row"> <label> <alepo-core:message key="CUSTOMER_TYPE" dependson="userCategory"/> </label> </div>
                        <alepo-core:div class="row">
                            <alepo-core:select name="userCategory" class="alepo-customtag-element" id="userCategory" onchange="populateSubType(this)" >
                                <%
                                    if(userCategory!=null){
                                        Iterator<String> iter = userCategory.keySet().iterator();
                                        while(iter.hasNext()){
                                            String key = iter.next();
                                %>
                                <option systemKey="<%=key %>" value="<%=key%>"><%= userCategory.get(key)%></option>
                                    <%	}
                                    }
                                %>
                            </alepo-core:select>
                         </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="userSubCategory">
                        <div class="row"><label><alepo-core:message key="SUB_TYPE"/></label></div>
                        <alepo-core:div class="row">
                              <alepo-core:select class="alepo-customtag-element" name="userSubCategory" id="userSubCategory">
                                  <option value=""><liferay-ui:message key="--None--"/></option>
                              </alepo-core:select>
                         </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="mobile">
                        <alepo-core:div class="row" >
                            <label>
                                <alepo-core:message key="CUSTOMER_DETAILS_MOBILE" dependson="mobile"/> (Mobile Phone)</label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input  type="text" name="mobile"  id="mobile" maxchars="14" class="mobileUS phone-format" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="email">
                        <alepo-core:div class="row">
                            <label>
								<alepo-core:message key="EMAIL" dependson="email"/></label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input type="text" name="email"
                                class="email"/>
                        </alepo-core:div>
                    </alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="taxExemptionCode">
    					<alepo-core:div class="row">
        					<label><alepo-core:message key="TAX_EXEMPTION_CODE"/></label>
    					</alepo-core:div>
    					<alepo-core:div class="row">
        					<alepo-core:select name="taxExemptionCode" id="taxExemptionCode">
            					<option value="00"><alepo-core:message key="NO_EXEMPTION"/></option>
            					<% if(taxExemptionCodesMap != null) {
                					for(Map.Entry<String, String> entry : taxExemptionCodesMap.entrySet()) {
                   						 String key = entry.getKey();
                    					 if(!key.equals("00")) { %>
                        					<option value="<%=key%>"><%= entry.getValue() %></option>
                    					<%}
                					}
            					}%>
        					</alepo-core:select>
    					</alepo-core:div>
					</alepo-core:div>
                </div>
            </fieldset>
      		<fieldset><legend><h4><alepo-core:message key="PERSONAL_INFORMATION"/></h4></legend>
      						<div class="taglib-search-iterator row pb-2 px-4">
      							<alepo-core:div class="col-md-6 pb-2">
          							<alepo-core:div class="row">
              							<label>
                  							<alepo-core:message key="GENDER"/>
              							</label>
          							</alepo-core:div>
          							<alepo-core:div class="row">
              							<alepo-core:select name="Gender" id="Gender" class="form-control">
                  							<option value="0"><alepo-core:message key="--None--"/></option>
                  							<% if(userGenderMap != null) {
                      							Iterator<String> iterator = userGenderMap.keySet().iterator();
                      							while(iterator.hasNext()) {
                          						String key = iterator.next();
                  							%>
                  								<option value="<%=key%>"><%= userGenderMap.get(key)%></option>
                  							<%    }
                  							}
                  							%>
              							</alepo-core:select>
          							</alepo-core:div>
      							</alepo-core:div>
      							<alepo-core:div class="col-md-6 pb-2">
      								<alepo-core:div class="row">
      									<label>
      										<alepo-core:message key="DATE_OF_BIRTH" /></label>
      								</alepo-core:div>
      								<alepo-core:div class="row">
      									<input type="hidden" name="dateOfBirth"  id="dateOfBirth1_Field" readonly="readonly" />
      									<alepo-core:input name="dateOfBirth1"  id="dateOfBirth" readonly="readonly" class="datePicker notFutureDOB"/>
      								</alepo-core:div>
      							</alepo-core:div>
      							<alepo-core:div class="col-md-6 pb-2">
      								<alepo-core:div class="row"><label><alepo-core:message key="NATIONALID_PASSPORT"/></label></alepo-core:div>
      								<alepo-core:div class="row"><alepo-core:input  name="userIdentificationNo"  class=""/></alepo-core:div>
      							</alepo-core:div>
      							<alepo-core:div class="col-md-6 pb-2">
      								<div class="row"><label><alepo-core:message key="COMPANY_NAME"/> </label></div>
      								<div class="row"><alepo-core:input  name="company"  class=""  /></div>
      							</alepo-core:div>
      						</div>
      					</fieldset>
      		</alepo-core:div>
	<alepo-core:div class="col-md-6 pb-2">
		<fieldset><legend><h4><alepo-core:message key="CONTACT_INFORMATION" /></h4></legend>
				<div class="taglib-search-iterator row px-4">
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="HOME_PSTN" /> (Home Phone)</label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input  type="text" name="phoneHome"  maxchars="14" id="phonehome" class="mobileUS phone-format" />
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="OFFICE_PSTN" /> (Office Phone)</label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input  type="text" name="phoneWork"  maxchars="14" id="phoneWork" class="mobileUS phone-format" />
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="address1">
						<alepo-core:div class="row">
							<label>	<alepo-core:message key="ADDRESS1" dependson="address1"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="address1"  maxchars="255" class="" />
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="address2">
						<div class="row"><label> <alepo-core:message key="ADDRESS2" dependson="address2"/></label></div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="address2"  maxchars="255" class="" />
					</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="city">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="City" dependson="city"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="city" id="cityLocation" maxchars="180" onchange="loadProducts();" />
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="zip">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="Zip" dependson="zip"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="zip"  maxchars="30" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" />
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="country">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="COUNTRY" dependson="country"/>
								</label>
						</alepo-core:div>
						<alepo-core:div class="row" >
							<alepo-core:select name="country" id="country" >
								<option value="">-- Select --</option>
								<% for (Country country : countries) { %>
									<option value="<%= country.getCountryId() %>">
										<%= country.getName(locale) %>
									</option>
								<% } %>
							</alepo-core:select>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2" dependson="state">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="STATE" dependson="state"/></label>
						</alepo-core:div>
						<alepo-core:div class="row" dependson="state">
							<alepo-core:select id="state" name="state" dependson="state" >
								<option value="">-- Select --</option>
							</alepo-core:select>
						</alepo-core:div>
					</alepo-core:div>
				</div>
		</fieldset>
		<fieldset><legend><h4><alepo-core:message key="OTHER_INFORMATION" /></h4></legend>
                        <div class="taglib-search-iterator row px-4" style="display: flex; padding-left: 58px;">
                            <alepo-core:div class="col-md-6 mb-1 pb-2">
                                <alepo-core:div class="row"><label for="language"><liferay-ui:message key="LANGUAGE" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:select name="language" >
                                        <c:forEach var="entry" items="${preferredLanguage}">
                                                <option value="${entry.key}">${entry.value}</option>
                                        </c:forEach>
                                   </alepo-core:select>
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label> <alepo-core:message key="REFERRED_BY_USER" /></label></alepo-core:div>
                                <alepo-core:div class="row"><input type="hidden" name="referredByUserIndex" id="userIndex"/>
                                    <portlet:renderURL var="referredByUrl" windowState="pop_up">
                                            <portlet:param name="mvcPath" value="/addcustomerwizard/referredByUser_popup.jsp" />
                                            <portlet:param name="CMD" value="referreduser_popup" />
                                    </portlet:renderURL>
                                    <alepo-core:buttonsearch id="referredByUserId" readOnly="readonly" buttonId="affiliate-TRANSFERTO-search" buttonName="searchReferingUser" buttonClass="" name="referredByUserId" popuptitle="REFERRED_BY_USER" modalurl="<%=referredByUrl.toString()%>" popupwidth="900" popupheight="600" popupId="" />
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2"	dependson="tags">
                                <alepo-core:div class="row"><label><alepo-core:message key="SUBSCRIBER_TAGS" dependson="tags"/></label></alepo-core:div>
                                <alepo-core:div class="row" dependson="tags">
                                    <div class="scrollContainer">
                                        <div class="tagContainer">
                                            <div id="myTags" class=" mt-1 mb-1 simple-tags autocomplete" ></div>
                                        </div>
                                    </div>
                                    <input type="hidden" id="tags" name="tags" value=""/>
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2 d-none" dependson="updateAffiliate">
                                <alepo-core:div class="row"><label> <alepo-core:message key="AFFILIATE_ID" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                <div class="search-input-container">
                                <alepo-core:input type="text" readonly="readonly" id="affiliateName"  value="<%=loggedInAffiliateId%>" name="affiliateName" class="" />
                                <% if (loggedInAffiliateIndex <=	 0){%>
                                    <portlet:renderURL var="affiliateByUrl" windowState="pop_up">
                                            <portlet:param name="mvcPath" value="/addcustomerwizard/affiliate_popup.jsp" />
                                            <portlet:param name="CMD" value="affiliate_popup" />
                                    </portlet:renderURL>
                                    <button type="button" name="searchActiveAffiliates" onclick="var acWindow = modalPopup('<liferay-ui:message key="AFFILIATE_ACTIVE_USERS"/>','<%=affiliateByUrl%>',800, 700); acWindow.focus();" class="search-icon-button "><i class="fa-solid fa-magnifying-glass  gray-icon"></i></button>
                                <%}%>
                                </div>
                                </alepo-core:div>
                            </alepo-core:div>
                        </div>
        </fieldset>
</alepo-core:div>
		</alepo-core:div>
<script>
var availableGlobalTagsArray = [];
<%
 for(String availableSubscriberTag: availableGlobalTags.split(",")){
	 if(!availableSubscriberTag.equalsIgnoreCase("")){
		 %>
		 availableGlobalTagsArray.push('<%=availableSubscriberTag.trim()%>');
		 <%
	 }
 }
%>
const tags = new Tags('#myTags', [],availableGlobalTagsArray,'tags');
</script>