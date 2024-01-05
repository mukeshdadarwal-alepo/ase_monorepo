<jsp:directive.page  import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.page import= "org.apache.commons.collections.CollectionUtils"/>
<%
	Map<String, String> promotionalCodeMap = ConfUtil.getInstance().getKeyValues("[PromotionalCode]", "admin.conf");
	String promotionalCodeRegistration= promotionalCodeMap.get("EnablePromotionalCodeRegistration");
%>
<jsp:directive.include file="../init.jsp" />
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:tr>
				<alepo-core:td  valign="top" width="50%">
					<div class="content-tab">
					<h2><label style="text-align:center;color:white;"><alepo-core:message key="CUSTOMER_INFORMATION" /></label></h2>
					<table class="taglib-search-iterator" width="100%">
						<alepo-core:tr>
							<alepo-core:td width="25%">
								<label><liferay-ui:message key="Customer name"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<span class="salutation"></span>
								<span class="firstName"></span>
								<span class="middleName"></span>
								<span class="lastName"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label for="mobile">
							<liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="mobile"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<label><liferay-ui:message key="Date of birth"/></label>
							</alepo-core:td>
							<alepo-core:td style="padding-right: 8px;"><span class="dateOfBirth"></span></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label for="phoneHome">
							<liferay-ui:message key="HOME_PSTN" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="phoneHome"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label for="userIdentificationNo">
							<liferay-ui:message key="NATIONALID_PASSPORT" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="userIdentificationNo"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label><liferay-ui:message key="Email"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="email"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label><liferay-ui:message key="COMPANY_NAME"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="companyName"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="Address" /></label>
							</alepo-core:td>
							<alepo-core:td style="word-wrap:break-word;width:20em;">
							<span class="address1"></span><br/>
							<span class="address2"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="CUSTOMER_TYPE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="userCategory"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="City & Zip" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="cityzip"></span>
							</alepo-core:td>
							<alepo-core:td widht="25%">
								<label>
								<liferay-ui:message key="SUB_TYPE" /></label>
								</alepo-core:td>
								<alepo-core:td width="25%">
								<span class="userSubCategory"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="COUNTRY" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="country"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="REFERRED_BY_USER" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="referredByUser"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="STATE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="state"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<label>
								<liferay-ui:message key="LANGUAGE" /></label>
								</alepo-core:td>
								<alepo-core:td width="25%">
								<span class="language"></span>
								</alepo-core:td>
						</alepo-core:tr>
						
					</table>
					</div>
				</alepo-core:td>
				<alepo-core:td valign="top" width="60%" rowspan="2">
					<div class="content-tab">
								<h2 style="text-align: center" ><alepo-core:message key="SUBSCRIPTION_INFORMATION" /></h2>
								<div id="serviceview">
								</div>
					</div>
				</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
							<alepo-core:td>
								<div class="content-tab">
									<h2 style="text-align: center"><alepo-core:message key="ACCOUNT_INFORMATION" /></h2>
										<table class="taglib-search-iterator" width="100%">
											<alepo-core:tr>
												<alepo-core:td width="25%"><label ><liferay-ui:message key="USER_I_D" /> </label></alepo-core:td>
												<alepo-core:td width="25%"><span class="userId"></span></alepo-core:td>
												<alepo-core:td width="25%"><label><liferay-ui:message key="PASSWORD"/></label></alepo-core:td>
												<alepo-core:td width="25%"><span class="password"></span></alepo-core:td>										
											</alepo-core:tr>
											<alepo-core:tr>
												<alepo-core:td width="25%"><label ><liferay-ui:message key="CONFIRM_PASSWORD" /> </label></alepo-core:td>
												<alepo-core:td width="25%"><span class="confirmpassword"></span></alepo-core:td>
												<alepo-core:td width="25%"><label><liferay-ui:message key="PREFERRED_CURRENCY"/></label></alepo-core:td>
												<alepo-core:td width="25%">
													<span class="preferredCurrency"></span>			
												</alepo-core:td>	
											</alepo-core:tr>
											<alepo-core:tr>
												<alepo-core:td width="25%">
													<label><liferay-ui:message key="PAYMENT_METHOD" /></label>
												</alepo-core:td>
												<alepo-core:td width="25%">
													<span class="paymentMethod"></span>			
												</alepo-core:td>										
												<alepo-core:td width="25%">
													<label for="enableSelfCare"><liferay-ui:message key="ENABLE_SELF_CARE" />
													</label>
												</alepo-core:td>
												<alepo-core:td width="25%"><span class="enableSelfCare"></span></alepo-core:td>										
											</alepo-core:tr>
											<alepo-core:tr>
											<alepo-core:td width="25%"><label><liferay-ui:message key="DISCOUNT_POLICY_INDEX"/></label></alepo-core:td>
												<alepo-core:td style="word-wrap:break-word;width:20em;">
													<span class="discountPolicyIndex"></span>			
												</alepo-core:td>										
												<alepo-core:td width="25%"><label><liferay-ui:message key="GRACE_PERIOD_DAYS_ACCOUNT" /></label></alepo-core:td>
												<alepo-core:td width="25%">
													<span class="gracePeriodDays"></span>			
												</alepo-core:td>										
											</alepo-core:tr>
											<%if(promotionalCodeRegistration.equals("1")){%>
											<alepo-core:tr>
												<alepo-core:td width="25%">
													<label><liferay-ui:message key="PROMOTIONAL_COUPON_CODE"/></label>
												</alepo-core:td>
                        <alepo-core:td style="word-wrap:break-word;width:20em;">
													<span class="promotionalCodeValue"></span>			
												</alepo-core:td>
											</alepo-core:tr>
													<%}%>
											<alepo-core:tr>
												<alepo-core:td width="25%"><label><liferay-ui:message key="Account Type"/></label></alepo-core:td>
												<alepo-core:td width="25%">
													<span class="isMBR" style=" white-space: nowrap;"></span>			
												</alepo-core:td>
												<alepo-core:td class="mbrUserIndexlabel"><label><liferay-ui:message key="PARENT_ACCOUNT"/></label></alepo-core:td>
												<alepo-core:td width="25%">
													<span class="mbrUserIndex"></span>			
												</alepo-core:td>									
											</alepo-core:tr>
										</table>
								</div>
							
							</alepo-core:td>
						</alepo-core:tr>
			           <alepo-core:tr>
				<alepo-core:td colspan="2">
					<div id="customInfo" style="display:none;"></div>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
