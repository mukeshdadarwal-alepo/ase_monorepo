<%@page import="java.io.File"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>
<%@page import="com.alepo.se.crm.subscriber.service.UserDocumentsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.subscriber.model.UserDocuments" %>

<%
String dir="documents"+File.separator;
request.setAttribute("dir", dir);

	String recordId = (String) request.getParameter("recId");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recordId));
	SubscriberState subCurrentState = subscriberObj.getState();
	
	PortletRequest downloadPhotoReq=  (PortletRequest) request.getAttribute("javax.portlet.request");
	PortletURL downloadPhotoURL = PortletURLFactoryUtil.create(downloadPhotoReq, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE, Copy.NONE);
	downloadPhotoURL.setParameter("dir", dir+subscriberObj.getSubscriberId());
	downloadPhotoURL.setParameter("downloadRequest", "downloadRequest");
	UserDocuments userDocuments=UserDocumentsLocalServiceUtil.getSubscriberPic(subscriberObj.getSubscriberIndex());
%>

<style>
.profile-pic{
	width:65px;
	height:65px; 
	border-radius: 100px;
	background-size: cover;
}
</style>
<liferay-portlet:renderURL windowState="pop_up" varImpl="uploadPhoto">
				<portlet:param name="mvcPath" value="/userdocuments/userdocuments_form.jsp" />
				<portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}" />
				<portlet:param name="from360" value="true" />
				<portlet:param name="uploadPhoto" value="uploadPhoto" />
				<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
</liferay-portlet:renderURL>


<div class="container-fluid px-0">
    <div class="card p-2">
        <div class="row">
            <div class="col-6" id="header_profile_pic" dependson="profile_pic">
                <div class="row">
                    <div class="col-md-2">
                    	
                        <%if(null!=userDocuments){ %>
                            <img onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />', '${uploadPhoto}&CMD=uploadPhoto');" src="<%= downloadPhotoURL%>&fileName=${cusPojo.profilePicDocument.filePathForBrowserDisplay}" class="profile-pic"/>
                        <%}else { %>
                        	<a href="javascript: void(0);">	<i class="fa-regular fa-circle-user profile-pic p-2" onClick="modalPopup('<liferay-ui:message key="UPLOAD_PIC" />', '${uploadPhoto}&CMD=uploadPhoto');"></i></a>
                        <%} %>
                    </div>
                    <div class="col-md-6">
                        <div class="row pb-1"><label>${cusPojo.subscriberDetail.firstName} ${cusPojo.subscriberDetail.lastName}</label></div>
                        <div class="row pb-1">${cusPojo.subscriberDetail.mobile}</div>
                        <div class="row pb-1"><a href="javascript:;;" onClick="modalPopup('<liferay-ui:message key="Send Email" />', '${sendMailUrl}&CMD=sendemail','800','800');">${cusPojo.subscriberDetail.email}</a></div>
                    </div>
                </div>
            </div>
            <div class="col-6 pt-4">
                <div id="actions actions-alepo-acountSummary-fm">
                    <%if(subCurrentState != SubscriberState.FINALIZED){%>
                        <alepo-core:button id="sendSMS-button" dependson="sendSMS" class="sms-button btn btn-primary float-right" languageKey="CUSTOMER_DETAILS_SEND_SMS" onclick="sendSms();"/>
                        <alepo-core:button id="sendEmail-button" dependson="sendEmail" class="email-button btn btn-primary float-right" languageKey="CUSTOMER_DETAILS_SEND_EMAIL" onclick="sendEmail();"/>
                    <%} %>
                     <alepo-core:button id="delete-button"  class="delete-button float-right" dependson="deleteSubscriber" languageKey="CUSTOMER_DETAILS_DELETECUSTOMER"  onClick="javascript:openDeletePopupLink();" />
                     <input id="reload-account-summary" class="reset-button float-right" type="button" value="<liferay-ui:message key="REFRESH"/>" />
                </div>
            </div>
        </div>
    </div>
</div>
<style>
.fa-regular.fa-circle-user{
font-size:50px !important;
}
</style>