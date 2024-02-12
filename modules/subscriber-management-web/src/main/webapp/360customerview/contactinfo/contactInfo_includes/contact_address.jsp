





<%
	PortletURL addressDetailsActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	addressDetailsActionURL.setParameter("mvcPath", "/360customerview/view.jsp");
	addressDetailsActionURL.setParameter("CMD", "updateAddressDetails");
	addressDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openUpdatePup.setParameter("mvcPath", "/360customerview/accountsummary/deleteUsers.jsp");
	openUpdatePup.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePup.setParameter("formId", "addressdetails-fm");
	openUpdatePup.setParameter("operationComment", "operationComment2");
	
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
                                    selectDesc: "name",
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
			$("#<portlet:namespace/>shippingstate").val($("#<portlet:namespace/>state").val());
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
</script>

<fieldset>
	<legend><alepo-core:message key="ADDRESS_DETAILS"/></legend>
        <div class='card'>
        <form id="addressdetails-fm" name="<portlet:namespace/>fm" action="<%= addressDetailsActionURL %>" method="POST" >
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<div class="taglib-search-iterator row px-4">
			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<div class="row px-4">
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="address1"><alepo-core:message key="BILLING_ADDRESS" /></label></alepo-core:div>			
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="address1"><alepo-core:message key="ADDRESS1" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" maxchars="255" id="address1" name="address1" value="${subscriberDetailOj.address1}"> </alepo-core:input>
							</alepo-core:div>							
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="address2"><alepo-core:message key="ADDRESS2" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" maxchars="255" id="address2" name="address2" value="${subscriberDetailOj.address2}"> </alepo-core:input>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="city"><alepo-core:message key="CITY" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" maxchars="180" id="city" name="city" value="${subscriberDetailOj.city}"> 
								</alepo-core:input>			
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="zip"><alepo-core:message key="ZIP" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" maxchars="30" id="zip" name="zip" value="${subscriberDetailOj.zip}"> 
								</alepo-core:input>	
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="country"><alepo-core:message key="COUNTRY" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<select name="<portlet:namespace/>country" id="<portlet:namespace/>country">
							       <option value="">-- Select --</option>       
							    </select>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="state"><alepo-core:message key="STATE" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<select id="<portlet:namespace/>state"  name="<portlet:namespace/>state"></select>
							</alepo-core:div>
						</alepo-core:div>
					</div>
				</alepo-core:div>
				<alepo-core:div class="row" style="padding-top: 25px">
					<div class="row px-4">
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="address1"><alepo-core:message key="SHIPPING_ADDRESS" /></label></alepo-core:div>			
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							
							<alepo-core:div class="row">
							</alepo-core:div>
							<alepo-core:div class="row">
								<input type="checkbox" name="<portlet:namespace/>sameBillingAddress" value="false" id="sameBillingAddress" onchange="changeShippingAddress();"/>
								<liferay-ui:message key="SAME_BILLING_ADDRESS" />
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="shippingaddress1"><alepo-core:message key="ADDRESS1" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" maxchars="255" id="shippingaddress1" name="shippingaddress1" value="${subscriberDetailOj.shippingaddress1}"> </alepo-core:input>
							</alepo-core:div>							
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="shippingaddress2"><alepo-core:message key="ADDRESS2" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" maxchars="255" id="shippingaddress2" name="shippingaddress2" value="${subscriberDetailOj.shippingaddress2}"> </alepo-core:input>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="shippingcity"><alepo-core:message key="CITY" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" maxchars="180" id="shippingcity" name="shippingcity" value="${subscriberDetailOj.shippingcity}"> 
								</alepo-core:input>			
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row"><label for="shippingzip"><alepo-core:message key="ZIP" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input type="text" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" maxchars="30" id="shippingzip" name="shippingzip" value="${subscriberDetailOj.shippingzip}"> 
								</alepo-core:input>	
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="shippingcountry"><alepo-core:message key="COUNTRY" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<select name="<portlet:namespace/>shippingcountry" id="<portlet:namespace/>shippingcountry">
							       <option value="">-- Select --</option>       
							    </select>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="shippingstate"><alepo-core:message key="STATE" /></label></alepo-core:div>
							<alepo-core:div class="row">
								<select id="<portlet:namespace/>shippingstate"  name="<portlet:namespace/>shippingstate"></select>
							</alepo-core:div>
						</alepo-core:div>
					</div>
				</alepo-core:div>
			</alepo-core:div>
		</div>
		<div class="alepo-card-body">
		<%if(currentState != SubscriberState.FINALIZED){%>	
			<input class="update-button" type="Button" onClick="validateAndPopup('addressdetails-fm','Update Address Details', '<%=openUpdatePup.toString() %>');"  value="<alepo-core:message key='UPDATE'/>">	
		 <%}%>
		</div>		
		<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment2" />
        <div class='actions alepo-card-footer p-3 mx-2'></div>		
	</form>
        </div>
</fieldset>