


<%@ include file="../init.jsp"%>
  
<% 

   String userIndex = GetterUtil.getString(request.getParameter("recId"));
   String subscriberId = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex)).getSubscriberId();
   
   SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
   String firstName = subscriberDetails.getFirstName();
   String lastName = subscriberDetails.getLastName();
 
   PortletURL getHierarchyListUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
   getHierarchyListUrl.setParameter("mvcPath", "/subscriberdetails/customerdetails_form.jsp");	
   getHierarchyListUrl.setParameter("CMD", "searchUserInHierarchy");
   
   PortletURL loadHierarchyUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
   loadHierarchyUrl.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/userHierarchy.jsp");	
   loadHierarchyUrl.setParameter("CMD", "userHierarchy");
   loadHierarchyUrl.setWindowState(LiferayWindowState.POP_UP);
   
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
					addTableData = addTableData.concat(addHierarchyRowData(hierarchyId.subscriberId, hierarchyId.userIndex, hierarchyId.firstName,hierarchyId.lastName));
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
    var hierarchyLink = "".concat('<td><a href="javascript: void(0);"  style="color:#0080C0" class="editAccountType" onClick="modalPopup(',"'",'<liferay-ui:message key="VIEW_HIERARCHY" />',"', '",'<%=loadHierarchyUrl%>','&recId=',user_index,"',400,300);",'"><liferay-ui:message key="View" /></a></td>'); 
    
	return userId.concat(firstName, lastName, hierarchyLink);     
}
 
</script>
  
<form id="viewUserHierarchySearch" class="searchForm">
	<div class="accordion" id="alepo-search-accordion-oTableCustomerDetails-Acc-searchtab">
		<div class="card">
			<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
				<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
				<liferay-ui:message key="SEARCH"/>
				</a>
			</div>
			<div id="collapse-oTableCustomerDetails-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTableCustomerDetails-Acc-searchtab" style="">
				<div class="card-body">
					<alepo-core:div class="taglib-search-iterator" id="alepo-searchviewUserHierarchy">
						<div class="row">
							<div class="col-md-4 pb-2">
								
								<label><liferay-ui:message key="USERID"/></label>
								<input id="USERID" type="text" maxchars="255"/>	
								
							</div>
							<div class="col-md-4 pb-2">
								
								<label><liferay-ui:message key="FIRST_NAME"/></label>
								<input id="FIRST_NAME" type="text" maxchars="255"/>		
								
							</div>
							<div class="col-md-4 pb-2">
								
								<label><liferay-ui:message key="LAST_NAME"/></label>
								<input id="LAST_NAME" type="text" maxchars="255"/>
								
							</div>
						</div>
					</alepo-core:div>
					<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
						<button id="search-button" class="search-button" type="submit" onclick="addSearchValues(); toggleSearch('#viewUserHierarchySearch','#alepo-viewUserHierarchy-table-list'); return false;">
							<i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH_BUTTON"/>
						</button>
						
						<button id="reset-button" type="button" onclick="resetForm('viewUserHierarchySearch'); removeCurrentHierarchyList(); loadDefaultHierarchy();">
							<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
						</button>						
					</alepo-core:div>
				</div>
			</div>	
		</div>
	</div>
</form>
  
<div class="card">
	<form id="alepo-viewUserHierarchy-table-list">
	   <div class="alepo-list-header card-header list-header-padding bg-white border-bottom card-border-color">
		  <div class="row">
			 <div class="col-4 generic-text-color list-header-align">
				<liferay-ui:message key="USER_HIERARCHY_LIST" />
			 </div>
		  </div>
	   </div>
	   <div class="alepo-card-body card-body card-border-color">
			<div id="alepo-viewUserHierarchy-table_wrapper" class="dataTables_wrapper no-footer">
				<div class="alptablewrapper">
					<table id="alepo-viewUserHierarchy-table" class="display dataTable no-footer" aria-describedby="alepo-viewUserHierarchy-table_info">
						<thead id="hierarchyListHead">
							<tr class="portlet-section-header results-header">
								<th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="CUSTOMERS_USERID" /></th>
								<th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="CUSTOMER_DETAILS_FIRSTNAME" /></th>
								<th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="CUSTOMER_DETAILS_LASTNAME" /></th>
								<th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="SEARCH_IS_MBR" /></th>
							</tr>
						</thead>
					</table>
				</div>
			</div>
		</div>
	</form>
</div>