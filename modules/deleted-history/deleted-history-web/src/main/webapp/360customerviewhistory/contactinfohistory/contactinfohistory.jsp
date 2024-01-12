
<%@ include file="../../init.jsp" %>
<%	
	String recId = (String) request.getParameter("recId");
	SubscriberHistory usersHistoryObject = null;
	SubscriberDetailHistory userDetailsHistoryObject = null;
	DynamicQuery userHistoryQuery = SubscriberHistoryLocalServiceUtil.dynamicQuery().add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<SubscriberHistory> usershistoryList = (List)SubscriberHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usershistoryList) {
	    usersHistoryObject = (SubscriberHistory) object;
	}
	DynamicQuery userDetailsHistoryQuery = SubscriberDetailHistoryLocalServiceUtil.dynamicQuery().add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<SubscriberDetailHistory> userDetailshistoryList = (List)SubscriberDetailHistoryLocalServiceUtil.dynamicQuery(userDetailsHistoryQuery);
	for (Object object : userDetailshistoryList) {
	    userDetailsHistoryObject = (SubscriberDetailHistory) object;
	}
	
	String updatePage = request.getParameter("UpdatePage");
	
	PortletURL updateUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateUrl.setWindowState(LiferayWindowState.POP_UP);
	updateUrl.setParameter("mvcPath", "/ase/customerview_action");
	updateUrl.setParameter("CMD", "edit");
	updateUrl.setParameter("recId",recId);
	
	if(updatePage == null) updatePage="";
	if(updatePage.equals("")){	
		
		
%>
<div class="customtabs crudform">
	<%if(isShowable("PERSONNELDETAILS")){
		updateUrl.setParameter("UpdatePage","PERSONNELDETAILS");
	%>
		<%@ include file="contactInfoHistory_includes/contact_personnelHistory.jsp" %>
	<%}%>
	<%if(isShowable("ADDRESSDETAILS")){
		updateUrl.setParameter("UpdatePage","ADDRESSDETAILS");
	%>
	<%@ include file="contactInfoHistory_includes/contact_addressHistory.jsp" %>
	<%}%>
	<%if(isShowable("CONTACTDETAILS")){
		updateUrl.setParameter("UpdatePage","CONTACTDETAILS");
	%>
	<%@ include file="contactInfoHistory_includes/contact_contactHistory.jsp" %>
	<%}%>
	<%if(isShowable("PAYMENTDETAILS")){
		updateUrl.setParameter("UpdatePage","PAYMENTDETAILS");
	%>
<%}
}else{	
	
	if(updatePage.equals("PERSONNELDETAILS")){%>
	<%@ include file="contactInfoHistory_includes/contact_personnelHistory.jsp" %>		
	<%}else if(updatePage.equals("ADDRESSDETAILS")){%>
	<%@ include file="contactInfoHistory_includes/contact_addressHistory.jsp" %>
	<%}else if(updatePage.equals("CONTACTDETAILS")){%>
	<%@ include file="contactInfoHistory_includes/contact_contactHistory.jsp" %>		
	<%}else if(updatePage.equals("PAYMENTDETAILS")){%>
	<%}
}%>
</div>