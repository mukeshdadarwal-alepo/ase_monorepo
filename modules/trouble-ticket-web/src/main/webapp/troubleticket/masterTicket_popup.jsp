<%@ include file="../init.jsp"%>

<%
    ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
 	
	String troubleTicketIndex = request.getParameter("TroubleTicketIndex");
    String pushVariables = "ADD_NO_SELECT=ADD_NO_SELECT#appFilter=table.TROUBLETICKETS.troubleTicketIndex:"+troubleTicketIndex+":<>";
    
    Map<String, String> statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTStatus");
    Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTType");
    
    Map<String, String> raisedForMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTCategoryAvailableFor");
    Iterator<Map.Entry<String, String>> iterator = raisedForMap.entrySet().iterator();
    while (iterator.hasNext())
    {
        if (iterator.next().getKey().equalsIgnoreCase("Enterprise"))
        {
            iterator.remove();
        }
    }
%>

<script type="text/javascript">
	
</script>
<script type="text/javascript">
	function setMasterTicket(troubleTicketIndex)
	{
		parent.window.$("#masterTid").val(troubleTicketIndex);
		closePopup('masterTidPopup');
	}
</script>

<div class="container-fluid">
<alepo-datatable:datatable tableIdentifier="oTroubleTicketMasterPopup"
	datatableColumns="
		table.TROUBLETICKETS.TROUBLETICKETINDEX,
		table.CATEGORY.TTCATEGORYNAME,
		table.SUBCATEGORY.TTSUBCATEGORYNAME,
		table.STATUS.CONFIGVALUE,
		table.TROUBLETICKETS.RAISEDFOR,
		table.CustomerOrAffiliateId,
		[d]table.TROUBLETICKETS.CREATEDATE,
		table.TROUBLETICKETS.TROUBLETICKETTYPE"
	searchColumns="
		table.TROUBLETICKETS.TROUBLETICKETINDEX,
   		table.CATEGORY.TTCATEGORYNAME,
   		[d]table.TROUBLETICKETS.CREATEDATE,
   		table.STATUS.CONFIGKEY,
   		table.SUBCATEGORY.TTSUBCATEGORYNAME,
   		table.TROUBLETICKETS.RAISEDFOR,
   		table.CustomerOrAffiliateId,
   		table.TROUBLETICKETS.TROUBLETICKETTYPE"
	languageKeyPrefix="TROUBLETICKET"
	aaSorting="[[ 0, 'desc' ]]"
	entityClass="<%=TroubleTickets.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	queryId="TROUBLETICKETS_MASTERPOPUPLIST"
	addVisible="false"
	sAjaxSource="<%=resourceURL.toString() %>"
 	pushVariables="<%=pushVariables%>"
	defaultDate="30"
	dataColumnToAddDefaultDateSearch="table.TROUBLETICKETS.CREATEDATE">
 
	<searchColumnCriterias columnName="table.TROUBLETICKETS.TROUBLETICKETINDEX">
	</searchColumnCriterias>
 
 	<searchColumnCriterias columnName="table.STATUS.CONFIGKEY">
	</searchColumnCriterias>
 	<searchColumnValues columnName="table.STATUS.CONFIGKEY">
 		<%=SearchCriteriasHelper.getCriteriaByMap(statusMap, true) %>			
	</searchColumnValues>
	
 	<searchColumnCriterias columnName="table.TROUBLETICKETS.RAISEDFOR">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.TROUBLETICKETS.RAISEDFOR">
		<%=SearchCriteriasHelper.getCriteriaByMap(raisedForMap, true) %>			
	</searchColumnValues>

	<searchFieldHTML columnName="table.CustomerOrAffiliateId">
		<div class="form-group search-date-group input-group">
			<div class="input-group-prepend">
        		<select id="CustomerOrAffiliateIdToCheck">
					<option value="eq">Is</option>
					<option value="like">Contains</option>
				</select>
			</div>
            <input type="text" class="search" searchcondition="CustomerOrAffiliateIdToCheck" name="table.CASE TROUBLETICKETS.RAISEDFOR WHEN 'CUSTOMER' THEN CUSTOMERS.USERID WHEN 'AFFILIATE' THEN AFFILIATES.AFFILIATENAME END" size="20">
        </div>
	</searchFieldHTML>

	<searchColumnCriterias columnName="table.TROUBLETICKETS.TROUBLETICKETTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.TROUBLETICKETS.TROUBLETICKETTYPE">
		<%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="0"> 
		return "<a href=\"#\" onclick=\"setMasterTicket(\'"+ row['TROUBLETICKETINDEX'] +"\');\">" + row['TROUBLETICKETINDEX'] + "</a>";
	</fnrender>
	
</alepo-datatable:datatable>
<button class="cancel-button float-right" type="button" onclick="Liferay.Popup.close(this);"><i class="fas fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
</button>
</div>