<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>

<%
    ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
%>
<style type="text/css">

select {
    width: 80px;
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
		table.TROUBLETICKETS.troubleTicketIndex,
		table.CUSTOMERS.userId@ticketOwner"
	searchColumns="table.CUSTOMERS.userId,
		[hidden]table.TROUBLETICKETS.troubleTicketIndex=TroubleTicketIndex"
	languageKeyPrefix="TROUBLETICKET"
	aaSorting="[[ 0, 'desc' ]]"
	entityClass="<%=TroubleTickets.class.getName() %>"
	queryId="TROUBLETICKETS_MASTERPOPUPLIST"
	addVisible="false"
	sAjaxSource="<%=resourceURL.toString() %>"
	hidddenColumnsIndex="">
	<searchColumnCriterias columnName="table.TROUBLETICKETS.troubleTicketIndex">
		ne=Is Not
	</searchColumnCriterias>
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
