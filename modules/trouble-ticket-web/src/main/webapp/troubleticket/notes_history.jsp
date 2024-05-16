<%@ include file="../init.jsp" %>
<%
Long troubleTicketIndex = Long.parseLong(request.getParameter("recId"));
String noteType = request.getParameter("noteType");
DynamicQuery ticketHistory = TroubleTicketsHistoryLocalServiceUtil.dynamicQuery().
	add(PropertyFactoryUtil.forName("troubleTicketIndex").eq(troubleTicketIndex));
List<Object> ticketHistoryList = TroubleTicketsHistoryLocalServiceUtil.dynamicQuery(ticketHistory);
%>

<div class="container-fluid">
	<div class="row px-4">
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
				<div class="col-md-12 pb-2" >
					<div class="row">
						<label><%=troubleTicketobj.getUpdatedBy() %>&nbsp;-&nbsp;<%=AjaxHelper.formatDate(troubleTicketobj.getLastModify()) %></label>
					</div>
					<div class="row">
						<hr class="line-seperator">
					</div>
					<div class="row">
						<span style="word-break:break-all;"><%=comments %></span>
					</div>
				</div>
			<%}
		}
		if (!available){
	%>
		<div class="col-md-12 pb-2" >
			<div class="row">
				<span class="response portlet-msg-error"><liferay-ui:message key="NO_DATA_AVAILABLE_IN_TABLE"/></span>
			</div>
		</div>
	<%} %>
	</div>
	<div class="actions alepo-card-footer p-3 mx-2"> 
		<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
	</div>
 </div>