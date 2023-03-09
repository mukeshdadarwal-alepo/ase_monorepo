<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.model.TroubleTicketsHistory"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%
Long troubleTicketIndex = Long.parseLong(request.getParameter("recId"));
String noteType = request.getParameter("noteType");
DynamicQuery ticketHistory = DynamicQueryFactoryUtil.forClass(TroubleTicketsHistory.class).
	add(PropertyFactoryUtil.forName("primaryKey.troubleTicketIndex").eq(troubleTicketIndex));
List<Object> ticketHistoryList = TroubleTicketsHistoryLocalServiceUtil.dynamicQuery(ticketHistory);
%>
<style>
  span{
    display:block;
    width:700px;
    word-break:break-all;
}
</style>
<%@page import="org.apache.axis.utils.StringUtils"%><FIELDSET>
	<div style="max-height:500px;overflow-y:auto;margin-bottom:10px;padding-right: 25px;">
	<table class="taglib-search-iterator" style="width:700px;">
	<% 
		boolean available = false;
		for(Object ticketHistoryObj : ticketHistoryList){
			        TroubleTicketsHistory troubleTicketobj = (TroubleTicketsHistory)ticketHistoryObj;
		            String comments = troubleTicketobj.getExternalComments();
		            if (noteType.equalsIgnoreCase("internalComments")){
		                comments = troubleTicketobj.getInternalComments();
		            }
		            if (!StringUtils.isEmpty(comments.trim())){
		                available = true;
	%>
		<tr>
			<td>
		        <label><%=troubleTicketobj.getUpdatedBy() %>&nbsp;-&nbsp;<%=AjaxHelper.formatDate(troubleTicketobj.getLastModify()) %></label>
				<hr/>
				<span style="word-break:break-all;"><%=comments %></span>
				<br/>
			</td>
		</tr>
	<%
			        }
	}
	if (!available){
	%>
		<tr>
			<td>
		        <span class="response portlet-msg-error"><liferay-ui:message key="NO_DATA_AVAILABLE_IN_TABLE"/></span>
			</td>
		</tr>
	<%} %>
	</table>
	</div>
	<br/>
	<hr/>
	<br/>
	<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
</FIELDSET>