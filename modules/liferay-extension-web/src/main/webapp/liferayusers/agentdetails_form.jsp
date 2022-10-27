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

<style type="text/css">
	#alepo-agentdetails-fm input[type="text"],input[type="password"] {
		width: 185px;
	}
	#alepo-agentdetails-fm textarea 
	{
	    height: 30px;
		width: 185px;
	    min-width: 80px;
	}
	#alepo-agentdetails-fm select {
	 min-width: 192px;
	 width: 185px;
	 max-width: 192px;
	}
	.multiSelectOptions LABEL {
    text-align: left;
</style>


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
    for (String roleId : affiliateRolesMap.keySet()) 
    {
		if(applicationRoleMap.containsKey(roleId))
		{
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
		actionURL.setParameter("CMD", "processCreate");
	}else{
		actionURL.setParameter("CMD", "processUpdate");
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



<fieldset>
   <legend>
      <alepo-core:message key="SYSTEM_USER_LOGIN_DETAILS" />
   </legend>
   <form id="alepo-agentdetails-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
      <table class="taglib-search-iterator" width="100%">
        <alepo-core:tr>
            <alepo-core:td style="vertical-align: top" width="50%">
               <table class="taglib-search-iterator">
                 <alepo-core:tr>
                     <alepo-core:td width="27%">
                        <label> <alepo-core:message key="SYSUSERUSERID" /> <font color="red">*</font>  </label>
                     </alepo-core:td>
                     <alepo-core:td width="23%">
                        <input type="text" id="systemUserScreenName"    name="<portlet:namespace/>screenName" <%=createUser?"":"readonly=readonly" %> value="<%=selectedUser.getScreenName() %>"  class="required" style="float: left;"   />
                        <liferay-ui:icon-help message="screenname-help" />
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label><alepo-core:message key="SYSUSEREMAIL" /> <font color="red">*</font> </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="text" id="systemUserEmail"   name="<portlet:namespace/>email" size="30" value="<%=selectedUser.getEmailAddress() %>"  class="email required"    /></alepo-core:td>
                 </alepo-core:tr>
                  <% if(createUser){ %>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERPASSWORD" />
                           <font color="red">*</font>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="password" id="nasSecretId" name="<portlet:namespace/>password" autocomplete="off"   id="passwordId"    class="required" /></alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERCONFIRMPASSWORD" />
                           <font color="red">*</font>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="password"  equalTo="#nasSecretId" name="<portlet:namespace/>confirmPassword"   autocomplete="off"  id="confirmPasswordId"  class="required" /></alepo-core:td>
                 </alepo-core:tr>
                  <% }else{%>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label> <alepo-core:message key="SYSUSERPASSWORD" />  </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <a href="#" style="font-weight:bold;" onclick="modalPopup('<liferay-ui:message key="SYSUSERCHANGEPASSWORD"/>','<%=renderURL1 %>','450','330');return false;">
                           <liferay-ui:message key="SYSUSERCHANGEPASSWORD_LINK"/>
                        </a>
                     </alepo-core:td>
                 </alepo-core:tr>
                  <% } %>
                  <alepo-core:tr class="myaccount" >
                     <%
                        List<PasswordPolicy> passwordPolicies = PasswordPolicyLocalServiceUtil.getPasswordPolicies(0,PasswordPolicyLocalServiceUtil.getPasswordPoliciesCount());			
                        %>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERPASSWORDPOLICY" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select  id="systemUserPasswordPolicy" name="<portlet:namespace/>passwordPolicy" class="" >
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
                     </alepo-core:td>
                 </alepo-core:tr>
                  <alepo-core:tr class="myaccount departments">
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
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERGROUPS" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select name="<portlet:namespace/>userGroupsSearchContainerPrimaryKeys"  id="userGroupsSearchContainerPrimaryKeys" multiple="multiple" class="" >
                           <%for (UserGroup group : userGroups) {	
                              String selected = "";
                              if(userDepartementSet.contains(group.getUserGroupId())){
                              	selected = "selected=selected";
                              }
                              %>
                           <option value="<%=group.getUserGroupId() %>" <%=selected %>><%=group.getName() %></option>
                           <%} %>
                        </select>
                     </alepo-core:td>
                 </alepo-core:tr>
                  <alepo-core:tr class="myaccount" style="display: none">
                     <%			
                        PortletURL portletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
                    	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
                        portletURL.setParameter("struts_action", "/enterprise_admin/select_community");
                        SearchContainer searchContainer =	new GroupSearch(renderRequest, portletURL);
                        
                        GroupSearchTerms searchTerms = (GroupSearchTerms)searchContainer.getSearchTerms();
                        
                        LinkedHashMap groupParams = new LinkedHashMap();
                        
                        List<Group> groups  = GroupLocalServiceUtil.search(company.getCompanyId(), searchTerms.getName(), searchTerms.getDescription(), groupParams, false, searchContainer.getStart(), searchContainer.getEnd(), searchContainer.getOrderByComparator());			
                        %>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERCOMMUNITIES" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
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
                     </alepo-core:td>
                 </alepo-core:tr>
                  <alepo-core:tr class="myaccount roleIdWrapper" >
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERLIFERAYROLEID" />
                           <font color="red">*</font>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <div class="roleIdWrapper">
                           <select name="<portlet:namespace/>liferayRoleId" class="required" id="liferayRoleId" multiple="multiple">					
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
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td colspan="2">
                        <div id="otpmethodnotification"></div>
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td colspan="2">
                        <div id="ipbidningmethodnotification"></div>
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr  dependson="firstName">
                     <alepo-core:td width="27%">
                        <label>
                           <alepo-core:message key="FIRSTNAME"  dependson="firstName"/> <font color="red">*</font>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td width="23%">
                       	<alepo-core:input id="systemUserFirstName" name="firstName" value="<%=selectedUser.getFirstName() %>" />
                      </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERMIDDLENAME" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="text" id="systemUserMiddleName" name="<portlet:namespace/>middleName" value="<%=selectedUser.getMiddleName() %>"/></alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr dependson="lastname">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERLASTNAME" dependson="lastname"/> <font color="red">*</font>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                    	 <alepo-core:input type="text"  name="lastName" value="<%=selectedUser.getLastName() %>" />
                     </alepo-core:td>
                 </alepo-core:tr>
                 
                   <alepo-core:tr dependson="phoneNumber3">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERMOBILE" dependson="phoneNumber3"/> <font color="red">*</font>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                         <alepo-core:input type="text" name="phoneNumber3"  value="<%=selecteUserMobile.getNumber() %>"  maxlength="16" id="mobile" class="required"/>
                        <input type="hidden" name="<portlet:namespace/>phoneTypeId3"  value="<%=phoneTypeMap.get("mobile-phone") %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneId3"  value="<%=selecteUserMobile.getPhoneId() %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneExtension3"  value="0" />
                     </alepo-core:td>
                 </alepo-core:tr>
                  
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERPHONEHOME" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                     	<alepo-core:input  type="text" id="homePhoneNumber" name="homePhoneNumber" value="<%=selecteUserHome.getNumber() %>"  maxlength="16" class="" />
                        <input type="hidden" name="phoneNumber1"  value="<%=selecteUserHome.getNumber() %>"  maxlength="16"/>
                        <input type="hidden" name="<portlet:namespace/>phoneTypeId1"  value="<%=phoneTypeMap.get("personal") %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneId1"  value="<%=selecteUserHome.getPhoneId() %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneExtension1"  value="0" />
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERPHONEWORK" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                     	<input  type="text" id="businessPhoneNumber" name="businessPhoneNumber" value="<%=selecteUserBusiness.getNumber() %>" maxlength="16" class="" />
                        <input type="hidden" name="<portlet:namespace/>phoneNumber2" id="systemUserPhoneNumber2" value="<%=selecteUserBusiness.getNumber() %>" maxlength="16" id="phonework" class="phoneNumbers"/>
                        <input type="hidden" name="<portlet:namespace/>phoneTypeId2"  value="<%=phoneTypeMap.get("business") %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneId2"  value="<%=selecteUserBusiness.getPhoneId() %>" />
                        <input type="hidden" name="<portlet:namespace/>phoneExtension2"  value="0" />
                     </alepo-core:td>
                 </alepo-core:tr>
                 
               </table>
            </alepo-core:td> 
            <alepo-core:td style="vertical-align: top;" width="50%">
               <table class="taglib-search-iterator">
                 <alepo-core:tr>
                 	<alepo-core:td width="27%">
                 		 <label>
                              <alepo-core:message key="SYSUSERUSERACTIVE" />
                           </label>
                 	</alepo-core:td>	
                     <alepo-core:td width="23%">
                        <div class="floatleftdiv" >
                           <%
                              String checked = "checked=checked";
                              if(!createUser){
                              	if(!selectedUser.isActive()){
                              		checked = "";
                              	}
                              }					
                              
                              %>
                           <input type="hidden" name="<portlet:namespace/>userActive" value="" />
                          &nbsp; <input type="checkbox" id="<portlet:namespace/>userActive" value="true" <%=checked %> class="checkboxField"    />
                          
                        </div>
                        <div class="floatleftdiv lockoutdiv" >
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
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td width="27%" class="myaccountHide">
						<label>
						   <alepo-core:message key="OTPSETTINGS" />
						</label>
					 </alepo-core:td>
					 <alepo-core:td width="23%" class="myaccountHide">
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
					 </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
					 <alepo-core:td width="27%">
						<label>
						   <alepo-core:message key="OTPMETHOD" />
						</label>
					 </alepo-core:td>
					 <alepo-core:td width="23%">
						<select  name="<portlet:namespace/>otpMethod" id="otpMethod"  >
						   <option value="SMS" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("SMS")?"selected=selected":"" %>>SMS</option>
						   <option value="EMAIL" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("EMAIL")?"selected=selected":"" %>>EMAIL</option>
						   <option value="BOTH" <%=GetterUtil.getString(extendedUser.getOtpMethod()).equals("BOTH")?"selected=selected":"" %>>BOTH (SMS & EMAIL)</option>
						</select>
					 </alepo-core:td>
				 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td width="27%" class="myaccountHide">
						<label>
						   <alepo-core:message key="IPBINDINGSETTINGS" />
						</label>
					 </alepo-core:td>
					 <alepo-core:td width="23%" class="myaccountHide">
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
		 			</alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
					 <alepo-core:td width="27%">
						<label>
						   <alepo-core:message key="IPBINDINGTYPE" />
						</label>
					 </alepo-core:td>
					 <alepo-core:td width="23%">
						<select  id="ipcriteria" name="<portlet:namespace/>ipBindingType" class=" ipbidningfield">
						   <option value="STATICIP" <%=GetterUtil.getString( extendedUser.getIpBindingType()).equals("STATICIP")?"selected=selected":"" %>>
							  <liferay-ui:message key="STATICIP" />
						   </option>
						   <option value="IPRANGE" <%=GetterUtil.getString( extendedUser.getIpBindingType()).equals("IPRANGE")?"selected=selected":"" %>>
							  <liferay-ui:message key="IPRANGE" />
						   </option>
						</select>
					 </alepo-core:td>
				 </alepo-core:tr>
				 <alepo-core:tr id="ipstaticval">
					 <alepo-core:td width="27%">
						<label>
						   <alepo-core:message key="IPBINDINGSTATICIPS" />
						   <span id="staticIps"></span>
						</label>
						</alepo-core:td>
						<alepo-core:td width="23%">
						<textarea class="RegularExpression ipbidningfield" id="systemUserStaticIp" expression="^((((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\,?)*)-?)*$" style="width: 75%;height:70px;" name="<portlet:namespace/>staticIps" maxchars="500"><%=extendedUser.getStaticIps() %> </textarea>
						</alepo-core:td>
				 </alepo-core:tr>
				 <alepo-core:tr id="ipfromval">
					 <alepo-core:td width="27%">
						<label>
						   <alepo-core:message key="IPBINDINGFROM" />
						   <span id="ipBindingFrom"></span>
						</label>
					 </alepo-core:td>
					 <alepo-core:td width="23%">
						<input type="text"  name="<portlet:namespace/>ipBindingFromField" value="<%=extendedUser.getIpBindingFrom()==0?"":CommonUtils.getInstance().convertIpToString(extendedUser.getIpBindingFrom()) %>" class="ipAddress populateIpAddress ipbidningfield required"  id="<portlet:namespace/>ipBindingFrom"   />
						<input type="hidden" name="<portlet:namespace/>ipBindingFrom" value="" />							
					 </alepo-core:td>
				 </alepo-core:tr>
				  <alepo-core:tr id="iptoval">
					 <alepo-core:td width="27%">
						<label>
						   <alepo-core:message key="IPBINDINGTO" />
						   <span id="ipBindingTo"></span>
						</label>
					 </alepo-core:td>
					 <alepo-core:td width="23%">							
						<input type="text"  class="ipAddress populateIpAddress ipbidningfield required" name="<portlet:namespace/>ipBindingToIdField" value="<%=extendedUser.getIpBindingTo()==0?"":CommonUtils.getInstance().convertIpToString(extendedUser.getIpBindingTo()) %>" id="<portlet:namespace/>ipBindingTo"    />	 
						<input type="hidden" name="<portlet:namespace/>ipBindingTo" value="" />
					 </alepo-core:td>
				 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td width="27%" >
                        <label>
                          <alepo-core:message key="SYSUSERADDRESS1" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td width="23%"><input type="text" id="systemUserAddressStreet1" value="<%=selecteUserAddress.getStreet1() %>" name="<portlet:namespace/>addressStreet1_1"/></alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                          <alepo-core:message key="SYSUSERADDRESS2" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="text" id="systemUseraddressStreet2" value="<%=selecteUserAddress.getStreet2() %>" name="<portlet:namespace/>addressStreet2_1"/></alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                            <alepo-core:message key="SYSUSERCOUNTRY" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select name="<portlet:namespace/>addressCountryId1" id="<portlet:namespace/>addressCountryId1">
                           <option value="">-- Select --</option>
                        </select>
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td  >
                        <label>
                           <alepo-core:message key="SYSUSERSTATE" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select id="<portlet:namespace/>addressRegionId1"   name="<portlet:namespace/>addressRegionId1"></select>
                     </alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERCITY" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="text" id="addressCity1" value="<%=selecteUserAddress.getCity() %>" name="<portlet:namespace/>addressCity1"    /></alepo-core:td>
                 </alepo-core:tr>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERZIP" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td><input type="text" id="addressZip1" value="<%=selecteUserAddress.getZip() %>" name="<portlet:namespace/>addressZip1" /></alepo-core:td>
                 </alepo-core:tr>
                  <%
                     String[] locales = PropsValues.LOCALES;
                  %>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SYSUSERLANGUAGE" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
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
                     </alepo-core:td>
                 </alepo-core:tr>
                 <% if(!defaultValues.isEmpty()) {%>
                 <alepo-core:tr>
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="SOURCE" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <select id="sourceChannel" name="<portlet:namespace/>source">
                           <%
      		                for(String sourceOption: defaultValues){%>
                          <option value="<%=sourceOption%>" <%=source.equalsIgnoreCase(sourceOption)?"selected=selected":"" %> ><%=sourceOption %></option>	
                           <%} %>
                        </select>
                     </alepo-core:td>
                 </alepo-core:tr>
                 <%}%>
                 </table>
                <input type="hidden" value="1" name="<portlet:namespace/>addressesIndexes">			
               <input type="hidden" value="true" name="<portlet:namespace/>addressMailing1">
               <input type="hidden" value="<%=selecteUserAddress.getAddressId() %>" name="<portlet:namespace/>addressId1">
               <input type="hidden" value="1,2,3" name="<portlet:namespace/>phonesIndexes">
               <input type="hidden" name="<portlet:namespace/>affiliateIndex"/>
               <%
                  //List<ListType> addressTypes = ListTypeServiceUtil.getListTypes(Contact.class.getName() + ListTypeImpl.ADDRESS);
           	      //Constant ADDRESS is removed from com.liferay.portal.model.impl.ListTypeImpl so direct value has been used here.
                  List<ListType> addressTypes = ListTypeServiceUtil.getListTypes("com.liferay.portal.kernel.model.Contact.address");
                  	for (ListType suffix : addressTypes) {
                  	if(suffix.getName().equalsIgnoreCase("business")){	
                  %>
               <input id="addressTypeId1" type="hidden" value="<%=suffix.getListTypeId() %>" name="<portlet:namespace/>addressTypeId1">
               <% }} %>
            </alepo-core:td>
        </alepo-core:tr>
    
      </table>
      <script type="text/javascript">
         jQuery(
         	function () {
         		new Liferay.DynamicSelect(
         			[
         				{
         					select: "<portlet:namespace/>addressCountryId1",
         					selectId: "countryId",
         					selectDesc: "name",
         					selectVal: "<%=selecteUserAddress.getCountryId() %>",
         					selectData: Liferay.Address.getCountries
         				},
         				{
         					select: "<portlet:namespace/>addressRegionId1",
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
      <div >
         <customfields:customfields entity="SystemUserExtended" recordId="<%=String.valueOf(extendedUser.getUserId())%>" />
      </div>
      <hr>
      <div class="actions">
      	<%if(createUser){ %>
	        <alepo-core:submit class="save-button" languageKey="SAVE" onclick="return saveCustomerForm();" dependson="save"/>
	     <!--    <input class="reset-button" onclick="resetFormLater()" type="reset" value="<liferay-ui:message key="RESET" />">  -->
        <%}else{ %>
          	<alepo-core:submit class="save-button" languageKey="UPDATE" onclick="return saveCustomerForm();" dependson="update"/>
        <% }%>
         	<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="location.href='<%=renderURL.toString()%>'">
      </div>
      <input  type="hidden" value="<%=selectedUser.getUserId() %>" name="<portlet:namespace/>p_u_i_d">
   </form>
</fieldset>


<script type="text/javascript">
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
	function showHideIPRange(val,enableDisabelFlag){
		    $("#ipBindingTo,#ipBindingFrom,#staticIps").html("");	
			$("[name=<portlet:namespace/>ipBindingFrom],[name=<portlet:namespace/>ipBindingTo],[name=<portlet:namespace/>staticIps]").removeClass("required");	
			if(val == 'STATICIP'){
				$("#ipstaticval").show();
				$("#iptoval").hide();
				$("#ipfromval").hide();
				if(enableDisabelFlag=='2'){
					$("#staticIps").html("<font color=\"red\">*</font>");
					$("[name=<portlet:namespace/>staticIps]").addClass("required");
				}
			}else{
				$("#ipstaticval").hide();
				$("#iptoval").show();
				$("#ipfromval").show();
				if(enableDisabelFlag=='2'){
					$("#ipBindingTo,#ipBindingFrom").html("<font color=\"red\">*</font>");
					$("[name=<portlet:namespace/>ipBindingFrom],[name=<portlet:namespace/>ipBindingTo]").addClass("required");
				}
			}
			if(enableDisabelFlag!='2'){
				$("[name=<portlet:namespace/>staticIps]").val("");
				$("[name=<portlet:namespace/>ipBindingFromField]").val("");
				$("[name=<portlet:namespace/>ipBindingToIdField]").val("");
			}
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
		 //set phoneindexes
		 var phoneIndexes = [];

		if ($.trim($("#homePhoneNumber").val()) == "") {
			$("[name=phoneNumber1]").val("0");

		} else {
			$("[name=phoneNumber1]").val($("#homePhoneNumber").val());
		}
		phoneIndexes.push("1");
		
		if ($.trim($("#businessPhoneNumber").val()) == "") {
			$("[name=<portlet:namespace/>phoneNumber2]").val("0");
	 	} else {
			$("[name=<portlet:namespace/>phoneNumber2]").val($("#businessPhoneNumber").val());
		}
		phoneIndexes.push("2");
		
		if ($.trim($("[name=<portlet:namespace/>phoneNumber3]").val()) != "") {
			phoneIndexes.push("3");
		}
		$("[name=<portlet:namespace/>phonesIndexes]").val(phoneIndexes);
		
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
