<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%
Long troubleTicketIndex = Long.parseLong(request.getParameter("recId"));
String noteType = request.getParameter("noteType");
/*DynamicQuery ticketHistory = TroubleTicketsHistoryLocalServiceUtil.dynamicQuery().
	add(PropertyFactoryUtil.forName("troubleTicketIndex").eq(troubleTicketIndex));
List<Object> ticketHistoryList = TroubleTicketsHistoryLocalServiceUtil.dynamicQuery(ticketHistory);*/

String query = "SELECT INTERNALCOMMENTS,EXTERNALCOMMENTS,OPERATOR,LASTMODIFY FROM troubleticketshistory where companyId=${CompanyId} and TROUBLETICKETINDEX = " + troubleTicketIndex;
List<Object> ticketHistoryList = CustomQueryLocalServiceUtil.queryResultSet(query, 9999);

%>

<div class="container-fluid">
	<div class="row px-4">
	<% 
	boolean available = false;
	String comments = StringPool.BLANK;
	SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.DATABASE_DATE_FORMAT);
	for(Object ticketHistory : ticketHistoryList){
	    Object[] ticketHistoryObj=(Object[])ticketHistory;
				Date lastModifyDate = dateFormat.parse(String.valueOf(ticketHistoryObj[3]));
				if (noteType.equalsIgnoreCase("internalComments")){
					comments = String.valueOf(ticketHistoryObj[0]);
				}
				else{
				    comments = String.valueOf(ticketHistoryObj[1]);
				}
				if (!StringUtils.isBlank(comments) && !"null".equals(comments)){
					available = true;
%>
				<div class="col-md-12 pb-2" >
					<div class="row">
						<label><%=String.valueOf(ticketHistoryObj[2]) %>&nbsp;-&nbsp;<%=AjaxHelper.formatDate(lastModifyDate)%></label>
					</div>
					<div class="row">
						<hr class="line-seperator">
					</div>
					<div class="row">
						<span style="word-break:break-all;"><%=comments%></span>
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
	<div class="actions alepo-card-footer mx-2">
		<button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
		</button>
	</div>
 </div>