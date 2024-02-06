<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%@page import="com.liferay.portal.kernel.model.User" %>
<%@page import="com.liferay.portal.kernel.model.Role" %>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal" %>
<%@page import="com.liferay.portal.kernel.dao.db.*" %>
<%
    // Code Added from agentdetails_search.jsp till try-catch block
    String affiliateIndex = ParamUtil.getString(request, "affiliateIndex");
    String affiliateType_ = ParamUtil.getString(renderRequest, "affiliateType");
    
    String adminRole = "";
    RoleBasedAccessUtility rbaInstance = RoleBasedAccessUtility.getInstance();
    Map<String, Long> applicationRoleMap = rbaInstance.getApplicationRoleMap(user.getUserId());
    Map<String, Long> affiliateRolesMap = rbaInstance.getAffiliateAdminRoleIdNameMap();
    
    for (String roleId : affiliateRolesMap.keySet())
    {
        if (applicationRoleMap.containsKey(roleId))
        {
            applicationRoleMap.remove(roleId);
        }
    }
    try
    {
        if (!StringUtils.isEmpty(affiliateIndex))
        {
            applicationRoleMap.clear();
            adminRole = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PartnerTypeRoleMap", affiliateType_);
            Role role = RoleLocalServiceUtil.getRole(CompanyThreadLocal.getCompanyId(), adminRole);
            rbaInstance.getChildRoleByParentRole(role.getName(), applicationRoleMap);
        }
    }
    catch (Exception e)
    {
    }
    
    String mode = request.getParameter("CMD");
    int affiliateType = ParamUtil.getInteger(renderRequest, "affiliateType", 0);
    
    if (mode != null && mode.equals("ajaxRender"))
    {
        mode = request.getParameter("mode");
    }
    
    if (request.getParameter("affiliateIndex") != null)
    {
        affiliateIndex = request.getParameter("affiliateIndex");
    }
    
	String pName = "liferayusers_WAR_liferayextension"; 
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL deleteURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);
    deleteURL.setParameter("CMD", "processDelete");
    deleteURL.setParameter("ENTITY", User.class.getName());
    
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
            PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", "/agentdetails/agentdetails_form.jsp");
    addURL.setParameter("CMD", "u_form");
    
    if (affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex))
    {
        addURL.setParameter("affiliateIndex", affiliateIndex);
        addURL.setParameter("affiliateType", affiliateType + "");
    }
    addURL.setWindowState(LiferayWindowState.NORMAL);

    String strutsPath1 = "/ase/usersimport_action";
    PortletURL importURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
            PortletRequest.RENDER_PHASE);
    importURL.setParameter("mvcPath", "/usersimport/usersimport_form.jsp");
    importURL.setParameter("CMD", "userimport");
    importURL.setWindowState(LiferayWindowState.POP_UP);
    
    ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
            PortletRequest.RESOURCE_PHASE);
    resourceURL.setParameter("BLOCK_MODE", "true");
    
    Map<Long, String> affiliateAdminRoleMap = RoleBasedAccessUtility.getInstance().getAffiliateAdminRoleMap();
    Map<Long, String> systemAdminRoleMap = RoleBasedAccessUtility.getInstance().getSystemAdminRoleMap();
    
    systemAdminRoleMap.putAll(affiliateAdminRoleMap);
    Set<Long> keySet = systemAdminRoleMap.keySet();
    Set<Long> keyAffiliateAdminRoleSet = affiliateAdminRoleMap.keySet();
    Long roleId = 0L;
    // boolean isMysql = (DBUtil.getInstance().getType() == "mysql");
    
    String queryId = null;
    if (affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex))
    {
        queryId = "liferayextension.systemaffiliateusers";
    }
    else
    {
        queryId = "liferayextension.systemusers";
    }
    
    boolean isMariaDB = (DBManagerUtil.getDB().getDBType() == DBType.MARIADB);
%>

<script type="text/javascript">	
    
    function onSuccessExecute(data)
    {
	    oTableAgentDetails.draw(true);
    }
	function editURL(id, display){
	<%
		PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
        	themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
		editURL.setWindowState(LiferayWindowState.NORMAL);
		editURL.setParameter("mvcPath", "/agentdetails/agentdetails_form.jsp");
		editURL.setParameter("CMD", "u_edit");
		if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) {
		    editURL.setParameter("affiliateIndex", affiliateIndex);
		    editURL.setParameter("affiliateType", affiliateType+"");
		}
	%>
		var url = '<%=editURL%>' + '&<%=plns%>' + 'p_u_i_d=' + id;
		return '<a href="' + url + '">' + display + '</a>';
	}
	//TODO: Column "PhoneNumbers" is removed from table as fnRender calls the below function but queryId
	//"liferayextension.systemusersphonenumbers" is removed from CRM database
	function updatePhoneNo(userid) {
		var aoLData = [];
		aoLData.push( 
			{ "name": "queryId",			"value": "liferayextension.systemusersphonenumbers"},
			{ "name": "searchColumns", 		"value": "table.user_.userid"},
			{ "name": "searchValues", 		"value": ""+userid},
			{ "name": "searchConditions", 	"value": "eq"},
			{ "name": "sColumns", 			"value": "table.phone.number_"},
			{ "name": "iDisplayStart", 		"value": "0"},
			{ "name": "iDisplayLength", 	"value": "1000"},
			{ "name": "sEcho", 				"value": "1"}
		);
		var data = "";
		$.ajax({
	        url:  '<%=resourceURL%>',
	        type: 'GET',
	        dataType: 'json',
	        data: aoLData,
	        async: false,
	        beforeSend: function(){
	                return true;
	        },
	        success: function(json) {
				var aodata = json.aaData;
	            for(var i = 0; i < aodata.length ; i++) {
					if(data != "") {
						data = data + ", "+ aodata[i][0];
					 } else {
					    data = data +aodata[i][0];
					}
	            }
	            return data;
	        },
	        error: function(error, data){
	        }
        });
        return data;
	}
	
	function pushfunction(formId, data){
		var appFilter = '';
    	<% if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)){ %>
    		appFilter="table.SYSTEMUSEREXTENDED.affiliateIndex:"+ <%=affiliateIndex%>;
		<% }else {%>
			appFilter="table.SYSTEMUSEREXTENDED.affiliateIndex:0";
		<% } %>

		var roleVal = $("[searchcondition='ROLE__ROLEID']").val();
		if(roleVal=="" || roleVal=="-1"){
			$("[name='table.role_.roleId_Check']").attr('checked','checked');
			$(".selectAll").attr('checked','checked');
			var $inputElements = $("[name='table.role_.roleId_Check']");
			roleVal = $inputElements.map(function() {
			  return $(this).val();
			}).get().join('@');
			roleVal = (roleVal == "")?"-1":roleVal;
			appFilter = appFilter + ",table.role_.roleId:("+roleVal+"):in";
		}
		data['appFilter'] = appFilter;
	}
	
	function openImportUsersPopup(){
		modalPopup('<liferay-ui:message key="IMPORT_SYSTEM_USERS"/>','<%=importURL.toString() %>',400,250);
	}
	 jQuery(document).ready(function() {
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	}); 
</script>



<alepo-datatable:datatable tableIdentifier="oTableAgentDetails"	
	datatableColumns="
		checkbox,
		table.user_.userId,
		table.user_.screenName,
		table.user_.status,
        [d]table.user_.lastlogindate,
		[d]table.user_.createdate,
		[d]table.user_.modifiedDate,
		table.user_.firstName@fullName,
		table.user_.lastName,
		table.user_.emailAddress,
		table.group_concat(ROLE_.name)"
	searchColumns="
		table.user_.screenName,
		table.user_.firstName,
		table.role_.roleId,
		table.user_.emailAddress,
		table.user_.status"
	queryId="<%=queryId%>" 
	sAjaxSource="<%=resourceURL.toString()%>"
	languageKeyPrefix= "SYSTEM_USER"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	entityClass="<%=User.class.getName()%>"
	beforecallbackfunction="pushfunction"
	hidddenColumnsIndex="1,4,5,6,8"
	sortedColumnIndex="2,3"
	addVisible="false"
	deleteKeyColumnIndex="1"
	aaSorting="[[ 2, 'asc' ]]"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<searchColumnValues columnName="table.role_.roleId">
	[multiselect]=All,<% for (String roleName : applicationRoleMap.keySet()){%>										
		<%=applicationRoleMap.get(roleName)%>=<%=roleName%>,
		<%}%>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.user_.status">      
	</searchColumnCriterias>
	<searchColumnValues columnName="table.user_.status">
	=Select,0=Active,5=Inactive
	</searchColumnValues>
	<fnrender columnIndex="2">
	    return editURL(row['userId'], row['screenName']);
	</fnrender>
	<fnrender columnIndex="3">
		if(row['status']== 5) return "Inactive";
		else if(row['status']== 0)  return "Active";
	</fnrender>
	<fnrender columnIndex="7">
		return (row['firstName@fullName']  + " " + row['lastName']);
	</fnrender>
	
	<actionHTML>
	<input id="add-button" class="add-button btn btn-primary" onClick="location.href='<%=addURL.toString()%>'" type="button" value="<liferay-ui:message key="ADD_AGENT_DETAILS"/>">	
	<%	if(RoleBasedAccessUtility.getInstance().hasRole("Super Admin",user.getUserId())) { %>
		<jsp:include page="updateassociation.jsp"></jsp:include>
    <%}%>
	<%	if(affiliateIndex == null || StringUtils.isEmpty(affiliateIndex)) { %>
	    <alepo-core:button id="add-button" languageKey="IMPORT_SYSTEM_USERS" onClick="openImportUsersPopup();"/>
	<%}%>
	<input id="oTableAgentDetails_delete-button" class="delete-button btn btn-primary" type="button" value="<liferay-ui:message key="DELETE_AGENT_DETAILS"/>" 
	onclick="javascript:confirmDelRecords('delmultiple','<%=deleteURL.toString()%>',oTableAgentDetails,'#oTableAgentDetails-list','','json');" style="display: none;">
	</actionHTML>
	
</alepo-datatable:datatable>	
