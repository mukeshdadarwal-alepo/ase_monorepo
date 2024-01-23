<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="com.liferay.portlet.usergroupsadmin.search.UserGroupDisplayTerms"%>
<%@page import="com.liferay.portlet.usersadmin.search.GroupSearchTerms"%>
<%@page import="com.liferay.portlet.usergroupsadmin.search.UserGroupSearch"%>
<%@page import="com.liferay.portlet.usersadmin.search.GroupSearch"%>
<%@page import="com.liferay.portal.kernel.dao.search.SearchContainer"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.model.impl.ListTypeImpl"%>
<%@page import="com.liferay.portal.kernel.util.LocaleUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.util.PropsValues"%>
<%@page import="com.liferay.portal.service.*"%>
<%@page import="com.liferay.portal.model.*"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.se.taglib.util.RoleBasedAccessUtility"%>
<%@page import="com.alepo.se.extension.model.SystemUserExtended"%>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>
<%@page import="com.alepo.se.administrator.utils.CommonUtils"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%@page import="com.liferay.portal.kernel.model.Contact"%>
<%@page import="com.liferay.portal.kernel.model.Address"%>
<%@page import="com.liferay.portal.kernel.model.Phone"%>
<%@page import="com.liferay.portal.kernel.model.Group"%>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%@page import="com.liferay.portal.kernel.model.Address"%>
<%@page import="com.liferay.portal.kernel.model.PasswordPolicy"%>
<%@page import="com.liferay.portal.kernel.model.ListType"%>
<%@page import="com.liferay.portal.kernel.model.User" %>
<%@page import="com.alepo.se.taglib.util.LiferayExtensionHelper" %>
<%@ include file="../init.jsp" %>

<%	
	String affiliateUser = ParamUtil.getString(renderRequest, "affiliateIndex");
	String affiliateType = ParamUtil.getString(renderRequest, "affiliateType");
	String adminRole="";
	//
	boolean isAffiliateLoggedIn= LiferayExtensionHelper.getLoggedInAffiliateIndex()>0?true:false;
	boolean isAffiliateAdminLoggedIn=false;
	RoleBasedAccessUtility rbaInstance = RoleBasedAccessUtility.getInstance();
	Map<String, Long> applicationRoleMap = rbaInstance.getApplicationRoleMap(user.getUserId());
    Map<String, Long> affiliateRolesMap =  rbaInstance.getAffiliateAdminRoleIdNameMap();
	boolean hideRole=false;
	List<String> allowedRoleIdList = new ArrayList<String>();
    for (String roleId : affiliateRolesMap.keySet()) 
    {
		if(applicationRoleMap.containsKey(roleId))
		{
			applicationRoleMap.remove(roleId);
		}
	}
    
	try
	{
	        applicationRoleMap.clear();
	        adminRole=SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PartnerTypeRoleMap", affiliateType);
			Role role=RoleLocalServiceUtil.getRole(CompanyThreadLocal.getCompanyId(), adminRole);
			rbaInstance.getChildRoleByParentRole(role.getName(), applicationRoleMap);
			
			if( isAffiliateLoggedIn){
		        applicationRoleMap.remove(adminRole);
			}
			
			for (Map.Entry<String, Long> entry : applicationRoleMap.entrySet()) {
				Long val = entry.getValue();
				allowedRoleIdList.add(val.toString());
			}
	}
	catch (Exception e)
	{
	    
	}
	
	String pName = "liferayusers_WAR_liferayextension"; 
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL actionURL3 = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);
	actionURL3.setParameter("ENTITY", SystemUserExtended.class.getName());
	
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
	Phone selecteUserMobile = null;
	Phone selecteUserHome = null;
	Phone selecteUserBusiness = null;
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
						selecteUserMobile = phone;
					}
					if(phoneListType.getName().equalsIgnoreCase("business")){
						selecteUserBusiness = phone;					
					}
					if(phoneListType.getName().equalsIgnoreCase("personal")){
						selecteUserHome = phone;
					}
				}
			}
			
		}catch(Exception ex){
			selecteUserMobile = selecteUserHome = selecteUserBusiness = PhoneLocalServiceUtil.createPhone(0);	
		}
		if(selecteUserMobile == null){
			selecteUserMobile = PhoneLocalServiceUtil.createPhone(0);
		}
		if(selecteUserHome == null){
			selecteUserHome = PhoneLocalServiceUtil.createPhone(0);
		}
		if(selecteUserBusiness == null){
			selecteUserBusiness = PhoneLocalServiceUtil.createPhone(0);
		}
	}else{
		selectedUser = UserLocalServiceUtil.createUser(0);
		extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(selectedUser.getUserId());
		selecteUserAddress = AddressLocalServiceUtil.createAddress(0);
		selecteUserMobile =selecteUserHome =selecteUserBusiness= PhoneLocalServiceUtil.createPhone(0);		
	}
	if(createUser){
		actionURL3.setParameter("CMD", "processCreate");
	}else{
		actionURL3.setParameter("CMD", "processUpdate");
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
<form id="alepo-agentdetails-fm" name="_<%= pName %>_fm" action="<%= actionURL3 %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="SYSTEM_USER_LOGIN_DETAILS" /></h4>
  	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2">
				<div class="row">
					<label> <alepo-core:message key="SYSUSERUSERID" /> <font color="red">*</font>  </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserScreenName"    name="_<%= pName %>_screenName" <%=createUser?"":"readonly=readonly" %> value="<%=selectedUser.getScreenName() %>"  class="required" style="float: left;"   />
                    <liferay-ui:icon-help message="screenname-help" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					 <label><alepo-core:message key="SYSUSEREMAIL" /> <font color="red">*</font> </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserEmail"   name="_<%= pName %>_email" size="30" value="<%=selectedUser.getEmailAddress() %>"  class="email required"    />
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
					<input type="password" id="nasSecretId" name="_<%= pName %>_password" autocomplete="off" class="required" />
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
					<input type="password"  equalTo="#nasSecretId" name="_<%= pName %>_confirmPassword"   autocomplete="off"  id="confirmPasswordId"  class="required" />
				</div>
			</div>
			<% }else{%>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label> <alepo-core:message key="SYSUSERPASSWORD" />  </label>
				</div>
				<div class="row">
					 <a href="#" style="font-weight:bold;" onclick="modalPopup('<liferay-ui:message key="SYSUSERCHANGEPASSWORD"/>','<%=renderURL1 %>','450','330');return false;">
                           <liferay-ui:message key="SYSUSERCHANGEPASSWORD_LINK"/>
                        </a>
				</div>
			</div>
			<% } %>
			<div class="col-md-6 pb-2 myaccount">
				<%
                    List<PasswordPolicy> passwordPolicies = PasswordPolicyLocalServiceUtil.getPasswordPolicies(0,PasswordPolicyLocalServiceUtil.getPasswordPoliciesCount());			
                %>
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERPASSWORDPOLICY" />
                    </label>
				</div>
				<div class="row">
					<select  id="systemUserPasswordPolicy" name="_<%= pName %>_passwordPolicy" class="" >
                           <%for (PasswordPolicy policy : passwordPolicies) {				
                              String selected = "";
                              if(createUser){
                              	if(policy.isDefaultPolicy()){
                              		selected = "selected=selected";
                              	}
                              }else{
                              	if(PasswordPolicyRelLocalServiceUtil.hasPasswordPolicyRel(policy.getPasswordPolicyId(),User.class.getName(),selectedUser.getUserId())){
                              		selected = "selected=selected";
                              	}				
                              }			
                              %>
                           <option <%=selected %> value="<%=policy.getPrimaryKey() %>"><%=policy.getName() %></option>
                           <%} %>
                        </select>
				</div>
			</div>
			<div class="col-md-6 pb-2 myaccount departments">
				<%			
                        PortletURL portletURLGroup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
                    	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
                        portletURLGroup.setParameter("struts_action", "/enterprise_admin/select_user_group");
                        SearchContainer searchContainerGroup =	new UserGroupSearch(renderRequest, portletURLGroup);
                        
                        UserGroupDisplayTerms displayTerms = (UserGroupDisplayTerms)searchContainerGroup.getSearchTerms();
                        LinkedHashMap groupParamsGroup = new LinkedHashMap();
                        int maxUserGroupLimit = 999;
                        List<UserGroup> userGroups  = UserGroupLocalServiceUtil.search(company.getCompanyId(), displayTerms.getName(), displayTerms.getDescription(), groupParamsGroup, false, searchContainerGroup.getStart(), searchContainerGroup.getEnd(), searchContainerGroup.getOrderByComparator());			
                        				
                        %>
				<div class="row">
					<label>
                           <alepo-core:message key="SYSUSERGROUPS" />
                    </label>
				</div>
				<div class="row input-group" style="max-width: 97%;">
					<select name="_<%= pName %>_userGroupsSearchContainerPrimaryKeys"  id="userGroupsSearchContainerPrimaryKeys" multiple="multiple" class="" style="max-width: 96%;" >
                           <%for (UserGroup group : userGroups) {	
                              String selected = "";
                              if(userDepartementSet.contains(group.getUserGroupId())){
                              	selected = "selected=selected";
                              }
                              %>
                           <option value="<%=group.getUserGroupId() %>" <%=selected %>><%=group.getName() %></option>
                           <%} %>
                    </select>
				</div>
			</div>
			<div class="col-md-6 pb-2 myaccount" style="display: none">
				<%			
                        PortletURL portletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
                    	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
                        portletURL.setParameter("struts_action", "/enterprise_admin/select_community");
                        SearchContainer searchContainer =	new GroupSearch(renderRequest, portletURL);
                        
                        GroupSearchTerms searchTerms = (GroupSearchTerms)searchContainer.getSearchTerms();
                        
                        LinkedHashMap groupParams = new LinkedHashMap();
                        
                        List<Group> groups  = GroupLocalServiceUtil.search(company.getCompanyId(), searchTerms.getName(), searchTerms.getDescription(), groupParams, false, searchContainer.getStart(), searchContainer.getEnd(), searchContainer.getOrderByComparator());			
                %>
				<div class="row">
					<label>
                           <alepo-core:message key="SYSUSERCOMMUNITIES" />
                    </label>
				</div>
				<div class="row">
					<select  id="systemuserCommunities" name="_<%= pName %>_communities" class="" >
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
					<label>
                           <alepo-core:message key="SYSUSERLIFERAYROLEID" />
                           <font color="red">*</font>
                        </label>
				</div>
				<div class="row">
					<div class="roleIdWrapper input-group" id="roleIdWrapperElement" style="max-width: 93%;">
                           <select name="_<%= pName %>_liferayRoleId" class="required mulsel-ht roledrop" id="liferayRoleId" multiple="multiple" required>					
	                              <%	for (String roleName : applicationRoleMap.keySet()) 
	                                 {	
	                                 	String selected = "";
	                                 	if(userRoleSet.contains(applicationRoleMap.get(roleName)))
	                                 	{
	                                 		selected = "selected = selected";
	                                 	}
	                                 %>
	                              	<option value="<%=applicationRoleMap.get(roleName) %>" <%=selected %>><%=roleName %></option>
	                              <%	} %>
                           </select>
                      </div>
				</div>
			</div>
			<div class="col-md-6 pb-2" dependson="firstName">
				<div class="row">
					<label>
                           <alepo-core:message key="FIRSTNAME"  dependson="firstName"/><font color="red">*</font>
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserFirstName" class="required" name="_<%= pName %>_firstName" value="<%=selectedUser.getFirstName() %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERMIDDLENAME" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserMiddleName" name="_<%= pName %>_middleName" value="<%=selectedUser.getMiddleName() %>"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERLASTNAME" dependson="lastname"/><font color="red">*</font>
                    </label>
				</div>
				<div class="row">
					<input type="text" type="text"  class="required" name="_<%= pName %>_lastName" value="<%=selectedUser.getLastName() %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERMOBILE" dependson="phoneNumber3"/> <font color="red">*</font>
                    </label>
				</div>
				<div class="row">
					<input type="text" type="text" name="phoneNumber3"  value="<%=selecteUserMobile.getNumber() %>"  maxlength="16" id="mobile" class="phoneNumbers required"/>
					<%if(!createUser &&  selecteUserMobile.getNumber().isEmpty()){%>
                       	<liferay-ui:icon-help message="phoneNumber3-help" />
                    <%}%>
                    <input type="hidden" name="_<%= pName %>_phoneTypeId3"  value="<%=phoneTypeMap.get("mobile-phone") %>" />
                	<input type="hidden" name="_<%= pName %>_phoneId3"  value="<%=selecteUserMobile.getPhoneId() %>" />
                    <input type="hidden" name="_<%= pName %>_phoneExtension3"  value="0" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERPHONEHOME" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="homePhoneNumber" name="homePhoneNumber" value="<%=selecteUserHome.getNumber() %>"  maxlength="16" class="" />
                    <input type="hidden" name="phoneNumber1"  value="<%=selecteUserHome.getNumber() %>"  maxlength="16"/>
                    <input type="hidden" name="_<%= pName %>_phoneTypeId1"  value="<%=phoneTypeMap.get("personal") %>" />
                    <input type="hidden" name="_<%= pName %>_phoneId1"  value="<%=selecteUserHome.getPhoneId() %>" />
                    <input type="hidden" name="_<%= pName %>_phoneExtension1"  value="0" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERPHONEWORK" />
                    </label>
				</div>
				<div class="row">
					<input  type="text" id="businessPhoneNumber" name="businessPhoneNumber" value="<%=selecteUserBusiness.getNumber() %>" maxlength="16" class="phoneNumbers" />
                        <input type="hidden" name="_<%= pName %>_phoneNumber2" id="systemUserPhoneNumber2" value="<%=selecteUserBusiness.getNumber() %>" maxlength="16" id="phonework" class="phoneNumbers"/>
                        <input type="hidden" name="_<%= pName %>_phoneTypeId2"  value="<%=phoneTypeMap.get("business") %>" />
                        <input type="hidden" name="_<%= pName %>_phoneId2"  value="<%=selecteUserBusiness.getPhoneId() %>" />
                        <input type="hidden" name="_<%= pName %>_phoneExtension2"  value="0" />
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
                        <input type="hidden" name="_<%= pName %>_userActive" value="" />
                        <input type="checkbox" id="_<%= pName %>_userActive" value="true" <%=checked %> class="checkboxField"    />
                        <label>
                        <alepo-core:message key="SYSUSERUSERACTIVE" />
                    </label>
                    </div>
					<div class=" lockoutdiv" >
                           <% if(!createUser){ %>
	                           <% if(selectedUser.isLockout()){ %>
	                           <input type="hidden" name="_<%= pName %>_userLockout" value="" />
	                           <input type="checkbox" id="_<%= pName %>_userLockout" value="true" <%=selectedUser.isLockout()?"checked=checked":""%> class="checkboxField"    />
	                           <label>
	                              <alepo-core:message key="SYSUSERUSERUNLOCKUSER" />
	                           </label>
	                           <% } %>
                           <% } %>
                    </div>
					<div style="clear:both"></div>
				</div>
			</div>
			<div class="col-md-6 pb-2 myaccountHide">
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
					<input type="hidden" name="_<%= pName %>_otpEnabled" value="<%=extendedUser.getOtpEnabled()%>" />
					<input type="hidden" name="_<%= pName %>_otpOverrideGroup" value="<%=extendedUser.getOtpOverrideGroup()%>" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
						   <alepo-core:message key="OTPMETHOD" />
					</label>
				</div>
				<div class="row">
					<select  name="_<%= pName %>_otpMethod" id="otpMethod"  >
						   <option value="SMS" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("SMS")?"selected=selected":"" %>>SMS</option>
						   <option value="EMAIL" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("EMAIL")?"selected=selected":"" %>>EMAIL</option>
						   <option value="BOTH" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("BOTH")?"selected=selected":"" %>>BOTH (SMS & EMAIL)</option>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2 class="myaccountHide"">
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
					<input type="hidden" name="_<%= pName %>_ipBindingOverrideGroup" value="<%=extendedUser.getIpBindingOverrideGroup()%>" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGTYPE" />
					</label>
				</div>
				<div class="row">
					<select  id="ipcriteria" name="_<%= pName %>_ipBindingType" class=" ipbidningfield">
						   <option value="STATICIP" <%=GetterUtil.getString( extendedUser.getIpBindingType()).equals("STATICIP")?"selected=selected":"" %>>
							  <liferay-ui:message key="STATICIP" />
						   </option>
						   <option value="IPRANGE" <%=GetterUtil.getString( extendedUser.getIpBindingType()).equals("IPRANGE")?"selected=selected":"" %>>
							  <liferay-ui:message key="IPRANGE" />
						   </option>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2"  id="ipstaticval">
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGSTATICIPS" />
						   <span id="staticIps"></span>
					</label>
				</div>
				<div class="row">
					<textarea class="RegularExpression ipbidningfield" id="systemUserStaticIp" expression="^((((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\,?)*)-?)*$" name="_<%= pName %>_staticIps" maxchars="500"><%=extendedUser.getStaticIps() %> </textarea>
				</div>
			</div>
			<div class="col-md-6 pb-2" id="ipfromval">
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGFROM" />
						   <span id="ipBindingFrom"></span>
					</label>
				</div>
				<div class="row">
					<input type="text"  name="_<%= pName %>_ipBindingFromField" value="<%=extendedUser.getIpBindingFrom()==0?"":CommonUtils.getInstance().convertIpToString(extendedUser.getIpBindingFrom()) %>" class="ipAddress populateIpAddress ipbidningfield required"  id="_<%= pName %>_ipBindingFrom"   />
					<input type="hidden" name="_<%= pName %>_ipBindingFrom" value="" />
				</div>
			</div>
			<div class="col-md-6 pb-2" id="iptoval">
				<div class="row">
					<label>
						   <alepo-core:message key="IPBINDINGTO" />
						   <span id="ipBindingTo"></span>
					</label>
				</div>
				<div class="row">
					<input type="text"  class="ipAddress populateIpAddress ipbidningfield required" name="_<%= pName %>_ipBindingToIdField" value="<%=extendedUser.getIpBindingTo()==0?"":CommonUtils.getInstance().convertIpToString(extendedUser.getIpBindingTo()) %>" id="_<%= pName %>_ipBindingTo"    />	 
					<input type="hidden" name="_<%= pName %>_ipBindingTo" value="" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                          <alepo-core:message key="SYSUSERADDRESS1" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUserAddressStreet1" value="<%=selecteUserAddress.getStreet1() %>" name="_<%= pName %>_addressStreet1_1"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                          <alepo-core:message key="SYSUSERADDRESS2" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="systemUseraddressStreet2" value="<%=selecteUserAddress.getStreet2() %>" name="_<%= pName %>_addressStreet2_1"/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERCOUNTRY" />
                    </label>
				</div>
				<div class="row">
					<select name="_<%= pName %>_addressCountryId1" id="_<%= pName %>_addressCountryId1">
                           <option value="">-- Select --</option>
                    </select>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERSTATE" />
                    </label>
				</div>
				<div class="row">
					 <select id="_<%= pName %>_addressRegionId1"   name="_<%= pName %>_addressRegionId1"></select>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERCITY" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="addressCity1" value="<%=selecteUserAddress.getCity() %>" name="_<%= pName %>_addressCity1"    />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label>
                        <alepo-core:message key="SYSUSERZIP" />
                    </label>
				</div>
				<div class="row">
					<input type="text" id="addressZip1" value="<%=selecteUserAddress.getZip() %>" name="_<%= pName %>_addressZip1" />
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
					<select id="systemUserLanguage" name="_<%= pName %>_language">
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
					<select id="sourceChannel" name="_<%= pName %>_source">
                           <%
      		                for(String sourceOption: defaultValues){%>
                          <option value="<%=sourceOption%>" <%=source.equalsIgnoreCase(sourceOption)?"selected=selected":"" %> ><%=sourceOption %></option>	
                           <%} %>
                    </select>
				</div>
			</div>
			<%}%>
			<input type="hidden" value="1" name="_<%= pName %>_addressesIndexes">			
            <input type="hidden" value="true" name="_<%= pName %>_addressMailing1">
            <input type="hidden" value="<%=selecteUserAddress.getAddressId() %>" name="_<%= pName %>_addressId1">
            <input type="hidden" value="1,2,3" name="_<%= pName %>_phonesIndexes">
            <input type="hidden" name="_<%= pName %>_affiliateIndex"/>
			<%
                  //List<ListType> addressTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.ADDRESS);
           	      //Constant ADDRESS is removed from com.liferay.portal.model.impl.ListTypeImpl so direct value has been used here.
                  List<ListType> addressTypes = ListTypeServiceUtil.getListTypes("com.liferay.portal.kernel.model.Contact.address");
                  	for (ListType suffix : addressTypes) {
                  	if(suffix.getName().equalsIgnoreCase("business")){	
            %>
            <input id="addressTypeId1" type="hidden" value="<%=suffix.getListTypeId() %>" name="_<%= pName %>_addressTypeId1">
            <% }} %>
		</div>
        <customfields:customfields entity="SystemUserExtended" recordId="<%=String.valueOf(extendedUser.getUserId())%>" />
	</div>
	<div class="actions alepo-card-footer p-3 mx-2">
			<%if(createUser){ %>
	        <alepo-core:submit class="save-button" languageKey="SAVE" onclick="return saveCustomerForm();" dependson="save"/>
	     <!--    <input class="reset-button" onclick="resetFormLater()" type="reset" value="<liferay-ui:message key="RESET" />">  -->
        <%}else{ %>
          	<alepo-core:submit class="save-button" languageKey="UPDATE" onclick="return saveCustomerForm();" dependson="update"/>
        <% }%>
         	<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="location.href='<%=renderURL.toString()%>'">
      </div>
      <input  type="hidden" value="<%=selectedUser.getUserId() %>" name="_<%= pName %>_p_u_i_d">
	</div>
</form>
</div>
		
<script type="text/javascript">
         jQuery(
         	function () {
         		new Liferay.DynamicSelect(
         			[
         				{
         					select: "_<%= pName %>_addressCountryId1",
         					selectId: "countryId",
         					selectDesc: "name",
         					selectVal: "<%=selecteUserAddress.getCountryId() %>",
         					selectData: Liferay.Address.getCountries
         				},
         				{
         					select: "_<%= pName %>_addressRegionId1",
         					selectId: "regionId",
         					selectDesc: "name",
         					selectVal: "<%=selecteUserAddress.getRegionId() %>",
         					selectData: Liferay.Address.getRegions
         				}
         			]
         		);
         	}
         );
</script>

<script type="text/javascript">
var isAffiliateLoggedIn='<%=isAffiliateLoggedIn %>';
var isMessageDisplayed = false;
function resetFormLater(){
	setTimeout(function(){
		try{	    	
			$('input.multiSelect', "#alepo-agentdetails-fm").each(function(){
	    		$(this).next(".multiSelectOptions").multiSelectUpdateSelected({ oneOrMoreSelected: '*',showTooltip:true,noneSelected :'Select options'  });
	    		
	    	});
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','_<%= pName %>_liferayRoleId');
		}catch(e){
			
		}		
	},300);
	
};
	$(document).ready(function() {
		var affIndex = '<%=affiliateUser%>';
		var hideRole = '<%=hideRole%>';
		if((affIndex != null) && (affIndex != "") && (affIndex != 0)) {
			$("[name=_<%= pName %>_affiliateIndex]").val(affIndex);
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
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','_<%= pName %>_liferayRoleId');				
		})	
		enableDisableIPBINDING($("#ipBindingSettings").val());
		$("#ipBindingSettings").change(function(){
			enableDisableIPBINDING($(this).val());			
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','_<%= pName %>_liferayRoleId');	
		});
		loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','_<%= pName %>_liferayRoleId');
		$("[name=_<%= pName %>_liferayRoleId_Check],.roleIdWrapper .selectAll").click(function(){
			loadOTPAndIPBindingMessage('<%=selectedUser.getUserId()%>','_<%= pName %>_liferayRoleId');			
		});
		
		updatePhoneNumbers();
	});

	function updatePhoneNumbers()
	{
		if('<%=selecteUserHome.getNumber() %>' == "0")
			{
				$("#homePhoneNumber").val("");
			}
		else{
				$("#homePhoneNumber").val('<%=selecteUserHome.getNumber() %>');
			}
		if('<%=selecteUserBusiness.getNumber() %>' == "0")
			{
				$("#businessPhoneNumber").val("");
			}
		else{
				$("#businessPhoneNumber").val('<%=selecteUserBusiness.getNumber() %>');
			}
	}
	function enableDisableOTP(val){
		if(val=='0'){
			$("#otpMethod").prop("disabled", true);
			$("[name=_<%= pName %>_otpEnabled]").val("false");
			$("[name=_<%= pName %>_otpOverrideGroup]").val("false");
		}else if(val=='1'){
			$("#otpMethod").prop("disabled", true);				
			$("[name=_<%= pName %>_otpEnabled]").val("false");
			$("[name=_<%= pName %>_otpOverrideGroup]").val("true");
		}else if(val=='2'){
			$("#otpMethod").prop("disabled", false);		
			$("[name=_<%= pName %>_otpEnabled]").val("true");
			$("[name=_<%= pName %>_otpOverrideGroup]").val("true");
		}
	}
	function enableDisableIPBINDING(val){
		if(val=='0'){
			$(".ipbidningfield").each(function(){$(this).prop("disabled", true);});
			$("[name=_<%= pName %>_ipBindingOverrideGroup]").val("false");
		}else if(val=='2'){
			$(".ipbidningfield").each(function(){$(this).prop("disabled", false);});
			$("[name=_<%= pName %>_ipBindingOverrideGroup]").val("true");			
		}else if(val=='1'){
			$(".ipbidningfield").each(function(){$(this).prop("disabled", true);});
			$("[name=_<%= pName %>_ipBindingOverrideGroup]").val("true");
		}
		showHideIPRange($("#ipcriteria").val(),val);
	}
	function showHideIPRange(val,enableDisabelFlag){
		    $("#ipBindingTo,#ipBindingFrom,#staticIps").html("");	
			$("[name=_<%= pName %>_ipBindingFrom],[name=_<%= pName %>_ipBindingTo],[name=_<%= pName %>_staticIps]").removeClass("required");	
			if(val == 'STATICIP'){
				$("#ipstaticval").show();
				$("#iptoval").hide();
				$("#ipfromval").hide();
				if(enableDisabelFlag=='2'){
					$("#staticIps").html("<font color=\"red\">*</font>");
					$("[name=_<%= pName %>_staticIps]").addClass("required");
				}
			}else{
				$("#ipstaticval").hide();
				$("#iptoval").show();
				$("#ipfromval").show();
				if(enableDisabelFlag=='2'){
					$("#ipBindingTo,#ipBindingFrom").html("<font color=\"red\">*</font>");
					$("[name=_<%= pName %>_ipBindingFrom],[name=_<%= pName %>_ipBindingTo]").addClass("required");
				}
			}
			if(enableDisabelFlag!='2'){
				$("[name=_<%= pName %>_staticIps]").val("");
				$("[name=_<%= pName %>_ipBindingFromField]").val("");
				$("[name=_<%= pName %>_ipBindingToIdField]").val("");
			}
	}
	function isBoxesChecked(){
	    return $('#roleIdWrapperElement input[type="checkbox"]').is(":checked");
	}
	function updateLabel(){
			let isChecked = isBoxesChecked();
			var divWrapper = $("#roleIdWrapperElement");
		    var inputWrapper = $("#_liferayusers_WAR_liferayextension_liferayRoleId_display");
		    if (!isChecked) {
		        if (!isMessageDisplayed) {
		          var requiredMessage = divWrapper.next("label");
		          if (requiredMessage.length) {
		            requiredMessage.remove();
		          }
		          requiredMessage = $("<label/>", {
		            text: "This field is required",
		            style: "color: #da1414; font-weight: 600; margin-top: 0.25rem;"
		          });
		          divWrapper.after(requiredMessage);
		          inputWrapper.focus();
		          inputWrapper[0].scrollIntoView({ behavior: "smooth", block: "center" });
		          isMessageDisplayed = true;
		        }
		      } else {
		        var requiredMessage = divWrapper.next("label");
		        if (requiredMessage.length) {
		          requiredMessage.remove();
		        }
		        isMessageDisplayed = false;
		      }
			return isChecked;
		}
	 function saveCustomerForm(){
		 
		var entered = $(".roledrop").val();

		let allowed = [];
		<% for (int i = 0; i < allowedRoleIdList.size(); i++) { %>
				allowed.push("" + <%= allowedRoleIdList.get(i) %>);
		<% } %>

		if (entered && allowed) {
			var enteredArr= entered.split(",");
			let newArr = [];
			
			for (var i = 0; i < enteredArr.length; i++) {
				newArr.push(""+enteredArr[i]);
			}
			let isValid = true;
			for (var i = 0; i < newArr.length; i++) {
				if (!allowed.includes(newArr[i])) {
					isValid = false;
				}
			}
			
			if (!isValid) {
				alert("You have selected incorrect role(s) for the user. Please select valid roles from dropdown list");
				return false;
			} 
			
		}	
	 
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
		 $("[name=_<%= pName %>_staticIps]").removeAttr("disabled");
		 //set phoneindexes
		 var phoneIndexes = [];

		if ($.trim($("#homePhoneNumber").val()) == "") {
			$("[name=phoneNumber1]").val("0");

		} else {
			$("[name=phoneNumber1]").val($("#homePhoneNumber").val());
		}
		phoneIndexes.push("1");
		
		if ($.trim($("#businessPhoneNumber").val()) == "") {
			$("[name=_<%= pName %>_phoneNumber2]").val("0");
	 	} else {
			$("[name=_<%= pName %>_phoneNumber2]").val($("#businessPhoneNumber").val());
		}
		phoneIndexes.push("2");
		
		if ($.trim($("[name=_<%= pName %>_phoneNumber3]").val()) != "") {
			phoneIndexes.push("3");
		}
		$("[name=_<%= pName %>_phonesIndexes]").val(phoneIndexes);
		
		$('#roleIdWrapperElement input[type="checkbox"]').change(updateLabel);
		 return updateLabel();
	 }

  	function onSuccessExecute(data)
	{
		$("[type=password]").each(function(){
			$(this).val("");				
		});
		enableDisableOTP($("#otpSettings").val());
		enableDisableIPBINDING($("#ipBindingSettings").val());
		if(!$("#_<%= pName %>_userLockout").is(":checked")){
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
