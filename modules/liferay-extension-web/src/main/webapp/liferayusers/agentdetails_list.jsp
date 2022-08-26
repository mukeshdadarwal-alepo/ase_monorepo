<%@ include file="../init.jsp" %>

<%
	String mode = request.getParameter("CMD");
	String affiliateIndex = null;
	int affiliateType = ParamUtil.getInteger(renderRequest, "affiliateType",0);
	
	if (mode != null && mode.equals("ajaxRender")) {
		mode = request.getParameter("mode");
	}
	
	if(request.getParameter("affiliateIndex") != null){
		affiliateIndex = request.getParameter("affiliateIndex");
	}
	actionURL.setParameter("CMD", "processDelete");
	actionURL.setParameter("ENTITY", User.class.getName());
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", strutsPath);
	addURL.setParameter("CMD", "form");
	if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) {
	    addURL.setParameter("affiliateIndex", affiliateIndex);
	    addURL.setParameter("affiliateType", affiliateType+"");
	}
	addURL.setWindowState(LiferayWindowState.NORMAL);
	
	String strutsPath1 = "/ase/usersimport_action";
	PortletURL importURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	importURL.setParameter("mvcPath", "/usersimport/usersimport_view.jsp");
	importURL.setParameter("CMD", "userimport");
	importURL.setWindowState(LiferayWindowState.POP_UP);
	
	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	
    Map<Long,String> affiliateAdminRoleMap = RoleBasedAccessUtility.getInstance().getAffiliateAdminRoleMap();
	Map<Long,String> systemAdminRoleMap = RoleBasedAccessUtility.getInstance().getSystemAdminRoleMap(); 
	systemAdminRoleMap.putAll(affiliateAdminRoleMap);
	Set<Long> keySet = systemAdminRoleMap.keySet();
	Set<Long> keyAffiliateAdminRoleSet = affiliateAdminRoleMap.keySet();
	
	Long roleId = 0L;
	String roleName = "";
	 boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);
     
%>

<script type="text/javascript">	

	function editURL(id, display){
	<%
		PortletURL editURL = renderResponse.createRenderURL();
		editURL.setWindowState(LiferayWindowState.NORMAL);
		editURL.setParameter("mvcPath", "/liferayusers/agentdetails_form.jsp");
		editURL.setParameter("CMD", "edit");
		if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) {
		    editURL.setParameter("affiliateIndex", affiliateIndex);
		    editURL.setParameter("affiliateType", affiliateType+"");
		}
	%>
		var url = '<%=editURL%>' + '&<%=plns%>' + 'p_u_i_d=' + id;
		return '<a href="' + url + '">' + display + '</a>';
	}
	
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
</script>

<alepo-datatable:datatable tableIdentifier="oTableAgentDetails"	
	datatableColumns="
		table.user_.userId,
		table.user_.screenName,
		table.user_.active_,
		table.user_.lastlogindate,
		phoneNumbers,
		table.user_.createdate,
		table.user_.modifiedDate,
		table.user_.firstName,
		table.user_.lastName,
		table.user_.emailAddress,
		checkbox"
	searchColumns="
		table.user_.userId,
		table.user_.firstName,
		table.user_.emailAddress,
		table.user_.active_"
	queryId="accessProfileTemplate.list" 	
	languageKeyPrefix= ""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=User.class.getName()%>"
	hidddenColumnsIndex="0,3,4,5,6,8"
	sortedColumnIndex="1,2"
	addVisible="true"
	addMvcPath="/liferayusers/agentdetails_form.jsp"
	updateMvcPath="/liferayusers/agentdetails_form.jsp"
	aaSorting="[[ 1, 'asc' ],[ 2, 'asc' ]]"
	deleteCMD="processDelete"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="1">
	    return editURL(row['userId'], row['screenName']);
	</fnrender>
	<fnrender columnIndex="2">
		if(row['active_']== 0 ) return "Inactive";
		else return "Active";
	</fnrender>
	<fnrender columnIndex="4">
		if(oObj.oSettings.aoColumns[4].bVisible==true) return updatePhoneNo(row['userId']);
		else return "";
	</fnrender>
	<fnrender columnIndex="7">
		return row['firstName']  + " " + row['lastName']);
	</fnrender>
	
	
</alepo-datatable:datatable>	
