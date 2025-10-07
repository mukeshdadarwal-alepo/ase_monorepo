<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.util.LocaleUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.util.PropsValues"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%-- Alepo imports --%>
<%@page import="com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil"%>
<%@page import="com.alepo.se.taglib.util.RoleBasedAccessUtility"%>
<%@page import="com.alepo.se.extension.model.SystemUserExtended"%>
<%@page import="com.alepo.se.administrator.utils.CommonUtils"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.alepo.se.taglib.util.LiferayExtensionHelper"%>

<%-- Liferay service imports --%>
<%@page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.service.RegionServiceUtil"%>
<%@page import="com.liferay.portal.kernel.service.*"%>

<%-- JSON imports --%>
<%@page import="com.liferay.portal.kernel.json.JSONArray"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>

<%-- Model imports --%>
<%@page import="com.liferay.portal.kernel.model.*"%>

<%-- Java util imports --%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.HashSet"%>
<%@ include file="../init.jsp" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<!-- Include Tenant Country Configuration for phone formatter -->
<%@ include file="../tenant-country-config.jsp" %>

<%	
    // Set the company context for the entire page
    long currentCompanyId = themeDisplay.getCompanyId();
    CompanyThreadLocal.setCompanyId(currentCompanyId);
    
    // Initialize variables
    String affiliateUser = ParamUtil.getString(renderRequest, "affiliateIndex");
    String affiliateType = ParamUtil.getString(renderRequest, "affiliateType");
    String adminRole = "";
    boolean isAffiliateLoggedIn = LiferayExtensionHelper.getLoggedInAffiliateIndex() > 0;
    boolean isAffiliateAdminLoggedIn = false;
    boolean hideRole = false;
    
    // Initialize maps and sets
    RoleBasedAccessUtility rbaInstance = RoleBasedAccessUtility.getInstance();
    Map<String, Long> applicationRoleMap = rbaInstance.getApplicationRoleMap(user.getUserId());
    Map<String, Long> affiliateRolesMap = rbaInstance.getAffiliateAdminRoleIdNameMap();
    
    // Remove affiliate roles
    for (String roleId : affiliateRolesMap.keySet()) {
        if (applicationRoleMap.containsKey(roleId)) {
            applicationRoleMap.remove(roleId);
        }
    }
    
    try
    {
        
        if(!StringUtils.isEmpty(affiliateUser)){
            applicationRoleMap.clear();
            adminRole=SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PartnerTypeRoleMap", affiliateType);
            Role role=RoleLocalServiceUtil.getRole(CompanyThreadLocal.getCompanyId(), adminRole);
            rbaInstance.getChildRoleByParentRole(role.getName(), applicationRoleMap);
            
            if( isAffiliateLoggedIn){
                applicationRoleMap.remove(adminRole);
            }
        }    
    }
    catch (Exception e)
    {
        
    }

    actionURL.setParameter("mvcPath", "/liferayusers/agentdetails_form.jsp");	
    actionURL.setParameter("ENTITY", SystemUserExtended.class.getName());
    
    actionURL2.setParameter("mvcPath", "/liferayusers/agentdetails_form.jsp");	
    actionURL2.setParameter("ENTITY", SystemUserExtended.class.getName());
    actionURL2.setParameter("CMD","processOtpAndIPBindingSettings");
    
    Map<String,Integer> phoneTypeMap = new HashMap<String,Integer>();
    //List<ListType> phoneTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.PHONE);
    //Constant PHONE is removed from com.liferay.portal.model.impl.ListTypeImpl so direcF value has been used here.
    List<ListType> phoneTypes = ListTypeServiceUtil.getListTypes("com.liferay.portal.kernel.model.Contact.phone");
    for(ListType phType : phoneTypes){
        phoneTypeMap.put(phType.getName(),((Number)phType.getListTypeId()).intValue());
    }
    
    long selectedUserIndex = ParamUtil.getLong(renderRequest,"p_u_i_d");	
    Set<Long> userRoleSet = new HashSet<Long>();
    Set<Long> userGroupSet = new HashSet<Long>();
    Set<Long> userDepartementSet = new HashSet<Long>();
    User selectedUser = null;
    SystemUserExtended extendedUser = null;
    Address selecteUserAddress = null;
    Phone selectedUserMobile = null;
    Phone selectedUserHome = null;
    Phone selectedUserBusiness = null;
    boolean createUser = true;
    if(selectedUserIndex != 0){
        selectedUser = PortalUtil.getSelectedUser(renderRequest,false);
        if(isAffiliateLoggedIn && rbaInstance.hasRole(adminRole, selectedUser.getUserId())){
            hideRole = true;							    
        }
        
        try{
            extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(selectedUser.getUserId());
        }catch(Exception ex){
            extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(selectedUser.getUserId());
        }
        createUser = false;
        List<Role>roles = selectedUser.getRoles();			
        for(Role role :roles){
            userRoleSet.add(role.getRoleId());
        }
        List<Group> groups = selectedUser.getGroups();		
        for(Group group :groups){
            userGroupSet.add(group.getGroupId());
        }
        
        List<UserGroup> userGroups = selectedUser.getUserGroups();		
        for(UserGroup group :userGroups){
            userDepartementSet.add(group.getUserGroupId());
        }
        try{
            List<Address>  addresses = AddressLocalServiceUtil.getAddresses(selectedUser.getCompanyId(),Contact.class.getName(), selectedUser.getContactId());	
            if(addresses.size()>0){
                for(Address address : addresses){
                    if(selecteUserAddress !=null)break;
                    ListType addListType = ListTypeServiceUtil.getListType(address.getTypeId());
                    if(addListType.getName().equalsIgnoreCase("Business")){
                        selecteUserAddress = address;
                    }
                }
            }
            
        }catch(Exception ex){
            selecteUserAddress = AddressLocalServiceUtil.createAddress(0);
        }
        if(selecteUserAddress == null){
            selecteUserAddress = AddressLocalServiceUtil.createAddress(0);
        }
        
        try{
            List<Phone> phones = PhoneLocalServiceUtil.getPhones(selectedUser.getCompanyId(),Contact.class.getName(), selectedUser.getContactId());
            if(phones.size()>0){
                for(Phone phone : phones){					
                    ListType phoneListType = ListTypeServiceUtil.getListType(phone.getTypeId());
                    if(phoneListType.getName().equalsIgnoreCase("mobile-phone")){
                        selectedUserMobile = phone;
                    }
                    if(phoneListType.getName().equalsIgnoreCase("business")){
                        selectedUserBusiness = phone;					
                    }
                    if(phoneListType.getName().equalsIgnoreCase("personal")){
                        selectedUserHome = phone;
                    }
                }
            }
            
        }catch(Exception ex){
            selectedUserMobile = selectedUserHome = selectedUserBusiness = PhoneLocalServiceUtil.createPhone(0);	
        }
        if(selectedUserMobile == null){
            selectedUserMobile = PhoneLocalServiceUtil.createPhone(0);
        }
        if(selectedUserHome == null){
            selectedUserHome = PhoneLocalServiceUtil.createPhone(0);
        }
        if(selectedUserBusiness == null){
            selectedUserBusiness = PhoneLocalServiceUtil.createPhone(0);
        }
    }else{
        selectedUser = UserLocalServiceUtil.createUser(0);
        extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(selectedUser.getUserId());
        selecteUserAddress = AddressLocalServiceUtil.createAddress(0);
        selectedUserMobile =selectedUserHome =selectedUserBusiness= PhoneLocalServiceUtil.createPhone(0);		
    }

    // Fetch countries for the current company
    List<Country> countries = CountryLocalServiceUtil.getCompanyCountries(currentCompanyId, true);
    
    // Create JSON array for countries
    JSONArray countriesJson = JSONFactoryUtil.createJSONArray();
    for (Country country : countries) {
        JSONObject countryJson = JSONFactoryUtil.createJSONObject();
        countryJson.put("countryId", country.getCountryId());
        countryJson.put("nameCurrentValue", country.getName(locale));
        countriesJson.put(countryJson);
    }
    
    // Fetch regions if a country is selected
    JSONArray regionsJson = JSONFactoryUtil.createJSONArray();
    if (selecteUserAddress != null && selecteUserAddress.getCountryId() > 0) {
        List<Region> regions = RegionServiceUtil.getRegions(selecteUserAddress.getCountryId());
        for (Region region : regions) {
            if (region.getActive()) {
                JSONObject regionJson = JSONFactoryUtil.createJSONObject();
                regionJson.put("regionId", region.getRegionId());
                regionJson.put("name", region.getName());
                regionsJson.put(regionJson);
            }
        }
    }

    if(createUser){
        actionURL.setParameter("CMD", "addSystemUser");
    }else{
        actionURL.setParameter("CMD", "updateSystemUser");
    }
    
    boolean myAccount = (user.getUserId() == selectedUser.getUserId())?true:false;
    
    String otpSettingValue = "0";
    if(extendedUser.getOtpEnabled()){
        otpSettingValue = "2";
    }else if(!extendedUser.getOtpEnabled() && extendedUser.getOtpOverrideGroup()){
        otpSettingValue = "1";
    }
    String ipBindingSettings = "0";
    if(GetterUtil.getString(extendedUser.getStaticIps()).equals("") && extendedUser.getIpBindingFrom()==0 && extendedUser.getIpBindingOverrideGroup()){
        ipBindingSettings = "1";
    }else if((!GetterUtil.getString(extendedUser.getStaticIps()).equals("") || extendedUser.getIpBindingFrom()!=0)){
        ipBindingSettings = "2";
    }
    
    PortletURL renderURL1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
            themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    renderURL1.setParameter("CMD","changepassword");
    renderURL1.setParameter("mvcPath", "/liferayusers/agentdetails_changepassword_form.jsp");
    renderURL1.setWindowState(LiferayWindowState.POP_UP);
    renderURL1.setParameter("p_u_i_d",selectedUser.getUserId()+"");
    
    String source = "";
    List<String> defaultValues = new ArrayList<>();
    try{
        defaultValues = Arrays.asList((String[]) user.getExpandoBridge().getAttributeDefault("source"));
        String[] sourceArray =  (String[]) selectedUser.getExpandoBridge().getAttribute("source");
        if(sourceArray.length>0){
            source =sourceArray[0]; 
        }
      }catch(Exception e){
      }  
%>


<div class="card">
<form id="alepo-agentdetails-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="SYSTEM_USER_LOGIN_DETAILS" /></h4>
  	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2">
				<div class="row">
					<label> <alepo-core:message key="SYSUSERUSERID" /> <font color="red">*</font>  </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserScreenName"    name="<portlet:namespace/>screenName" <%=createUser?"":"readonly=readonly" %> value="<%=selectedUser.getScreenName() %>"  class="required" style="float: left;"   />
                    <liferay-ui:icon-help message="screenname-help" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					 <label><alepo-core:message key="SYSUSEREMAIL" /> <font color="red">*</font> </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserEmail"   name="<portlet:namespace/>emailAddress" size="30" value="<%=selectedUser.getEmailAddress() %>"  class="email required"    />
					<input type="hidden" name="<portlet:namespace/>isFromGUI" value="true" />
				</div>
			</div>
			 <% if(createUser){ %>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                           <alepo-core:message key="SYSUSERPASSWORD" />
                           <font color="red">*</font>
                    </label>
				</div>
				<div class="row">
					<input type="password" id="nasSecretId" name="<portlet:namespace/>password" autocomplete="off"   id="passwordId"    class="required" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                           <alepo-core:message key="SYSUSERCONFIRMPASSWORD" />
                           <font color="red">*</font>
                    </label>
				</div>
				<div class="row">
					<input type="password"  equalTo="#nasSecretId" name="<portlet:namespace/>confirmPassword"   autocomplete="off"  id="confirmPasswordId"  class="required" />
				</div>
			</div>
			<% }else{%>
			<div class="col-md-6 pb-2 pt-3">
				<div class="row">
					<label> <alepo-core:message key="SYSUSERPASSWORD" />  </label>
					&nbsp;&nbsp;
					 <a href="#" style="font-weight:bold;" onclick="modalPopup('<liferay-ui:message key="SYSUSERCHANGEPASSWORD"/>','<%=renderURL1 %>','450','300');return false;">
                           <liferay-ui:message key="SYSUSERCHANGEPASSWORD_LINK"/>
                    </a>
				</div>
			</div>
			<% } %>
			<!-- In the departments section, change the select name from userGroupsSearchContainerPrimaryKeys to department -->

            <div class="col-md-6 pb-2 myaccount departments">
            	<%
            	List<UserGroup> userGroups = UserGroupLocalServiceUtil.getUserGroups(0, UserGroupLocalServiceUtil.getUserGroupsCount());
                %>
            	<div class="row">
            		<label>
                           <alepo-core:message key="SYSUSERGROUPS" />
                    </label>
            	</div>
            	<div class="row input-group" style="max-width: 97%;">
            		<select name="<portlet:namespace/>userGroupsSearchContainerPrimaryKeys" id="<portlet:namespace/>userGroupsSearchContainerPrimaryKeys" multiple="multiple" class="multiSelect" style="max-width: 96%;">
                           <%for (UserGroup group : userGroups) {
                              String selected = "";
                              if(userDepartementSet.contains(group.getUserGroupId())){
                              	selected = "selected=selected";
                              }
                              %>
                           <option value="<%=group.getUserGroupId() %>" optionval="<%=group.getName() %>" <%=selected %>><%=group.getName() %></option>
                           <%} %>
                    </select>
                    <input type="hidden" name="<portlet:namespace/>department" id="<portlet:namespace/>department" />
                    <input type="hidden" name="<portlet:namespace/>userGroupsSearchContainerPrimaryKeys_hidden" class="required" />
            	</div>
            </div>
			<div class="col-md-6 pb-2 myaccount" style="display: none">
				<%			
				List<Group> groups  = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
				%>
				<div class="row">
					<label>
                           <alepo-core:message key="SYSUSERCOMMUNITIES" />
                    </label>
				</div>
				<div class="row">
					<select  id="systemuserCommunities" name="<portlet:namespace/>communities" class="" >
                           <%for (Group group : groups) {
                              if(group.getCompanyId() != user.getCompanyId())
                              	continue;
                              if(group.getName().equalsIgnoreCase("Guest"))
                              	continue;
                              String selected = "";
                              if(userGroupSet.contains(group.getPrimaryKey())){
                              	selected = "selected=selected";
                              }
                              %>
                           <option value="<%=group.getPrimaryKey() %>" <%=selected %>><%=group.getName() %></option>
                           <%} %>
                        </select>
				</div>
			</div>
			<div class="col-md-6 pb-2 myaccount roleIdWrapper">
				<div class="row">
					<label><alepo-core:message key="SYSUSERLIFERAYROLEID" /><font color="red">*</font></label>
				</div>
				<div class="row roleIdWrapper">
                   <select name="<portlet:namespace/>rolename" class="required mulsel-ht" id="liferayRoleId" multiple="multiple">					
                       <%	for (String roleName : applicationRoleMap.keySet()) 
                          {	
                          	String selected = "";
                          	if(userRoleSet.contains(applicationRoleMap.get(roleName)))
                          	{
                          		selected = "selected = selected";
                          	}
                          %>
                       	<option value="<%=roleName %>" <%=selected %>><%=roleName %></option>
                       <%	} %>
                   </select>
				</div>
			</div>
			<div class="col-md-6 pb-2" dependson="firstName">
				<div class="row">
					<label>
                           <alepo-core:message key="FIRSTNAME"  dependson="firstName"/>
                    </label>
				</div>
				<div class="row">
					<alepo-core:input id="systemUserFirstName" name="firstName" value="<%=selectedUser.getFirstName() %>" class="required"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERMIDDLENAME" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserMiddleName" name="<portlet:namespace/>middleName" value="<%=selectedUser.getMiddleName() %>"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERLASTNAME" dependson="lastname"/>
                    </label>
				</div>
				<div class="row">
					<alepo-core:input type="text" name="lastName" value="<%=selectedUser.getLastName() %>" class="required"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERMOBILE" dependson="phoneNumber3"/>
                    </label>
				</div>
				<div class="row">
					<alepo-core:input type="text" name="mobile" value="<%=selectedUserMobile.getNumber() %>" maxlength="14" id="mobile" class="phone-format required"/>
					<%if(!createUser &&  selectedUserMobile.getNumber().isEmpty()){%>
                       	<liferay-ui:icon-help message="phoneNumber3-help" />
                    <%}%>
                    <input type="hidden" name="<portlet:namespace/>phoneTypeId3"  value="<%=phoneTypeMap.get("mobile-phone") %>" />
                	<input type="hidden" name="<portlet:namespace/>phoneId3"  value="<%=selectedUserMobile.getPhoneId() %>" />
                    <input type="hidden" name="<portlet:namespace/>phoneExtension3"  value="0" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERPHONEHOME" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="homePhoneNumber" name="<portlet:namespace/>phonehome" value="<%=selectedUserHome.getNumber() %>" maxlength="14" class="phone-format" />
					<input type="hidden" name="<portlet:namespace/>phoneNumber1" value="<%=selectedUserHome.getNumber() %>" maxlength="16"/>
					<input type="hidden" name="<portlet:namespace/>phoneTypeId1" value="<%=phoneTypeMap.get("personal") %>" />
					<input type="hidden" name="<portlet:namespace/>phoneId1" value="<%=selectedUserHome.getPhoneId() %>" />
					<input type="hidden" name="<portlet:namespace/>phoneExtension1" value="0" />
					<input type="hidden" name="<portlet:namespace/>phonePrimary1" value="1" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERPHONEWORK" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="businessPhoneNumber" name="<portlet:namespace/>phonework" value="<%=selectedUserBusiness.getNumber() %>" maxlength="14" class="phone-format" />
					<input type="hidden" name="<portlet:namespace/>phoneNumber2" value="<%=selectedUserBusiness.getNumber() %>" maxlength="16" class="phoneNumbers"/>
					<input type="hidden" name="<portlet:namespace/>phoneTypeId2" value="<%=phoneTypeMap.get("business") %>" />
					<input type="hidden" name="<portlet:namespace/>phoneId2" value="<%=selectedUserBusiness.getPhoneId() %>" />
					<input type="hidden" name="<portlet:namespace/>phoneExtension2" value="0" />
				</div>
			</div>
			<div class="col-md-6 pb-2 pt-4">
				<div class="row">
					<div class="" >
                        <%
                            String checked = "checked=checked";
                            if(!createUser){
                            if(!selectedUser.isActive()){
                              	checked = "";
                            }
                        }					
                              
                        %>
                        <input type="hidden" name="<portlet:namespace/>userActive" value="" />
                        <input type="checkbox" id="<portlet:namespace/>userActive" value="true" <%=checked %> class="checkboxField"    />
                        <label>
                        <alepo-core:message key="SYSUSERUSERACTIVE" />
                    </label>
                    </div>
					<div class=" lockoutdiv" >
                           <% if(!createUser){ %>
	                           <% if(selectedUser.isLockout()){ %>
	                           <input type="hidden" name="<portlet:namespace/>userLockout" value="" />
	                           <input type="checkbox" id="<portlet:namespace/>userLockout" value="true" <%=selectedUser.isLockout()?"checked=checked":""%> class="checkboxField"    />
	                           <label>
	                              <alepo-core:message key="SYSUSERUSERUNLOCKUSER" />
	                           </label>
	                           <% } %>
                           <% } %>
                    </div>
					<div style="clear:both"></div>
				</div>
			</div>
			<div class="col-md-6 pb-2 myaccountHide" style="display: none" >
				<div class="row">
					<label>
						   <alepo-core:message key="OTPSETTINGS" />
					</label>
				</div>
				<div class="row">
					<select  id="otpSettings"  class="">
						   <option value="0" <%=otpSettingValue.equals("0")?"selected=selected":"" %>>
							  <liferay-ui:message key="OTPOVERRIDEGROUP"/>
						   </option>
						   <option value="1" <%=otpSettingValue.equals("1")?"selected=selected":"" %>>
							  <liferay-ui:message key="DISABLED"/>
						   </option>
						   <option value="2" <%=otpSettingValue.equals("2")?"selected=selected":"" %>>
							  <liferay-ui:message key="ENABLED"/>
						   </option>
					</select>
					<input type="hidden" name="<portlet:namespace/>otpEnabled" value="<%=extendedUser.getOtpEnabled()%>" />
					<input type="hidden" name="<portlet:namespace/>otpOverrideGroup" value="<%=extendedUser.getOtpOverrideGroup()%>" />
				</div>
			</div>
			<div class="col-md-6 pb-2" style="display: none" >
				<div class="row">
					<label>
						   <alepo-core:message key="OTPMETHOD" />
					</label>
				</div>
				<div class="row">
					<select  name="<portlet:namespace/>otpMethod" id="otpMethod"  >
						   <option value="SMS" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("SMS")?"selected=selected":"" %>>SMS</option>
						   <option value="EMAIL" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("EMAIL")?"selected=selected":"" %>>EMAIL</option>
						   <option value="BOTH" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("BOTH")?"selected=selected":"" %>>BOTH (SMS & EMAIL)</option>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2 class="myaccountHide"" style="display: none" >
				<div class="row">
					<label>
						<alepo-core:message key="IPBINDINGSETTINGS" />
					</label>
				</div>
				<div class="row">
					<select  id="ipBindingSettings"   >
						   <option value="0" <%=ipBindingSettings.equals("0")?"selected=selected":"" %>>
							  <liferay-ui:message key="IPBINDINGOVERRIDEGROUP"/>
						   </option>
						   <option value="1" <%=ipBindingSettings.equals("1")?"selected=selected":"" %>>
							  <liferay-ui:message key="DISABLED"/>
						   </option>
						   <option value="2" <%=ipBindingSettings.equals("2")?"selected=selected":"" %>>
							  <liferay-ui:message key="ENABLED"/>
						   </option>
					</select>
					<input type="hidden" name="<portlet:namespace/>ipBindingOverrideGroup" value="<%=extendedUser.getIpBindingOverrideGroup()%>" />
				</div>
			</div>
			<div class="col-md-6 pb-2" style="display: none" >
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGTYPE" />
					</label>
				</div>
				<div class="row" style="display: none">
					<select  id="ipcriteria" name="<portlet:namespace/>ipBindingType" class=" ipbidningfield">
						   <option value="STATICIP" <%=GetterUtil.getString( extendedUser.getIpBindingType()).equals("STATICIP")?"selected=selected":"" %>>
							  <liferay-ui:message key="STATICIP" />
						   </option>
						   <option value="IPRANGE" <%=GetterUtil.getString( extendedUser.getIpBindingType()).equals("IPRANGE")?"selected=selected":"" %>>
							  <liferay-ui:message key="IPRANGE" />
						   </option>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2"  id="ipstaticval" style="display: none">
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGSTATICIPS" />
						   <span id="staticIps"></span>
					</label>
				</div>
				<div class="row">
					<textarea class="RegularExpression ipbidningfield" id="systemUserStaticIp" expression="^((((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\,?)*)-?)*$" name="<portlet:namespace/>staticIps" maxchars="500"><%=extendedUser.getStaticIps() %> </textarea>
				</div>
			</div>
			<div class="col-md-6 pb-2" id="ipfromval" style="display: none" >
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGFROM" />
						   <span id="ipBindingFrom"></span>
					</label>
				</div>
				<div class="row">
					<input type="text"  name="<portlet:namespace/>ipBindingFromField" value="<%=extendedUser.getIpBindingFrom()==0?"":CommonUtils.getInstance().convertIpToString(extendedUser.getIpBindingFrom()) %>" class="ipAddress populateIpAddress ipbidningfield required"  id="<portlet:namespace/>ipBindingFrom"   />
					<input type="hidden" name="<portlet:namespace/>ipBindingFrom" value="" />
				</div>
			</div>
			<div class="col-md-6 pb-2" id="iptoval" style="display: none" >
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGTO" />
						   <span id="ipBindingTo"></span>
					</label>
				</div>
				<div class="row">
					<input type="text"  class="ipAddress populateIpAddress ipbidningfield required" name="<portlet:namespace/>ipBindingToIdField" value="<%=extendedUser.getIpBindingTo()==0?"":CommonUtils.getInstance().convertIpToString(extendedUser.getIpBindingTo()) %>" id="<portlet:namespace/>ipBindingTo"    />	 
					<input type="hidden" name="<portlet:namespace/>ipBindingTo" value="" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                          <alepo-core:message key="SYSUSERADDRESS1" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserAddressStreet1" value="<%=selecteUserAddress.getStreet1() %>" name="<portlet:namespace/>address1"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                          <alepo-core:message key="SYSUSERADDRESS2" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUseraddressStreet2" value="<%=selecteUserAddress.getStreet2() %>" name="<portlet:namespace/>address2"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERCOUNTRY" />
                    </label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>addressCountryId1" id="<portlet:namespace/>addressCountryId1">
						<option value="">-- Select --</option>
						<% for (Country country : countries) { %>
							<option value="<%= country.getCountryId() %>" 
									<%= selecteUserAddress.getCountryId() == country.getCountryId() ? "selected" : "" %>>
								<%= country.getName(locale) %>
							</option>
						<% } %>
					</select>
					<input type="hidden" name="<portlet:namespace/>country" id="<portlet:namespace/>countryName" 
						   value="<%= selecteUserAddress.getCountryId() > 0 ? CountryLocalServiceUtil.getCountry(selecteUserAddress.getCountryId()).getName(locale) : "" %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERSTATE" />
                    </label>
				</div>
				<div class="row">
					<select id="<portlet:namespace/>addressRegionId1" name="<portlet:namespace/>addressRegionId1">
						<option value="">-- Select --</option>
						<% if (selecteUserAddress != null && selecteUserAddress.getCountryId() > 0) {
							List<Region> regions = RegionServiceUtil.getRegions(selecteUserAddress.getCountryId());
							for (Region region : regions) {
								if (region.getActive()) { %>
									<option value="<%= region.getRegionId() %>"
											<%= selecteUserAddress.getRegionId() == region.getRegionId() ? "selected" : "" %>>
										<%= region.getName() %>
									</option>
								<% }
							}
						} %>
					</select>
					<input type="hidden" name="<portlet:namespace/>state" id="<portlet:namespace/>stateName" 
						   value="<%= selecteUserAddress.getRegionId() > 0 ? RegionServiceUtil.getRegion(selecteUserAddress.getRegionId()).getName() : "" %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERCITY" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="addressCity1" value="<%=selecteUserAddress.getCity() %>" name="<portlet:namespace/>city" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERZIP" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="addressZip1" value="<%=selecteUserAddress.getZip() %>" name="<portlet:namespace/>zip" />
				</div>
			</div>
			<%
                String[] locales = PropsValues.LOCALES;
            %>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                           <alepo-core:message key="SYSUSERLANGUAGE" />
                    </label>
				</div>
				<div class="row">
					<select id="systemUserLanguage" name="<portlet:namespace/>language">
                           <%for(String loc:locales){ 
                              String selected = "";
                              if(loc.equals(selectedUser.getLanguageId())){
                              	selected = "selected=selected";
                              }
                              %>
                           <option <%=selected %> value="<%=LocaleUtil.fromLanguageId(loc) %>"><%=LocaleUtil.fromLanguageId(loc).getDisplayLanguage() %></option>
                           <%} %>
                    </select>
				</div>
			</div>
			<% if(!defaultValues.isEmpty()) {%>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SOURCE" />
                    </label>
				</div>
				<div class="row">
					<select id="sourceChannel" name="<portlet:namespace/>source">
                           <%
      		                for(String sourceOption: defaultValues){%>
                          <option value="<%=sourceOption%>" <%=source.equalsIgnoreCase(sourceOption)?"selected=selected":"" %> ><%=sourceOption %></option>	
                           <%} %>
                    </select>
				</div>
			</div>
			<%}%>
			<input type="hidden" value="1" name="<portlet:namespace/>addressesIndexes">			
            <input type="hidden" value="true" name="<portlet:namespace/>addressMailing1">
            <input type="hidden" value="<%=selecteUserAddress.getAddressId() %>" name="<portlet:namespace/>addressId1">
            <input type="hidden" value="1,2,3" name="<portlet:namespace/>phonesIndexes">
            <%
            if(!StringUtils.isEmpty(affiliateUser)) {
            %>
                <input type="hidden" name="<portlet:namespace/>affiliateIndex"/>
            <%
            }
            %>
            <%
                  //List<ListType> addressTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.ADDRESS);
           	      //Constant ADDRESS is removed from com.liferay.portal.model.impl.ListTypeImpl so direct value has been used here.
                  List<ListType> addressTypes = ListTypeServiceUtil.getListTypes("com.liferay.portal.kernel.model.Contact.address");
                  	for (ListType suffix : addressTypes) {
                  	if(suffix.getName().equalsIgnoreCase("business")){	
            %>
            <input id="addressTypeId1" type="hidden" value="<%=suffix.getListTypeId() %>" name="<portlet:namespace/>addressTypeId1">
            <% }} %>
		</div>
        <customfields:customfields entity="SystemUserExtended" recordId="<%=String.valueOf(extendedUser.getUserId())%>" />
	</div>
	<div class="actions alepo-card-footer mx-2">
			<%if(createUser){ %>
	        <alepo-core:submit class="save-button" languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return saveCustomerForm();" dependson="save"/>
	     <!--    <input class="reset-button" onclick="resetFormLater()" type="reset" value="<liferay-ui:message key="RESET" />">  -->
        <%}else{ %>
          	<alepo-core:submit class="save-button" languageKey="UPDATE" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return saveCustomerForm();" dependson="update"/>
        <% }%>
			 <button type="button" class="cancel-button" onclick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL"/>
			</button>
      </div>
      <input  type="hidden" value="<%=selectedUser.getUserId() %>" name="<portlet:namespace/>p_u_i_d">
	</div>
</form>
</div>
		
<script type="text/javascript">
// Initialize dropdowns when document is ready
$(document).ready(function() {
    // Cache jQuery selectors
    var countrySelect = $('#<portlet:namespace/>addressCountryId1');
    var regionSelect = $('#<portlet:namespace/>addressRegionId1');
    var countryNameInput = $('#<portlet:namespace/>countryName');
    var stateNameInput = $('#<portlet:namespace/>stateName');

    // Handle country change
    countrySelect.on('change', function() {
        var selectedOption = $(this).find('option:selected');
        countryNameInput.val(selectedOption.text());

        // Reset region dropdown
        regionSelect.empty().append('<option value="">-- Select --</option>');
        stateNameInput.val('');

        var countryId = $(this).val();
        if (countryId) {
            // Load regions for the selected country
            Liferay.Service(
                '/region/get-regions',
                {
                    countryId: parseInt(countryId),
                    active: true
                },
                function(regions) {
                    if (regions && regions.length > 0) {
                        regions.forEach(function(region) {
                            if (region.active) {
                                $('<option>')
                                    .val(region.regionId)
                                    .text(region.name)
                                    .appendTo(regionSelect);
                            }
                        });

                        // Set the previously selected region if it exists
                        var selectedRegionId = '<%= selecteUserAddress.getRegionId() %>';
                        if (selectedRegionId > 0) {
                            regionSelect.val(selectedRegionId);
                            var selectedRegionText = regionSelect.find('option:selected').text();
                            stateNameInput.val(selectedRegionText);
                        }
                    }
                }
            );
        }
    });

    // Handle region change
    regionSelect.on('change', function() {
        var selectedOption = $(this).find('option:selected');
        stateNameInput.val(selectedOption.text() || '');
    });

    // Trigger initial country change if a country is selected
    if (countrySelect.val()) {
        countrySelect.trigger('change');
    }
});

// Add the missing showHideIPRange function
function showHideIPRange(ipCriteria, ipBindingSettings) {
    if (ipBindingSettings == '2') {
        if (ipCriteria == 'STATICIP') {
            $('#ipstaticval').show();
            $('#ipfromval').hide();
            $('#iptoval').hide();
        } else if (ipCriteria == 'IPRANGE') {
            $('#ipstaticval').hide();
            $('#ipfromval').show();
            $('#iptoval').show();
        }
    } else {
        $('#ipstaticval').hide();
        $('#ipfromval').hide();
        $('#iptoval').hide();
    }
}

// Initialize IP binding settings
$(document).ready(function() {
    var ipCriteria = $('#ipcriteria').val();
    var ipBindingSettings = $('#ipBindingSettings').val();
    showHideIPRange(ipCriteria, ipBindingSettings);
    
    // Handle IP criteria change
    $('#ipcriteria').on('change', function() {
        showHideIPRange($(this).val(), $('#ipBindingSettings').val());
    });
    
    // Handle IP binding settings change
    $('#ipBindingSettings').on('change', function() {
        showHideIPRange($('#ipcriteria').val(), $(this).val());
    });
});

var isAffiliateLoggedIn='<%=isAffiliateLoggedIn %>';
function resetFormLater(){
	setTimeout(function(){
		try{	    	
			$('input.multiSelect', "#alepo-agentdetails-fm").each(function(){
	    		$(this).next(".multiSelectOptions").multiSelectUpdateSelected({ oneOrMoreSelected: '*',showTooltip:true,noneSelected :'Select options'  });
	    		
	    	});
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','<portlet:namespace/>liferayRoleId');
		}catch(e){
			
		}		
	},300);
	
};
	$(document).ready(function() {
		var affIndex = '<%=affiliateUser%>';
		var hideRole = '<%=hideRole%>';
		if((affIndex != null) && (affIndex != "") && (affIndex != 0)) {
			$("[name=<portlet:namespace/>affiliateIndex]").val(affIndex);
		}
		 <% if(createUser){%>
			 makeAjaxSubmit('alepo-agentdetails-fm', true, true);	
		 <% }else{%>	
			 makeAjaxSubmit('alepo-agentdetails-fm', false, true);	
		 <% }%>	
		<% if(myAccount){%>
			$(".myaccount").hide();
			$(".myaccounthide").hide();
		<% }%>
		if(isAffiliateLoggedIn=='true'){
			$('.departments').css('display','none');
		}
		if(hideRole=='true'){
			$('.roleIdWrapper').css('display','none');
		}
		
		jQuery.validator.addMethod("phoneNumbers", function(value, element,regex) {			
			var filter = /^[0-9-+]+$/;  
			return this.optional(element) || filter.test(value); 
		}, "Invalid Phone Number");		
		jQuery.validator.addClassRules("phoneNumbers", {
			phoneNumbers: true
		});	
		$.validator.messages.regex = 'Enter comma separated IP Addresses';
		 
		 
		$("select[multiple]").each(function(){
			$("[name="+$(this).attr("name")+"_hidden]").attr("class",$(this).attr("class")+" multiselect");
		});
		// Options displayed in comma-separated list	
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		
		
		$("#ipcriteria").change(function(){
			showHideIPRange($(this).val(),$("#ipBindingSettings").val());			
		});	
		
		enableDisableOTP($("#otpSettings").val());
		$("#otpSettings").change(function(){
			enableDisableOTP($(this).val());		
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','<portlet:namespace/>liferayRoleId');				
		})	
		enableDisableIPBINDING($("#ipBindingSettings").val());
		$("#ipBindingSettings").change(function(){
			enableDisableIPBINDING($(this).val());			
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','<portlet:namespace/>liferayRoleId');	
		});
		loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','<portlet:namespace/>liferayRoleId');
		$("[name=<portlet:namespace/>liferayRoleId_Check],.roleIdWrapper .selectAll").click(function(){
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','<portlet:namespace/>liferayRoleId');			
		});
		
		updatePhoneNumbers();
		
		// Initialize multiSelect for departments
		$("#<portlet:namespace/>userGroupsSearchContainerPrimaryKeys").multiSelect({ 
			oneOrMoreSelected: '*',
			showTooltip: true,
			noneSelected: 'Select options',
			selectedList: true,
			selectedText: function(numChecked, numTotal, checkedItems) {
				return numChecked + ' departments selected';
			},
			onSelect: function() {
				updateDepartmentValues();
			},
			onDeselect: function() {
				updateDepartmentValues();
			},
			onCreate: function() {
				// Copy optionval to the generated checkboxes
				var select = $("#<portlet:namespace/>userGroupsSearchContainerPrimaryKeys");
				select.find("option").each(function() {
					var value = $(this).val();
					var optionval = $(this).attr("optionval");
					$(".multiSelectOptions input[value='" + value + "']").attr("optionval", optionval);
				});
				updateDepartmentValues();
			}
		});
		
		// Initial update of department values
		updateDepartmentValues();
	});
	function updatePhoneNumbers()
	{
		if('<%=selectedUserHome.getNumber() %>' == "0") {
			$("#homePhoneNumber").val("");
			$("[name=<portlet:namespace/>phonehome]").val("");
			$("[name=<portlet:namespace/>phoneNumber1]").val("0");
		} else {
			var homePhone = '<%=selectedUserHome.getNumber() %>';
			$("#homePhoneNumber").val(homePhone);
			$("[name=<portlet:namespace/>phonehome]").val(homePhone);
			$("[name=<portlet:namespace/>phoneNumber1]").val(homePhone);
		}
		
		if('<%=selectedUserBusiness.getNumber() %>' == "0") {
			$("#businessPhoneNumber").val("");
			$("[name=<portlet:namespace/>phonework]").val("");
			$("[name=<portlet:namespace/>phoneNumber2]").val("0");
		} else {
			var workPhone = '<%=selectedUserBusiness.getNumber() %>';
			$("#businessPhoneNumber").val(workPhone);
			$("[name=<portlet:namespace/>phonework]").val(workPhone);
			$("[name=<portlet:namespace/>phoneNumber2]").val(workPhone);
		}
	}
	function enableDisableOTP(val){
		if(val=='0'){
			$("#otpMethod").prop("disabled", true);
			$("[name=<portlet:namespace/>otpEnabled]").val("false");
			$("[name=<portlet:namespace/>otpOverrideGroup]").val("false");
		}else if(val=='1'){
			$("#otpMethod").prop("disabled", true);				
			$("[name=<portlet:namespace/>otpEnabled]").val("false");
			$("[name=<portlet:namespace/>otpOverrideGroup]").val("true");
		}else if(val=='2'){
			$("#otpMethod").prop("disabled", false);		
			$("[name=<portlet:namespace/>otpEnabled]").val("true");
			$("[name=<portlet:namespace/>otpOverrideGroup]").val("true");
		}
	}
	function enableDisableIPBINDING(val){
		if(val=='0'){
			$(".ipbidningfield").each(function(){$(this).prop("disabled", true);});
			$("[name=<portlet:namespace/>ipBindingOverrideGroup]").val("false");
		}else if(val=='2'){
			$(".ipbidningfield").each(function(){$(this).prop("disabled", false);});
			$("[name=<portlet:namespace/>ipBindingOverrideGroup]").val("true");			
		}else if(val=='1'){
			$(".ipbidningfield").each(function(){$(this).prop("disabled", true);});
			$("[name=<portlet:namespace/>ipBindingOverrideGroup]").val("true");
		}
		showHideIPRange($("#ipcriteria").val(),val);
	}
	
	 function saveCustomerForm(){
		//update values of multiselect
		$(".populateIpAddress").each(function(){
			if($(this).val()!=""){
				$("[name="+$(this).attr("id")+"]").val("[ip]"+$(this).val());		
			}
		}); 		 
		
		$(".checkboxField").each(function(){
			if($(this).is(":checked")){
				$("[name="+$(this).attr("id")+"]").val("true");	
			}else{
				$("[name="+$(this).attr("id")+"]").val("false");
			}			 
		});
		
		$("[name=<portlet:namespace/>staticIps]").removeAttr("disabled");
		
		// Handle phones - strip formatting before saving
		var homePhone = $.trim($("#homePhoneNumber").val());
		var homePhoneUnformatted = "";
		if (homePhone == "") {
			$("[name=<portlet:namespace/>phoneNumber1]").val("0");
			$("[name=<portlet:namespace/>phonehome]").val("");
		} else {
			// Strip formatting to get digits only
			homePhoneUnformatted = (typeof PhoneFormatter !== 'undefined' && PhoneFormatter.getUnformatted)
				? PhoneFormatter.getUnformatted(homePhone)
				: homePhone.replace(/\D/g, '');
			$("[name=<portlet:namespace/>phoneNumber1]").val(homePhoneUnformatted);
			$("[name=<portlet:namespace/>phonehome]").val(homePhoneUnformatted);
		}

		var workPhone = $.trim($("#businessPhoneNumber").val());
		var workPhoneUnformatted = "";
		if (workPhone == "") {
			$("[name=<portlet:namespace/>phoneNumber2]").val("0");
			$("[name=<portlet:namespace/>phonework]").val("");
		} else {
			// Strip formatting to get digits only
			workPhoneUnformatted = (typeof PhoneFormatter !== 'undefined' && PhoneFormatter.getUnformatted)
				? PhoneFormatter.getUnformatted(workPhone)
				: workPhone.replace(/\D/g, '');
			$("[name=<portlet:namespace/>phoneNumber2]").val(workPhoneUnformatted);
			$("[name=<portlet:namespace/>phonework]").val(workPhoneUnformatted);
		}
		
		// Update country and state names
       var countrySelect = $("#<portlet:namespace/>addressCountryId1")[0];
       var stateSelect = $("#<portlet:namespace/>addressRegionId1")[0];

       if (countrySelect && countrySelect.selectedIndex > 0) {
           var selectedCountry = countrySelect.options[countrySelect.selectedIndex];
           if (selectedCountry && selectedCountry.text !== "-- Select --") {
               $("#<portlet:namespace/>countryName").val(selectedCountry.text);
           }
       }

       if (stateSelect && stateSelect.selectedIndex > 0) {
           var selectedState = stateSelect.options[stateSelect.selectedIndex];
           if (selectedState && selectedState.text !== "-- Select --") {
               $("#<portlet:namespace/>stateName").val(selectedState.text);
           }
       }

		// Final update of department values before submit
		updateDepartmentValues();
		
		return true;
	}

  	function onSuccessExecute(data)
	{
		$("[type=password]").each(function(){
			$(this).val("");				
		});
		enableDisableOTP($("#otpSettings").val());
		enableDisableIPBINDING($("#ipBindingSettings").val());
		if(!$("#<portlet:namespace/>userLockout").is(":checked")){
			 $(".lockoutdiv").hide();
		 }
	}
    
  	function loadOTPAndIPBindingMessage(userIndex,fieldName)
  	{	 	  
		var roleArray = []; 
		roleArray = $("[name="+fieldName+"]").val().split(",");
		$("#otpmethodnotification").html('');
		$("#ipbidningmethodnotification").html('');
		if(roleArray!="" && roleArray.length > 0)
		{		
			$.ajax({
				url:  '<%=actionURL2%>',
				type: 'POST',
				dataType: 'json',
				data : {'userindex':userIndex,'roleIds':roleArray},				
				success:    function(dataObj)
				{
					var data = dataObj.entity;
					if($("#otpSettings").val() == 0)
					{
						if(data.OtpEnabled == "true")
						{
							//$("#otpmethodnotification").html('<span class="portlet-msg-success" style="margin:0px;">Role level OTP settings is Enabled, OTP method is '+data.OtpMethods+'</span>');
						}
						else
						{
							//$("#otpmethodnotification").html('<span class="portlet-msg-success" style="margin:0px;">Role level OTP is not configured</span>');
						}
					}
					if($("#ipBindingSettings").val() == 0)
					{
						if(data.IpBindingEnabled == "true")
						{
							var address = "";
							var IpBindingMethods = data.IpBindingMethods;
							IpBindingMethods = IpBindingMethods.replace("{","");
							IpBindingMethods = IpBindingMethods.replace("}","");
							var ipranges = IpBindingMethods.split(",");						 
							for(var i = 0; i < ipranges.length; i++)
								{								 		  
								var ipvalues = ipranges[i].split("=");							 
								if(address == "")
								{
									address+= ipvalues[1].replace(new RegExp(":", 'g'), ",");
								}
								else
								{
									address+= ", "+ipvalues[1].replace(new RegExp(":", 'g'), ",");;
								}
							}
							//$("#ipbidningmethodnotification").html('<span class="portlet-msg-success" style="margin:0px;">Role Level IP Binding is Enabled, Allowed IP addresses are ['+address+']</span>');
					  	}
					  	else
						{
							//$("#ipbidningmethodnotification").html('<span class="portlet-msg-success" style="margin:0px;">Role level IP Binding is not configured</span>');
						}					  
				  	}	
				}
			});		 
		}
	}

	function updateDepartmentValues() {
		var selectedNames = [];
		
		// Get selected department names from the rendered checkboxes
		$(".multiSelectOptions label.checked input[type='checkbox']").not('.selectAll').each(function() {
			var optionval = $(this).attr('optionval');
			if (optionval) {
				selectedNames.push(optionval);
			}
		});
		
		// Set the department names
		$("[name='<portlet:namespace/>department']").val(selectedNames.join(","));
	}
</script>
<style type="text/css">
	#otpmethodnotification .portlet-msg-success,#ipbidningmethodnotification .portlet-msg-success{
		background:#D9EDF7;
		border-color:#BCE8F1;
		color:#336699;
		padding:6px;
	}
	.floatleftdiv{
		float:left;		
	}
</style>

<input type="hidden" name="<portlet:namespace/>addressTypeId1" value="<%=addressTypes.get(0).getListTypeId() %>" />
<input type="hidden" name="<portlet:namespace/>addressPrimary1" value="1" />
<input type="hidden" name="<portlet:namespace/>addressMailing1" value="1" />

<aui:script>
$(document).ready(function() {
    // SBN-1222: Initialize phone formatter on form load
    if (typeof PhoneFormatter !== 'undefined' && PhoneFormatter.init) {
        console.log('SBN-1222: Initializing phone formatter with country: ' + window.tenantCountryISO);
        PhoneFormatter.init('.phone-format');
    } else {
        console.warn('SBN-1222: PhoneFormatter not available');
    }

    // Cache jQuery selectors
    var countrySelect = $('#<portlet:namespace/>addressCountryId1');
    var regionSelect = $('#<portlet:namespace/>addressRegionId1');
    var countryNameInput = $('#<portlet:namespace/>countryName');
    var stateNameInput = $('#<portlet:namespace/>stateName');

    // Handle country change
    countrySelect.on('change', function() {
        var selectedOption = $(this).find('option:selected');
        countryNameInput.val(selectedOption.text());
        
        // Reset region dropdown
        regionSelect.empty().append('<option value="">-- Select --</option>');
        stateNameInput.val('');
        
        var countryId = $(this).val();
        if (countryId) {
            Liferay.Service(
                '/region/get-regions',
                {
                    countryId: parseInt(countryId),
                    active: true
                },
                function(regions) {
                    if (regions && regions.length > 0) {
                        regions.forEach(function(region) {
                            if (region.active) {
                                $('<option>')
                                    .val(region.regionId)
                                    .text(region.name)
                                    .appendTo(regionSelect);
                            }
                        });
                        
                        // Set the previously selected region if it exists
                        var selectedRegionId = '<%= selecteUserAddress.getRegionId() %>';
                        if (selectedRegionId > 0) {
                            regionSelect.val(selectedRegionId);
                            var selectedRegionText = regionSelect.find('option:selected').text();
                            stateNameInput.val(selectedRegionText);
                        }
                    }
                }
            );
        }
    });
    
    // Handle region change
    regionSelect.on('change', function() {
        var selectedOption = $(this).find('option:selected');
        stateNameInput.val(selectedOption.text() || '');
    });
    
    // Trigger initial country change if a country is selected
    if (countrySelect.val()) {
        countrySelect.trigger('change');
    }
});

// Add the missing showHideIPRange function
function showHideIPRange(ipCriteria, ipBindingSettings) {
    if (ipBindingSettings == '2') {
        if (ipCriteria == 'STATICIP') {
            $('#ipstaticval').show();
            $('#ipfromval').hide();
            $('#iptoval').hide();
        } else if (ipCriteria == 'IPRANGE') {
            $('#ipstaticval').hide();
            $('#ipfromval').show();
            $('#iptoval').show();
        }
    } else {
        $('#ipstaticval').hide();
        $('#ipfromval').hide();
        $('#iptoval').hide();
    }
}

// Initialize IP binding settings
$(document).ready(function() {
    var ipCriteria = $('#ipcriteria').val();
    var ipBindingSettings = $('#ipBindingSettings').val();
    showHideIPRange(ipCriteria, ipBindingSettings);
    
    // Handle IP criteria change
    $('#ipcriteria').on('change', function() {
        showHideIPRange($(this).val(), $('#ipBindingSettings').val());
    });
    
    // Handle IP binding settings change
    $('#ipBindingSettings').on('change', function() {
        showHideIPRange($('#ipcriteria').val(), $(this).val());
    });
});
</aui:script>

