<%@page import="com.liferay.portal.tools.sql.DBUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@ include file="../init.jsp" %>

<%
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
	String mode = request.getParameter("CMD");
	String affiliateIndex = null;
	int affiliateType = ParamUtil.getInteger(renderRequest, "affiliateType",0);
	
	if (mode != null && mode.equals("ajaxRender")) {
		mode = request.getParameter("mode");
	}
	
	if(request.getParameter("affiliateIndex") != null){
		affiliateIndex = request.getParameter("affiliateIndex");
	}
	String strutsPath = "/ase/agentdetails_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "processDelete");
	actionURL.setParameter("ENTITY", User.class.getName());
	
	//editURL.setWindowState(LiferayWindowState.POP_UP);
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "u_form");
	if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) {
	    addURL.setParameter("affiliateIndex", affiliateIndex);
	    addURL.setParameter("affiliateType", affiliateType+"");
	}
	addURL.setWindowState(LiferayWindowState.NORMAL);
	
	String strutsPath1 = "/ase/usersimport_action";
	PortletURL importURL = renderResponse.createRenderURL();
	importURL.setParameter("struts_action", strutsPath1);
	importURL.setParameter("CMD", "userimport");
	importURL.setWindowState(LiferayWindowState.POP_UP);
	
	ResourceURL resourceURL = renderResponse.createResourceURL();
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


	function onSuccessExecute(data)
	{
		oTableAgentDetails.fnDraw(true);
	}

	function editURL(id, display){
	<%
		PortletURL editURL = renderResponse.createRenderURL();
		editURL.setWindowState(LiferayWindowState.NORMAL);
		editURL.setParameter("struts_action", strutsPath);
		editURL.setParameter("CMD", "u_edit");
		if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) {
		    editURL.setParameter("affiliateIndex", affiliateIndex);
		    editURL.setParameter("affiliateType", affiliateType+"");
		}
	%>
		var url = '<%=editURL%>' + '&<%=plns%>' + 'p_u_i_d=' + id;
		return '<a href="' + url + '">' + display + '</a>';
	}
	
	var oTableAgentDetails;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	var searchConditions='';
	jQuery(document).ready(function() {
	
		
	
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		TableToolsInit.sSwfPath = '/wintersky-theme/javascript/ase/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableAgentDetails = jQuery('#alepo-system-users-table').dataTable({
			"oColVis": {
                "aiExclude": [8]
        	 },
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
			$("#delete-button").css('display', 'none');
			
			if($("#searchCustomerDetails.liferayRoleId").val() == " " || $("#searchCustomerDetails.liferayRoleId").val() == null){				
				$("#searchCustomerDetails.liferayRoleId option").each(
					function(){
						$(this).attr("selected","selected");
					}
				);
			}
				var roleVal = $(".liferayRoleId").val();
				
				if(roleVal==""){
					$("[name=table.role_.roleId_Check]").attr('checked','checked');
					if($("[name=table.role_.roleId_Check]:first").length>0){
						$("[name=table.role_.roleId_Check]:first").parent().parent().multiSelectUpdateSelected({ oneOrMoreSelected: '*',showTooltip:true });
					}
					roleVal = $(".liferayRoleId").val();
					roleVal = (roleVal == "")?"-1":roleVal+",-1";
				$(".liferayRoleId").val(roleVal);
			}
			   var search = getSearchCriteria('searchCustomerDetails');
				aoData.push(
						<% if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) { %>
							{ "name": "queryId",			"value": "liferayextension.systemaffiliateusers"},
						<% } else { %>
							{ "name": "queryId",			"value": "liferayextension.systemusers"},
						<% } %>
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions}						
						<% if(affiliateIndex != null && !StringUtils.isEmpty(affiliateIndex)) { %>
						,
						{ "name" : "appFilter", "value": 'table.SYSTEMUSEREXTENDED.affiliateIndex:'+'<%=affiliateIndex%>'}
						<% }else{%>
						    ,
							{ "name" : "appFilter", "value": 'table.SYSTEMUSEREXTENDED.affiliateIndex:0'}
					    <% } %>
					);
				jQuery.getJSON( sSource, aoData, function (json) { 
				if (json.iTotalDisplayRecords != 0){
        				hideSearch('#searchCustomerDetails','#alepo-agentdetails-list');
  					}else{
						showSearch('#searchCustomerDetails','#alepo-agentdetails-list');
					}
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aoColumnDefs": [								
							{"sName" : "table.user_.userId", "bVisible": false, "bSortable": false , "aTargets": [0]},
							{"sName" : "table.user_.screenName" ,"bSortable": true,  "aTargets": [1],
								"fnRender": function ( oObj ) {
								return editURL(oObj.aData[0], oObj.aData[1]);
							}
							},
							{"sName" : "table.user_.active_" ,"bSortable": true,  "aTargets": [2],
								"fnRender": function ( oObj ) {
								if(oObj.aData[2] == 0) {
									return "Inactive";
								}else{
									return "Active";
								}
							}
							},
							{"sName" : "[d]table.user_.lastlogindate" ,"bSortable": false, "bVisible": false,  "aTargets": [3]},
							{"sName" : "phoneNumbers" ,"bSortable": false, "bVisible": false, "aTargets": [4],
								"fnRender": function ( oObj ) {
									if(oObj.oSettings.aoColumns[4].bVisible==true){
										return updatePhoneNo(oObj.aData[0]);
									}else{
										return "";
									}
									//return "<span id='phoneNo_"+oObj.aData[0]+"'><div class=\"loading-animation-small\">&nbsp;</div></span>";
								}},
							{"sName" : "[d]table.user_.createdate" ,"bSortable": false, "bVisible": false, "aTargets": [5]},
							{"sName" : "[d]table.user_.modifiedDate" ,"bSortable": false, "bVisible": false, "aTargets": [6]},
							{"sName" : "table.user_.firstName" ,"bSortable": false,  "aTargets": [7],
								"fnRender": function ( oObj ) {
									return (oObj.aData[7]  + " " + oObj.aData[8]);
								}
								},
							{"sName" : "table.user_.lastName" ,"bSortable": false, "bVisible": false, "aTargets": [8]},
							{"sName" : "table.user_.emailAddress" ,"bSortable": false,  "aTargets": [9]},														
							<% if(isMysql){%>
							{"sName" : "table.group_concat(ROLE_.name)" ,"bSortable": false, "bVisible": true, "aTargets": [10]},
							<% }else{%>
							{"sName" : "table.LISTAGG(ROLE_.name @COMMA@ '@COMMA@ ') WITHIN GROUP (ORDER BY ROLE_.name)" ,"bSortable": false, "bVisible": true, "aTargets": [10]},
							<% }%>			
							
							{"sName" : "checkBox" , "bSortable": false, "aTargets": [11],
								"fnRender": function ( oObj ) {
									var checkboxHtml ='<input type="checkbox" name="deleteItem" onclick="checkAllRev(this);" value='+oObj.aData[0]+'  />';
			              						return checkboxHtml;
								}
							}
			]
		});
	});
	
	function updateRoleNames(userid){
		var aoLData = [];
		aoLData.push( 
			{ "name": "queryId",			"value": "liferayextension.systemusersrolenames"},
			{ "name": "searchColumns", 		"value": "table.user_.userid"},
			{ "name": "searchValues", 		"value": "" + userid},
			{ "name": "searchConditions", 	"value": "eq"},
			{ "name": "sColumns", 			"value": "table.role_.name"},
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
			beforeSend: function() {
				return true;
			}, 
			success: function(json) {
				var aodata = json.aaData;
				for(var i = 0;i<aodata.length;i++){
			        if(data !=""){
						data = data + ", "+ aodata[i][0];
			      	} else {
			            data = data +aodata[i][0];
			       	}
				}
                return data;
			},
			error: function(error, data) {
			}
		});
		return data;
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
<form id="alepo-agentdetails-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<div class="actions">
		<table width="100%">
			<tr>
				<td>
					<input id="add-button" type="Button" value="<liferay-ui:message key="ADD_AGENT_DETAILS"/>" onClick="location.href='<%=addURL.toString()%>'" />
						<%	if(RoleBasedAccessUtility.getInstance().hasRole("Super Admin",user.getUserId())) { %>
								<jsp:include page="updateassociation.jsp"></jsp:include>
						<%}%>
						<%	if(affiliateIndex == null) { %>
							<input id="add-button" type="Button" value="<liferay-ui:message key="IMPORT_SYSTEM_USERS"/>" onClick="popup('<liferay-ui:message key="IMPORT_SYSTEM_USERS"/>','<%=importURL %>')" />
						
						<%}%>	
					<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchCustomerDetails','#alepo-agentdetails-list');" />
					<input id="delete-button"  class="delete-button" type="Button" value="<liferay-ui:message key="DELETE_AGENT_DETAILS"/>" onClick="javascript:confirmDelRecords('delmultiple','<%=actionURL.toString()%>',oTableAgentDetails,'#alepo-agentdetails-list','','json');" style="display: none;"/>
				
				</td>
			</tr>
		</table>
	</div>
	<br/>
	<table id="alepo-system-users-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="AGENT_DETAILS_USER_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERUSERID" />
				</th>
				<th>
					<liferay-ui:message key="STATUS" />
				</th>
				<th>
					<liferay-ui:message key="LAST_LOGIN_ON" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERMOBILE" />
				</th>				
				<th>
					<liferay-ui:message key="CREATE_DATE" />
				</th>
				<th>
					<liferay-ui:message key="LAST_MODIFIED" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERFIRSTNAME" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERLASTNAME" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSEREMAIL" />
				</th>
								
				<th>
					<liferay-ui:message key="SYSUSERLIFERAYROLEID" />
				</th>
					
			<%-- 	<th>
					<liferay-ui:message key="SYSUSERGROUPS" />
				</th>	 --%>
				<th>
					<%=checkBox1%>
				</th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="10" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</form>