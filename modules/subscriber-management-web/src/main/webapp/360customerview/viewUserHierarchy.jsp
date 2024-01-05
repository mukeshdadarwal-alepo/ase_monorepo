<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<%@ include file="../init.jsp"%>
  
<% 

   String userIndex = GetterUtil.getString(request.getParameter("recId"));
   String subscriberId = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex)).getSubscriberId();
   
   SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
   String firstName = subscriberDetails.getFirstName();
   String lastName = subscriberDetails.getLastName();
 
   PortletURL getHierarchyListUrl = renderResponse.createActionURL();
   getHierarchyListUrl.setParameter("struts_action", "/ase/customerdetails_action");	
   getHierarchyListUrl.setParameter("CMD", "searchUserInHierarchy");
   
   PortletURL loadHierarchyUrl = renderResponse.createRenderURL();
   loadHierarchyUrl.setParameter("struts_action", "/ase/openPageOn360Action");	
   loadHierarchyUrl.setParameter("CMD", "userHierarchy");
   
%>
 
<script type="text/javascript">
  
jQuery(document).ready(function() 
{
	loadDefaultHierarchy();	
});	

function loadDefaultHierarchy()	
{
    var defaultHierarchy = "".concat('<tbody id="hierarchyListBody">').concat('<tr class="odd">');
    defaultHierarchy = defaultHierarchy.concat(addHierarchyRowData('<%=subscriberId%>','<%=userIndex%>','<%=firstName%>','<%=lastName%>')).concat('</tr>','</tbody>');
    
	$('#hierarchyListHead').after(defaultHierarchy);	
}

function addSearchValues() 
{
	removeCurrentHierarchyList();     
		
	var child_user_id = document.getElementById("USERID").value;
   	var first_name = document.getElementById("FIRST_NAME").value;
	var last_name = document.getElementById("LAST_NAME").value;
		
    getHierarchyListData('<%=subscriberId%>',child_user_id, first_name, last_name);
}
 
function removeCurrentHierarchyList()
{	
	var currentHierarchyBody = document.getElementById("hierarchyListBody");
	if (currentHierarchyBody)
	{
		currentHierarchyBody.remove();
	}	
}
 
function getHierarchyListData(subscriberId, childUserId, firstName, lastName)
{
	$.ajax({
		type: 'POST',
		url: '<%=getHierarchyListUrl.toString()%>',
		dataType: 'json',
		data: {"subscriberId":subscriberId,"childSubscriberId":childUserId,"firstName":firstName,"lastName":lastName},
		success: function(data)
		{
			var addTableData = "".concat('<tbody id="hierarchyListBody','">');
      
			if(data.statusCode==0 && data.additional && data.additional.SubscriberHierarchy)
			{    
				const subscriberHierarchies = JSON.parse("[".concat(data.additional.SubscriberHierarchy).concat("]"));
           				
				for (hierarchy in subscriberHierarchies)
				{
					var hierarchyId = JSON.parse(JSON.stringify(subscriberHierarchies[hierarchy][0]));                                 
					var classType = (hierarchy % 2) == 0 ? "odd" : "even"; 
					
					addTableData = addTableData.concat('<tr class="',classType,'">');
					addTableData = addTableData.concat(addHierarchyRowData(hierarchyId.subscriberId, hierarchyId.userIndex, hierarchyId.firstName,hierarchyId.lastname));
					addTableData = addTableData.concat('</tr>');
				}                                                     
			}
			else
			{
				addTableData = addTableData.concat('<tr class="odd"><td valign="top" colspan="5" class="dataTables_empty"><liferay-ui:message key="NO_DATA_AVAILABLE_IN_TABLE"/></td></tr>');
			}
      
			addTableData = addTableData.concat('</tbody>'); 
			$('#hierarchyListHead').after(addTableData);
       
		},
		error: function(data)
		{
			console.log('Error While Fetching User Hierarchy : ',data);
		}
	});	
 }
 
function addHierarchyRowData(user_id, user_index, first_name, last_name)
{
    var userId = "".concat('<td>',user_id,'</td>');
    var firstName = "".concat('<td>',first_name,'</td>');
    var lastName = "".concat('<td>',last_name,'</td>');
    var hierarchyLink = "".concat('<td><a href="javascript: void(0);"  style="color:#0080C0" class="editAccountType" onClick="modalPopup(',"'",'<liferay-ui:message key="VIEW_HIERARCHY" />',"', '",'<%=loadHierarchyUrl%>','&recId=',user_index,"');",'"><liferay-ui:message key="View" /></a></td>'); 
    
	return userId.concat(firstName, lastName, hierarchyLink);     
}
 
</script>
  
<form id="viewUserHierarchySearch" class="searchForm">
  	<table class="taglib-search-iterator" id="alepo-searchviewUserHierarchy">
  		<tr>
  			<alepo-core:td>
  				<tr>
					<alepo-core:td>
  						<label><liferay-ui:message key="USERID"/></label>
  						<input id="USERID" type="text" maxchars="255"/>	
  					</alepo-core:td>
  					<alepo-core:td>
  						<label><liferay-ui:message key="FIRST_NAME"/></label>
                        <input id="FIRST_NAME" type="text" maxchars="255"/>		
  					</alepo-core:td>
  					<alepo-core:td>
  						<label><liferay-ui:message key="LAST_NAME"/></label>
                        <input id="LAST_NAME" type="text" maxchars="255"/>
  					</alepo-core:td>
  				</tr>
  			</alepo-core:td>
  		</tr>
  		<tr>
  			<td colspan="3">
  				<br/>
  				<hr>
				<br/>
                <input id="search-button" class="search-button" TYPE="submit" onclick="addSearchValues();return false;" value='<liferay-ui:message key="SEARCH_BUTTON"/>'/>
                <input id="reset-button" TYPE="button" onclick="resetForm('viewUserHierarchySearch');removeCurrentHierarchyList();loadDefaultHierarchy();" value='<liferay-ui:message key="RESET"/>'/>
  			</td>
  		</tr>
  	</table>
</form>
  
<fieldset>
	<legend style="font-size:17px; padding:5px"><liferay-ui:message key="USER_HIERARCHY_LIST" /></legend>
	<table id="alepo-viewUserHierarchy-table" class="display">
		<thead id="hierarchyListHead">
			<tr class="portlet-section-header results-header">
				<th>Customer ID</th>
				<th>First Name</th>
				<th>Last Name</th>
				<th>Hierarchy</th>
			</tr>
		</thead>
	</table>
</fieldset>