<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Country"%>
<%@page import="com.liferay.portal.kernel.model.Region"%>
<%@page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.service.RegionServiceUtil"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>

<%
	// Set the company context for the entire page
	long currentCompanyId = themeDisplay.getCompanyId();
	CompanyThreadLocal.setCompanyId(currentCompanyId);

	// Fetch countries for the current company
	List<Country> countries = CountryLocalServiceUtil.getCompanyCountries(currentCompanyId, true);
%>

<alepo-core:div class="taglib-search-iterator">
    <alepo-core:div class="row px-4" id="alepo-liferay-tabs">
        <alepo-core:div class="col-md-12 pb-2">
            <liferay-ui:tabs names="PERSONAL_DETAILS,ACCOUNT_DETAILS" refresh="<%=false%>">
                <liferay-ui:section> 

					<alepo-core:div class="row px-1">
						<alepo-core:div class="col-md-4 pb-2">
						    <label>
						 	   <liferay-ui:message key="ADVANCESEARCH_COUNTRY"/>
						    </label>
						    <br/>
						    <div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								    <select id="countryCheck" class="customer-search-input-group d-none">
									    <option value="eq">Is</option>
								    </select>
							    </div>
							    <select name="<portlet:namespace/>country" class="form-control inp-bdr-rad" id="<portlet:namespace/>country">
									<option value="">-- Select --</option>
									<% for (Country country : countries) { %>
										<option value="<%= country.getCountryId() %>">
											<%= country.getName(locale) %>
										</option>
									<% } %>
								</select>
								<input type="hidden" name="table.UserDetailsHistory.Country" id="countryValue" class="search" searchCondition="countryCheck" />
							</div>
						</alepo-core:div>

						<alepo-core:div class="col-md-4 pb-2">
						    <label>
						 	   <liferay-ui:message key="ADVANCESEARCH_STATE"/>
						    </label>
						    <br/>
						    <div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
									<select id="stateCheck" class="customer-search-input-group d-none">
										<option value="eq">Is</option>
									</select>
							    </div>
							    <select id="<portlet:namespace/>state" class="form-control inp-bdr-rad" name="<portlet:namespace/>state">
									<option value="">-- Select --</option>
								</select>
								<input type="hidden" name="table.UserDetailsHistory.State" id="stateValue" class="search" searchCondition="stateCheck" />
						    </div>
						</alepo-core:div>

                        <alepo-core:div class="col-md-4 pb-2">
                            <label>
								<liferay-ui:message key="ADVANCESEARCH_CITY"/>
							</label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
                     		    	<select id="cityCheck" class="form-control append-right mr-2">
										<option value="eq">Is</option>
								   		<option value="sw">StartsWith</option>
									   	<option value="ew">EndsWith</option>
									   	<option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.City" searchCondition="cityCheck"/>
						    </div>
						</alepo-core:div>

						<alepo-core:div class="col-md-4 pb-2">
						    <label>
							    <liferay-ui:message key="ADVANCESEARCH_ZIP"/>
							</label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
							    <div class="input-group-prepend">
								    <select id="zipCheck" class="append-right mr-2">
									    <option value="eq">Is</option>
									    <option value="sw">StartsWith</option>
									    <option value="ew">EndsWith</option>
									    <option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.Zip" searchCondition="zipCheck"/>
							</div>
						</alepo-core:div>

					    <alepo-core:div class="col-md-4 pb-2">
							<label>
					      		<liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO3"/>
						    </label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								    <select id="customInfo3Check" class="append-right mr-2">
									    <option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>									    
									</select>
								</div>
								<input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.CustomInfo3" searchCondition="customInfo3Check"/>
							</div>
						</alepo-core:div>
						<alepo-core:div class="col-md-4 pb-2">
 							<label>
								<liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO4"/>
							</label>							   
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
									<select id="customInfo4Check" class="append-right mr-2">
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</select>
								</div>
							   	<input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.CustomInfo4" searchCondition="customInfo4Check"/>
						   	</div>
						</alepo-core:div>
				</alepo-core:div>
				</liferay-ui:section>
		   		<liferay-ui:section>

					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
						
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_CREATED_DATE"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromCreateDateCheck" class="form-control mr-2 append-right">
												<option value="lt">Less Than</option>
												<option value="le">Less Than Equals</option>
												<option value="ge" selected="selected">Greater Than Equals</option>
												<option value="gt">Greater Than</option>
											</select>
										</div>
									   	<input id="fromCreateDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetailsHistory.CreateDate" searchcondition="fromCreateDateCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toCreateDateCheck" class="form-control mr-2 append-right">
												<option value="lt">Less Than</option>
												<option value="le" selected="selected">Less Than Equals</option>
												<option value="ge">Greater Than Equals</option>
												<option value="gt">Greater Than</option>
											</select>
										</div>
									   	<input id="toCreateDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetailsHistory.CreateDate" searchcondition="toCreateDateCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>
					
					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
						
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_LAST_MODIFIED"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromLastModifyCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le">Less Than Equals</option>
		                    					<option value="ge" selected="selected">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="fromLastModifyValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetailsHistory.LastModify" searchcondition="fromLastModifyCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toLastModifyCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le" selected="selected">Less Than Equals</option>
		                    					<option value="ge">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="toLastModifyValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetailsHistory.LastModify" searchcondition="toLastModifyCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>
					
					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_START_DATE"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromStartDateCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le">Less Than Equals</option>
		                    					<option value="ge" selected="selected">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="fromStartDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UsersHistory.StartDate" searchcondition="fromStartDateCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toStartDateCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le" selected="selected">Less Than Equals</option>
		                    					<option value="ge">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="toStartDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UsersHistory.StartDate" searchcondition="toStartDateCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>

					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_EXPIRATION_DATE"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromExpiryDateCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le">Less Than Equals</option>
		                    					<option value="ge" selected="selected">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="fromExpiryDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UsersHistory.ExpiryDate" searchcondition="fromExpiryDateCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toExpiryDateCheck" class="form-control append-right mr-2">
	                    					<option value="lt">Less Than</option>
	                    					<option value="le" selected="selected">Less Than Equals</option>
	                    					<option value="ge">Greater Than Equals</option>
	                    					<option value="gt">Greater Than</option>
	                					</select>
										</div>
									   	<input id="toExpiryDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UsersHistory.ExpiryDate" searchcondition="toExpiryDateCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>
					
				</liferay-ui:section>
			</liferay-ui:tabs>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>

<script type="text/javascript">
	// Handle country change to load regions
	$(document).ready(function() {
		// Handle country change
		$('#<portlet:namespace/>country').on('change', function() {
			var countryId = $(this).val();
			var stateSelect = $('#<portlet:namespace/>state');

			// Update hidden field with country value
			$('#countryValue').val(countryId);

			// Clear state dropdown
			stateSelect.empty().append('<option value="">-- Select --</option>');
			$('#stateValue').val('');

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

		// Handle state change to update hidden field
		$('#<portlet:namespace/>state').on('change', function() {
			$('#stateValue').val($(this).val());
		});
	});
</script>  