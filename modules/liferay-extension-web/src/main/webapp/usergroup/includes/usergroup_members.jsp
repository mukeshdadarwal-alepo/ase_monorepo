<%@include file="../../init.jsp" %>
<%
	String strutsPath = "/ase/usergroup_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "deleteUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    String checkBox1 = "<input type='checkbox' name='" + "check' onClick='"   + "checkAll(this);'/>"; 
    
    PortletURL editURL = renderResponse.createRenderURL(); 
    editURL.setParameter("struts_action", strutsPath); 
    editURL.setParameter("CMD", "form"); 
    editURL.setParameter("recId", "recId_value");
    
    PortletURL addURL = renderResponse.createRenderURL(); 
    addURL.setParameter("struts_action", strutsPath); 
    addURL.setParameter("CMD", "form");    
    
   
    ResourceURL memberResourceURL = renderResponse.createResourceURL();
    memberResourceURL.setParameter("BLOCK_MODE", "true");
   
    int countColumn  =0;
%>
<script type="text/javascript">


var oTableUserGroupAssigned;
var searchColumns='';
var searchValues='';
var searchConditions='';
jQuery(document).ready(function() {
	TableToolsInit.sSwfPath = swfPath;
	TableToolsInit.oFeatures.bPrint = false;
	TableToolsInit.oFeatures.bCopy = false;
	TableToolsInit.oFeatures.bXls = false;
	oTableUserGroupAssigned = jQuery('#alepo-usergroupassigned-table').dataTable({
		"bProcessing": true,
		"bServerSide": true,
		"sAjaxSource": '<%=memberResourceURL%>',
		"fnServerData": function ( sSource, aoData, fnCallback ) {
			if($("#searchGroupConditionCheck").val()==0){
				$(".add-owner-button").show();
				$(".delete-members-button").show();
				$(".delete-owners-button").hide();
			}else{
				$(".add-owner-button").hide();
				$(".delete-members-button").hide();
				$(".delete-owners-button").show();
			}
			getSearchCriteria('oTableUserGroupAssigned');
			aoData.push( { "name": "searchColumns", "value": searchColumns},
						 { "name": "searchValues", 	"value": searchValues},
						 { "name": "searchConditions", "value": searchConditions}
						);
			
				if($("#searchGroupConditionCheck").val()==0){
					aoData.push( { "name": "appFilter", "value": "table.users_usergroups.userGroupId:<%=ParamUtil.getString(request,"recId")%>"} ,
			 					 { "name": "queryId", "value": "liferayextension.usergroup_members"});
				 }else{
					 aoData.push( { "name": "appFilter", "value": "table.usergroupowner.userGroupId:<%=ParamUtil.getString(request,"recId")%>"} ,
						 		  { "name": "queryId", "value": "liferayextension.usergroup_owners"}); 
				 }
			
			jQuery.getJSON( sSource, aoData, function (json) {
				fnCallback(json)
			} );
		},
		"sPaginationType": "full_numbers",
		"sDom": 'lCTrRtip',
		"bAutoWidth": false,
		"aaSorting": [[ 0, "asc" ]],
		"aoColumnDefs": [
							{"sName" : "table.user_.userId" , "bVisible": false , "bSortable": false , "aTargets":[<%=countColumn++%>]},
							{"sName" : "table.user_.screenName" , "bVisible": true , "bSortable": true , "aTargets": [<%=countColumn++%>]},
							{"sName" : "table.user_.firstName" , "bVisible": true , "bSortable": false , "aTargets":[<%=countColumn++%>]},
							{"sName" : "table.user_.lastName" , "bVisible": true , "bSortable": false , "aTargets":[<%=countColumn++%>]},
							{"sName" : "checkBox" , "bSortable": false, "aTargets": [<%=countColumn++%>],
									 "fnRender": function ( oObj ) {									
			                		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev(this);" />';
								}
							}
			     		]
	});

});
</script>
<fieldset>
	<legend><liferay-ui:message key="USERGROUPMEMBERS"/></legend>
<%@include file="useragent_search_members.jsp" %>

<form id="alepo-usergroupassigned-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	
	<table id="alepo-usergroupassigned-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="AGENT_DETAILS_USER_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERUSERID" />
				</th>				
				<th>
					<liferay-ui:message key="SYSUSERFIRSTNAME" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERLASTNAME" />
				</th>
				<th width="5%"><%=checkBox1%></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="4" class="dataTables_empty">Loading data from	server</td>
			</tr>
		</tbody>
	</table>
</form>
</fieldset>

<alepo-datatable:datatable tableIdentifier="oTableUserGroupAssigned"	
	datatableColumns="
		table.user_.userId,
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName,
		checkBox"
	searchColumns="
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	queryId="liferayextension.usergroup_members" 	
	sAjaxSource="<%=assignMembersResourceURL.toString() %>"
	languageKeyPrefix= "USERGROUPMEMBERS"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="0"
	sortedColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 1, 'asc' ]]"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<fnrender columnIndex="4">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['userId'] + '"' + ' onClick="checkAllRev(this);" />';
	</fnrender>
</alepo-datatable:datatable>	



