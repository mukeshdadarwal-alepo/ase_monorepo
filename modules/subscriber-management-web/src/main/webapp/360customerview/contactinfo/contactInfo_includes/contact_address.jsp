



<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>

<%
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
	final Log logger = LogFactoryUtil.getLog("contact_address.jsp");
%>
<script type="text/javascript">
      jQuery(
            function () {
            	makeAjaxSubmit('addressdetails-fm', false, true);	
                  new Liferay.DynamicSelect(
                        [
                              {
                                    select: "<portlet:namespace/>country",
                                    selectId: "countryId",
                                    selectDesc: "nameCurrentValue",
                                    selectVal: "<%=subscriberDetailOj.getCountry() %>",
                                    selectData: Liferay.Address.getCountries
                              },
                              {
                                    select: "<portlet:namespace/>state",
                                    selectId: "regionId",
                                    selectDesc: "name",
                                    selectVal: "<%=subscriberDetailOj.getState()%>",
                                    selectData: Liferay.Address.getRegions
                              },
							  {
                                    select: "<portlet:namespace/>shippingcountry",
                                    selectId: "countryId",
                                    selectDesc: "nameCurrentValue",
                                    selectVal: "<%=subscriberDetailOj.getShippingcountry() %>",
                                    selectData: Liferay.Address.getCountries
                              },
                              {
                                    select: "<portlet:namespace/>shippingstate",
                                    selectId: "regionId",
                                    selectDesc: "name",
                                    selectVal: "<%=subscriberDetailOj.getShippingstate()%>",
                                    selectData: Liferay.Address.getRegions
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
	    Liferay.Address.getRegions(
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
		<div class="actions alepo-card-footer p-3 mx-2">
			<%if(currentState != SubscriberState.FINALIZED){%>	
				<button type="button" class="update-button" style="float: right;" onclick="validateAndPopup('addressdetails-fm','Update Address Details', '<%=openUpdatePup.toString() %>',450,300);"><i class="fa fa-floppy-disk btn-icon"></i> <alepo-core:message key="UPDATE" />
                </button>
			<%}%>	
			<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment2" />	
		</div>		
	</form>