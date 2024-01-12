<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>

<%
    ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
 
    Map<String, String> statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTStatus");
    Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTType");
    
    Map<String, String> raisedForMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTCategoryAvailableFor");
    Iterator<Entry<String, String>> iterator = raisedForMap.entrySet().iterator();
    while (iterator.hasNext())
    {
        if (iterator.next().getKey().equalsIgnoreCase("Enterprise"))
        {
            iterator.remove();
        }
    }
%>
<style type="text/css">
input[type="text"] 
{
	width: 141px;
}	
select 
{
	width: 60px;
}
</style>

<script type="text/javascript">

	function returnJavascript( key )
	{
		return "<a href=\"#\" onclick=\"setMasterTicket("+key+");\"/>";
	
	}
 
	
	function setMasterTicket(troubleTicketIndex)
	{
		$("#masterTid").val(troubleTicketIndex);
		$('.cancel-button').click();
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTroubleTicketMasterPopup"
	datatableColumns="
		table.TROUBLETICKETS.TROUBLETICKETINDEX,
		table.CATEGORY.TTCATEGORYNAME,
		table.SUBCATEGORY.TTSUBCATEGORYNAME,
		table.STATUS.CONFIGVALUE,
		table.TROUBLETICKETS.RAISEDFOR,
		table.CustomerOrAffiliateId,
		[d]table.TROUBLETICKETS.CREATEDATE,
		table.TROUBLETICKETS.TROUBLETICKETTYPE
		"
	searchColumns="
		table.TROUBLETICKETS.TROUBLETICKETINDEX,
   		table.CATEGORY.TTCATEGORYNAME,
   		[d]table.TROUBLETICKETS.CREATEDATE,
   		table.STATUS.CONFIGKEY,
   		table.SUBCATEGORY.TTSUBCATEGORYNAME,
   		table.TROUBLETICKETS.RAISEDFOR,
   		table.CustomerOrAffiliateId,
   		table.TROUBLETICKETS.TROUBLETICKETTYPE
   		"
	languageKeyPrefix="TROUBLETICKET"
	aaSorting="[[ 0, 'desc' ]]"
	entityClass="<%=TroubleTickets.class.getName() %>"
	queryId="TROUBLETICKETS_MASTERPOPUPLIST"
	addVisible="false"
	sAjaxSource="<%=resourceURL.toString() %>"
 	pushVariables="ADD_NO_SELECT=ADD_NO_SELECT"
	hidddenColumnsIndex=""
	defaultDate="30"
	dataColumnToAddDefaultDateSerach="table.TROUBLETICKETS.CREATEDATE">
 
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
		<select id="CustomerOrAffiliateIdToCheck">
			<option value="eq">Is</option>
			<option value="like">Contains</option>
		</select>
		<input type="text" class="search" searchcondition="CustomerOrAffiliateIdToCheck" name="table.CASE TROUBLETICKETS.RAISEDFOR WHEN 'CUSTOMER' THEN CUSTOMERS.USERID WHEN 'AFFILIATE' THEN AFFILIATES.AFFILIATENAME END" size="20">
	</searchFieldHTML>

	<searchColumnCriterias columnName="table.TROUBLETICKETS.TROUBLETICKETTYPE">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.TROUBLETICKETS.TROUBLETICKETTYPE">
		<%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>

 
	<fnrender columnIndex="0"> 
		return "<a href=\"#\" onclick=\"setMasterTicket(\'"+ oObj.aData[0] +"\');\">" + oObj.aData[0] + "</a>";
	</fnrender>
</alepo-datatable:datatable>
<input class="cancel-button" TYPE="button"	value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this)"/>
<br/>
<br/>
<script type="text/javascript">
	$( document ).ready(function() {
		$("[name=table.TROUBLETICKETS.troubleTicketIndex]").val($('[name=<portlet:namespace/>troubleTicketIndex]').val());
		oTroubleTicketMasterPopup.fnDraw(true);
	// Handler for .ready() called.
	});
</script>
