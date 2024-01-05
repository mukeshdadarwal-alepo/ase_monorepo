
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>

<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<%
	PortletURL addressDetailsActionURL = renderResponse.createActionURL();
	addressDetailsActionURL.setParameter("struts_action", "/ase/customerview_action");
	addressDetailsActionURL.setParameter("CMD", "updateAddressDetails");
	addressDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePup = renderResponse.createRenderURL();
	openUpdatePup.setParameter("struts_action", "/ase/customerdetailsdelete_action");
	openUpdatePup.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePup.setParameter("formId", "addressdetails-fm");
	openUpdatePup.setParameter("operationComment", "operationComment2");
	
	openUpdatePup.setWindowState(LiferayWindowState.EXCLUSIVE);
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
                                    selectDesc: "name",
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
			$('#shippingaddress1').attr("readonly", true);
			$("#shippingaddress2").val($("#address2").val());
			$('#shippingaddress2').attr("readonly", true);
			$("#shippingcity").val($("#city").val());
			$('#shippingcity').attr("readonly", true);
			$("#shippingzip").val($("#zip").val());
			$('#shippingzip').attr("readonly", true);
			$("#<portlet:namespace/>shippingcountry").val($("#<portlet:namespace/>country").val());
			$("#<portlet:namespace/>shippingstate").val($("#<portlet:namespace/>state").val());
		}
		else
		{
			$("#sameBillingAddress").val(0);
			$("#shippingaddress1").val("");
			$('#shippingaddress1').attr("readonly", false);
			$("#shippingaddress2").val("");
			$('#shippingaddress2').attr("readonly", false);
			$("#shippingcity").val("");
			$('#shippingcity').attr("readonly", false);
			$("#shippingzip").val("");
			$('#shippingzip').attr("readonly", false);
			$("#<portlet:namespace/>shippingcountry").val("");
			$("#<portlet:namespace/>shippingstate").val("");
		}
	}
</script>
<style type="text/css">
#addressdetails-fm input[type=text]{
	width: 200px;
}
#addressdetails-fm select{
	width: 200px;
}
</style>
<fieldset>
	<legend><alepo-core:message key="ADDRESS_DETAILS"/></legend>
	<form id="addressdetails-fm" name="<portlet:namespace/>fm" action="<%= addressDetailsActionURL %>" method="POST" >
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:tr width="100%">
				<alepo-core:td width="50%">
					<table>
						<alepo-core:tr>
							<alepo-core:td width="50%"><label for="address1" style="font-size:15px"><alepo-core:message key="BILLING_ADDRESS" /></label></alepo-core:td>			
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="50%"><label for="address1"><alepo-core:message key="ADDRESS1" /></label></alepo-core:td>
							<alepo-core:td width="50%">
								<alepo-core:input type="text" maxchars="255" id="address1" name="address1" value="${subscriberDetailOj.address1}"> </alepo-core:input>
							</alepo-core:td>							
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="address2"><alepo-core:message key="ADDRESS2" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" maxchars="255" id="address2" name="address2" value="${subscriberDetailOj.address2}"> </alepo-core:input>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="city"><alepo-core:message key="CITY" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" maxchars="180" id="city" name="city" value="${subscriberDetailOj.city}"> 
								</alepo-core:input>			
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="zip"><alepo-core:message key="ZIP" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" maxchars="30" id="zip" name="zip" value="${subscriberDetailOj.zip}"> 
								</alepo-core:input>	
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label for="country"><alepo-core:message key="COUNTRY" /></label></alepo-core:td>
							<alepo-core:td>
								<select name="<portlet:namespace/>country" id="<portlet:namespace/>country">
							       <option value="">-- Select --</option>       
							    </select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label for="state"><alepo-core:message key="STATE" /></label></alepo-core:td>
							<alepo-core:td>
								<select id="<portlet:namespace/>state"  name="<portlet:namespace/>state"></select>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%" style="padding-top: 25px">
					<table>
						<alepo-core:tr>
							<alepo-core:td width="50%"><label for="address1" style="font-size:15px"><alepo-core:message key="SHIPPING_ADDRESS" /></label></alepo-core:td>			
						</alepo-core:tr>
						<alepo-core:tr>
							
							<alepo-core:td width="50%">
							</alepo-core:td>
							<alepo-core:td width="50%">
								<input type="checkbox" name="<portlet:namespace/>sameBillingAddress" value="false" id="sameBillingAddress" onchange="changeShippingAddress();"/>
								<liferay-ui:message key="SAME_BILLING_ADDRESS" />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="50%"><label for="shippingaddress1"><alepo-core:message key="ADDRESS1" /></label></alepo-core:td>
							<alepo-core:td width="50%">
								<alepo-core:input type="text" maxchars="255" id="shippingaddress1" name="shippingaddress1" value="${subscriberDetailOj.shippingaddress1}"> </alepo-core:input>
							</alepo-core:td>							
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="shippingaddress2"><alepo-core:message key="ADDRESS2" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" maxchars="255" id="shippingaddress2" name="shippingaddress2" value="${subscriberDetailOj.shippingaddress2}"> </alepo-core:input>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="shippingcity"><alepo-core:message key="CITY" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" maxchars="180" id="shippingcity" name="shippingcity" value="${subscriberDetailOj.shippingcity}"> 
								</alepo-core:input>			
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="shippingzip"><alepo-core:message key="ZIP" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" maxchars="30" id="shippingzip" name="shippingzip" value="${subscriberDetailOj.shippingzip}"> 
								</alepo-core:input>	
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label for="shippingcountry"><alepo-core:message key="COUNTRY" /></label></alepo-core:td>
							<alepo-core:td>
								<select name="<portlet:namespace/>shippingcountry" id="<portlet:namespace/>shippingcountry">
							       <option value="">-- Select --</option>       
							    </select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label for="shippingstate"><alepo-core:message key="STATE" /></label></alepo-core:td>
							<alepo-core:td>
								<select id="<portlet:namespace/>shippingstate"  name="<portlet:namespace/>shippingstate"></select>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>

		</table>
		<br/>
		<hr/>
		<br/>	
		<%if(currentState != SubscriberState.FINALIZED){%>	
			<input class="update-button" type="Button" onClick="validateAndPopup('addressdetails-fm','Update Address Details', '<%=openUpdatePup.toString() %>');"  value="<alepo-core:message key='UPDATE'/>">	
		 <%}%>		
		<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment2" />		
	</form>
</fieldset>