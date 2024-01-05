<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.include file="../init.jsp" />

<% 
	Map<String, String> salutationOptions = new LinkedHashMap<String, String>();

	Map<String, String> userCategory = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
	Map<String, String> paramPreferredLanguage = ConfUtil.getInstance().getConfiguration("admin", "", "PreferredLanguage");
	Map<String, String> userSubCategory = ConfUtil.getInstance().getConfiguration("admin","","UserSubCategory");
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
	long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
	String loggedInAffiliateId = "";
	if(loggedInAffiliateIndex >0){
	
		loggedInAffiliateId = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex).getAffiliateName();
		session.setAttribute(RoleBasedAccessConstants.AFFILIATEINDEX,loggedInAffiliateIndex);
	}
%>	

<script type="text/javascript">
	$("#ui-datepicker-div").bind("click", function() {
		$("#dateOfBirth").valid();
	});

	jQuery(document).ready(function() {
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

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<alepo-core:div class="content-tab" style="border:0px; display: flex; flex-wrap: wrap;">	
<alepo-core:div style="width: 50%; display: flex;">
	<table style="display: inline-block;">					
		<alepo-core:tr>
			<alepo-core:td style="width: 145px"><label>&nbsp;<alepo-core:message key="CUSTOMER_NAME" dependson="firstName"/></label></alepo-core:td>
			<alepo-core:td class="width1px">
				<alepo-core:select style="width:60px;" name="salutation">
			<% 	for (String option : salutationOptions.keySet()) {	%>
					<option value="<%=option%>"><%=salutationOptions.get(option)%></option>
			<%	} %>
				</alepo-core:select>					
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<table class="taglib-search-iterator" style="width:50%; display: inline-block">
		<alepo-core:td class="width1px" dependson="firstName">
			<alepo-core:input  placeholder="First Name *" name="firstName"  maxchars="384" />						
		</alepo-core:td>
		<alepo-core:tr>
			<alepo-core:td class="width1px">
				<alepo-core:input  placeholder="Middle Name" name="middleName"  maxchars="120"
					class="width126px"  />
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td class="width1px">
				<alepo-core:input type="text"  placeholder="Last Name" name="lastName" maxchars="120" 
					class="width136px" />		
			</alepo-core:td> 
		</alepo-core:tr>
	</table>
</alepo-core:div>
<alepo-core:div style="width: 50%; flex: 1; ">
	<table class="taglib-search-iterator" style="width:50%; margin-left: 119px;">
		<alepo-core:tr dependson="userCategory">
			<alepo-core:td>
				<label>
					<alepo-core:message key="CUSTOMER_TYPE" dependson="userCategory" /></label>
			</alepo-core:td>
			<alepo-core:td>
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
			</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="userSubCategory">
				<alepo-core:td>
					<label><alepo-core:message key="SUB_TYPE"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:select class="alepo-customtag-element" name="userSubCategory" id="userSubCategory">
						<option value=""><liferay-ui:message key="--None--"/></option>
					</alepo-core:select>
				</alepo-core:td>
			</alepo-core:tr>
	</table>
</alepo-core:div>
	<br>
	  <table class="taglib-search-iterator" style="width:100%" >
			<alepo-core:tr>
				<alepo-core:td width="50%"><h2><alepo-core:message key="CONTACT_INFORMATION" /></h2>
						<table class="taglib-search-iterator">
							<alepo-core:tr>
								<alepo-core:td clase="width145">
									<label>
										<alepo-core:message key="CUSTOMER_DETAILS_MOBILE" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input  type="text" name="mobile"  id="mobile" maxchars="14" class="mobile " />
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="HOME_PSTN" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input  type="text" name="phoneHome"  maxchars="14" id="phonehome" class="mobile " />
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="OFFICE_PSTN" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input  type="text" name="phoneWork"  maxchars="14" id="phoneWork" class="mobile " />
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="EMAIL" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input type="text" name="email"  
										class="email"/>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>	<alepo-core:message key="Address1" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input type="text" name="address1"  maxchars="255" class="" />
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<td><label> <alepo-core:message key="Address2" /></label></td>
								<alepo-core:td >
									<alepo-core:input type="text" name="address2"  maxchars="255" class="" />
							</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="City" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input type="text" name="city"   maxchars="180"  />									
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="Zip" /></label>
								</alepo-core:td>
								<alepo-core:td>									
									<alepo-core:input type="text" name="zip"  maxchars="30" class="RegularExpression" expression="^[a-z A-Z 0-9]*$" />	
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="COUNTRY" />
										</label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:select name="country" id="country" >
										<option value="">-- Select --</option>       
									</alepo-core:select>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="STATE" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:select id="state" name="state" >
									</alepo-core:select>
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					</alepo-core:td>
					
					<alepo-core:td style="display: block;"><h2><alepo-core:message key="PERSONAL_INFORMATION"/></h2>
						<table class="taglib-search-iterator" style="display: flex;	padding-left: 61px;">
							<alepo-core:tr>
								<alepo-core:td>
									<label>
										<alepo-core:message key="DATE_OF_BIRTH" /></label>
								</alepo-core:td>
								<alepo-core:td>
									<input type="hidden" name="dateOfBirth"  id="dateOfBirth1_Field" readonly="readonly" />
									<alepo-core:input name="dateOfBirth1"  id="dateOfBirth" readonly="readonly" class="datePicker notFutureDOB"/>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td><label><alepo-core:message key="NATIONALID_PASSPORT"/></label></alepo-core:td>
								<alepo-core:td><alepo-core:input  name="userIdentificationNo"  class=""/></alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<td><label><alepo-core:message key="COMPANY_NAME"/> </label></td>
								<td><alepo-core:input  name="company"  class=""  /></td>
							</alepo-core:tr>
						</table>	
					</alepo-core:td>		
					
					<alepo-core:td style="display: block;"><h2><alepo-core:message key="OTHER_INFORMATION" /></h2>	
						<table class="taglib-search-iterator" style="display: flex; padding-left: 58px;">
							<alepo-core:tr>
								<alepo-core:td><label for="language"><liferay-ui:message key="LANGUAGE" /></label></alepo-core:td>
								<alepo-core:td>
									<alepo-core:select name="language" >
										<c:forEach var="entry" items="${preferredLanguage}">
  										    <option value="${entry.key}">${entry.value}</option>
										</c:forEach>
								   </alepo-core:select>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td><label> <alepo-core:message key="REFERRED_BY_USER" /></label></alepo-core:td>
								<alepo-core:td><input type="hidden" name="referredByUserIndex" id="userIndex"/>
									<alepo-core:input type="text" readonly="readonly" id="referredByUserId"  name="referredByUserId" class="" />
									<portlet:renderURL var="referredByUrl" windowState="pop_up">
											<portlet:param name="struts_action" value="/ase/addcustomerwizard_action" />
											<portlet:param name="CMD" value="referreduser_popup" />
									</portlet:renderURL>
									<input type="button" name="searchReferingUser" id="search-button" onclick="var acWindow = modalPopup('Referred By User','${referredByUrl}'); acWindow.focus();" class="hight22px">
								</alepo-core:td>							
							</alepo-core:tr>
							<alepo-core:tr	dependson="tags">
								<alepo-core:td><label><alepo-core:message key="SUBSCRIBER_TAGS" dependson="tags"/></label></alepo-core:td>
								<alepo-core:td dependson="tags">	
									<div style="width: 100%;">
										<div class="tagContainer">
											<div id="myTags" class="simple-tags autocomplete" ></div>
										</div>
									</div>
									<input type="hidden" id="tags" name="tags" value=""/>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr dependson="updateAffiliate">
								<alepo-core:td><label> <alepo-core:message key="AFFILIATE_ID" /></label></alepo-core:td>
								<alepo-core:td>
								<alepo-core:input type="text" readonly="readonly" id="affiliateName"  value="<%=loggedInAffiliateId%>" name="affiliateName" class="" />
								<% if (loggedInAffiliateIndex <=	 0){%>
									<portlet:renderURL var="affiliateByUrl" windowState="pop_up">
											<portlet:param name="struts_action" value="/ase/addcustomerwizard_action" />
											<portlet:param name="CMD" value="affiliate_popup" />
									</portlet:renderURL>
									<input type="button" name="searchActiveAffiliates" id="search-button" onclick="var acWindow = modalPopup('Affiliate Active Users','${affiliateByUrl}'); acWindow.focus();" class="hight22px">
								<%}%>	
								</alepo-core:td>							
							</alepo-core:tr>
						</table>
					</alepo-core:td>
				</alepo-core:tr>
			</table>	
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