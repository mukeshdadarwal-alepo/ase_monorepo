<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>
<%@page import="com.liferay.portal.kernel.model.Company" %>
<%@page import="com.liferay.portal.kernel.model.Country" %>
<%@page import="com.liferay.portal.kernel.model.Region" %>
<%@page import="com.liferay.portal.kernel.model.Address" %>
<%@page import="com.liferay.portal.kernel.service.CompanyLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.service.RegionServiceUtil" %>
<%@page import="com.liferay.portal.kernel.service.AddressLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal" %>
<%@page import="java.util.List" %>
<%@page import="com.liferay.portal.kernel.log.Log" %>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil" %>

<%
	// Initialize logger first to avoid "cannot find symbol" error
	final Log logger = LogFactoryUtil.getLog("contact_address.jsp");

	// Set the company context for the entire page
	long currentCompanyId = themeDisplay.getCompanyId();
	CompanyThreadLocal.setCompanyId(currentCompanyId);

	// Get current company information
	Company currentCompany = null;
	String companyName = "";
	String companyState = "";

	try {
		currentCompany = CompanyLocalServiceUtil.getCompany(currentCompanyId);
		companyName = currentCompany.getName();

		// Get the company's state if available
		// Company class doesn't have getRegionId() method, so we need to handle this differently
		try {
			// Try to get region information from the company's address
			List<Address> companyAddresses = AddressLocalServiceUtil.getAddresses(
				currentCompany.getCompanyId(),
				Company.class.getName(),
				currentCompany.getCompanyId());

			// Look for a primary address with a region
			for (Address address : companyAddresses) {
				if (address.isPrimary() && address.getRegionId() > 0) {
					Region region = RegionServiceUtil.getRegion(address.getRegionId());
					if (region != null) {
						companyState = region.getName();
						break;
					}
				}
			}
		} catch (Exception e) {
			logger.error("Error retrieving company region: " + e.getMessage(), e);
		}
	} catch (Exception e) {
		logger.error("Error retrieving company information: " + e.getMessage(), e);
	}

	// Fetch countries for the current company
	List<Country> countries = CountryLocalServiceUtil.getCompanyCountries(currentCompanyId, true);

	PortletURL addressDetailsActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	addressDetailsActionURL.setParameter("CMD", "updateAddressDetails");
	addressDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openUpdatePup.setParameter("mvcPath", "/360customerview/contactinfo/updateUsers.jsp");
	openUpdatePup.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePup.setParameter("formId", "addressdetails-fm");
	openUpdatePup.setParameter("operationComment", "operationComment2");
	SubscriberState currentState = subscriberOj.getState();
	openUpdatePup.setParameter("functionId", "addressdetails");
	
	openUpdatePup.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
      jQuery(
            function () {
            	// Define global function for error handling that makeAjaxSubmit expects
            	window.onErrorExecute = function(data) {
            		console.log('onErrorExecute called with data:', data);

            		// First, show the error message
            		showErrorAlert($('#addressdetails-fm'), data.statusText);

            		// Re-enable the update button in updateUsers popup if it's open
            		if (window.updateUsersPopup && window.updateUsersPopup.enableUpdateButton) {
            			window.updateUsersPopup.enableUpdateButton();
            		}

            		// Check if this is a plan location validation error by checking the status text
            		if (data && (data.statusCode === 'PLAN_NOT_AVAILABLE_FOR_NEW_LOCATION' ||
            		    (data.statusText && data.statusText.indexOf('is not available in') > -1))) {

            			console.log('Plan location validation failed, preparing to show plan selection popup');

            			// Extract plan name and city from the error message if not in response data
            			var planName = '';
            			var newCity = '';
            			var availablePlans = [];

            			// Try to get from outputParameters first
            			if (data.outputParameters) {
            				planName = data.outputParameters.invalidPlanName || '';
            				newCity = data.outputParameters.newCity || '';
            				availablePlans = data.outputParameters.availablePlansForNewLocation || [];
            			}

            			// If not found, try to extract from error message
            			if (!planName && data.statusText) {
            				var match = data.statusText.match(/plan "([^"]+)" is not available in ([^.]+)/i);
            				if (match) {
            					planName = match[1];
            					newCity = match[2];
            				}
            			}

            			// If we still don't have the city, get it from the form
            			if (!newCity) {
            				newCity = $('#city').val();
            			}

            			console.log('Extracted - Plan:', planName, 'City:', newCity, 'Available plans count:', availablePlans.length);

            			// Store the response data for the popup
            			sessionStorage.setItem('availablePlansForNewLocation', JSON.stringify(availablePlans));
            			sessionStorage.setItem('addressUpdateData', JSON.stringify($('#addressdetails-fm').serializeArray()));
            			sessionStorage.setItem('currentPlanName', planName);
            			sessionStorage.setItem('newCity', newCity);

            			// Show the plan selection popup after a short delay to ensure error message is visible
            			setTimeout(function() {
            				// Create popup URL using the existing popup pattern
            				var popupUrl = '<%=openUpdatePup.toString()%>';
            				popupUrl = popupUrl.replace('updateUsers.jsp', 'selectPlanForLocationWithServices.jsp');
            				popupUrl = popupUrl + '&subscriberIndex=<%=subscriberOj.getSubscriberIndex()%>';
            				popupUrl = popupUrl + '&currentPlanName=' + encodeURIComponent(planName);
            				popupUrl = popupUrl + '&newCity=' + encodeURIComponent(newCity);

            				console.log('Opening popup with URL:', popupUrl);
            				modalPopup('Select New Plan', popupUrl, 800, 700, 'plan-selection-dialog');
            			}, 500);
            		}
            	};

            	// Override the global onErrorExecute to ensure it's available
            	if (typeof window.onErrorExecute === 'undefined') {
            		console.error('onErrorExecute was not defined properly');
            	}

            	// Function to submit address update after plan switch
            	window.submitAddressUpdateAfterPlanSwitch = function() {
            		// Get the stored address data
            		var addressData = sessionStorage.getItem('addressUpdateData');
            		if (addressData) {
            			// Clear the validation error since plan has been switched
            			$('#addressdetails-fm').find('.alert-danger').remove();

            			// Close the updateUsers popup if it's still open
            			if (window.updateUsersPopup && window.updateUsersPopup.closeUpdateUsersPopup) {
            				window.updateUsersPopup.closeUpdateUsersPopup();
            				window.updateUsersPopup = null;
            			}

            			// Submit the form again
            			$('#addressdetails-fm').submit();

            			// Clear session storage
            			sessionStorage.removeItem('addressUpdateData');
            			sessionStorage.removeItem('currentPlanName');
            			sessionStorage.removeItem('newCity');
            			sessionStorage.removeItem('availablePlansForNewLocation');
            		}
            	};

            	// Success callback for address update
            	window.onAddressUpdateSuccess = function(data) {
            		// Close the updateUsers popup if it's open
            		if (window.updateUsersPopup && window.updateUsersPopup.closeUpdateUsersPopup) {
            			window.updateUsersPopup.closeUpdateUsersPopup();
            			window.updateUsersPopup = null;
            		}
            	};

            	// Setup AJAX form with error handling enabled
            	makeAjaxSubmit('addressdetails-fm', false, true, onAddressUpdateSuccess, null, false, null, true);

                  // Convert JSP countries list to JavaScript array for country dropdowns
                  var companyCountries = [
                      {countryId: "", nameCurrentValue: "-- Select --"}
                      <% for (Country country : countries) { %>
                      ,{countryId: "<%= country.getCountryId() %>", nameCurrentValue: "<%= country.getName(locale) %>"}
                      <% } %>
                  ];

                  // Function to get countries for the current company
                  function getCompanyCountries(callback) {
                      callback(companyCountries);
                  }

                  // Function to get regions for a specific country
                  function getCompanyRegions(callback, countryId) {
                      if (!countryId) {
                          callback([]);
                          return;
                      }

                      // Use Liferay service to get regions for the selected country
                      Liferay.Service(
                          '/region/get-regions',
                          {
                              countryId: parseInt(countryId),
                              active: true
                          },
                          function(regions) {
                              var formattedRegions = [];
                              if (regions && regions.length > 0) {
                                  regions.forEach(function(region) {
                                      if (region.active) {
                                          formattedRegions.push({
                                              regionId: region.regionId,
                                              name: region.name
                                          });
                                      }
                                  });
                              }
                              callback(formattedRegions);
                          }
                      );
                  }

                  // Initialize country/state dropdowns with company-specific data
                  new Liferay.DynamicSelect(
                        [
                              {
                                    select: "<portlet:namespace/>country",
                                    selectId: "countryId",
                                    selectDesc: "nameCurrentValue",
                                    selectVal: "<%=subscriberDetailOj.getCountry() %>",
                                    selectData: getCompanyCountries
                              },
                              {
                                    select: "<portlet:namespace/>state",
                                    selectId: "regionId",
                                    selectDesc: "name",
                                    selectVal: "<%=subscriberDetailOj.getState()%>",
                                    selectData: getCompanyRegions
                              },
							  {
                                    select: "<portlet:namespace/>shippingcountry",
                                    selectId: "countryId",
                                    selectDesc: "nameCurrentValue",
                                    selectVal: "<%=subscriberDetailOj.getShippingcountry() %>",
                                    selectData: getCompanyCountries
							  },
							  {
                                    select: "<portlet:namespace/>shippingstate",
                                    selectId: "regionId",
                                    selectDesc: "name",
                                    selectVal: "<%=subscriberDetailOj.getShippingstate()%>",
                                    selectData: getCompanyRegions
							  }
                        ]
                  );
            }
      );
	  
	function changeShippingAddress()
	{		
		if ($('#sameBillingAddress').is(':checked'))
		{
			$("#sameBillingAddress").val(1);
			$("#shippingaddress1").val($("#address1").val());
			$('#shippingaddress1').prop("readonly", true);
			$("#shippingaddress2").val($("#address2").val());
			$('#shippingaddress2').prop("readonly", true);
			$("#shippingcity").val($("#city").val());
			$('#shippingcity').prop("readonly", true);
			$("#shippingzip").val($("#zip").val());
			$('#shippingzip').prop("readonly", true);
			$("#<portlet:namespace/>shippingcountry").val($("#<portlet:namespace/>country").val());
			setShippingState($("#<portlet:namespace/>country").val());
			setTimeout(function() {
	            $("#<portlet:namespace/>shippingstate").val($("#<portlet:namespace/>state").val());
	        }, 100);
		}
		else
		{
			$("#sameBillingAddress").val(0);
			$("#shippingaddress1").val("");
			$('#shippingaddress1').prop("readonly", false);
			$("#shippingaddress2").val("");
			$('#shippingaddress2').prop("readonly", false);
			$("#shippingcity").val("");
			$('#shippingcity').prop("readonly", false);
			$("#shippingzip").val("");
			$('#shippingzip').prop("readonly", false);
			$("#<portlet:namespace/>shippingcountry").val("");
			$("#<portlet:namespace/>shippingstate").val("");
		}
	}
	
	function setShippingState(countryId) {
	    if (!countryId) {
	        $('#<portlet:namespace/>shippingstate').empty()
	            .append('<option selected value="0"></option>');
	        return;
	    }

	    // Use the same function that Liferay.DynamicSelect uses
	    getCompanyRegions(
	        function(stateTable) {
	            var $stateSelect = $('#<portlet:namespace/>shippingstate');

	            // Clear existing options
	            $stateSelect.empty();

	            // Add the default empty option
	            $stateSelect.append('<option selected value="0"></option>');

	            // Add each state as an option
	            stateTable.forEach(function(state) {
	                $stateSelect.append(
	                    $('<option></option>')
	                    .val(state.regionId)
	                    .text(state.name)
	                );
	            });
	        },
	        countryId);
	}
</script>

	<form id="addressdetails-fm" name="<portlet:namespace/>fm" action="<%= addressDetailsActionURL %>" method="POST" >
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />

		<div class="taglib-search-iterator row px-4 pt-3">
			<!-- Company Information Section -->
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row">
					<alepo-core:div class="col-md-6">
						<fieldset>
							<legend><h4><alepo-core:message key="COMPANY_INFORMATION" /></h4></legend>
							<div class="taglib-search-iterator row px-4">
								<alepo-core:div class="col-md-6 pb-2">
									<alepo-core:div class="row">
										<label><alepo-core:message key="COMPANY_NAME" /></label>
									</alepo-core:div>
									<alepo-core:div class="row pb-2">
										<input type="text" class="form-control" value="<%= companyName %>" readonly="readonly" />
									</alepo-core:div>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<alepo-core:div class="row">
										<label><alepo-core:message key="COMPANY_STATE" /></label>
									</alepo-core:div>
									<alepo-core:div class="row pb-2">
										<input type="text" class="form-control" value="<%= companyState %>" readonly="readonly" />
									</alepo-core:div>
								</alepo-core:div>
							</div>
						</fieldset>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			<!-- End Company Information Section -->

			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div class="row"><label for="address1"><alepo-core:message key="BILLING_ADDRESS" /></label></alepo-core:div>
			    &nbsp;&nbsp;
				<alepo-core:div class="row pt-2"><label for="address1"><alepo-core:message key="ADDRESS1" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" maxchars="255" id="address1" name="address1" value="${subscriberDetailOj.address1}"> </alepo-core:input>
				</alepo-core:div>	
				<alepo-core:div class="row"><label for="address2"><alepo-core:message key="ADDRESS2" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" maxchars="255" id="address2" name="address2" value="${subscriberDetailOj.address2}"> </alepo-core:input>
				</alepo-core:div>
				<alepo-core:div class="row"><label for="city"><alepo-core:message key="CITY" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" maxchars="180" id="city" name="city" value="${subscriberDetailOj.city}"> 
					</alepo-core:input>			
				</alepo-core:div>
				<alepo-core:div class="row"><label for="zip"><alepo-core:message key="ZIP" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" maxchars="30" id="zip" name="zip" value="${subscriberDetailOj.zip}"> 
					</alepo-core:input>	
				</alepo-core:div>
				<alepo-core:div class="row">
					<label for="country"><alepo-core:message key="COUNTRY" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<select name="<portlet:namespace/>country" id="<portlet:namespace/>country">
						<option value="">-- Select --</option>       
					</select>
				</alepo-core:div>
				<alepo-core:div class="row">
					<label for="state"><alepo-core:message key="ADDSTATE" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<select id="<portlet:namespace/>state"  name="<portlet:namespace/>state"></select>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2">	
				<alepo-core:div class="row"><label for="address1" style="font-size:15px"><alepo-core:message key="SHIPPING_ADDRESS" /></label></alepo-core:div>					
				<alepo-core:div class="row"></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<input type="checkbox" name="<portlet:namespace/>sameBillingAddress" value="false" id="sameBillingAddress" onchange="changeShippingAddress();"/>
					<liferay-ui:message key="SAME_BILLING_ADDRESS" />
				</alepo-core:div>
				<alepo-core:div class="row"><label for="shippingaddress1"><alepo-core:message key="ADDRESS1" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" maxchars="255" id="shippingaddress1" name="shippingaddress1" value="${subscriberDetailOj.shippingaddress1}"> </alepo-core:input>
				</alepo-core:div>
				<alepo-core:div class="row"><label for="shippingaddress2"><alepo-core:message key="ADDRESS2" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" maxchars="255" id="shippingaddress2" name="shippingaddress2" value="${subscriberDetailOj.shippingaddress2}"> </alepo-core:input>
				</alepo-core:div>
				<alepo-core:div class="row"><label for="shippingcity"><alepo-core:message key="CITY" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" maxchars="180" id="shippingcity" name="shippingcity" value="${subscriberDetailOj.shippingcity}"> 
					</alepo-core:input>			
				</alepo-core:div>
				<alepo-core:div class="row"><label for="shippingzip"><alepo-core:message key="ZIP" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input type="text" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" maxchars="30" id="shippingzip" name="shippingzip" value="${subscriberDetailOj.shippingzip}"> 
					</alepo-core:input>	
				</alepo-core:div>
				<alepo-core:div class="row">
					<label for="shippingcountry"><alepo-core:message key="COUNTRY" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<select name="<portlet:namespace/>shippingcountry" id="<portlet:namespace/>shippingcountry">
						<option value="">-- Select --</option>       
					</select>
				</alepo-core:div>
				<alepo-core:div class="row">
					<label for="shippingstate"><alepo-core:message key="ADDSTATE" /></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<select id="<portlet:namespace/>shippingstate"  name="<portlet:namespace/>shippingstate"></select>
				</alepo-core:div>
			</alepo-core:div>
				
		</div>
		<div class="actions alepo-card-footer mx-2">
			<%if(currentState != SubscriberState.FINALIZED){%>	
				<button type="button" class="update-button" style="float: right;" onclick="validateAndPopup('addressdetails-fm','Update Address Details', '<%=openUpdatePup.toString() %>',450,400);"><i class="fa fa-floppy-disk btn-icon"></i> <alepo-core:message key="UPDATE" />
                </button>
			<%}%>	
			<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment2" />	
		</div>		
	</form>