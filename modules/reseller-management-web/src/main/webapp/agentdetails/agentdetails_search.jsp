






<%@ include file="../init.jsp" %>
<%
	Log logger = LogFactoryUtil.getLog("accountinformation.jsp");
	String affiliateIndex = ParamUtil.getString(request,"affiliateIndex");
	logger.info("Madhav Test ++ page loaded");
	String affiliateType = ParamUtil.getString(renderRequest, "affiliateType");
	String adminRole="";
	boolean isAffiliateLoggedIn=LiferayExtensionHelper.getLoggedInAffiliateIndex()>0?true:false;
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
		
	    if(!StringUtils.isEmpty(affiliateIndex)){
	        applicationRoleMap.clear();
	        adminRole=SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PartnerTypeRoleMap", affiliateType);
			Role role=RoleLocalServiceUtil.getRole(CompanyThreadLocal.getCompanyId(), adminRole);
			rbaInstance.getChildRoleByParentRole(role.getName(), applicationRoleMap);
	    }    
	}
	catch (Exception e)
	{
	    
	}

%>
<style type="text/css">
	#searchCustomerDetails input[type="text"],input[type="password"] {
		width: 185px;
	}
	#searchCustomerDetails textarea 
	{
	    height: 30px;
		width: 185px;
	    min-width: 80px;
	}
	#searchCustomerDetails select {
	 min-width: 80px;
	 width: 80px;
	 max-width: 80px;
	}
</style>
 

<div class="card">
    <form id="searchCustomerDetails">
        <div class="alepo-card-body">
            <div class="taglib-search-iterator row px-4">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div class="taglib-search-iterator row px-4">					
                            <div align="left" class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="OPERATOR_ID" /></label><br/>
                                    <select id="screenNameCheck" >
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input class="search screenName" type="text" style="width:150px;" name="table.user_.screenName" searchCondition="screenNameCheck">
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="AGENT_DETAILS_FIRST_NAME" /></label><br/>
                                    <select id="firstNameCheck" >
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input class="search firstName" type="text" style="width:150px;" name="table.user_.firstName" searchCondition="firstNameCheck">
                                </div>
                                <div class="row">
                                    <label><liferay-ui:message key="ROLE" /></label><br/>
                                    <input type="hidden" id="liferayRoleIdCheck" value="in" class="fixed">
                                    <select class="search liferayRoleId fixed" name="table.role_.roleId" searchCondition="liferayRoleIdCheck" multiple="multiple">
                                        <%	for (String roleName : applicationRoleMap.keySet()) {%>
                                        <option value="<%=applicationRoleMap.get(roleName) %>" selected><%=roleName %></option>
                                        <%	}	%>
                                    </select>
                                </div>
                            </div>
                            <div align="left" class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="EMAIL_ADDRESS" /></label><br/>
                                    <select id="emailCheck" >
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input class="search email" type="text" style="width:150px;" name="table.user_.emailAddress" searchCondition="emailCheck">
                                </div>	
                                <div class="row">
                                    <label><liferay-ui:message key="USER_ACTIVE" /></label><br/>
                                    <input type="hidden"" id="activeCheck" value="eq">
                                    <select  class="search"  name="table.user_.active_" searchCondition="activeCheck" >
                                        <option value=""> Select </option>
                                        <option value="1" >True</option>
                                        <option value="0" >False</option>
                                    </select>
                                </div>					
                            </div>
                        </div>
                    </div>			
                </div>
            </div>
            <br/>
            <hr>
            <br/>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <input  id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableAgentDetails.draw(true); return false;"/>
            <input  id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableAgentDetails, 'searchCustomerDetails');"/>
            <input class="hide-search" type="button" onclick="hideSearch('#searchCustomerDetails','#alepo-agentdetails-list');" value="<liferay-ui:message key="HIDE_SEARCH"/>">
        </div>
    </form>
</div>