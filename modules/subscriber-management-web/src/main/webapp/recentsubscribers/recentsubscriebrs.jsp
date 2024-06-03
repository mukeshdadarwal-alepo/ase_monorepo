












<%@ include file="../init.jsp"%>




<%
String plidValName = "customerview_WAR_subscribermanagement";
long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,plidValName);
 %>

<style>
table.display thead th {
    border-bottom: 1px solid #5a5a5a;
    cursor: pointer;
    font-weight: normal;
    padding: 17px 18px 3px 10px;
}
</style>

<script>
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#recent-users-table').DataTable({
			'autoWidth': false,
			"aaSorting": [[ 5, "asc" ]],
			"iDisplayLength": 10,
			"sDom": '<\"alptabletop\"lB>r<\"alptablewrapper\"t>ip<\"alptablebottom\">',
			'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': false
	        },{
	            'targets': 1,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 2,
	            'visible': true,
	            'orderable': true
	        }],
		});
	});
</script>

<alepo-core:div dependson="recentSubscribers" class="card">
            <div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color">
             <div class="row">
              <div class="col-4 generic-text-color">
               <liferay-ui:message key="RECENT_HISTORY"/>
              </div>
              <div class="col actions"> 
              </div>
             </div>
            </div>
            <div class="alepo-card-body px-0 card-body card-border-color">
             <div id="oTableRecentUsers-table_wrapper" class="dataTables_wrapper no-footer"><div class="alptabletop">
             <div class="dataTables_length" id="oTableRecentUsers-table_length"><label>Show <select name="oTableRecentUsers-table_length" aria-controls="oTableRecentUsers-table" class="form-control"><option value="10">10</option><option value="50">50</option><option value="100">100</option><option value="1000">1000</option><option value="5000">5000</option></select> entries</label></div>
             
			</div>
			<div id="oTableRecentUsers-table_processing" class="dataTables_processing" style="display: none;">Processing...</div>
			<div class="alptablewrapper">
				<table id="oTableRecentUsers-table"
					class="display dataTable no-footer"
					aria-describedby="oTableRecentUsers-table_info">
					<thead>
						<tr class="portlet-section-header results-header">

							<th class="font-weight-bold"><liferay-ui:message key="USER_ID" /></th>
							<th class="font-weight-bold"><liferay-ui:message key="USER_NAME" /></th>
							<th class="font-weight-bold"><liferay-ui:message key="LAST_VISIT_TIME" /></th>

						</tr>
					</thead>
					<tbody>

						<%
				Map<String, String> usersMap=(Map<String, String>)session.getAttribute("recentViewMap");
				if (usersMap != null){
					int index = 0 ;
					for(String userStr:usersMap.keySet())
					{
						try { 
							Subscriber subscriebr = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userStr));
							SubscriberDetail subscriebrDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userStr));
							
							PortletURL pURL = PortletURLFactoryUtil.create(request, plidValName, plidVal, PortletRequest.RENDER_PHASE); 
							pURL.setWindowState(LiferayWindowState.NORMAL);
							pURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
							pURL.setParameter("CMD", "view");
							pURL.setParameter("recId", String.valueOf(subscriebr.getSubscriberIndex()));  
							String url = pURL.toString() + "&userId=" + 
									subscriebr.getSubscriberId() + "&userIndex=" + 
											subscriebr.getSubscriberIndex() + "&currentTime=" + System.currentTimeMillis();
						%>
						<tr class="<%= index % 2 == 0 ? "even" : "odd" %>">
							<td><a href="<%=url.toString() %> "><i class="fa-solid fa-pen pr-1"></i><%=subscriebr.getSubscriberId()%></a></td>
							<td><%=subscriebrDetail.getFirstName() + " " + subscriebrDetail.getLastName()%></td>
							<td><%=usersMap.get(userStr) %></td>
						</tr>
						<%
						}catch(Exception e) {}
						index++;
					}
				}else{%>
						<tr class="odd">
							<td valign="top" colspan="8" class="dataTables_empty">No
								data available in table</td>
						</tr>
						<%}%>

					</tbody>
				</table>

			</div>
            </alepo-core:div>